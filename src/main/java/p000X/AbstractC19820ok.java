package p000X;

import android.content.pm.PackageManager;

/* renamed from: X.0ok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC19820ok {
    public static boolean A01() {
        return false;
    }

    public static void A00(PackageManager packageManager, C19700oY c19700oY) {
        c19700oY.A07(AbstractC19630oQ.A0G, A01() ? false : packageManager.isDeviceUpgrading());
    }
}
