package p000X;

import android.content.pm.PackageInfo;
import com.facebook.inject.FbInjector;

/* renamed from: X.GCb */
/* loaded from: classes7.dex */
public final class C34198GCb {
    public final C273418w A00 = ECF.A0c();
    public final C273418w A01 = C273318u.A00(66466);
    public volatile PackageInfo A02;

    public C34198GCb() {
        if (C18N.A1X(C1CO.A08(), 36316783169842744L)) {
            C09a.A00();
            C23940wd.A04(FbInjector.A02.getApplicationContext(), new C39013Iel(this));
        }
    }

    public final String A00() {
        this.A02 = ((AbstractC18840mw) C273418w.A0D(this.A00)).A01("com.facebook.orca", 0);
        PackageInfo packageInfo = this.A02;
        if (packageInfo != null) {
            return packageInfo.versionName;
        }
        return null;
    }

    public final boolean A01(String str) {
        String strA00 = A00();
        return strA00 != null && ((C51V) C273418w.A0D(this.A01)).compare(strA00, str) >= 0;
    }
}
