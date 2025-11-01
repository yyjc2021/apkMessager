package p000X;

import android.content.pm.PackageInfo;

/* renamed from: X.G6b, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34112G6b {
    public final boolean A00(String str) {
        C24750yX.A0G(str, 0);
        PackageInfo packageInfoA01 = ((AbstractC18840mw) C272118f.A01(16709)).A01("com.facebook.katana", 0);
        return packageInfoA01 != null && new C51V().compare(packageInfoA01.versionName, str) >= 0;
    }
}
