package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes11.dex */
public final class TLF {
    public final C58414TDz A00;
    public final C30441Nv A01;
    public final C30441Nv A02;
    public final C1O1 A03;
    public final C59351Tmn A04;
    public final String A05;
    public final boolean A06;

    public TLF(C58414TDz c58414TDz, C30441Nv c30441Nv, C30441Nv c30441Nv2, C1O1 c1o1, C59351Tmn c59351Tmn, String str, boolean z) {
        this.A03 = c1o1;
        this.A05 = str;
        this.A06 = z;
        this.A00 = c58414TDz;
        this.A04 = c59351Tmn;
        this.A02 = c30441Nv;
        this.A01 = c30441Nv2;
    }

    @NeverInline
    public TLF() {
        C1O1 c1o1 = new C1O1();
        this(new C58414TDz(), new C30441Nv(), new C30441Nv(), c1o1, new C59351Tmn(), "none", true);
    }
}
