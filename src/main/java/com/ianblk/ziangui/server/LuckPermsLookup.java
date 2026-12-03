package com.ianblk.ziangui.server;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.fml.ModList;
import java.util.UUID;

/** Optional NeoForge/Youer integration. Installed but unavailable providers never grant access. */
public final class LuckPermsLookup {
    private LuckPermsLookup() {}

    private record Key(Object owner, String name, java.util.List<Class<?>> params) {}
    private static final java.util.Map<Key, Object> CACHE = new java.util.concurrent.ConcurrentHashMap<>();
    /** Reflection handles only; permission results are never cached. */
    static Class<?> cls(ClassLoader loader, String name) throws ClassNotFoundException {
        Key key = new Key(loader, name, null);
        Object hit = CACHE.get(key);
        if (hit != null) return (Class<?>) hit;
        Class<?> found = loader == null ? Class.forName(name) : Class.forName(name, true, loader);
        CACHE.put(key, found);
        return found;
    }
    static java.lang.reflect.Method m(Class<?> owner, String name, Class<?>... params) throws NoSuchMethodException {
        Key key = new Key(owner, name, java.util.List.of(params));
        Object hit = CACHE.get(key);
        if (hit != null) return (java.lang.reflect.Method) hit;
        java.lang.reflect.Method found = owner.getMethod(name, params);
        CACHE.put(key, found);
        return found;
    }

    public enum Decision { ABSENT, TRUE, FALSE, UNDEFINED }

    public static Decision lookup(ServerPlayer player, String node) throws ReflectiveOperationException {
        boolean modInstalled = ModList.get().isLoaded("luckperms");
        Object plugin = null;
        try {
            Class<?> bukkit = cls(null, "org.bukkit.Bukkit");
            Object manager = m(bukkit, "getPluginManager").invoke(null);
            plugin = m(cls(null, "org.bukkit.plugin.PluginManager"), "getPlugin", String.class).invoke(manager, "LuckPerms");
        } catch (ClassNotFoundException ignored) {
            // Pure NeoForge has no Bukkit plugin manager.
        }
        if (!modInstalled && plugin == null) return Decision.ABSENT;
        ClassLoader loader = modInstalled ? LuckPermsLookup.class.getClassLoader() : plugin.getClass().getClassLoader();
        return lookup(player.getUUID(), loader, node);
    }

    static Decision lookup(UUID playerId, ClassLoader loader, String node) throws ReflectiveOperationException {
        Class<?> apiClass = cls(loader, "net.luckperms.api.LuckPerms");
        Object api = m(cls(loader, "net.luckperms.api.LuckPermsProvider"), "get").invoke(null);
        Object users = m(apiClass, "getUserManager").invoke(api);
        Object user = m(cls(loader, "net.luckperms.api.model.user.UserManager"), "getUser", UUID.class).invoke(users, playerId);
        if (user == null) throw new IllegalStateException("LuckPerms user is unavailable");
        Object cached = m(cls(loader, "net.luckperms.api.model.PermissionHolder"), "getCachedData").invoke(user);
        Object permissions = m(cls(loader, "net.luckperms.api.cacheddata.CachedDataManager"), "getPermissionData").invoke(cached);
        Object value = m(cls(loader, "net.luckperms.api.cacheddata.CachedPermissionData"), "checkPermission", String.class).invoke(permissions, node);
        return restrict(node, Decision.valueOf(value.toString()), () -> explicitNode(user, loader, node));
    }

    /** Wildcards (*, zian.*) never grant the admin nodes: a TRUE counts only if the exact node is set. */
    static Decision restrict(String node, Decision decision, ExplicitCheck explicit) throws ReflectiveOperationException {
        boolean admin = node.equals("zian.gui.edit") || node.equals("zian.gui.reload");
        if (admin && decision == Decision.TRUE && !explicit.test()) return Decision.UNDEFINED;
        return decision;
    }
    interface ExplicitCheck { boolean test() throws ReflectiveOperationException; }

    private static boolean explicitNode(Object user, ClassLoader loader, String node) throws ReflectiveOperationException {
        Class<?> holder = cls(loader, "net.luckperms.api.model.PermissionHolder");
        Class<?> nodeType = cls(loader, "net.luckperms.api.node.NodeType");
        Object options = m(holder, "getQueryOptions").invoke(user);
        Object nodes = m(holder, "resolveInheritedNodes", nodeType, cls(loader, "net.luckperms.api.query.QueryOptions"))
                .invoke(user, nodeType.getField("PERMISSION").get(null), options);
        Class<?> nodeClass = cls(loader, "net.luckperms.api.node.Node");
        for (Object entry : (java.util.Collection<?>) nodes)
            if (node.equals(m(nodeClass, "getKey").invoke(entry)) && Boolean.TRUE.equals(m(nodeClass, "getValue").invoke(entry))) return true;
        return false;
    }
}
