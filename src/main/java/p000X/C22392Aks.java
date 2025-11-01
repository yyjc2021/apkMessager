package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.dsp.core.ColorData;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.aibot.nux.UgcCreationImageUploadNuxBottomSheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Aks */
/* loaded from: classes6.dex */
public final class C22392Aks extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f872$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22392Aks(Object obj, int i) {
        super(0);
        this.f872$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C22392Aks(obj, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b0  */
    /* JADX WARN: Type inference failed for: r0v52, types: [X.0WF] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A01() {
        boolean z;
        DWZ dwz = (DWZ) this.A00;
        int i = DWZ.A0Z;
        AbstractC22360AkL.A18(dwz.A08);
        ((C43021uj) C273418w.A0D(dwz.A0D)).A02(false);
        BRO bro = dwz.A0E;
        String strA03 = bro.A07;
        String strA00 = strA03;
        if (strA03 == null) {
            strA00 = AbstractC26277Cam.A00(bro.A00);
        }
        EnumC28021Bz enumC28021Bz = bro.A00;
        if (strA03 == null) {
            strA03 = enumC28021Bz == null ? null : AbstractC70593Md.A03(enumC28021Bz);
        }
        FbUserSession fbUserSession = dwz.A04;
        C24750yX.A0G(fbUserSession, 0);
        long j = dwz.A0F.A02;
        if (strA00 == null) {
            strA00 = "";
        }
        String strA032 = bro.A06;
        if (strA032 == null) {
            strA032 = C24750yX.A03(((C2JA) C273418w.A0D(dwz.A08)).A01);
        }
        C27098Cop c27098Cop = (C27098Cop) dwz.A0P.getValue();
        C0VW c0vwA10 = c27098Cop != null ? c27098Cop.A01 : AbstractC22352AkD.A10(AbstractC22355AkG.A0o());
        C40956JZl c40956JZl = new C40956JZl(((C43021uj) C273418w.A0D(dwz.A0D)).A0A(true) ? EnumC40032Iyw.A0r : EnumC40032Iyw.A0d, C39673It1.A00, EnumC40033Iyx.A2O, false, false, true, true, false);
        CK0 ck0 = ((C43021uj) C273418w.A0D(dwz.A0D)).A05() ? CK0.A04 : CK0.A05;
        if (!C18N.A1X(C273418w.A09(dwz.A09), 36323964352025622L)) {
            C273418w.A0G(dwz.A09);
            z = C40501pk.A05(fbUserSession);
        }
        C273418w.A0G(dwz.A09);
        boolean zA01 = C40501pk.A01();
        boolean zA1X = C18N.A1X(AbstractC165617oR.A0Q(dwz.A09), 72342599477896114L);
        String str = bro.A04;
        C273418w.A0G(dwz.A09);
        boolean zA00 = C40501pk.A00();
        C2ON c2onA00 = AbstractC70593Md.A00(enumC28021Bz);
        boolean zA09 = ((C40501pk) C273418w.A0D(dwz.A09)).A09(fbUserSession);
        boolean z2 = bro.A0A;
        String strA0e = C18O.A0e();
        String strA0e2 = C18O.A0e();
        String strA0e3 = C18O.A0e();
        C24750yX.A0G(strA0e, 4);
        AbstractC93754aD.A1M(strA0e2, strA0e3);
        CZM czm = new CZM();
        czm.A00 = j;
        czm.A0D = strA00;
        czm.A0F = strA032;
        czm.A0C = strA0e;
        czm.A09 = strA0e2;
        czm.A06 = strA0e3;
        czm.A03 = c40956JZl;
        czm.A0G = c0vwA10;
        czm.A02 = ck0;
        czm.A0H = true;
        czm.A0E = strA03;
        czm.A0L = z;
        czm.A0J = zA01;
        czm.A0K = zA1X;
        czm.A0A = str;
        czm.A0I = true;
        czm.A0M = zA00;
        czm.A01 = c2onA00;
        czm.A0N = zA09;
        czm.A05 = null;
        czm.A04 = false;
        czm.A0B = null;
        czm.A0O = z2;
        czm.A07 = null;
        czm.A08 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C42778KKz c42778KKz = new C42778KKz();
        c42778KKz.A00 = fbUserSession;
        c42778KKz.A01 = czm;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Context context = dwz.A00;
        FragmentActivity activity = dwz.A05.getActivity();
        C29960E3b c29960E3bA00 = C29960E3b.A00(dwz, 23);
        C24750yX.A0G(context, 0);
        AnonymousClass473 anonymousClass473 = c42778KKz.A00;
        C43745KkT c43745KkT = new C43745KkT(c29960E3bA00, 34);
        C25878CHy c25878CHy = new C25878CHy();
        c25878CHy.A01 = anonymousClass473;
        c25878CHy.A00 = activity;
        c25878CHy.A03 = true;
        c25878CHy.A02 = c43745KkT;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C28545DcZ c28545DcZ = new C28545DcZ();
        c28545DcZ.A00 = c25878CHy;
        c28545DcZ.A02 = c29960E3bA00;
        c28545DcZ.A01 = c42778KKz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        KPS kps = new KPS(context);
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A1i;
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A03;
        int iAGo = kps.AGo(enumC40033Iyx, enumC39955Ixc.A00(context));
        LES les = new LES(null, false, false);
        CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0);
        ColorData colorData = new ColorData(iAGo, iAGo);
        Float fA0o = AbstractC22355AkG.A0o();
        LFq lFq = LG4.A0b;
        AbstractC47449MiJ.A00(context, AbstractC44828L7k.A00(null, colorData, null, CdsBottomSheetDimmingBehaviour.Default.A00, null, LG4.A0Y, cdsOpenScreenConfig$BottomSheetMargins, LEA.A03, LG4.A0a, lFq, les, null, enumC39955Ixc, null, null, fA0o, null, null, null, false, false, false), c28545DcZ, anonymousClass473, new C29113DnM(1, c29960E3bA00, c42778KKz, c25878CHy, c28545DcZ));
    }

    /* JADX WARN: Removed duplicated region for block: B:243:0x0373  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Bundle bundleA0E;
        String str;
        EnumC25904CJc enumC25904CJcValueOf;
        int i;
        AbstractC90674Kz abstractC90674Kz;
        Context context;
        boolean z;
        String string;
        String string2;
        boolean z2;
        C56715SSy c56715SSyA01;
        C29960E3b c29960E3bA00;
        C0X0 c0x0BjJ;
        C27385Cu3 c27385Cu3;
        Context context2;
        FbUserSession fbUserSession;
        C2ON c2onA00;
        int i2;
        UserFlowLogger userFlowLoggerA0O;
        long j;
        String str2;
        int i3;
        QuickPerformanceLogger quickPerformanceLogger;
        StringBuilder sbA0k;
        String str3;
        switch (this.f872$t) {
            case 0:
                C45401z8 c45401z8A0Q = AbstractC22357AkI.A0Q(((C8V0) this.A00).A00);
                C1BN.A09();
                C45401z8.A09(c45401z8A0Q, AbstractC165597oP.A00(406), AbstractC165597oP.A00(407));
                return C0Es.A00;
            case 1:
                AbstractC165617oR.A1Z((Function1) this.A00, false);
                return C0Es.A00;
            case 2:
                ((C143036mS) this.A00).A0J();
                return C0Es.A00;
            case 3:
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case 4:
                UgcCreationImageUploadNuxBottomSheetFragment ugcCreationImageUploadNuxBottomSheetFragment = (UgcCreationImageUploadNuxBottomSheetFragment) this.A00;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                DA3 da3 = ugcCreationImageUploadNuxBottomSheetFragment.A01;
                if (da3 == null) {
                    C24750yX.A0O("logger");
                    throw C0RU.createAndThrow();
                }
                C2ON c2onA06 = UgcCreationImageUploadNuxBottomSheetFragment.A06(ugcCreationImageUploadNuxBottomSheetFragment);
                Bundle bundle = ugcCreationImageUploadNuxBottomSheetFragment.mArguments;
                if (bundle == null || (string = bundle.getString("session_id")) == null) {
                    string = null;
                }
                Bundle bundle2 = ugcCreationImageUploadNuxBottomSheetFragment.mArguments;
                if (bundle2 == null || (string2 = bundle2.getString("flow_type")) == null) {
                    string2 = null;
                }
                C62112rg c62112rgA02 = DA3.A02(da3);
                if (c62112rgA02.isSampled()) {
                    AbstractC22363AkO.A17(c2onA06, c62112rgA02, string2, "image_upload_nux_close_clicked", string);
                }
                ugcCreationImageUploadNuxBottomSheetFragment.A0z();
                return C0Es.A00;
            case 5:
            case 6:
            default:
                ((C136726b0) ((C137756cn) this.A00).A01.A08).A00.A1h();
                return C0Es.A00;
            case 7:
                bundleA0E = AbstractC22353AkE.A0E(this.A00);
                str = "activity_id";
                return AbstractC22356AkH.A0j(bundleA0E, str);
            case 8:
                AbstractC22360AkL.A11((Fragment) this.A00);
                return C0Es.A00;
            case 9:
                B4A b4a = (B4A) this.A00;
                Number number = (Number) b4a.A06.getValue();
                ThreadKey threadKeyA03 = number != null ? ThreadKey.A03(number.longValue()) : null;
                if (threadKeyA03 != null) {
                    C22367AkT c22367AkTA0G = C18O.A0G();
                    if (c22367AkTA0G != null) {
                        c22367AkTA0G.A0K(b4a.requireContext(), C2ON.A03, threadKeyA03, Long.valueOf(AbstractC22358AkJ.A0C(b4a.A04)), EnumC28021Bz.A2d.toString(), false);
                    }
                } else {
                    ((C5LB) C273418w.A0D(b4a.A03)).A08(new B6G(b4a, 0), "create_ai_group_activity", new EDO(AbstractC22358AkJ.A0R(b4a.A05, 65769), b4a, 1));
                }
                return C0Es.A00;
            case 10:
                C22367AkT c22367AkTA0G2 = C18O.A0G();
                if (c22367AkTA0G2 != null) {
                    Context contextA0C = AbstractC22353AkE.A0C(this.A00);
                    FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(contextA0C);
                    InterfaceC09800Mt[] interfaceC09800MtArr = C22367AkT.A09;
                    if (AbstractC22357AkI.A0P(c22367AkTA0G2.A00).A15(fbUserSessionA08)) {
                        C22367AkT.A04(contextA0C, null, true);
                    }
                }
                return C0Es.A00;
            case 11:
            case 14:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return AbstractC165627oS.A0L().A05((Fragment) this.A00);
            case 12:
                bundleA0E = AbstractC22353AkE.A0E(this.A00);
                str = "thread_id";
                return AbstractC22356AkH.A0j(bundleA0E, str);
            case 13:
                String string3 = AbstractC22353AkE.A0E(this.A00).getString("info_type");
                return (string3 == null || (enumC25904CJcValueOf = EnumC25904CJc.valueOf(string3)) == null) ? EnumC25904CJc.A02 : enumC25904CJcValueOf;
            case 15:
                Object objA06 = AbstractC29061Hl.A06(AbstractC165617oR.A0i(((C23332B4b) this.A00).A08.getValue()), 83199);
                C24750yX.A0C(objA06);
                return objA06;
            case 16:
                i = 83132;
                C28358DWb c28358DWb = (C28358DWb) this.A00;
                int i4 = C28358DWb.A0c;
                abstractC90674Kz = c28358DWb.A06;
                return AbstractC22358AkJ.A0u(abstractC90674Kz, i);
            case 17:
                C28358DWb c28358DWb2 = (C28358DWb) this.A00;
                int i5 = C28358DWb.A0c;
                if (!c28358DWb2.A0E.A09) {
                    return null;
                }
                context = c28358DWb2.A00;
                return AbstractC165627oS.A12(context, 82907);
            case 18:
                C28358DWb c28358DWb3 = (C28358DWb) this.A00;
                int i6 = C28358DWb.A0c;
                return new C1v0(c28358DWb3.A00);
            case 19:
                C28358DWb.A06((C28358DWb) this.A00);
                return C0Es.A00;
            case 20:
                i = 83132;
                DWZ dwz = (DWZ) this.A00;
                int i7 = DWZ.A0Z;
                abstractC90674Kz = dwz.A06;
                return AbstractC22358AkJ.A0u(abstractC90674Kz, i);
            case 21:
                DWZ dwz2 = (DWZ) this.A00;
                int i8 = DWZ.A0Z;
                if (!dwz2.A0E.A09) {
                    return null;
                }
                context = dwz2.A00;
                return AbstractC165627oS.A12(context, 82907);
            case 22:
                DWZ dwz3 = (DWZ) this.A00;
                int i9 = DWZ.A0Z;
                return new C1v0(dwz3.A00);
            case 23:
                A01();
                return C0Es.A00;
            case 24:
                DWZ dwz4 = (DWZ) this.A00;
                int i10 = DWZ.A0Z;
                FbUserSession fbUserSession2 = dwz4.A04;
                z2 = false;
                C24750yX.A0G(fbUserSession2, 0);
                c56715SSyA01 = TUi.A01(fbUserSession2);
                c56715SSyA01.onStartFlow(null);
                c29960E3bA00 = C29960E3b.A00(dwz4, 24);
                c0x0BjJ = dwz4.A0M.BjJ();
                if (c0x0BjJ != null) {
                    c27385Cu3 = (C27385Cu3) AbstractC272018e.A05(82659);
                    context2 = dwz4.A00;
                    fbUserSession = dwz4.A04;
                    c2onA00 = BRO.A00(dwz4.A0E);
                    i2 = 21;
                    c27385Cu3.A00(context2, c0x0BjJ, c2onA00, fbUserSession, c56715SSyA01, C29960E3b.A00(c29960E3bA00, i2), z2);
                }
                return C0Es.A00;
            case 25:
                i = 83132;
                C28357DWa c28357DWa = (C28357DWa) this.A00;
                int i11 = C28357DWa.A0a;
                abstractC90674Kz = c28357DWa.A06;
                return AbstractC22358AkJ.A0u(abstractC90674Kz, i);
            case 26:
                C28357DWa c28357DWa2 = (C28357DWa) this.A00;
                int i12 = C28357DWa.A0a;
                if (!c28357DWa2.A0E.A09) {
                    return null;
                }
                context = c28357DWa2.A00;
                return AbstractC165627oS.A12(context, 82907);
            case 27:
                C28357DWa c28357DWa3 = (C28357DWa) this.A00;
                int i13 = C28357DWa.A0a;
                return new C1v0(c28357DWa3.A00);
            case 28:
                C28357DWa c28357DWa4 = (C28357DWa) this.A00;
                int i14 = C28357DWa.A0a;
                c28357DWa4.A0H = C74E.A05;
                EBH.A00(c28357DWa4.A0I);
                DAV.A03(c28357DWa4, true);
                C25859CHf c25859CHfA01 = C28357DWa.A01(c28357DWa4);
                if (c25859CHfA01 != null) {
                    c25859CHfA01.A0E();
                }
                return C0Es.A00;
            case 29:
                C28357DWa c28357DWa5 = (C28357DWa) this.A00;
                int i15 = C28357DWa.A0a;
                FbUserSession fbUserSession3 = c28357DWa5.A04;
                z2 = false;
                C24750yX.A0G(fbUserSession3, 0);
                c56715SSyA01 = TUi.A01(fbUserSession3);
                c56715SSyA01.onStartFlow(null);
                c29960E3bA00 = C29960E3b.A00(c28357DWa5, 28);
                c0x0BjJ = c28357DWa5.A0K.BjJ();
                if (c0x0BjJ != null) {
                    c27385Cu3 = (C27385Cu3) AbstractC272018e.A05(82659);
                    context2 = c28357DWa5.A00;
                    fbUserSession = c28357DWa5.A04;
                    c2onA00 = BRO.A00(c28357DWa5.A0E);
                    i2 = 26;
                    c27385Cu3.A00(context2, c0x0BjJ, c2onA00, fbUserSession, c56715SSyA01, C29960E3b.A00(c29960E3bA00, i2), z2);
                }
                return C0Es.A00;
            case 30:
                DWX dwx = (DWX) this.A00;
                C27641CzB c27641CzB = (C27641CzB) C273418w.A0D(dwx.A07);
                Context context3 = dwx.A00;
                c27641CzB.A01(context3, "AI_STUDIO_ENGAGEMENT_NUX_CONSENT");
                ((C27641CzB) C273418w.A0D(dwx.A07)).A01(context3, "AI_STUDIO_CREATION_NUX_CONSENT");
                return C0Es.A00;
            case 31:
                return AbstractC93754aD.A0O().A0A(EnumC34131dQ.A42, ((C25113Bqg) this.A00).A00);
            case 32:
                ((C2JG) this.A00).A02();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                IKY iky = (IKY) this.A00;
                C273418w c273418wA0H = AbstractC22354AkF.A0H();
                if (C18N.A1X(C1CO.A0B(iky.A00, 0), 36323964352943136L)) {
                    C45401z8 c45401z8A0Q2 = AbstractC22357AkI.A0Q(c273418wA0H);
                    z = AbstractC22355AkG.A1X(C45401z8.A03(c45401z8A0Q2), C45401z8.A05(c45401z8A0Q2), "ai_voice_background_nux_banner_shown") ? false : true;
                }
                return Boolean.valueOf(z);
            case 36:
                C2J8.A0C(C2ON.A0k, EnumC77263iL.A01, AbstractC22357AkI.A0d(((C73) this.A00).A04), null, 1, 37);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                D8Q d8q = (D8Q) this.A00;
                userFlowLoggerA0O = AbstractC93744aC.A0O(d8q.A02);
                j = d8q.A00;
                str2 = "create_new_group_clicked";
                userFlowLoggerA0O.flowMarkPoint(j, str2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                D8Q d8q2 = (D8Q) this.A00;
                userFlowLoggerA0O = AbstractC93744aC.A0O(d8q2.A02);
                j = d8q2.A00;
                str2 = "create_new_group_dialog_cancelled";
                userFlowLoggerA0O.flowMarkPoint(j, str2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                D8Q d8q3 = (D8Q) this.A00;
                userFlowLoggerA0O = AbstractC93744aC.A0O(d8q3.A02);
                j = d8q3.A00;
                str2 = "create_new_group_dialog_discarded";
                userFlowLoggerA0O.flowMarkPoint(j, str2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                D8Q d8q4 = (D8Q) this.A00;
                AbstractC93744aC.A0O(d8q4.A02).flowMarkError(d8q4.A00, "create_group_chat_error", null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                D8Q d8q5 = (D8Q) this.A00;
                userFlowLoggerA0O = AbstractC93744aC.A0O(d8q5.A02);
                j = d8q5.A00;
                str2 = "create_new_group_screen_cancelled";
                userFlowLoggerA0O.flowMarkPoint(j, str2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                D8Q d8q6 = (D8Q) this.A00;
                AbstractC93744aC.A0O(d8q6.A02).flowEndSuccess(d8q6.A00);
                d8q6.A00 = 0L;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                D8Q d8q7 = (D8Q) this.A00;
                userFlowLoggerA0O = AbstractC93744aC.A0O(d8q7.A02);
                j = d8q7.A00;
                str2 = "choose_people_screen";
                userFlowLoggerA0O.flowMarkPoint(j, str2);
                return C0Es.A00;
            case 44:
                C54452bl c54452blA00 = AbstractC54442bk.A00();
                C1W7 c1w7 = ((AbstractC63262tc) this.A00).A03;
                C24750yX.A0G(c1w7, 0);
                List list = c54452blA00.A03;
                synchronized (list) {
                    list.add(c1w7);
                }
                return C0Es.A00;
            case 45:
                AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) this.A00;
                i3 = abstractC22375Akb.A05;
                if (i3 <= 5) {
                    quickPerformanceLogger = abstractC22375Akb.A0D;
                    sbA0k = AnonymousClass001.A0k();
                    str3 = "rtc_engine_init_end_";
                    sbA0k.append(str3);
                    sbA0k.append(i3);
                    quickPerformanceLogger.markerPoint(729355407, sbA0k.toString());
                }
                return C0Es.A00;
            case 46:
                AbstractC22375Akb abstractC22375Akb2 = (AbstractC22375Akb) this.A00;
                i3 = abstractC22375Akb2.A04;
                if (i3 <= 5) {
                    quickPerformanceLogger = abstractC22375Akb2.A0D;
                    sbA0k = AnonymousClass001.A0k();
                    str3 = "voip_notification_delivered_";
                    sbA0k.append(str3);
                    sbA0k.append(i3);
                    quickPerformanceLogger.markerPoint(729355407, sbA0k.toString());
                }
                return C0Es.A00;
            case 47:
                AbstractC22375Akb abstractC22375Akb3 = (AbstractC22375Akb) this.A00;
                if (abstractC22375Akb3.A0B) {
                    QuickPerformanceLogger quickPerformanceLogger2 = abstractC22375Akb3.A0D;
                    quickPerformanceLogger2.markerAnnotate(729355407, "mws_send_message_counter", abstractC22375Akb3.A03);
                    quickPerformanceLogger2.markerAnnotate(729355407, "mqtt_connection_counter", abstractC22375Akb3.A01);
                    quickPerformanceLogger2.markerAnnotate(729355407, "chatd_connection_counter", abstractC22375Akb3.A00);
                    quickPerformanceLogger2.markerAnnotate(729355407, "notification_counter", abstractC22375Akb3.A04);
                    quickPerformanceLogger2.markerEnd(729355407, (short) 2);
                } else {
                    abstractC22375Akb3.A0D.markerDrop(729355407);
                }
                ScheduledFuture scheduledFuture = abstractC22375Akb3.A06;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                abstractC22375Akb3.A06 = null;
                abstractC22375Akb3.A02();
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ((AbstractC22375Akb) this.A00).A0D.markerPoint(729355407, "chatd_login_start");
                return C0Es.A00;
            case 49:
                AbstractC22375Akb abstractC22375Akb4 = (AbstractC22375Akb) this.A00;
                abstractC22375Akb4.A07 = true;
                i3 = abstractC22375Akb4.A00;
                if (i3 <= 5) {
                    quickPerformanceLogger = abstractC22375Akb4.A0D;
                    sbA0k = AnonymousClass001.A0k();
                    str3 = "chatd_connected_";
                    sbA0k.append(str3);
                    sbA0k.append(i3);
                    quickPerformanceLogger.markerPoint(729355407, sbA0k.toString());
                }
                return C0Es.A00;
        }
    }
}
