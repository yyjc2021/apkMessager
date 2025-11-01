package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class INU extends C1H4 {
    public C29X A00;
    public KOQ A01;
    public Function0 A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Boolean boolValueOf = Boolean.valueOf(this.A06);
        KOQ koq = this.A01;
        C29X c29x = (C29X) C2J4.A00(c479229a, C43754Kkc.A00(c479229a, this, 45), new Object[]{boolValueOf, koq});
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA00 = AbstractC165637oT.A0Q(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, true, 2)), C0RG.A00, AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A0T, null), 2).A00(this.A00).A00(c29x);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C37158Hjc c37158HjcA00 = JGP.A00(c2h4A0V, C43987Koe.A00(koq.A02, this, 44));
        C1GB c1gbA0Y = AbstractC165607oQ.A0Y(new IQY(null, null, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A0V, EnumC40028Iys.A0L, C39687ItF.A00, c37158HjcA00, null, null, null, 0, 0, false), c41681s6, c2h4A0V, c29xA00);
        if (this.A03) {
            c1gbA0Y = new BtZ(c1gbA0Y, this.A05 ? AbstractC165637oT.A0P(null, num, 0) : null, null, null, null, 1, AbstractC165617oR.A04(), AbstractC36437HSs.A0P(), false, true);
        }
        if (!this.A04) {
            return c1gbA0Y;
        }
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120905mt c120905mt = new C120905mt();
        c120905mt.A00(c1gbA0Y);
        return new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A06(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), c120905mt, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
