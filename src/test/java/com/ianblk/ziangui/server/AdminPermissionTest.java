package com.ianblk.ziangui.server;

import org.junit.jupiter.api.Test;
import static com.ianblk.ziangui.server.LuckPermsLookup.Decision.*;
import static org.junit.jupiter.api.Assertions.*;

class AdminPermissionTest {
    @Test void decisionTable() {
        assertTrue(PermissionService.adminDecision(true, ABSENT));
        assertTrue(PermissionService.adminDecision(true, UNDEFINED));
        assertTrue(PermissionService.adminDecision(true, TRUE));
        assertFalse(PermissionService.adminDecision(true, FALSE));
        assertFalse(PermissionService.adminDecision(false, TRUE));
        assertFalse(PermissionService.adminDecision(false, ABSENT));
        assertFalse(PermissionService.adminDecision(false, UNDEFINED));
    }
    @Test void wildcardAndExplicitTrueNeverGrantWithoutOp4() throws Exception {
        /* LuckPerms reports a wildcard as TRUE: without OP 4 it must not grant edit or reload. */
        for (String node : new String[]{"zian.gui.edit", "zian.gui.reload"}) {
            assertTrue(PermissionService.isAdminNode(node));
            assertFalse(PermissionService.adminAllows(false, () -> TRUE));
            assertFalse(PermissionService.adminAllows(true, () -> FALSE));
        }
        assertFalse(PermissionService.isAdminNode("zian.gui.open"));
    }
    @Test void lookupFailureDenies() {
        assertFalse(PermissionService.adminAllows(true, () -> { throw new ClassNotFoundException(); }));
        assertFalse(PermissionService.adminAllows(true, () -> { throw new IllegalStateException(); }));
        assertFalse(PermissionService.adminAllows(true, () -> { throw new NoClassDefFoundError(); }));
        assertTrue(PermissionService.adminAllows(true, () -> UNDEFINED));
    }
}
