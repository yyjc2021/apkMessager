package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.AsE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22820AsE extends C1H4 {
    public FbUserSession A00;
    public C80113nm A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0177  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29461Dt0.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29460Dsz.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29457Dsw.A00);
        C2JG c2jgA004 = C2JB.A00(c479229a, C29462Dt1.A00);
        C2JG c2jgA005 = C2JB.A00(c479229a, C29458Dsx.A00);
        C2JG c2jgA006 = C2JB.A00(c479229a, C29459Dsy.A00);
        C2JG c2jgA007 = C2JB.A00(c479229a, new C90W(23, c2jgA004, this));
        C2JG c2jgA008 = C2JB.A00(c479229a, new C90W(24, c479229a, this));
        boolean z2 = false;
        C2JI.A00(c479229a, new C90W(22, c2jgA008, C5EN.A00(c479229a, new HXQ(0, c2jgA005, c2jgA006, c2jgA003, c2jgA002, c479229a, c2jgA004, c2jgA00, c2jgA007))), new Object[]{C0Es.A00});
        if (!AbstractC165627oS.A1Y(c2jgA00)) {
            return null;
        }
        if (this.A04) {
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C22822AsG c22822AsG = new C22822AsG(c2h4A0V.A00, new C22821AsF());
            FbUserSession fbUserSession = this.A00;
            C22821AsF c22821AsF = c22822AsG.A01;
            c22821AsF.A00 = fbUserSession;
            BitSet bitSet = c22822AsG.A02;
            bitSet.set(0);
            c22821AsF.A05 = AbstractC165627oS.A1Y(c2jgA002);
            bitSet.set(3);
            c22821AsF.A07 = AbstractC165627oS.A1Y(c2jgA004);
            bitSet.set(5);
            c22821AsF.A03 = AbstractC165627oS.A1Y(c2jgA005);
            bitSet.set(1);
            c22821AsF.A04 = AbstractC165627oS.A1Y(c2jgA006);
            bitSet.set(2);
            c22821AsF.A06 = AbstractC165627oS.A1Y(c2jgA007);
            bitSet.set(4);
            c22821AsF.A08 = true;
            c22821AsF.A09 = true;
            c22821AsF.A01 = (AnonymousClass984) c2jgA008.A00();
            bitSet.set(6);
            AbstractC165627oS.A1F(c22822AsG, bitSet, c22822AsG.A03, 7);
            C22821AsF c22821AsF2 = c22822AsG.A01;
            boolean zA1Y = AbstractC165627oS.A1Y(c2jgA007);
            C29Y c29y = C29X.A02;
            EnumC45451zD enumC45451zD = EnumC45451zD.A05;
            long jA05 = C18O.A05(enumC45451zD);
            Integer num = C0RG.A0H;
            C61682qx c61682qxA0s = AbstractC165607oQ.A0s(num, 0, jA05);
            c2h4A0V.A00(new C22823AsH(c22821AsF2, zA1Y ? C61672qw.A00(C61672qw.A00(AbstractC22362AkN.A0S(null, c61682qxA0s, 1.0f, 1), C0RG.A0C, 1.0f, 1), C0RG.A0N, 50.0f, 1) : AbstractC165607oQ.A0d(null, c61682qxA0s)));
            return AbstractC22355AkG.A0K(AbstractC165627oS.A1Y(c2jgA007) ? new C22823AsH(new C24913BnS(fbUserSession, this.A01), C61672qw.A00(AbstractC22363AkO.A0P(AbstractC22362AkN.A0c(null, enumC45451zD, num, 0), C0RG.A01, 1.0f), C0RG.A0N, 50.0f, 1)) : null, c41681s6, c2h4A0V);
        }
        C41681s6 c41681s62 = c479229a.A06;
        C22822AsG c22822AsG2 = new C22822AsG(c41681s62, new C22821AsF());
        FbUserSession fbUserSession2 = this.A00;
        C22821AsF c22821AsF3 = c22822AsG2.A01;
        c22821AsF3.A00 = fbUserSession2;
        BitSet bitSet2 = c22822AsG2.A02;
        bitSet2.set(0);
        c22821AsF3.A05 = AbstractC165627oS.A1Y(c2jgA002);
        bitSet2.set(3);
        c22821AsF3.A07 = AbstractC165627oS.A1Y(c2jgA004);
        bitSet2.set(5);
        c22821AsF3.A03 = AbstractC165627oS.A1Y(c2jgA005);
        bitSet2.set(1);
        c22821AsF3.A04 = AbstractC165627oS.A1Y(c2jgA006);
        bitSet2.set(2);
        if (this.A03) {
            z = AbstractC165627oS.A1Y(c2jgA004);
        }
        c22821AsF3.A06 = z;
        bitSet2.set(4);
        if (AbstractC22358AkJ.A04(AbstractC480329m.A00(c479229a)) == 2 && AbstractC165627oS.A1Y(c2jgA006)) {
            z2 = true;
        }
        c22821AsF3.A02 = z2;
        c22821AsF3.A09 = true;
        c22821AsF3.A01 = (AnonymousClass984) c2jgA008.A00();
        bitSet2.set(6);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
        c22822AsG2.A1L(enumC45451zD2.sizeRes);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        c22822AsG2.A1y(anonymousClass277, AbstractC165627oS.A08(c2jgA003));
        c22822AsG2.A21(anonymousClass277, (AbstractC165627oS.A1Y(c2jgA002) ? EnumC45451zD.A04 : EnumC45451zD.A07).sizeRes);
        AbstractC165627oS.A1F(c22822AsG2, bitSet2, c22822AsG2.A03, 7);
        C22821AsF c22821AsF4 = c22822AsG2.A01;
        C29Y c29y2 = C29X.A02;
        C29X c29xA0G = AbstractC22362AkN.A0G(null, AbstractC22352AkD.A00(enumC45451zD2), 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (AbstractC165627oS.A1Y(c2jgA002) && !AbstractC165627oS.A1Y(c2jgA006)) {
            BZC bzcA05 = C25466Bx4.A05(c2h4A0V2.A00);
            bzcA05.A2P(fbUserSession2);
            bzcA05.A1z(anonymousClass277, EnumC45451zD.A05.sizeRes);
            bzcA05.A2Q(AbstractC480029j.A08(c2h4A0V2, 2132032096));
            c1gbA2N = bzcA05.A2N();
        }
        c2h4A0V2.A00(c1gbA2N);
        return AbstractC165607oQ.A0Y(c22821AsF4, c41681s62, c2h4A0V2, c29xA0G);
    }
}
