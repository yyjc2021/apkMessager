package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Blw */
/* loaded from: classes6.dex */
public final class C24819Blw extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C1GB A02;
    public MigColorScheme A03;
    public CharSequence A04;
    public Float A05;
    public Function0 A06;
    public Function0 A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        float fFloatValue;
        C29X c29xA0H;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A0j, Integer.valueOf(EnumC49692Gu.A06.asInt), zA1b ? 1 : 0));
        C28u c28u = C28u.AUTO;
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC22362AkN.A0Y(C61692qy.A01(c29xA0d, num, c28u, 1), AbstractC22353AkE.A0m(zA1b ? 1 : 0, AbstractC165617oR.A03()), zA1b ? 1 : 0, AbstractC165627oS.A0F());
        boolean z = this.A08;
        if (z) {
            c29xA0H = AbstractC22362AkN.A0O(null, this.A0A ? 0.0f : 26.0f, zA1b ? 1 : 0);
        } else {
            Float f = this.A05;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 66.0f;
                if (this.A09) {
                    fFloatValue = 10.0f;
                }
            }
            c29xA0H = AbstractC22362AkN.A0H(null, fFloatValue, zA1b ? 1 : 0);
        }
        C29X c29xA00 = c29xA0Y.A00(c29xA0H);
        C28u c28u2 = z ? C28u.FLEX_END : C28u.FLEX_START;
        C29X c29xA002 = C61682qx.A00(AbstractC22363AkO.A0P(null, C0RG.A01, 1.0f), num, 1, AbstractC22356AkH.A07());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(this.A02);
        C29X c29xA0Y2 = AbstractC165627oS.A0Y(AbstractC22360AkL.A0W(null, new C187128rE(21, this, c2h4A0V), 2), num, new C187128rE(22, this, c2h4A0V));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA05 = C2H9.A05(c41681s63, zA1b ? 1 : 0);
        c2heA05.A2p(this.A03);
        c2heA05.A2H(true);
        c2heA05.A2q(this.A04);
        int iA03 = c41681s63.A0E.A03(this.A00);
        c2heA05.A2n(new C2O6(iA03, iA03));
        AbstractC22352AkD.A1O(c2heA05);
        c2heA05.A2l(C29W.A04);
        AbstractC49322Fi.A00(c2heA05, c29xA00);
        AbstractC165627oS.A1H(c2heA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0Y2);
        return C2H5.A0I(c41681s6, c2h4A0V, c29xA002, c28u2);
    }
}
