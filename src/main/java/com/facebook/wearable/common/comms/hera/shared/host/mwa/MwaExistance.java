package com.facebook.wearable.common.comms.hera.shared.host.mwa;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.C0Nt;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class MwaExistance {
    public static final MwaExistance INSTANCE = new MwaExistance();
    public static final List MWA_PACKAGE_NAMES = AbstractC16250gj.A1H("com.facebook.stella", "com.facebook.stella_debug");

    public static final boolean isMwaInstalled(Context context) {
        C24750yX.A0G(context, 0);
        return isMwaInstalled(context, false);
    }

    public static /* synthetic */ boolean isMwaInstalled$default(Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return isMwaInstalled(context, z);
    }

    public static final boolean isMwaInstalled(Context context, boolean z) {
        C24750yX.A0G(context, 0);
        PackageManager packageManager = context.getPackageManager();
        if (z) {
            if (C0Nt.A04(packageManager, "com.facebook.stella") || C0Nt.A04(packageManager, "com.facebook.stella_debug")) {
                return true;
            }
        } else {
            Iterator it = MWA_PACKAGE_NAMES.iterator();
            while (it.hasNext()) {
                if (packageManager.getPackageInfo((String) it.next(), 0) != null) {
                    return true;
                }
            }
        }
        return false;
    }
}
