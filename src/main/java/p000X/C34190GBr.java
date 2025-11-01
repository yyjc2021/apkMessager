package p000X;

import android.content.pm.PackageInfo;

/* renamed from: X.GBr */
/* loaded from: classes7.dex */
public final class C34190GBr {
    public final C273418w A00 = ECF.A0c();

    public final boolean A00() {
        String str;
        PackageInfo packageInfoA01 = ((AbstractC18840mw) C273418w.A0D(this.A00)).A01("com.facebook.katana", 0);
        return (packageInfoA01 == null || (str = packageInfoA01.versionName) == null || new C51V().compare("187.0", str) > 0) ? false : true;
    }

    public final boolean A01() {
        String str;
        PackageInfo packageInfoA01 = ((AbstractC18840mw) C273418w.A0D(this.A00)).A01("com.facebook.katana", 0);
        return (packageInfoA01 == null || (str = packageInfoA01.versionName) == null || new C51V().compare("97.0", str) > 0) ? false : true;
    }
}
