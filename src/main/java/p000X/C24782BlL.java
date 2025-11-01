package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.model.ChannelJoiningBottomSheetSubtitleModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.BlL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24782BlL extends C1H4 {
    public FbUserSession A00;
    public S2B A01;
    public MigColorScheme A02;
    public InterfaceC78183kB A03;
    public ImmutableList A04;
    public Integer A05;
    public Integer A06;
    public String A07;
    public String A08;
    public boolean A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        C26T c26tA03;
        int i2;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(null, num, 1.0f, 1);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A00;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        Integer num2 = C0RG.A03;
        C29X c29xA002 = C61682qx.A00(null, num2, 0, jA05);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        C53292Zf c53292Zf = AbstractC53282Ze.A00;
        C24750yX.A0D(c53292Zf);
        InterfaceC78183kB interfaceC78183kB = this.A03;
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA01 = C61692qy.A01(null, num, "android.widget.ImageView", 0);
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        AbstractC22359AkK.A1K(new C53312Zh(fbUserSession, c29xA01, c53292Zf, enumC53302Zg, enumC53302Zg, migColorScheme, interfaceC78183kB, null, null, null), c41681s63, c2h4A0V4, c2h4A0V3, c29xA002);
        c2h4A0V2.A00(C2H5.A0S(c41681s62, c2h4A0V3));
        Integer num3 = this.A05;
        Integer num4 = C0RG.A0C;
        if (num3 == num4 || num3 == C0RG.A0N) {
            i = 2132019895;
        } else if (num3 == num) {
            i = 2132019894;
        } else {
            i = 2132019896;
            if (this.A06 == C0RG.A15) {
                i = 2132019893;
            }
        }
        String strA09 = AbstractC480029j.A09(c2h4A0V2, this.A07, i);
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        AbstractC22358AkJ.A1T(c2heA05, strA09);
        c2heA05.A2p(this.A02);
        c2heA05.A2Q();
        AbstractC165617oR.A1C(c2heA05, EnumC45451zD.A07);
        AbstractC93744aC.A1H(c2h4A0V2, c2heA05);
        ImmutableList immutableList = this.A04;
        if (immutableList.isEmpty()) {
            c26tA03 = null;
        } else {
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                ChannelJoiningBottomSheetSubtitleModel channelJoiningBottomSheetSubtitleModel = (ChannelJoiningBottomSheetSubtitleModel) it.next();
                C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V5, 0);
                c2heA0p.A0x(channelJoiningBottomSheetSubtitleModel.A00());
                c2heA0p.A10(channelJoiningBottomSheetSubtitleModel.A01());
                c2heA0p.A2q(channelJoiningBottomSheetSubtitleModel.A03);
                c2heA0p.A2o(channelJoiningBottomSheetSubtitleModel.A02());
                c2heA0p.A2V();
                c2heA0p.A2p(this.A02);
                c2heA0p.A2Q();
                c2heA0p.A2g(5);
                AbstractC93744aC.A1H(c2h4A0V5, c2heA0p);
            }
            c26tA03 = C2H5.A03(c41681s62, c2h4A0V5);
        }
        c2h4A0V2.A00(c26tA03);
        long jA04 = AbstractC22352AkD.A04(AbstractC22358AkJ.A00(c479229a, C29673DwS.A00(this, 36), new Object[0]));
        Integer num5 = C0RG.A1O;
        C29X c29xA003 = C61682qx.A00(null, num5, 0, jA04);
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s6A0N);
        String str = this.A08;
        if (str != null && str.length() != 0) {
            c2h4A0V6.A00(this.A09 ? null : AbstractC165617oR.A0H(new C22721AqR(AbstractC22362AkN.A0c(null, EnumC45451zD.A05, num2, 0), this.A02, 0), c41681s6A0N, AbstractC165627oS.A0V(c41681s6A0N)));
            boolean z = this.A09;
            float fA02 = AbstractC165607oQ.A02(z ? EnumC45451zD.A05 : EnumC45451zD.A06);
            C29T c29t = z ? C29T.A0A : C29T.A03;
            C2HE c2heA0p2 = AbstractC165607oQ.A0p(c2h4A0V6, 0);
            c2heA0p2.A2q(this.A08);
            c2heA0p2.A2o(c29t);
            c2heA0p2.A2V();
            c2heA0p2.A2p(this.A02);
            c2heA0p2.A2Q();
            AbstractC93744aC.A1D(c2heA0p2, enumC45451zD);
            c2heA0p2.A0x(fA02);
            AbstractC93744aC.A1H(c2h4A0V6, c2heA0p2);
        }
        int iIntValue = this.A05.intValue();
        if (iIntValue == 0) {
            i2 = 2132019892;
        } else if (iIntValue == 1) {
            i2 = 2132019853;
        } else if (iIntValue == 2) {
            i2 = 2132019925;
        } else {
            if (iIntValue != 3) {
                throw C18N.A16();
            }
            i2 = 2132019855;
        }
        AbstractC165627oS.A1I(new C25098BqR(null, C29V.A0B, this.A01, EnumC94054aj.A02, this.A02, AbstractC480029j.A08(c2h4A0V6, i2), null, null, null, AbstractC93744aC.A1X(this.A05, num4)), c41681s6A0N, c2h4A0V6, c2h4A0V2, c29xA003);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A06;
        enumC45451zD2.A00();
        C24750yX.A0G(num5, 1);
        enumC45451zD2.A00();
        C24750yX.A0G(C0RG.A06, 1);
        C24750yX.A0G(C0RG.A00, 1);
        AbstractC22354AkF.A1J(c41681s6, c2h4A0V2, c2h4A0V, c29xA00);
        return C2H5.A0T(c41681s6A0N, c2h4A0V);
    }
}
