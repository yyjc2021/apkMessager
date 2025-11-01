package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class D8Y {
    public final C0K4 A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C0K4 A0A;
    public final InterfaceC77103i2 A04 = AbstractC165627oS.A0x();
    public final Context A00 = C18N.A0D();
    public final C273418w A03 = C273518x.A00(148150);
    public final C273418w A0B = C273318u.A00(83022);
    public final C06A A01 = new C06A(0);
    public final C06A A02 = new C06A(0);

    public D8Y() {
        Integer num = C0RG.A0C;
        this.A06 = C22462Am2.A07(num, this, 45);
        this.A0A = C22462Am2.A07(num, this, 49);
        this.A05 = C22462Am2.A07(num, this, 44);
        this.A07 = C22462Am2.A07(num, this, 46);
        this.A09 = C22462Am2.A07(num, this, 48);
        this.A08 = C22462Am2.A07(num, this, 47);
    }

    @NeverInline
    public static final C27510CwR A00(D8Y d8y) {
        return (C27510CwR) C273418w.A0D(d8y.A0B);
    }

    public static void A01(C59124Tic c59124Tic, D8Y d8y, float f, float f2) {
        c59124Tic.A05 = (U8G) A00(d8y).A01.getValue();
        c59124Tic.A01 = new DU4(f, f2);
        c59124Tic.A04 = new C59125Tid(-15.0f, 15.0f);
    }
}
