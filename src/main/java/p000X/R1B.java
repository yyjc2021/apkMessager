package p000X;

import android.graphics.Paint;

/* loaded from: classes10.dex */
public final class R1B implements InterfaceC55614Rlb {
    public boolean A00 = true;
    public final AbstractC50930OhC A01;
    public final AbstractC50930OhC A02;
    public final AbstractC50930OhC A03;
    public final AbstractC50930OhC A04;
    public final InterfaceC55614Rlb A05;
    public final AbstractC50930OhC A06;

    public R1B(InterfaceC55614Rlb interfaceC55614Rlb, AbstractC50929OhB abstractC50929OhB, QJw qJw) {
        this.A05 = interfaceC55614Rlb;
        C60B c60b = new C60B(qJw.A00.A00);
        this.A01 = c60b;
        c60b.A0B(this);
        abstractC50929OhB.A0A(c60b);
        C127705zx c127705zxA02 = AbstractC50930OhC.A02(qJw.A03);
        this.A06 = c127705zxA02;
        c127705zxA02.A0B(this);
        abstractC50929OhB.A0A(c127705zxA02);
        C127705zx c127705zxA022 = AbstractC50930OhC.A02(qJw.A01);
        this.A02 = c127705zxA022;
        c127705zxA022.A0B(this);
        abstractC50929OhB.A0A(c127705zxA022);
        C127705zx c127705zxA023 = AbstractC50930OhC.A02(qJw.A02);
        this.A03 = c127705zxA023;
        c127705zxA023.A0B(this);
        abstractC50929OhB.A0A(c127705zxA023);
        C127705zx c127705zxA024 = AbstractC50930OhC.A02(qJw.A04);
        this.A04 = c127705zxA024;
        c127705zxA024.A0B(this);
        abstractC50929OhB.A0A(c127705zxA024);
    }

    public void A00(Paint paint) {
        if (this.A00) {
            this.A00 = false;
            double dA01 = AbstractC50930OhC.A01(this.A02) * 0.017453292519943295d;
            float fA01 = AbstractC50930OhC.A01(this.A03);
            paint.setShadowLayer(AbstractC50930OhC.A01(this.A04), ((float) Math.sin(dA01)) * fA01, ((float) Math.cos(dA01 + 3.141592653589793d)) * fA01, AbstractC50865Og0.A03(AnonymousClass001.A01(this.A01.A06()), Math.round(AbstractC50930OhC.A01(this.A06))));
        }
    }

    public void A01(C50936OhI c50936OhI) {
        this.A06.A0C(c50936OhI == null ? null : new C50937OhJ(this, c50936OhI, 1));
    }

    @Override // p000X.InterfaceC55614Rlb
    public void CdE() {
        this.A00 = true;
        this.A05.CdE();
    }
}
