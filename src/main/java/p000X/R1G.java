package p000X;

import android.graphics.Path;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R1G implements InterfaceC161927hu {
    public Path.FillType A00;
    public C51570Ovc A01;
    public C112075My A02;
    public C51571Ovd A03;
    public C51571Ovd A04;
    public Integer A05;
    public String A06;
    public boolean A07;

    @Override // p000X.InterfaceC161927hu
    public InterfaceC163437kS DF3(C111875Me c111875Me, C5MC c5mc, AbstractC50929OhB abstractC50929OhB) {
        R1D r1d = new R1D();
        r1d.A05 = new AnonymousClass033();
        r1d.A06 = new AnonymousClass033();
        Path pathA0W = AbstractC36435HSq.A0W();
        r1d.A03 = pathA0W;
        r1d.A02 = new C127655zs(1);
        r1d.A04 = AbstractC36435HSq.A0a();
        r1d.A0H = AnonymousClass001.A0t();
        r1d.A00 = 0.0f;
        r1d.A0E = abstractC50929OhB;
        r1d.A0G = this.A06;
        r1d.A0I = this.A07;
        r1d.A07 = c5mc;
        r1d.A0F = this.A05;
        pathA0W.setFillType(this.A00);
        r1d.A01 = (int) (c111875Me.A00() / 32.0f);
        AbstractC50930OhC abstractC50930OhCAJX = this.A01.AJX();
        r1d.A09 = abstractC50930OhCAJX;
        abstractC50930OhCAJX.A0B(r1d);
        abstractC50929OhB.A0A(abstractC50930OhCAJX);
        AbstractC50930OhC anonymousClass602 = new AnonymousClass602(this.A02.A00);
        r1d.A0B = anonymousClass602;
        anonymousClass602.A0B(r1d);
        abstractC50929OhB.A0A(anonymousClass602);
        AbstractC50930OhC c127685zv = new C127685zv(this.A04.A00);
        r1d.A0C = c127685zv;
        c127685zv.A0B(r1d);
        abstractC50929OhB.A0A(c127685zv);
        AbstractC50930OhC c127685zv2 = new C127685zv(this.A03.A00);
        r1d.A0A = c127685zv2;
        c127685zv2.A0B(r1d);
        abstractC50929OhB.A0A(c127685zv2);
        C52361Plz c52361PlzA06 = abstractC50929OhB.A06();
        if (c52361PlzA06 != null) {
            C127705zx c127705zxA02 = AbstractC50930OhC.A02(c52361PlzA06.A00);
            r1d.A08 = c127705zxA02;
            c127705zxA02.A0B(r1d);
            abstractC50929OhB.A0A(r1d.A08);
        }
        QJw qJwA07 = abstractC50929OhB.A07();
        if (qJwA07 != null) {
            r1d.A0D = new R1B(r1d, abstractC50929OhB, qJwA07);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r1d;
    }
}
