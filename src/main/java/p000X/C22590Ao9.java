package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.privacycheckup.privacycheckupsetting.viewmodel.PrivacyCheckupSummaryViewModel;
import com.facebook.messaging.profile.bottomsheet.dialog.AcceptFriendRequestBottomSheetDialogFragment;
import com.facebook.messaging.publicchats.prompts.PromptResponsesThreeDotMenusBottomSheetFragment;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.proxygen.LigerSamplePolicy;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Ao9 */
/* loaded from: classes6.dex */
public final class C22590Ao9 extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f979$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22590Ao9(Object obj, int i) {
        super(0);
        this.f979$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C22590Ao9(obj, i));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Function0 function0;
        String str;
        C40911JXo c40911JXo;
        JYV jyv;
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        C1CQ c1cq;
        switch (this.f979$t) {
            case 0:
            case 24:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return AbstractC22353AkE.A0t(this.A00);
            case 1:
            case 25:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            default:
                return AbstractC22360AkL.A0I(this.A00);
            case 2:
                CXm cXm = (CXm) this.A00;
                C273418w.A0G(cXm.A03);
                return C27705D0p.A00(cXm.A00, cXm.A01, cXm.A02);
            case 3:
                CXm cXm2 = (CXm) this.A00;
                C273418w.A0G(cXm2.A04);
                return new C5L(cXm2.A00, cXm2.A01, cXm2.A02, CLL.A03);
            case 4:
                CXm cXm3 = (CXm) this.A00;
                C273418w.A0G(cXm3.A04);
                return new C5L(cXm3.A00, cXm3.A01, cXm3.A02, CLL.A04);
            case 5:
                CXm cXm4 = (CXm) this.A00;
                C273418w.A0G(cXm4.A05);
                return new C5J(cXm4.A02, cXm4.A00);
            case 6:
                CXm cXm5 = (CXm) this.A00;
                C273418w.A0G(cXm5.A04);
                return new C5L(cXm5.A00, cXm5.A01, cXm5.A02, CLL.A06);
            case 7:
                CXm cXm6 = (CXm) this.A00;
                C273418w.A0G(cXm6.A04);
                return new C5L(cXm6.A00, cXm6.A01, cXm6.A02, CLL.A07);
            case 8:
                CXm cXm7 = (CXm) this.A00;
                C273418w.A0G(cXm7.A04);
                return new C5L(cXm7.A00, cXm7.A01, cXm7.A02, CLL.A08);
            case 9:
                C23106AxD c23106AxD = (C23106AxD) this.A00;
                List list = c23106AxD.A07;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(((D96) it.next()).A04);
                }
                return AbstractC07350Aj.A02(new C23953BSq(C23106AxD.A00(c23106AxD), new BSb(null, null, null, 2047, false, false, false, false, false), (CLL) c23106AxD.A0A.getValue(), C23106AxD.A01(c23106AxD)), ViewModelKt.getViewModelScope(c23106AxD), C22440Alf.A00(c23106AxD, AbstractC12100Xa.A0m(AbstractC12100Xa.A0f(c23106AxD.A04.A05, AbstractC12100Xa.A0f(c23106AxD.A09, AbstractC12100Xa.A0f(c23106AxD.A0A, arrayListA1R)))).toArray(new InterfaceC17500kW[0]), 22), new C07410As(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT));
            case 10:
                interfaceC90164IoA08 = C1CO.A08();
                j = 36325081042999383L;
                return Boolean.valueOf(C18N.A1V(C1DO.A07, interfaceC90164IoA08, j));
            case 11:
                interfaceC90164IoA08 = C1CO.A08();
                j = 36325081042933846L;
                return Boolean.valueOf(C18N.A1V(C1DO.A07, interfaceC90164IoA08, j));
            case 12:
                interfaceC90164IoA08 = C1CO.A08();
                j = 36325081043261528L;
                return Boolean.valueOf(C18N.A1V(C1DO.A07, interfaceC90164IoA08, j));
            case 13:
                C40659JNb c40659JNb = ((C24395Bf6) this.A00).A01;
                if (c40659JNb != null && (c40911JXo = c40659JNb.A00.A0Q) != null && (jyv = c40911JXo.A01.A0T) != null) {
                    jyv.A00.A0W();
                }
                return C0Es.A00;
            case 14:
                return Integer.valueOf(((C24395Bf6) this.A00).A02.A04);
            case 15:
                return Integer.valueOf(((C24395Bf6) this.A00).A02.A07);
            case 16:
                return Integer.valueOf(((C24395Bf6) this.A00).A02.A06);
            case 17:
                throw AnonymousClass001.A0R("appContext");
            case 18:
                throw AnonymousClass001.A0R("appContext");
            case 19:
                throw AnonymousClass001.A0R("appContext");
            case 20:
                C27771D3g c27771D3g = ((CRR) this.A00).A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c27771D3g.A07;
                String strA00 = AbstractC36434HSp.A00(115);
                c1ye.A05("messaging.polling.pollvoterslistdata.PollVotersListDataProviderInterfaceSpec", strA00);
                try {
                    if (!C27771D3g.A00(c27771D3g)) {
                        if (C27771D3g.A01(c27771D3g)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.polling.core.voterslistdataprovider.PollVotersListDataProviderImplementation", strA00);
                        }
                        return C0Es.A00;
                    }
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.polls.votersdataprovider.CommunityMessagingVotersDataProviderImplementation", strA00);
                    try {
                        try {
                            CVk cVk = c27771D3g.A04.A08;
                            if (cVk != null) {
                                C46117Lql c46117Lql = cVk.A07;
                                boolean z = c46117Lql.A03;
                                boolean z2 = c46117Lql.A02;
                                String str2 = c46117Lql.A01;
                                if (!z && z2) {
                                    cVk.A06.A0N(str2, cVk.A01, cVk.A00);
                                }
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    } finally {
                        C18P.A18(c1ye);
                    }
                    return C0Es.A00;
                } finally {
                    c1ye.A00();
                }
            case 21:
                return new C28456Db4((C2JG) this.A00, 0);
            case 22:
                AbstractC25831CFz abstractC25831CFz = (AbstractC25831CFz) this.A00;
                try {
                    InterfaceC875145m interfaceC875145mA0J = AbstractC22356AkH.A0J(abstractC25831CFz);
                    if (interfaceC875145mA0J.Baj()) {
                        interfaceC875145mA0J.Coh(AbstractC56223RyW.A00(41));
                    }
                } catch (IllegalStateException unused) {
                    abstractC25831CFz.A1b();
                }
                return C0Es.A00;
            case 23:
            case 32:
            case 36:
                return this.A00;
            case 26:
                C25711C6i c25711C6i = (C25711C6i) this.A00;
                Context contextRequireContext = c25711C6i.requireContext();
                FbUserSession fbUserSession = c25711C6i.A02;
                C24750yX.A0G(fbUserSession, 1);
                return AbstractC22362AkN.A08(PrivacyCheckupSummaryViewModel.class, C18N.A10(), C29974E3p.A00(fbUserSession, contextRequireContext, 38));
            case 27:
            case 28:
                InterfaceC30122E9i interfaceC30122E9i = ((AcceptFriendRequestBottomSheetDialogFragment) this.A00).A03;
                if (interfaceC30122E9i != null) {
                    interfaceC30122E9i.C7A(C1CQ.INCOMING_REQUEST);
                }
                return C0Es.A00;
            case 29:
                C23906BQj c23906BQj = ((C25104BqX) this.A00).A04;
                return (c23906BQj == null || (c1cq = c23906BQj.A03) == null) ? C1CQ.UNKNOWN : c1cq;
            case 30:
                FbUserSession fbUserSession2 = ((B47) this.A00).A00;
                if (fbUserSession2 != null) {
                    return new C27973DGv(fbUserSession2, 1);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 31:
                ((Fragment) this.A00).getParentFragmentManager().A0v();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return AbstractC165617oR.A0l((Fragment) this.A00, 66203);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return AbstractC22359AkK.A0K().A00((Context) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return DFH.A01(this.A00, 87);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return DFH.A01(this.A00, 88);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                B63 b63 = (B63) this.A00;
                CXU cxu = b63.A06;
                if (cxu != null) {
                    cxu.A00(b63.A00);
                    return C0Es.A00;
                }
                str = "membersViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                PromptResponsesThreeDotMenusBottomSheetFragment promptResponsesThreeDotMenusBottomSheetFragment = (PromptResponsesThreeDotMenusBottomSheetFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                CYZ cyz = promptResponsesThreeDotMenusBottomSheetFragment.A03;
                if (cyz == null) {
                    str = "presenter";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                AbstractC22357AkI.A0G(cyz.A03).A00(cyz.A01, AnonymousClass001.A0K());
                promptResponsesThreeDotMenusBottomSheetFragment.A10();
                return C0Es.A00;
            case 44:
                return new C28462DbD((C24263Bcy) this.A00);
            case 45:
                return new C8XM((C866641o) this.A00);
            case 46:
                C25108Bqb c25108Bqb = (C25108Bqb) this.A00;
                int i = C25108Bqb.A0A;
                function0 = c25108Bqb.A06;
                function0.invoke();
                return C0Es.A00;
            case 47:
                C25108Bqb c25108Bqb2 = (C25108Bqb) this.A00;
                int i2 = C25108Bqb.A0A;
                function0 = c25108Bqb2.A05;
                function0.invoke();
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4s;
                C479229a c479229a = (C479229a) this.A00;
                return AbstractC16250gj.A1H(new C0MK(enumC34131dQ, AbstractC480029j.A08(c479229a, 2132035106), AbstractC480029j.A08(c479229a, 2132035105)), new C0MK(EnumC34131dQ.A30, AbstractC480029j.A08(c479229a, 2132035104), AbstractC480029j.A08(c479229a, 2132035103)), new C0MK(EnumC34131dQ.A5V, AbstractC480029j.A08(c479229a, 2132035102), AbstractC480029j.A08(c479229a, 2132035101)));
            case 49:
                QrCodeFragment.A02((QrCodeFragment) this.A00);
                return C0Es.A00;
        }
    }
}
