package com.facebook.cameracore.logging.crashmetadatalogger.implementation;

import com.facebook.breakpad.BreakpadManager;
import java.util.HashSet;
import java.util.Iterator;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class CameraARCrashMetadataLogger {
    public HashSet loggedKeys = AnonymousClass001.A0x();

    public final synchronized void cleanupBreakpadData() {
        Iterator itA0z = C18N.A0z(this.loggedKeys);
        while (itA0z.hasNext()) {
            BreakpadManager.removeCustomData((String) C18N.A0o(itA0z));
        }
        this.loggedKeys.clear();
    }

    public final HashSet getLoggedKeys() {
        return this.loggedKeys;
    }

    public final synchronized void setBreakpadData(String str, String str2) {
        BreakpadManager.setCustomData(str, str2, new Object[C24750yX.A0U(str, str2)]);
        this.loggedKeys.add(str);
    }

    public final void setLoggedKeys(HashSet hashSet) {
        C24750yX.A0G(hashSet, 0);
        this.loggedKeys = hashSet;
    }
}
