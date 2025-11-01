package p000X;

import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* renamed from: X.Brm */
/* loaded from: classes6.dex */
public final class C25181Brm extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public CallerContext A02;
    public C27347Ct7 A03;
    public CommunityMessagingInviteLinkData A04;
    public MigColorScheme A05;
    public boolean A06;
    public boolean A07;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final AnonymousClass271 A05(EnumC34131dQ enumC34131dQ, C45761zk c45761zk, InterfaceC881248q interfaceC881248q, String str, String str2) {
        int i;
        C29Y c29y = C29X.A02;
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC22359AkK.A08(EnumC45451zD.A04)), 0, AbstractC22359AkK.A08(EnumC45451zD.A03));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0F, 0, AbstractC22352AkD.A04(AbstractC165607oQ.A02(EnumC45451zD.A06) + AbstractC165607oQ.A00()));
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V2);
        AbstractC165617oR.A16(c2ggA0K, enumC34131dQ, c45761zk);
        CommunityMessagingFbGroupType communityMessagingFbGroupType = this.A04.A05;
        if (communityMessagingFbGroupType != CommunityMessagingFbGroupType.A03) {
            i = communityMessagingFbGroupType == CommunityMessagingFbGroupType.A02 ? 2132024470 : 2132024448;
        }
        AbstractC22353AkE.A1H(c2ggA0K, c2h4A0V2, i);
        MigColorScheme migColorScheme = this.A05;
        c2ggA0K.A2P(migColorScheme.B2r());
        AbstractC165627oS.A1I(AbstractC22352AkD.A0E(c2ggA0K), c41681s6, c2h4A0V2, c2h4A0V, c29xA00);
        C29X c29xA002 = C61672qw.A00(null, C0RG.A0N, 80.0f, 0);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V3.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        AbstractC22358AkJ.A1S(c2heA05, str);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2g(2);
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s62, c2h4A0V3, c2heA05, 0);
        AbstractC22358AkJ.A1R(c2heA0e, str2);
        c2heA0e.A2p(migColorScheme);
        AbstractC22361AkM.A1E(c41681s6, c2h4A0V3, c2h4A0V, c29xA002, c2heA0e);
        return C2H5.A0W(c41681s6AgU, c2h4A0V, c29xA0K);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String A06(InterfaceC881248q interfaceC881248q, FLX flx, boolean z, boolean z2, boolean z3) {
        int i = 2132024430;
        int i2 = 2132024429;
        if (this.A07) {
            i = 2132024434;
            i2 = 2132024433;
        }
        if (z) {
            i = 2132024427;
        } else if (z3) {
            i = 2132024431;
            if (this.A06) {
            }
        } else if (z2) {
            i = 2132024432;
        } else if (flx == FLX.A02) {
            i = 2132024428;
        } else if (flx == FLX.A04) {
            i = i2;
        }
        return AbstractC480029j.A08(interfaceC881248q, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0619  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        boolean z;
        C41681s6 c41681s6;
        C1GB c1gbA0E;
        String strA09;
        C2H9 c2h9A2N;
        boolean z2;
        C22766ArI c22766ArIA06;
        C26T c26tA0H;
        C22933Au5 c22933Au5A06;
        C2H4 c2h4;
        EnumC34131dQ enumC34131dQ;
        int i;
        int i2;
        C1GB c1gbA05;
        EnumC34131dQ enumC34131dQ2;
        int i3;
        int i4;
        EnumC34131dQ enumC34131dQ3;
        String strA08;
        int i5;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29272Dpx.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29273Dpy.A00);
        CommunityMessagingInviteLinkData communityMessagingInviteLinkData = this.A04;
        FLX flx = communityMessagingInviteLinkData.A03;
        C24750yX.A0C(flx);
        Integer num = communityMessagingInviteLinkData.A07;
        Integer num2 = C0RG.A01;
        if (num != num2) {
            z = communityMessagingInviteLinkData.A08 == num2;
        }
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, 0, C18O.A05(enumC45451zD));
        C29968E3j c29968E3jA00 = C29968E3j.A00(this, 36);
        Integer num3 = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA00, num3, c29968E3jA00);
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA002 = C61672qw.A00(null, num3, 100.0f, 0);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A07;
        long jA05 = C18O.A05(enumC45451zD2);
        Integer num4 = C0RG.A03;
        C29X c29xA003 = C61682qx.A00(c29xA002, num4, 0, jA05);
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V2.A00;
        C79063lu c79063luA05 = C79053lt.A05(c41681s64);
        c79063luA05.A2R(this.A01);
        c79063luA05.A2S(EnumC34141dR.A16);
        c79063luA05.A2Q();
        C29V c29v = C29V.A09;
        c79063luA05.A2V(c29v);
        EnumC79033lr enumC79033lr = EnumC79033lr.A04;
        c79063luA05.A2X(enumC79033lr);
        c79063luA05.A2Y(this.A05);
        AbstractC22353AkE.A1P(c79063luA05, c2h4A0V2, 2132024422);
        c79063luA05.A2X(enumC79033lr);
        AbstractC22356AkH.A1L(c79063luA05, C29968E3j.A00(this, 34));
        AbstractC22353AkE.A1L(c2h4A0V2, c79063luA05);
        if (!this.A07) {
            C2GG c2ggA05 = C2GF.A05(c41681s64);
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A0K, c45761zkA0O);
            AbstractC22356AkH.A1D(c2ggA05);
            AbstractC22353AkE.A1H(c2ggA05, c2h4A0V2, 2132024457);
            AbstractC165617oR.A1L(c2ggA05, C29968E3j.A00(this, 35));
            c2h4A0V2.A00(AbstractC165617oR.A0C(c2ggA05));
        } else if (C18N.A1X(C1CO.A08(), 36322800415362427L)) {
            C2GG c2ggA052 = C2GF.A05(c41681s64);
            AbstractC165617oR.A16(c2ggA052, EnumC34131dQ.A2l, c45761zkA0O);
            AbstractC22356AkH.A1D(c2ggA052);
            AbstractC22353AkE.A1H(c2ggA052, c2h4A0V2, 2132024451);
            c2ggA052.A2P(this.A05.AWt());
            AbstractC165617oR.A1L(c2ggA052, new C29969E3k(5, c45761zkA0O, this));
            c2ggA052.A0L();
            c2h4A0V2.A00(AbstractC165617oR.A0C(c2ggA052));
        }
        c2h4A0V.A00(C2H5.A0b(c41681s63, c2h4A0V2, c29xA003));
        FLX flx2 = FLX.A02;
        boolean zA1W = C18O.A1W(flx, flx2);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        CommunityMessagingInviteLinkData communityMessagingInviteLinkData2 = this.A04;
        int iOrdinal = communityMessagingInviteLinkData2.A03.ordinal();
        if (iOrdinal == 3) {
            Uri uri = communityMessagingInviteLinkData2.A01;
            if (uri != null) {
                C29X c29xA0N = AbstractC22362AkN.A0N(null, AbstractC165607oQ.A00(), 0);
                c41681s6 = c2h4A0V3.A00;
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s6);
                C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V4);
                c53eA0L.A2T(this.A02);
                c53eA0L.A0p(100.0f);
                c53eA0L.A0a(100.0f);
                c53eA0L.A2P(uri);
                C53G c53gA0P = AbstractC165627oS.A0P();
                ((HTF) c53gA0P).A05 = C53V.A05;
                ((HTF) c53gA0P).A04 = new JZA(6.0f, 0.0f, this.A05.BHB(), false);
                c53eA0L.A2R(AbstractC22352AkD.A0G(c53gA0P));
                AbstractC22356AkH.A1B(c53eA0L, c2h4A0V4);
                c1gbA0E = C2H5.A0E(c41681s6, c2h4A0V4, c29xA0N);
            }
        } else if (iOrdinal == 4) {
            Uri uri2 = communityMessagingInviteLinkData2.A02;
            Uri uri3 = communityMessagingInviteLinkData2.A01;
            if (uri2 != null && uri3 != null) {
                C29X c29xA0K = AbstractC22362AkN.A0K(null, AbstractC165607oQ.A00(), 0);
                c41681s6 = c2h4A0V3.A00;
                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s6);
                C29X c29xA0P = AbstractC165647oU.A0P(null, num3, 0, Double.doubleToRawLongBits(95.0d));
                C41681s6 c41681s65 = c2h4A0V5.A00;
                C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s65);
                C41681s6 c41681s66 = c2h4A0V6.A00;
                C53E c53eA06 = C53C.A06(c41681s66);
                CallerContext callerContext = this.A02;
                c53eA06.A2T(callerContext);
                c53eA06.A0p(68.0f);
                c53eA06.A0a(68.0f);
                c53eA06.A2P(uri2);
                AbstractC22358AkJ.A19(c53eA06, AbstractC165627oS.A0P(), C53U.A01(64.0f, 64.0f, 64.0f, 64.0f));
                c53eA06.A0R();
                c53eA06.A1v(AnonymousClass277.RIGHT, 0.0f);
                c53eA06.A13(0.0f);
                AbstractC22356AkH.A1B(c53eA06, c2h4A0V6);
                C53E c53eA062 = C53C.A06(c41681s66);
                c53eA062.A2T(callerContext);
                c53eA062.A0p(68.0f);
                c53eA062.A0a(68.0f);
                c53eA062.A2P(uri3);
                C53G c53gA0P2 = AbstractC165627oS.A0P();
                ((HTF) c53gA0P2).A05 = C53V.A05;
                ((HTF) c53gA0P2).A04 = new JZA(6.0f, 0.0f, this.A05.BHB(), false);
                c53eA062.A2R(AbstractC22352AkD.A0G(c53gA0P2));
                c53eA062.A0R();
                c53eA062.A1v(AnonymousClass277.LEFT, 0.0f);
                c53eA062.A12(0.0f);
                AbstractC165627oS.A1I(AbstractC22352AkD.A0F(c53eA062), c41681s65, c2h4A0V6, c2h4A0V5, c29xA0P);
                c1gbA0E = C2H5.A0a(c41681s6, c2h4A0V5, c29xA0K);
            }
        } else if (iOrdinal != 2) {
            c41681s6 = c2h4A0V3.A00;
            c1gbA0E = C2H5.A00(c41681s6);
        } else {
            Uri uri4 = communityMessagingInviteLinkData2.A02;
            if (uri4 != null) {
                c41681s6 = c2h4A0V3.A00;
                C53E c53eA063 = C53C.A06(c41681s6);
                c53eA063.A2T(this.A02);
                if (this.A07) {
                    c53eA063.A0p(195.0f);
                } else {
                    c53eA063.A0q(100.0f);
                }
                c53eA063.A0a(195.0f);
                c53eA063.A0G();
                c53eA063.A2P(uri4);
                AbstractC22358AkJ.A19(c53eA063, AbstractC165627oS.A0P(), C53U.A01(32.0f, 32.0f, 32.0f, 32.0f));
                AbstractC49322Fi.A00(c53eA063, AbstractC22362AkN.A0J(null, AbstractC165607oQ.A02(enumC45451zD2), 0));
                c1gbA0E = AbstractC22352AkD.A0F(c53eA063);
                C24750yX.A0C(c1gbA0E);
            } else {
                c41681s6 = c2h4A0V3.A00;
                c1gbA0E = C2H5.A00(c41681s6);
            }
        }
        C2HE c2heA0e = AbstractC22353AkE.A0e(c1gbA0E, c41681s6, c2h4A0V3, 0);
        CommunityMessagingInviteLinkData communityMessagingInviteLinkData3 = this.A04;
        c2heA0e.A2q(communityMessagingInviteLinkData3.A0J);
        c2heA0e.A2a();
        c2heA0e.A2n(c29v);
        c2heA0e.A2g(6);
        c2heA0e.A2p(this.A05);
        c2heA0e.A2Q();
        if (communityMessagingInviteLinkData3.A03 == flx2) {
            AbstractC165617oR.A1C(c2heA0e, enumC45451zD2);
        } else {
            AbstractC93744aC.A1E(c2heA0e, enumC45451zD);
        }
        AbstractC93744aC.A1H(c2h4A0V3, c2heA0e);
        CommunityMessagingInviteLinkData communityMessagingInviteLinkData4 = this.A04;
        int i6 = communityMessagingInviteLinkData4.A00;
        String strA00 = C0RB.A00(C18N.A0F(AbstractC480329m.A00(c2h4A0V3)), Integer.valueOf(i6), null, false, true, false);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        if (communityMessagingInviteLinkData4.A03 == flx2) {
            strA09 = "";
        } else {
            strA09 = AbstractC480029j.A09(c2h4A0V3, strA00, i6 == 1 ? 2132024446 : 2132024445);
        }
        AbstractC22358AkJ.A1R(c2heA05, strA09);
        EnumC45451zD enumC45451zDA0P = AbstractC22356AkH.A0P(this.A05, c2heA05);
        AbstractC93744aC.A1E(c2heA05, enumC45451zDA0P);
        AbstractC93744aC.A1H(c2h4A0V3, c2heA05);
        String str = this.A04.A0F;
        if (str == null) {
            c2h9A2N = null;
        } else {
            C2HE c2heA052 = C2H9.A05(c41681s6, 0);
            AbstractC22358AkJ.A1R(c2heA052, str);
            c2heA052.A2p(this.A05);
            c2heA052.A2Q();
            AbstractC93744aC.A1E(c2heA052, enumC45451zDA0P);
            AbstractC165617oR.A1G(c2heA052, EnumC45451zD.A06);
            AbstractC93744aC.A1D(c2heA052, EnumC45451zD.A04);
            AbstractC30254EFd abstractC30254EFdA01 = ((EFW) AbstractC272018e.A05(101105)).A01(AbstractC480329m.A00(c2h4A0V3), DFG.A00(c2jgA00, 62), this.A05, num3);
            C0DK c0dkA0H = AbstractC165637oT.A0H(AbstractC480329m.A00(c2h4A0V3));
            c0dkA0H.A03("\u2026 ");
            c0dkA0H.A05(abstractC30254EFdA01, 33);
            AbstractC22354AkF.A1A(c0dkA0H, c2h4A0V3, 2132024459);
            c0dkA0H.A01();
            c2heA052.A01.A0Q = c0dkA0H.A00();
            if (AbstractC165627oS.A1Y(c2jgA00)) {
                AbstractC30254EFd abstractC30254EFdA012 = ((EFW) AbstractC272018e.A05(101105)).A01(AbstractC480329m.A00(c2h4A0V3), DFG.A00(c2jgA00, 61), this.A05, num3);
                C0DK c0dkA0H2 = AbstractC165637oT.A0H(AbstractC480329m.A00(c2h4A0V3));
                c0dkA0H2.A03(this.A04.A0F);
                c0dkA0H2.A03(" ");
                c0dkA0H2.A05(abstractC30254EFdA012, 33);
                AbstractC22354AkF.A1A(c0dkA0H2, c2h4A0V3, 2132024458);
                c0dkA0H2.A01();
                c2heA052.A2q(c0dkA0H2.A00());
            } else {
                c2heA052.A2g(3);
            }
            c2h9A2N = c2heA052.A2N();
        }
        c2h4A0V3.A00(c2h9A2N);
        if (!zA1W) {
            CommunityMessagingInviteLinkData communityMessagingInviteLinkData5 = this.A04;
            if (communityMessagingInviteLinkData5.A0E != null) {
                C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s6);
                if (this.A04.A06 == C2MT.A05) {
                    enumC34131dQ3 = EnumC34131dQ.A1l;
                    strA08 = AbstractC480029j.A08(c2h4A0V7, 2132024442);
                    i5 = 2132024441;
                } else {
                    enumC34131dQ3 = EnumC34131dQ.A50;
                    strA08 = AbstractC480029j.A08(c2h4A0V7, 2132024440);
                    i5 = 2132024439;
                }
                c2h4A0V7.A00(A05(enumC34131dQ3, c45761zkA0O, c2h4A0V7, strA08, AbstractC480029j.A08(c2h4A0V7, i5)));
                c2h4A0V7.A00(A05(EnumC34131dQ.A6q, c45761zkA0O, c2h4A0V7, AbstractC480029j.A08(c2h4A0V7, 2132024438), AbstractC480029j.A08(c2h4A0V7, 2132024437)));
                c1gbA05 = AbstractC165617oR.A0H(A05(EnumC34131dQ.A44, c45761zkA0O, c2h4A0V7, AbstractC480029j.A08(c2h4A0V7, 2132024444), AbstractC480029j.A08(c2h4A0V7, 2132024443)), c41681s6, c2h4A0V7);
            } else {
                if (this.A07) {
                    enumC34131dQ = EnumC34131dQ.A47;
                    i = 2132024450;
                } else if (communityMessagingInviteLinkData5.A05 == CommunityMessagingFbGroupType.A03) {
                    enumC34131dQ = EnumC34131dQ.A44;
                    i = 2132024455;
                } else {
                    enumC34131dQ = EnumC34131dQ.A4n;
                    i = 2132024453;
                }
                String strA082 = AbstractC480029j.A08(c2h4A0V3, i);
                if (this.A07) {
                    i2 = 2132024460;
                } else {
                    i2 = 2132024452;
                    if (this.A04.A05 == CommunityMessagingFbGroupType.A03) {
                        i2 = 2132024454;
                    }
                }
                c2h4A0V3.A00(A05(enumC34131dQ, c45761zkA0O, c2h4A0V3, strA082, AbstractC480029j.A08(c2h4A0V3, i2)));
                CommunityMessagingFbGroupType communityMessagingFbGroupType = this.A04.A05;
                CommunityMessagingFbGroupType communityMessagingFbGroupType2 = CommunityMessagingFbGroupType.A03;
                if (communityMessagingFbGroupType == communityMessagingFbGroupType2 || this.A07) {
                    c1gbA05 = null;
                } else {
                    CommunityMessagingFbGroupType communityMessagingFbGroupType3 = CommunityMessagingFbGroupType.A02;
                    if (communityMessagingFbGroupType == communityMessagingFbGroupType3) {
                        enumC34131dQ2 = EnumC34131dQ.A30;
                        i3 = 2132024470;
                    } else {
                        enumC34131dQ2 = EnumC34131dQ.A31;
                        i3 = 2132024448;
                    }
                    String strA083 = AbstractC480029j.A08(c2h4A0V3, i3);
                    if (this.A07) {
                        i4 = 2132024461;
                    } else {
                        CommunityMessagingFbGroupType communityMessagingFbGroupType4 = this.A04.A05;
                        if (communityMessagingFbGroupType4 != communityMessagingFbGroupType2) {
                            i4 = 2132024447;
                            if (communityMessagingFbGroupType4 == communityMessagingFbGroupType3) {
                                i4 = 2132024469;
                            }
                        }
                    }
                    c1gbA05 = A05(enumC34131dQ2, c45761zkA0O, c2h4A0V3, strA083, AbstractC480029j.A08(c2h4A0V3, i4));
                }
            }
            c2h4A0V3.A00(c1gbA05);
            AbstractC22353AkE.A1K(c41681s6, c2h4A0V3, AbstractC22361AkM.A0O(null, num2, 1));
        }
        C26T c26tA03 = C2H5.A03(c41681s63, c2h4A0V3);
        if (!zA1W) {
            C29X c29xA004 = C61672qw.A00(null, num2, 60.0f, 0);
            C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s63);
            C22826AsK c22826AsKA05 = C22827AsL.A05(c2h4A0V8.A00);
            c22826AsKA05.A2R(c26tA03);
            c22826AsKA05.A2S(!this.A04.A0O);
            c26tA03 = AbstractC165607oQ.A0Y(c22826AsKA05.A2N(), c41681s63, c2h4A0V8, c29xA004);
        }
        c2h4A0V.A00(c26tA03);
        boolean z3 = communityMessagingInviteLinkData.A0K;
        String str2 = communityMessagingInviteLinkData.A0H;
        boolean z4 = communityMessagingInviteLinkData.A0O;
        boolean z5 = communityMessagingInviteLinkData.A0N;
        boolean z6 = true;
        if (flx == flx2) {
            z2 = z4;
        }
        if (z || (z5 && this.A06)) {
            C2H4 c2h4A0V9 = AbstractC165627oS.A0V(c41681s63);
            if (AbstractC165627oS.A1Y(c2jgA002)) {
                C22765ArH c22765ArHA05 = C22766ArI.A05(c2h4A0V9.A00);
                c22765ArHA05.A2T("");
                c22765ArHA05.A2R(this.A05);
                AbstractC165617oR.A1F(c22765ArHA05, enumC45451zD2);
                c22765ArHA05.A2M(false);
                c22765ArHA05.A01.A05 = EnumC94054aj.A03;
                c22766ArIA06 = c22765ArHA05.A2N();
                C24750yX.A0F(c22766ArIA06);
            } else {
                C22765ArH c22765ArHA052 = C22766ArI.A05(c2h4A0V9.A00);
                c22765ArHA052.A2T(A06(c2h4A0V9, flx, z, z4, z5));
                AbstractC165617oR.A1F(c22765ArHA052, enumC45451zD2);
                c22765ArHA052.A2R(this.A05);
                c22766ArIA06 = C22765ArH.A06(DFI.A01(c2jgA002, this, 14), c22765ArHA052);
                C24750yX.A0F(c22766ArIA06);
            }
            c26tA0H = AbstractC165617oR.A0H(c22766ArIA06, c41681s63, c2h4A0V9);
        } else {
            boolean zA1Y = AbstractC165627oS.A1Y(c2jgA002);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (zA1Y) {
                c2h4 = new C2H4(c41681s63, arrayListA0t);
                C24067BZo c24067BZoA05 = C25457Bwv.A05(c2h4.A00);
                c24067BZoA05.A2T("");
                c24067BZoA05.A2R(this.A05);
                AbstractC165617oR.A1F(c24067BZoA05, enumC45451zD2);
                c24067BZoA05.A2M(false);
                c24067BZoA05.A01.A05 = EnumC94054aj.A03;
                C25457Bwv c25457BwvA2N = c24067BZoA05.A2N();
                C24750yX.A0F(c25457BwvA2N);
                c26tA0H = AbstractC165617oR.A0H(c25457BwvA2N, c41681s63, c2h4);
            } else {
                c2h4 = new C2H4(c41681s63, arrayListA0t);
                C24067BZo c24067BZoA052 = C25457Bwv.A05(c2h4.A00);
                c24067BZoA052.A2T(A06(c2h4, flx, false, z4, z5));
                c24067BZoA052.A2R(this.A05);
                AbstractC165617oR.A1F(c24067BZoA052, enumC45451zD2);
                if (!z2) {
                    z6 = z3;
                } else if (z5) {
                    z6 = false;
                }
                c24067BZoA052.A2M(z6);
                c26tA0H = AbstractC165617oR.A0H(C24067BZo.A06(DFI.A01(c2jgA002, this, 13), c24067BZoA052), c41681s63, c2h4);
            }
        }
        C29X c29xA0J = z2 ? AbstractC22362AkN.A0J(null, AbstractC165607oQ.A02(EnumC45451zD.A06), 0) : AbstractC165637oT.A0O(null, num4, AbstractC165607oQ.A02(enumC45451zDA0P), 0);
        C2H4 c2h4A0V10 = AbstractC165627oS.A0V(c41681s63);
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A04;
        C29X c29xA0Y2 = AbstractC22362AkN.A0Y(null, AbstractC22353AkE.A0m(0, AbstractC22359AkK.A08(enumC45451zD3)), 0, AbstractC22359AkK.A08(enumC45451zD3));
        C41681s6 c41681s67 = c2h4A0V10.A00;
        C2H4 c2h4A0V11 = AbstractC165627oS.A0V(c41681s67);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c2h4A0V11.A00, false);
        c2heA0o.A2W();
        c2heA0o.A2V();
        c2heA0o.A2Q();
        c2heA0o.A2p(this.A05);
        c2heA0o.A2q(str2);
        AbstractC22361AkM.A1E(c41681s67, c2h4A0V11, c2h4A0V10, c29xA0Y2, c2heA0o);
        c2h4A0V10.A00(c26tA0H);
        if (!this.A07 || this.A00 == null) {
            c22933Au5A06 = null;
        } else {
            C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s67);
            c22934Au6A05.A2R(this.A05);
            C22934Au6.A08(c22934Au6A05, c2h4A0V10, 2132024435);
            c22933Au5A06 = C22934Au6.A06(c22934Au6A05, this, 63);
        }
        AbstractC165627oS.A1I(c22933Au5A06, c41681s63, c2h4A0V10, c2h4A0V, c29xA0J);
        return C2H5.A0F(c41681s62, c2h4A0V, c29xA0Y);
    }
}
