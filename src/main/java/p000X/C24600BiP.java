package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.model.DeviceInfo;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.BottomSheetState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BiP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24600BiP extends C1H4 {
    public FbUserSession A00;
    public EAA A01;
    public BottomSheetState A02;
    public AbstractC26031CPa A03;
    public MigColorScheme A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        boolean z;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C22790Arh c22790ArhA05 = C22789Arg.A05(c41681s6A0N);
        c22790ArhA05.A0Y(1.0f);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        c22790ArhA05.A2P(enumC45451zD.sizeRes);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        c22790ArhA05.A21(anonymousClass277, enumC45451zD2.sizeRes);
        FbUserSession fbUserSession = this.A00;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        long jA05 = C18O.A05(enumC45451zD);
        Integer num2 = C0RG.A0G;
        C29X c29xA00 = C61682qx.A00(c29xA0d, num2, 0, jA05);
        C28u c28u = C28u.STRETCH;
        Integer num3 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA00, num3, c28u, 1);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C22790Arh c22790ArhA052 = C22789Arg.A05(c41681s6);
        c22790ArhA052.A0Y(1.0f);
        c22790ArhA052.A2P(enumC45451zD2.sizeRes);
        c22790ArhA052.A21(AnonymousClass277.START, enumC45451zD.sizeRes);
        c22790ArhA052.A21(anonymousClass277, enumC45451zD2.sizeRes);
        c22790ArhA052.A21(AnonymousClass277.END, enumC45451zD.sizeRes);
        c22790ArhA052.A0x(2.0f * AbstractC165607oQ.A02(enumC45451zD2));
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2p(this.A04);
        c2heA05.A2h(2132029567);
        c2heA05.A2U();
        c2heA05.A2a();
        c2heA05.A2D(true);
        c2heA05.A2Q();
        c22790ArhA052.A2Q(c2heA05.A2N());
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        c2heA052.A2p(this.A04);
        c2heA052.A2h(2132029564);
        c2heA052.A2V();
        c2heA052.A2c();
        c2heA052.A2Q();
        C22789Arg c22789ArgA06 = C22790Arh.A06(c2heA052.A2N(), c22790ArhA052);
        C24750yX.A0C(c22789ArgA06);
        c2h4A0V.A00(c22789ArgA06);
        C271918d c271918dA00 = C271918d.A00(82246);
        BottomSheetState bottomSheetState = this.A02;
        C1GB c22828AsM = null;
        if (bottomSheetState instanceof BottomSheetState.Visible) {
            List<DeviceInfo> list = ((BottomSheetState.Visible) bottomSheetState).A00;
            if (this.A05) {
                MigColorScheme migColorScheme = this.A04;
                if (list == null) {
                    list = C17700kr.A00;
                    z = true;
                } else {
                    z = false;
                }
                C24750yX.A0H(fbUserSession, 1, migColorScheme);
                C24727BkS c24727BkS = new C24727BkS();
                c24727BkS.A00 = fbUserSession;
                c24727BkS.A02 = migColorScheme;
                c24727BkS.A01 = null;
                c24727BkS.A05 = null;
                c24727BkS.A04 = null;
                c24727BkS.A03 = null;
                c24727BkS.A06 = list;
                c24727BkS.A07 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c22828AsM = c24727BkS;
            } else {
                DBB dbbA00 = ((C27464CvY) c271918dA00.get()).A00(c41681s6, this.A04);
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                for (DeviceInfo deviceInfo : list) {
                    C27858DAo c27858DAoA00 = C27858DAo.A00();
                    c27858DAoA00.A09(deviceInfo.A02);
                    C27858DAo.A01(dbbA00, c27858DAoA00);
                    AbstractC22352AkD.A1X(arrayListA1R);
                }
                int iMin = Math.min(3, list.size()) * enumC45451zD.A00() * 4;
                C29X c29xA002 = C61672qw.A00(null, num, 1.0f, 1);
                long jA052 = AbstractC22352AkD.A05(iMin);
                Integer num4 = C0RG.A0u;
                C29X c29xA003 = C61682qx.A00(c29xA002, num4, 0, jA052);
                long jA04 = AbstractC165617oR.A04();
                c22828AsM = new C22828AsM(DBB.A00(c41681s6, AbstractC165627oS.A0V(c41681s6), AbstractC165637oT.A0O(C61672qw.A00(null, num, 1.0f, 1), num4, r12 * list.size(), 0), dbbA00), c29xA003, null, null, null, null, jA04, jA04, false, false, false, false, true, true);
            }
        } else if (!(bottomSheetState instanceof BottomSheetState.Hidden)) {
            if (bottomSheetState instanceof BottomSheetState.LoadingDeviceList) {
                C29X c29xA004 = C61672qw.A00(null, num, 1.0f, 1);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
                C22876At8 c22876At8A05 = C22877At9.A05(c2h4A0V2.A00);
                c22876At8A05.A2Q(this.A04);
                C22876At8.A06(c2h4A0V2, c22876At8A05);
                c22828AsM = C2H5.A06(c41681s6, c2h4A0V2, c29xA004);
            } else {
                if (!(bottomSheetState instanceof BottomSheetState.Error)) {
                    throw C18N.A16();
                }
                C29X c29xA005 = C61672qw.A00(null, num, 1.0f, 1);
                long jA042 = AbstractC165617oR.A04();
                C29X c29xA006 = C61672qw.A00(null, num, 1.0f, 1);
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
                MigColorScheme migColorScheme2 = this.A04;
                AbstractC22356AkH.A1F(c2h4A0V3, null, migColorScheme2, 0);
                C2HE c2heA0n = AbstractC165607oQ.A0n(c2h4A0V3.A00, migColorScheme2, 0);
                c2heA0n.A2h(((BottomSheetState.Error) bottomSheetState).A00);
                c2heA0n.A2n(C29V.A06);
                c2heA0n.A2Z();
                c2heA0n.A2Q();
                c2heA0n.A1s(anonymousClass277, 12.0f);
                AbstractC93744aC.A1H(c2h4A0V3, c2heA0n);
                c22828AsM = new C22828AsM(C2H5.A0E(c41681s6, c2h4A0V3, c29xA006), c29xA005, null, null, null, null, jA042, jA042, false, false, false, false, true, true);
            }
        }
        c2h4A0V.A00(c22828AsM);
        c22790ArhA05.A2Q(C2H5.A0I(c41681s6A0N, c2h4A0V, c29xA01, c28u));
        C28u c28u2 = C28u.CENTER;
        C29X c29xA0Y = AbstractC22362AkN.A0Y(AbstractC22362AkN.A0T(null, AbstractC165607oQ.A0t(num3, c28u2, 1), 1), AbstractC165607oQ.A0s(num2, 0, C18O.A05(enumC45451zD)), 0, C18O.A05(enumC45451zD));
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s6A0N);
        BottomSheetState bottomSheetState2 = this.A02;
        boolean z2 = bottomSheetState2 instanceof BottomSheetState.Visible;
        EnumC94054aj enumC94054aj = (z2 && ((BottomSheetState.Visible) bottomSheetState2).A02) ? EnumC94054aj.A03 : EnumC94054aj.A02;
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c2h4A0V4.A00);
        c22824AsIA05.A2Q(2132029566);
        c22824AsIA05.A2R(this.A04);
        c22824AsIA05.A2M(z2);
        c22824AsIA05.A1o(c28u2);
        c22824AsIA05.A01.A05 = enumC94054aj;
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A05;
        AbstractC165617oR.A1J(c22824AsIA05, enumC45451zD3, anonymousClass277);
        AbstractC165617oR.A1L(c22824AsIA05, new C22400Al0(10, this, enumC94054aj, z2));
        c2h4A0V4.A00(c22824AsIA05.A2N());
        if (!this.A05) {
            MigColorScheme migColorScheme3 = this.A04;
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(E3Y.A00(this, 8));
            AbstractC26031CPa abstractC26031CPa = this.A03;
            if (C24750yX.areEqual(abstractC26031CPa, C25681C3o.A00)) {
                i = 2132031792;
            } else if (C24750yX.areEqual(abstractC26031CPa, C25680C3n.A00)) {
                i = 2132031791;
            } else if (C24750yX.areEqual(abstractC26031CPa, C3p.A00)) {
                i = 2132031794;
            } else if (C24750yX.areEqual(abstractC26031CPa, C25679C3m.A00)) {
                i = 2132031790;
            } else {
                if (!(abstractC26031CPa instanceof C25678C3l)) {
                    throw C18N.A16();
                }
                i = 2132031793;
            }
            c2h4A0V4.A00(new C25040BpV(c49332FjA0b, AbstractC22363AkO.A0K(C61692qy.A01(null, num3, c28u2, 1), enumC45451zD3, 0), EnumC94054aj.A02, migColorScheme3, AbstractC480029j.A08(c2h4A0V4, i), null, true));
        }
        C22789Arg c22789ArgA062 = C22790Arh.A06(C2H5.A0B(c41681s6A0N, c2h4A0V4, c29xA0Y), c22790ArhA05);
        C24750yX.A0C(c22789ArgA062);
        return c22789ArgA062;
    }
}
