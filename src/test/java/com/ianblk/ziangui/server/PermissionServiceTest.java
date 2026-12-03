package com.ianblk.ziangui.server;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PermissionServiceTest {
    @Test void playerDefaultsDoNotRequireLuckPermsButAdministrationDoes(){
        assertTrue(PermissionService.defaultAllowed("zian.gui.open",l->false));
        assertTrue(PermissionService.defaultAllowed("zian.gui.menu.principal",l->false));
        assertTrue(PermissionService.defaultAllowed("ziangts.open",l->false));
        assertFalse(PermissionService.defaultAllowed("zian.gui.edit",l->false));
        assertFalse(PermissionService.defaultAllowed("zian.gui.menu.private",l->false));
        assertFalse(PermissionService.defaultAllowed("eternalcore.heal",l->false));
        assertTrue(PermissionService.defaultAllowed("zian.gui.edit",l->true));
    }
    @Test void opLevel2DoesNotGetEditOrReloadWithoutExplicitNode(){
        assertFalse(PermissionService.defaultAllowed("zian.gui.edit",l->l<=2));
        assertFalse(PermissionService.defaultAllowed("zian.gui.reload",l->l<=2));
        assertTrue(PermissionService.defaultAllowed("zian.gui.reload",l->l<=4));
        assertTrue(PermissionService.defaultAllowed("eternalcore.heal",l->l<=2));
    }
    @Test void explicitDenialCannotBeOverriddenByOperatorFallback() {
        assertFalse(PermissionService.evaluate(() -> false, () -> true));
        assertTrue(PermissionService.evaluate(() -> true, () -> false));
    }
    @Test void absentProviderUsesFallbackButBrokenProviderFailsClosed() {
        assertTrue(PermissionService.evaluate(() -> null, () -> true));
        assertFalse(PermissionService.evaluate(() -> null, () -> false));
        assertFalse(PermissionService.evaluate(() -> { throw new IllegalStateException("Unavailable provider"); }, () -> true));
        assertFalse(PermissionService.evaluate(() -> { throw new LinkageError("Missing API"); }, () -> true));
    }
    @Test void changedPermissionIsReadAgainInsteadOfCached() {
        var value = new java.util.concurrent.atomic.AtomicBoolean(true);
        assertTrue(PermissionService.evaluate(value::get, () -> false));
        value.set(false);
        assertFalse(PermissionService.evaluate(value::get, () -> true));
    }
}
