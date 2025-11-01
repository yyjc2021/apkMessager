package p000X;

import java.util.Collection;

/* renamed from: X.TjD, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59149TjD implements UB5, UB3, InterfaceC22125Ag9 {
    public final boolean A00;
    public final /* synthetic */ UB3 A01;
    public final /* synthetic */ UB5 A02;

    public C59149TjD(UB3 ub3, UB5 ub5, boolean z) {
        this.A01 = ub3;
        this.A02 = ub5;
        this.A00 = z;
    }

    @Override // p000X.UB3
    public C56309S0b AXk() {
        return this.A01.AXk();
    }

    @Override // p000X.UB5
    public Integer AXl() {
        return this.A02.AXl();
    }

    @Override // p000X.InterfaceC22125Ag9
    public C8KR AZw() {
        UB3 ub3 = this.A01;
        S1N s1nBNf = ub3.BNf();
        UB5 ub5 = this.A02;
        Collection collectionA1H = AbstractC16250gj.A1H(DEy(s1nBNf, ub5.BNg()), DEy(ub3.B1S(), ub5.B1Q()), DEy(ub3.Aa4(), ub5.Aa5()));
        if (this.A00) {
            collectionA1H = AbstractC12100Xa.A0f(DEy(ub3.Ak0(), ub5.Ajz()), collectionA1H);
        }
        return new C8KR(null, AbstractC12100Xa.A0f(DEy(ub3.Am8(), ub5.Am9()), collectionA1H), ub5.BDn());
    }

    @Override // p000X.UB3
    public AGS Aa4() {
        return this.A01.Aa4();
    }

    @Override // p000X.UB5
    public Integer Aa5() {
        return this.A02.Aa5();
    }

    @Override // p000X.UB5
    public Integer Ajz() {
        return this.A02.Ajz();
    }

    @Override // p000X.UB3
    public S1N Ak0() {
        return this.A01.Ak0();
    }

    @Override // p000X.UB3
    public C56309S0b Am8() {
        return this.A01.Am8();
    }

    @Override // p000X.UB5
    public Integer Am9() {
        return this.A02.Am9();
    }

    @Override // p000X.UB3
    public AGS Aqp() {
        return this.A01.Aqp();
    }

    @Override // p000X.UB5
    public Integer Aqq() {
        return this.A02.Aqq();
    }

    @Override // p000X.UB5
    public Integer B1Q() {
        return this.A02.B1Q();
    }

    @Override // p000X.UB3
    public S1N B1S() {
        return this.A01.B1S();
    }

    @Override // p000X.UB3
    public C56309S0b B56() {
        return this.A01.B56();
    }

    @Override // p000X.UB5
    public Integer B57() {
        return this.A02.B57();
    }

    @Override // p000X.UB3
    public C56309S0b B8b() {
        return this.A01.B8b();
    }

    @Override // p000X.UB5
    public Integer B8c() {
        return this.A02.B8c();
    }

    @Override // p000X.UB5
    public boolean BDn() {
        return this.A02.BDn();
    }

    @Override // p000X.UB3
    public AGS BHQ() {
        return this.A01.BHQ();
    }

    @Override // p000X.UB5
    public Integer BHR() {
        return this.A02.BHR();
    }

    @Override // p000X.InterfaceC22125Ag9
    public C8KR BN7() {
        UB3 ub3 = this.A01;
        S1N s1nBNf = ub3.BNf();
        UB5 ub5 = this.A02;
        Collection collectionA1H = AbstractC16250gj.A1H(DEy(s1nBNf, ub5.BNg()), DEy(ub3.B1S(), ub5.B1Q()), DEy(ub3.BHQ(), ub5.BHR()));
        if (this.A00) {
            collectionA1H = AbstractC12100Xa.A0f(DEy(ub3.Ak0(), ub5.Ajz()), collectionA1H);
        }
        return new C8KR(null, AbstractC12100Xa.A0f(DEy(ub3.Am8(), ub5.Am9()), collectionA1H), ub5.BDn());
    }

    @Override // p000X.UB3
    public AGS BNN() {
        return this.A01.BNN();
    }

    @Override // p000X.UB3
    public S1N BNf() {
        return this.A01.BNf();
    }

    @Override // p000X.UB5
    public Integer BNg() {
        return this.A02.BNg();
    }

    @Override // p000X.UB5
    public BTS DEy(AGS ags, Integer num) {
        C24750yX.A0I(ags, num);
        return this.A02.DEy(ags, num);
    }
}
