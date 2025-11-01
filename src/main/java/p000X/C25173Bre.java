package p000X;

import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import com.facebook.messaging.communitymessaging.invitelink.joinv2.graphqlfetcher.C0130x90520c17;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bre */
/* loaded from: classes6.dex */
public final class C25173Bre extends C1H4 {
    public View.OnClickListener A00;
    public C27346Ct6 A01;
    public C0130x90520c17 A02;
    public CommunityMessagingInviteLinkData A03;
    public MigColorScheme A04;
    public boolean A05;
    public boolean A06;

    private final C2H9 A05(InterfaceC881248q interfaceC881248q, String str) {
        C2HE c2heA0X = AbstractC22364AkP.A0X(interfaceC881248q);
        AbstractC22358AkJ.A1S(c2heA0X, str);
        c2heA0X.A2p(this.A04);
        c2heA0X.A2g(2);
        c2heA0X.A2I(true);
        c2heA0X.A2L(str);
        c2heA0X.A2D(true);
        return c2heA0X.A2N();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String A06(InterfaceC881248q interfaceC881248q, FLX flx, boolean z, boolean z2, boolean z3) {
        int i = 2132024463;
        if (z) {
            i = 2132024427;
        } else if (z3) {
            i = 2132024431;
            if (this.A05) {
            }
        } else if (flx == FLX.A02) {
            i = 2132024428;
            if (z2) {
                i = 2132024432;
            }
        } else if (flx == FLX.A04) {
            i = 2132024462;
        }
        return AbstractC480029j.A08(interfaceC881248q, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03bc  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        boolean z;
        EnumC34141dR enumC34141dR;
        String strA08;
        View.OnClickListener onClickListenerA00;
        boolean z2;
        int i;
        int i2;
        boolean z3;
        EnumC45451zD enumC45451zD;
        C1GB c1gbA06;
        C22933Au5 c22933Au5A06;
        String strA09;
        int i3;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29275Dq0.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29274Dpz.A00);
        CommunityMessagingInviteLinkData communityMessagingInviteLinkData = this.A03;
        FLX flx = communityMessagingInviteLinkData.A03;
        C24750yX.A0C(flx);
        Integer num = communityMessagingInviteLinkData.A07;
        Integer num2 = C0RG.A01;
        if (num != num2) {
            z = communityMessagingInviteLinkData.A08 == num2;
        }
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num2, 0));
        C29968E3j c29968E3jA00 = C29968E3j.A00(this, 37);
        Integer num3 = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA0d, num3, c29968E3jA00);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61672qw.A00(null, num2, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s63);
        C29968E3j c29968E3jA002 = C29968E3j.A00(c1075453gA00, 38);
        Integer num4 = C0RG.A0C;
        AbstractC22360AkL.A1D(c22826AsKA05, null, num4, c29968E3jA002);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        Uri uri = communityMessagingInviteLinkData.A02;
        String str = communityMessagingInviteLinkData.A0J;
        C24750yX.A0C(str);
        String str2 = communityMessagingInviteLinkData.A0F;
        if (this.A06) {
            enumC34141dR = EnumC34141dR.A1J;
            strA08 = AbstractC480029j.A08(c2h4A0V3, 2132024425);
            onClickListenerA00 = DFI.A01(c45761zkA0O, this, 17);
        } else {
            enumC34141dR = EnumC34141dR.A0A;
            strA08 = AbstractC480029j.A08(c2h4A0V3, 2132024457);
            onClickListenerA00 = DFG.A00(this, 65);
        }
        BTP btp = new BTP(onClickListenerA00, enumC34141dR, strA08);
        BTP btp2 = new BTP(DFG.A00(this, 64), EnumC34141dR.A16, AbstractC480029j.A08(c2h4A0V3, 2132024422));
        MigColorScheme migColorScheme = this.A04;
        C06 c06 = new C06(str, String.valueOf(uri), AbstractC480029j.A08(c2h4A0V3, 2132024426), str2);
        C03 c03 = new C03();
        c03.A01 = btp;
        c03.A00 = btp2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V3.A00(new C25210BsN(c03, c06, migColorScheme));
        int i4 = this.A02.A02;
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD2);
        long jA052 = C18O.A05(enumC45451zD2);
        Integer num5 = C0RG.A06;
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(num5, 0, jA052), 0, jA05);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        String strA00 = C0RB.A00(C18N.A0F(AbstractC480329m.A00(c2h4A0V4)), Integer.valueOf(i4), Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), true, false, false);
        String strA092 = i4 == 1 ? AbstractC480029j.A09(c2h4A0V4, strA00, 2132024446) : AbstractC480029j.A09(c2h4A0V4, strA00, 2132024445);
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A05;
        long jA053 = C18O.A05(enumC45451zD3);
        EnumC45451zD enumC45451zD4 = EnumC45451zD.A06;
        long jA054 = C18O.A05(enumC45451zD4);
        Integer num6 = C0RG.A0E;
        C29X c29xA002 = C61682qx.A00(null, num6, 0, jA053);
        Integer num7 = C0RG.A0F;
        C29X c29xA003 = C61682qx.A00(c29xA002, num7, 0, jA054);
        C41681s6 c41681s65 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
        C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V5);
        AbstractC165617oR.A16(c2ggA0K, EnumC34131dQ.A3d, c45761zkA0O);
        AbstractC22354AkF.A1D(c2ggA0K, this.A04);
        AbstractC165627oS.A1I(AbstractC22352AkD.A0E(c2ggA0K), c41681s65, c2h4A0V5, c2h4A0V4, c29xA003);
        Integer num8 = C0RG.A0N;
        C29X c29xA004 = C61672qw.A00(null, num8, 80.0f, 0);
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s65);
        c2h4A0V6.A00(A05(c2h4A0V6, strA092));
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V6, 0);
        String strA082 = this.A02.A03;
        String strA083 = strA082;
        if (strA082 == null) {
            strA083 = AbstractC480029j.A08(c2h4A0V6, 2132024449);
        }
        AbstractC22358AkJ.A1R(c2heA0p, strA083);
        c2heA0p.A2p(this.A04);
        c2heA0p.A2I(true);
        if (strA082 == null) {
            strA082 = AbstractC480029j.A08(c2h4A0V6, 2132024449);
        }
        c2heA0p.A2L(strA082);
        AbstractC22361AkM.A1E(c41681s65, c2h4A0V6, c2h4A0V4, c29xA004, c2heA0p);
        c2h4A0V3.A00(C2H5.A0W(c41681s64, c2h4A0V4, c29xA0L));
        if (this.A06) {
            z2 = ((C88W) C272118f.A01(67851)).A00(-AbstractC93754aD.A0A(this.A03.A0C));
        }
        long jA055 = C18O.A05(enumC45451zD2);
        C29X c29xA0c = AbstractC22362AkN.A0c(null, enumC45451zD2, num5, 0);
        Integer num9 = C0RG.A03;
        C29X c29xA005 = C61682qx.A00(c29xA0c, num9, 0, jA055);
        C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s64);
        C29X c29xA006 = C61682qx.A00(C61682qx.A00(null, num6, 0, C18O.A05(enumC45451zD3)), num7, 0, C18O.A05(enumC45451zD4));
        C41681s6 c41681s66 = c2h4A0V7.A00;
        C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s66);
        C2GG c2ggA0K2 = AbstractC22353AkE.A0K(c2h4A0V8);
        AbstractC165617oR.A16(c2ggA0K2, EnumC34131dQ.A1i, c45761zkA0O);
        AbstractC22354AkF.A1D(c2ggA0K2, this.A04);
        AbstractC165627oS.A1I(AbstractC22352AkD.A0E(c2ggA0K2), c41681s66, c2h4A0V8, c2h4A0V7, c29xA006);
        C29X c29xA007 = C61672qw.A00(null, num8, 80.0f, 0);
        C2H4 c2h4A0V9 = AbstractC165627oS.A0V(c41681s66);
        C41681s6 c41681s67 = c2h4A0V9.A00;
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s67);
        C0130x90520c17 c0130x90520c17 = this.A02;
        String strA0r = AbstractC22360AkL.A0r(resourcesA09, c0130x90520c17.A00, R.plurals._name_removed__res_0x7f120057);
        C24750yX.A0C(strA0r);
        if (z2 && (i3 = c0130x90520c17.A01) > 0) {
            strA0r = AbstractC10760Rg.A0k(strA0r, " \u2022 ", AbstractC22360AkL.A0r(resourcesA09, i3, R.plurals._name_removed__res_0x7f120058));
        }
        c2h4A0V9.A00(A05(c2h4A0V9, strA0r));
        String strA084 = AbstractC480029j.A08(c2h4A0V9, z2 ? 2132024423 : 2132024424);
        C2HE c2heA05 = C2H9.A05(c41681s67, 0);
        AbstractC22358AkJ.A1R(c2heA05, strA084);
        c2heA05.A2p(this.A04);
        c2heA05.A2I(true);
        c2heA05.A2L(strA084);
        AbstractC22361AkM.A1E(c41681s66, c2h4A0V9, c2h4A0V7, c29xA007, c2heA05);
        c2h4A0V3.A00(C2H5.A0W(c41681s64, c2h4A0V7, c29xA005));
        CommunityMessagingFbGroupType communityMessagingFbGroupType = communityMessagingInviteLinkData.A05;
        C24750yX.A0C(communityMessagingFbGroupType);
        C29X c29xA008 = C61682qx.A00(C61682qx.A00(null, num5, 0, C18O.A05(enumC45451zD2)), num9, 0, C18O.A05(enumC45451zD2));
        C2H4 c2h4A0V10 = AbstractC165627oS.A0V(c41681s64);
        C29X c29xA009 = C61682qx.A00(C61682qx.A00(null, num6, 0, C18O.A05(enumC45451zD3)), num7, 0, C18O.A05(enumC45451zD4));
        C41681s6 c41681s68 = c2h4A0V10.A00;
        C2H4 c2h4A0V11 = AbstractC165627oS.A0V(c41681s68);
        C2GG c2ggA0K3 = AbstractC22353AkE.A0K(c2h4A0V11);
        CommunityMessagingFbGroupType communityMessagingFbGroupType2 = CommunityMessagingFbGroupType.A03;
        AbstractC165617oR.A16(c2ggA0K3, communityMessagingFbGroupType == communityMessagingFbGroupType2 ? EnumC34131dQ.A44 : EnumC34131dQ.A6m, c45761zkA0O);
        AbstractC22354AkF.A1D(c2ggA0K3, this.A04);
        AbstractC165627oS.A1I(AbstractC22352AkD.A0E(c2ggA0K3), c41681s68, c2h4A0V11, c2h4A0V10, c29xA009);
        C29X c29xA0010 = C61672qw.A00(null, num8, 80.0f, 0);
        C2H4 c2h4A0V12 = AbstractC165627oS.A0V(c41681s68);
        if (communityMessagingFbGroupType == communityMessagingFbGroupType2) {
            i = 2132024455;
        } else {
            i = 2132024453;
            if (this.A06) {
                i = 2132024450;
            }
        }
        String strA085 = AbstractC480029j.A08(c2h4A0V12, i);
        if (!C24750yX.areEqual(strA085, AbstractC480029j.A08(c2h4A0V12, 2132024455))) {
            if (communityMessagingFbGroupType != communityMessagingFbGroupType2) {
                int i5 = communityMessagingFbGroupType == CommunityMessagingFbGroupType.A02 ? 2132024470 : 2132024448;
                strA085 = AbstractC10760Rg.A0k(AbstractC480029j.A08(c2h4A0V12, i5), " \u00b7 ", strA085);
            }
        }
        c2h4A0V12.A00(A05(c2h4A0V12, strA085));
        if (this.A06) {
            i2 = 2132024466;
        } else if (communityMessagingFbGroupType == communityMessagingFbGroupType2) {
            i2 = 2132024454;
        } else {
            i2 = 2132024467;
            if (communityMessagingFbGroupType == CommunityMessagingFbGroupType.A02) {
                i2 = 2132024468;
            }
        }
        String strA086 = AbstractC480029j.A08(c2h4A0V12, i2);
        C2HE c2heA0p2 = AbstractC165607oQ.A0p(c2h4A0V12, 0);
        AbstractC22358AkJ.A1R(c2heA0p2, strA086);
        c2heA0p2.A2p(this.A04);
        c2heA0p2.A2I(true);
        c2heA0p2.A2L(strA086);
        AbstractC22361AkM.A1E(c41681s68, c2h4A0V12, c2h4A0V10, c29xA0010, c2heA0p2);
        c2h4A0V3.A00(C2H5.A0W(c41681s64, c2h4A0V10, c29xA008));
        AbstractC22353AkE.A1K(c41681s64, c2h4A0V3, C61672qw.A00(null, num2, 1.0f, 1));
        Long l = communityMessagingInviteLinkData.A0E;
        C2MT c2mt = communityMessagingInviteLinkData.A06;
        C26T c26tA03 = null;
        if (l != null && c2mt == C2MT.A04) {
            C2H4 c2h4A0V13 = AbstractC165627oS.A0V(c41681s64);
            MigColorScheme migColorScheme2 = this.A04;
            AbstractC22356AkH.A1F(c2h4A0V13, null, migColorScheme2, 0);
            C2HE c2heA0p3 = AbstractC165607oQ.A0p(c2h4A0V13, 0);
            c2heA0p3.A11(10.0f);
            c2heA0p3.A2Q();
            c2heA0p3.A2p(migColorScheme2);
            c2heA0p3.A2h(2132024436);
            c2heA0p3.A2V();
            c2heA0p3.A2W();
            c2heA0p3.A2I(true);
            AbstractC22353AkE.A1H(c2heA0p3, c2h4A0V13, 2132024436);
            AbstractC93744aC.A1H(c2h4A0V13, c2heA0p3);
            c26tA03 = C2H5.A03(c41681s64, c2h4A0V13);
        }
        c22826AsKA05.A2R(AbstractC165617oR.A0H(c26tA03, c41681s63, c2h4A0V3));
        boolean z4 = communityMessagingInviteLinkData.A0O;
        c22826AsKA05.A2S(!z4);
        AbstractC165627oS.A1I(c22826AsKA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        boolean z5 = communityMessagingInviteLinkData.A0K;
        String str3 = communityMessagingInviteLinkData.A0H;
        MigColorScheme migColorScheme3 = this.A04;
        boolean z6 = communityMessagingInviteLinkData.A0N;
        boolean z7 = true;
        if (flx == FLX.A02) {
            z3 = z4;
        }
        if (z || (z6 && this.A05)) {
            if (AbstractC165627oS.A1Y(c2jgA00)) {
                C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s62);
                c22765ArHA05.A2T("");
                c22765ArHA05.A2R(this.A04);
                enumC45451zD = EnumC45451zD.A07;
                AbstractC165617oR.A1F(c22765ArHA05, enumC45451zD);
                c22765ArHA05.A2M(false);
                c22765ArHA05.A01.A05 = EnumC94054aj.A03;
                c1gbA06 = c22765ArHA05.A2N();
                C24750yX.A0F(c1gbA06);
            } else {
                C22765ArH c22765ArHA052 = C22766ArI.A05(c41681s62);
                c22765ArHA052.A2T(A06(c2h4A0V, flx, z, z4, z6));
                enumC45451zD = EnumC45451zD.A07;
                AbstractC165617oR.A1F(c22765ArHA052, enumC45451zD);
                c22765ArHA052.A2R(migColorScheme3);
                c1gbA06 = C22765ArH.A06(DFI.A01(c2jgA00, this, 16), c22765ArHA052);
                C24750yX.A0F(c1gbA06);
            }
        } else if (AbstractC165627oS.A1Y(c2jgA00)) {
            C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s62);
            c24067BZoA05.A2T("");
            c24067BZoA05.A2R(this.A04);
            enumC45451zD = EnumC45451zD.A07;
            AbstractC165617oR.A1F(c24067BZoA05, enumC45451zD);
            c24067BZoA05.A2M(false);
            c24067BZoA05.A01.A05 = EnumC94054aj.A03;
            c1gbA06 = c24067BZoA05.A2N();
            C24750yX.A0F(c1gbA06);
        } else {
            String strA06 = A06(c2h4A0V, flx, false, z4, z6);
            if (flx == FLX.A03) {
                String str4 = this.A03.A0J;
                C24750yX.A0C(str4);
                strA09 = AbstractC480029j.A09(c2h4A0V, str4, 2132024464);
            } else {
                strA09 = strA06;
            }
            C2H4 c2h4A0V14 = AbstractC165627oS.A0V(c41681s62);
            C24067BZo c24067BZoA052 = C25457Bwv.A05(c2h4A0V14.A00);
            c24067BZoA052.A2T(strA06);
            c24067BZoA052.A2R(migColorScheme3);
            enumC45451zD = EnumC45451zD.A07;
            AbstractC165617oR.A1F(c24067BZoA052, enumC45451zD);
            if (!z3) {
                z7 = z5;
            } else if (z6) {
                z7 = false;
            }
            c24067BZoA052.A2M(z7);
            c24067BZoA052.A2Q(DFI.A01(c2jgA00, this, 15));
            c24067BZoA052.A2L(strA09);
            c1gbA06 = AbstractC165617oR.A0H(c24067BZoA052.A2N(), c41681s62, c2h4A0V14);
        }
        if (!this.A06 || this.A00 == null) {
            c22933Au5A06 = null;
        } else {
            C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s62);
            c22934Au6A05.A2R(this.A04);
            C22934Au6.A08(c22934Au6A05, c2h4A0V, 2132024435);
            String str5 = this.A03.A0J;
            C24750yX.A0C(str5);
            c22934Au6A05.A2L(AbstractC480029j.A09(c2h4A0V, str5, 2132024465));
            c22933Au5A06 = C22934Au6.A06(c22934Au6A05, this, 66);
        }
        C29X c29xA0011 = C61682qx.A00(C61682qx.A00(AbstractC22362AkN.A0c(AbstractC22360AkL.A0U(AbstractC165637oT.A0Q(null, num3, migColorScheme3.AlR(), 2), num4, 1), enumC45451zD2, num5, 0), C0RG.A1O, 0, z3 ? C18O.A05(enumC45451zD4) : C18O.A05(enumC45451zD)), num9, 0, Double.doubleToRawLongBits(c22933Au5A06 != null ? 0.0d : AbstractC22352AkD.A00(enumC45451zD2)));
        C2H4 c2h4A0V15 = AbstractC165627oS.A0V(c41681s62);
        C26T c26tA0F = null;
        if (str3 != null && !AbstractC18130li.A0Q(str3)) {
            C29X c29xA0G = AbstractC22362AkN.A0G(null, AbstractC165607oQ.A02(enumC45451zD), 0);
            C41681s6 c41681s69 = c2h4A0V15.A00;
            C2H4 c2h4A0V16 = AbstractC165627oS.A0V(c41681s69);
            C2HE c2heA0o = AbstractC165607oQ.A0o(c2h4A0V16.A00, false);
            c2heA0o.A2W();
            c2heA0o.A2V();
            c2heA0o.A2Q();
            c2heA0o.A2p(this.A04);
            c2heA0o.A2q(str3);
            AbstractC93744aC.A1H(c2h4A0V16, c2heA0o);
            c26tA0F = C2H5.A0F(c41681s69, c2h4A0V16, c29xA0G);
        }
        c2h4A0V15.A00(c26tA0F);
        c2h4A0V15.A00(c1gbA06);
        AbstractC165627oS.A1I(c22933Au5A06, c41681s62, c2h4A0V15, c2h4A0V, c29xA0011);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Y);
    }
}
