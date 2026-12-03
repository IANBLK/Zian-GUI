package com.ianblk.ziangui.server;

import org.junit.jupiter.api.Test;
import static com.ianblk.ziangui.server.LuckPermsLookup.Decision.*;
import static org.junit.jupiter.api.Assertions.*;

class LuckPermsLookupTest {
    @Test void wildcardTrueDoesNotGrantAdminNodes() throws Exception {
        for (String node : new String[]{"zian.gui.edit", "zian.gui.reload"}) {
            assertEquals(UNDEFINED, LuckPermsLookup.restrict(node, TRUE, () -> false));
            assertEquals(TRUE, LuckPermsLookup.restrict(node, TRUE, () -> true));
            assertEquals(FALSE, LuckPermsLookup.restrict(node, FALSE, () -> true));
            assertEquals(UNDEFINED, LuckPermsLookup.restrict(node, UNDEFINED, () -> true));
        }
        assertEquals(TRUE, LuckPermsLookup.restrict("zian.gui.open", TRUE, () -> false));
    }
    @Test void failingExplicitCheckPropagatesSoAccessIsDenied() {
        assertThrows(ReflectiveOperationException.class, () -> LuckPermsLookup.restrict("zian.gui.edit", TRUE, () -> { throw new ClassNotFoundException(); }));
    }
}
