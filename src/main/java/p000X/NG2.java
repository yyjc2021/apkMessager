package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NG2 {
    public String A00;
    public String A01;
    public boolean A04;
    public String A02 = XplatRemoteAsset.UNKNOWN;
    public String A03 = "";
    public boolean A05 = true;

    public static C48168MvA A00(String str) {
        NG2 ng2 = new NG2();
        ng2.A02();
        ng2.A02 = str;
        return ng2.A01();
    }

    public C48168MvA A01() {
        if (this.A00 == null) {
            this.A00 = C18O.A0e();
        }
        String strA0e = this.A01;
        if (strA0e == null) {
            strA0e = C18O.A0e();
            this.A01 = strA0e;
        }
        C48168MvA c48168MvA = new C48168MvA();
        AnonymousClass066.A00(strA0e);
        c48168MvA.A01 = strA0e;
        String str = this.A00;
        AnonymousClass066.A00(str);
        c48168MvA.A00 = str;
        c48168MvA.A04 = this.A04;
        c48168MvA.A02 = this.A02;
        c48168MvA.A03 = this.A03;
        c48168MvA.A05 = this.A05;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48168MvA;
    }

    public void A02() {
        this.A03 = C18O.A0e();
    }
}
