package com.facebook.messaging.storagemanagement.plugins.mesettings;

import com.facebook.auth.usersession.FbUserSession;
import p000X.C18N;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C21n;
import p000X.C272118f;
import p000X.C462121l;

/* loaded from: classes7.dex */
public final class StorageManagementSettingKillswitch {
    public static final boolean A00() {
        int iOrdinal;
        C272118f.A01(66081);
        C462121l c462121l = (C462121l) C272118f.A01(67915);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        C21n c21nA01 = c462121l.A01();
        if (!C18N.A1X(C1CO.A0B(fbUserSessionA02, 0), 36323852682285826L)) {
            return false;
        }
        if (c21nA01 == null || (iOrdinal = c21nA01.ordinal()) == -1 || iOrdinal == 0 || iOrdinal == 2 || iOrdinal == 3) {
            return true;
        }
        if (iOrdinal != 1) {
            throw C18N.A16();
        }
        return false;
    }
}
