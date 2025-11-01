package p000X;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.media.MediaPlayer;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.voicecard.core.impl.p130ui.litho.VoiceCardBotTranscriptionComponentV3;
import com.meta.metaai.voicecard.nux.impl.p131fb.fragment.FbMetaAIVoiceNuxFragment;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.DnA */
/* loaded from: classes6.dex */
public final class C29101DnA extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1483$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29101DnA(Object obj, int i) {
        super(0);
        this.f1483$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:207:0x0237, code lost:
    
        if (r0 == null) goto L208;
     */
    /* JADX WARN: Removed duplicated region for block: B:198:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0407  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws IllegalStateException, JSONException, Resources.NotFoundException, IOException, SecurityException, IllegalArgumentException {
        C26217CYz c26217CYz;
        boolean z;
        String str;
        Object obj;
        Object obj2;
        C37463HrA c37463HrAA0J;
        int i;
        int i2;
        Function1 function1A01;
        C27762D2x c27762D2x;
        Function0 function0;
        Object c25875CHv;
        C0X0 c0x0BH4;
        Object value;
        C37463HrA c37463HrAA0J2;
        String strA0L;
        String strA0M;
        C39652Isg c39652Isg;
        Integer num;
        switch (this.f1483$t) {
            case 0:
                ((C25859CHf) this.A00).A07.A00((short) 2);
                return C0Es.A00;
            case 1:
                C25859CHf c25859CHf = (C25859CHf) this.A00;
                c25859CHf.A05 = true;
                Context contextA08 = AbstractC22353AkE.A08(c25859CHf.requireContext());
                AnonymousClass473 anonymousClass473 = ((C28545DcZ) c25859CHf.A07()).A01.A00;
                InterfaceC30131E9r interfaceC30131E9r = (InterfaceC30131E9r) AbstractC29061Hl.A06(c25859CHf.A09(), 83199);
                C24750yX.A0C(interfaceC30131E9r);
                AbstractC63382tr abstractC63382trA14 = AbstractC22353AkE.A14();
                C24750yX.A0C(abstractC63382trA14);
                C27479Cvo c27479Cvo = c25859CHf.A07;
                boolean z2 = C28545DcZ.A00(c25859CHf).A0L;
                boolean z3 = C28545DcZ.A00(c25859CHf).A0J;
                boolean z4 = C28545DcZ.A00(c25859CHf).A0K;
                boolean z5 = C28545DcZ.A00(c25859CHf).A0M;
                boolean z6 = C28545DcZ.A00(c25859CHf).A0O;
                c25859CHf.A09();
                FbUserSession fbUserSessionA02 = C1BN.A02();
                C272118f.A01(67782);
                boolean z7 = C18N.A1X(C1CO.A0B(fbUserSessionA02, 0), 36323964355040309L) || C18N.A1X(C1CO.A03(), 72341950942289938L);
                String str2 = C28545DcZ.A00(c25859CHf).A06;
                String str3 = C28545DcZ.A00(c25859CHf).A0F;
                String str4 = C28545DcZ.A00(c25859CHf).A0D;
                c25859CHf.A07();
                MetaAILoggingParams metaAILoggingParams = new MetaAILoggingParams(EnumC40066Izg.MISC, null, str2, str3, null, str4, null, null, null, null, null);
                C43745KkT c43745KkT = new C43745KkT(c25859CHf, 44);
                C43745KkT c43745KkT2 = new C43745KkT(c25859CHf, 45);
                C43745KkT c43745KkT3 = new C43745KkT(c25859CHf, 46);
                C43745KkT c43745KkT4 = new C43745KkT(c25859CHf, 47);
                C43745KkT c43745KkT5 = new C43745KkT(c25859CHf, 48);
                C43745KkT c43745KkT6 = new C43745KkT(c25859CHf, 49);
                HT6 ht6 = new HT6(c25859CHf, 45);
                C29101DnA c29101DnA = new C29101DnA(c25859CHf, 0);
                C25867CHn c25867CHn = C25867CHn.A00;
                Integer num2 = C0RG.A01;
                CK0 ck0 = CK0.A04;
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                D5S d5s = new D5S(C25879CHz.A00, C17700kr.A00);
                AbstractC22357AkI.A1R(c25867CHn, 6, num2);
                C22606AoP c22606AoP = new C22606AoP();
                C22606AoP.A09(c25867CHn, c22606AoP, true);
                c22606AoP.A01 = null;
                c22606AoP.A0F = num2;
                c22606AoP.A0A = null;
                c22606AoP.A0T = false;
                c22606AoP.A0K = null;
                C22606AoP.A0B(c22606AoP, ck0, linkedHashMapA10, linkedHashMapA102);
                c22606AoP.A07 = null;
                c22606AoP.A0D = d5s;
                c22606AoP.A05 = null;
                c22606AoP.A06 = null;
                c22606AoP.A09 = null;
                c22606AoP.A0Y = false;
                c22606AoP.A0C = null;
                c22606AoP.A03 = null;
                c22606AoP.A04 = null;
                C22606AoP.A0A(c22606AoP);
                C18O.A1M(contextA08, 1, abstractC63382trA14);
                C27963DGl c27963DGl = new C27963DGl();
                c27963DGl.A00 = contextA08;
                c27963DGl.A02 = anonymousClass473;
                c27963DGl.A01 = interfaceC30131E9r;
                c27963DGl.A06 = abstractC63382trA14;
                c27963DGl.A08 = c43745KkT;
                c27963DGl.A07 = c43745KkT2;
                c27963DGl.A0A = c43745KkT3;
                c27963DGl.A0C = c43745KkT4;
                c27963DGl.A0B = c43745KkT5;
                c27963DGl.A0D = c43745KkT6;
                c27963DGl.A0E = ht6;
                c27963DGl.A09 = c29101DnA;
                c27963DGl.A05 = c27479Cvo;
                c27963DGl.A0J = z2;
                c27963DGl.A0G = z3;
                c27963DGl.A0I = z4;
                c27963DGl.A0K = z5;
                c27963DGl.A0F = z7;
                c27963DGl.A04 = metaAILoggingParams;
                c27963DGl.A0L = z6;
                c27963DGl.A0H = false;
                c27963DGl.A03 = c22606AoP;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27963DGl;
            case 2:
                function1A01 = C28545DcZ.A01((AbstractC37438Hqe) this.A00);
                c27762D2x = new C27762D2x(CI4.A00, CIG.A00);
                c25875CHv = new C25875CHv(c27762D2x);
                function1A01.invoke(c25875CHv);
                return C0Es.A00;
            case 3:
                c26217CYz = ((VoiceCardBotTranscriptionComponentV3) this.A00).A01;
                if (c26217CYz == null) {
                    z = (!c26217CYz.A01 || (str = c26217CYz.A00) == null || str.length() == 0) ? false : true;
                }
                return Boolean.valueOf(z);
            case 4:
                function0 = ((IRK) this.A00).A03.A0O;
                function0.invoke();
                return C0Es.A00;
            case 5:
                C1075453g c1075453g = (C1075453g) this.A00;
                C24750yX.A0G(c1075453g, 1);
                C23211Az3 c23211Az3 = new C23211Az3();
                c23211Az3.A00 = c1075453g;
                obj2 = c23211Az3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                obj = obj2;
                return obj;
            case 6:
                C23154Ay6 c23154Ay6 = ((IRK) this.A00).A03;
                CJF cjf = CJF.A02;
                long j = C23154Ay6.A0k;
                AbstractC42681u7.A02(null, null, new C36497HVq(cjf, c23154Ay6, (InterfaceC09350Kg) null, 38), ViewModelKt.getViewModelScope(c23154Ay6), 3);
                return C0Es.A00;
            case 7:
                return ((IRK) this.A00).A03.A0G;
            case 8:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 9:
                function0 = AbstractC22355AkG.A0l(((C25871CHr) ((C38529IOw) this.A00).A00).A00).A0O;
                function0.invoke();
                return C0Es.A00;
            case 10:
                C38529IOw c38529IOw = (C38529IOw) this.A00;
                c38529IOw.A00.A00(c38529IOw.A01);
                return C0Es.A00;
            case 11:
                C38529IOw c38529IOw2 = (C38529IOw) this.A00;
                c38529IOw2.A00.A01(c38529IOw2.A02);
                return C0Es.A00;
            case 12:
                C25859CHf c25859CHf2 = ((C25871CHr) ((C38529IOw) this.A00).A00).A00;
                c25859CHf2.A0D();
                FragmentActivity activity = c25859CHf2.getActivity();
                if (activity != null && (c0x0BH4 = activity.BH4()) != null) {
                    c0x0BH4.A0v();
                }
                function1A01 = C28545DcZ.A01(c25859CHf2);
                CIE cie = new CIE();
                cie.A00 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c27762D2x = new C27762D2x(CI0.A00, cie);
                c25875CHv = new C25875CHv(c27762D2x);
                function1A01.invoke(c25875CHv);
                return C0Es.A00;
            case 13:
                function0 = ((INW) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 14:
                function0 = ((INW) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 15:
                function0 = ((INW) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 16:
                function0 = ((INW) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 17:
                c26217CYz = ((INX) this.A00).A03;
                if (c26217CYz == null) {
                }
                return Boolean.valueOf(z);
            case 18:
                C37313HnJ c37313HnJ = ((IM7) this.A00).A00.A00;
                if (c37313HnJ != null) {
                    c37313HnJ.fullScroll(C2GQ.A01.A00(AbstractC93734aB.A0B(c37313HnJ)) == 0 ? 66 : 17);
                }
                return AbstractC22352AkD.A0K(new C43742KkQ(12));
            case 19:
                Object serializable = AbstractC22353AkE.A0E(this.A00).getSerializable("AI_AGENT_ENTRY_POINT");
                boolean z8 = serializable instanceof C2ON;
                obj = serializable;
                if (z8) {
                    return obj;
                }
                return null;
            case 20:
                FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment = (FbMetaAIVoiceNuxFragment) this.A00;
                Application application = (Application) AbstractC22361AkM.A04(fbMetaAIVoiceNuxFragment);
                CHG chg = MigBottomSheetDialogFragment.A00;
                FbUserSession fbUserSessionA05 = C273418w.A05(fbMetaAIVoiceNuxFragment.A01);
                C24750yX.A0G(fbUserSessionA05, 0);
                return new C42316K2v(application, AbstractC071909t.A00(C18N.A17("VOICE_NUX_TYPE", fbMetaAIVoiceNuxFragment.A07.getValue())), fbUserSessionA05, fbMetaAIVoiceNuxFragment.A03, new MetaAILoggingParams(EnumC40066Izg.MISC, null, "", null, null, null, null, null, null, null, null), EnumC39908Iwr.A0A, C0RG.A0C, "", null, false, false, false, false, true);
            case 21:
                Serializable serializable2 = AbstractC22353AkE.A0E(this.A00).getSerializable("VOICE_NUX_TYPE");
                C24750yX.A0K(serializable2, "null cannot be cast to non-null type com.meta.metaai.voicecard.nux.model.MetaAIVoiceNuxType");
                return serializable2;
            case 22:
            case 25:
            case 28:
                return this.A00;
            case 23:
            case 26:
            case 29:
                return AbstractC22353AkE.A0t(this.A00);
            case 24:
            case 27:
            case 30:
            default:
                return AbstractC22360AkL.A0I(this.A00);
            case 31:
                FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment2 = (FbMetaAIVoiceNuxFragment) this.A00;
                Application application2 = (Application) AbstractC22361AkM.A04(fbMetaAIVoiceNuxFragment2);
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                FbUserSession fbUserSessionA052 = C273418w.A05(fbMetaAIVoiceNuxFragment2.A01);
                C24750yX.A0G(fbUserSessionA052, 0);
                C0WF c0wf = ((C37465HrF) fbMetaAIVoiceNuxFragment2.A06.getValue()).A0C;
                C0WF c0wf2 = ((C23146Axx) fbMetaAIVoiceNuxFragment2.A09.getValue()).A0B;
                WeakReference weakReferenceA1C = AbstractC93734aB.A1C(fbMetaAIVoiceNuxFragment2);
                C2ON c2on = (C2ON) fbMetaAIVoiceNuxFragment2.A05.getValue();
                boolean z9 = fbMetaAIVoiceNuxFragment2.requireArguments().getBoolean("SKIP_PERMISSION_REQUEST");
                CKS cks = fbMetaAIVoiceNuxFragment2.A07.getValue() == CKE.A06 ? CKS.A07 : CKS.A04;
                AbstractC93764aE.A0k(1, application2, c0wf, c0wf2);
                C27962DGk c27962DGk = new C27962DGk();
                c27962DGk.A00 = application2;
                c27962DGk.A02 = fbUserSessionA052;
                c27962DGk.A05 = c0wf;
                c27962DGk.A06 = c0wf2;
                c27962DGk.A04 = weakReferenceA1C;
                c27962DGk.A01 = c2on;
                c27962DGk.A07 = z9;
                c27962DGk.A03 = cks;
                obj2 = c27962DGk;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                obj = obj2;
                return obj;
            case 32:
                FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment3 = (FbMetaAIVoiceNuxFragment) this.A00;
                Application application3 = (Application) AbstractC22361AkM.A04(fbMetaAIVoiceNuxFragment3);
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                FbUserSession fbUserSessionA053 = C273418w.A05(fbMetaAIVoiceNuxFragment3.A01);
                C24750yX.A0G(fbUserSessionA053, 0);
                C24750yX.A0G(application3, 1);
                C27954DGc c27954DGc = new C27954DGc();
                c27954DGc.A00 = application3;
                c27954DGc.A01 = fbUserSessionA053;
                obj2 = c27954DGc;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                obj = obj2;
                return obj;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C23146Axx c23146Axx = ((IOO) this.A00).A00;
                C23146Axx.A00(c23146Axx);
                try {
                    MediaPlayer mediaPlayer = c23146Axx.A01;
                    mediaPlayer.reset();
                    mediaPlayer.release();
                } catch (IllegalStateException unused) {
                }
                return C0Es.A00;
            case 34:
                C23146Axx c23146Axx2 = ((IOO) this.A00).A00;
                C0WC c0wc = c23146Axx2.A08;
                do {
                    value = c0wc.getValue();
                } while (!c0wc.AH4(value, AbstractC22360AkL.A0l(value)));
                if (AbstractC22359AkK.A1a(c0wc)) {
                    C23146Axx.A00(c23146Axx2);
                    if (AbstractC22359AkK.A1b(c23146Axx2.A0A)) {
                        C23146Axx.A01(c23146Axx2);
                    }
                } else {
                    C23146Axx.A00(c23146Axx2);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return Integer.valueOf(AbstractC42038JuL.A03((C479229a) this.A00, EnumC40033Iyx.A2O, null));
            case 36:
                Fragment fragment = (Fragment) this.A00;
                c37463HrAA0J2 = AbstractC40523JHq.A00(fragment).A0J();
                strA0L = AbstractC40523JHq.A00(fragment).A0L();
                strA0M = AbstractC40523JHq.A00(fragment).A0M();
                c37463HrAA0J2.A08(strA0L, strA0M, null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c37463HrAA0J = AbstractC40523JHq.A00((Fragment) this.A00).A0J();
                c37463HrAA0J.A03();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                AbstractC37438Hqe abstractC37438Hqe = (AbstractC37438Hqe) this.A00;
                Application applicationA07 = AbstractC22355AkG.A07(abstractC37438Hqe);
                C24750yX.A0C(applicationA07);
                return new C41715JmL(applicationA07, abstractC37438Hqe.requireContext(), ((C42775KKw) abstractC37438Hqe.A07()).A00.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                function1A01 = ((C42775KKw) ((AbstractC37438Hqe) this.A00).A07()).A01;
                c25875CHv = new C39594Irk(null);
                function1A01.invoke(c25875CHv);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c39652Isg = (C39652Isg) this.A00;
                num = C0RG.A00;
                C39652Isg.A04(c39652Isg, num);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C39652Isg c39652Isg2 = (C39652Isg) this.A00;
                C0X0 childFragmentManager = c39652Isg2.getChildFragmentManager();
                Map map = C08O.A03;
                childFragmentManager.A1O(AbstractC069208n.A01(C39419Ioj.class), 1);
                c39652Isg2.A0G(C42023Ju0.A00(null, c39652Isg2.A0E(), c39652Isg2.A0K().A08(), null, null, null, null, 16773119, 0L, false, false, false, false));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ((AbstractC39424Ioo) this.A00).A0I(null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c39652Isg = (C39652Isg) this.A00;
                num = C0RG.A01;
                C39652Isg.A04(c39652Isg, num);
                return C0Es.A00;
            case 44:
                C39652Isg c39652Isg3 = (C39652Isg) this.A00;
                c39652Isg3.A0K().A0A(((C40959JZo) c39652Isg3.A0K().A0D.getValue()).A04);
                return C0Es.A00;
            case 45:
                C39658Ism c39658Ism = (C39658Ism) this.A00;
                String strA05 = c39658Ism.A09().A05();
                if (strA05 != null) {
                    switch (strA05.hashCode()) {
                        case -1641379632:
                            i = 225;
                            if (strA05.equals(AbstractC36434HSp.A00(i))) {
                                c39658Ism.A0A();
                                break;
                            }
                            break;
                        case -1408769476:
                            i = 259;
                            if (strA05.equals(AbstractC36434HSp.A00(i))) {
                            }
                            break;
                        case -1071416520:
                            i2 = 92;
                            if (strA05.equals(AbstractC36434HSp.A00(i2))) {
                                C37463HrA c37463HrA = c39658Ism.A02;
                                if (c37463HrA != null) {
                                    c37463HrA.A06(c39658Ism.A09().A05());
                                    break;
                                }
                                C24750yX.A0O("feedbackViewModel");
                                throw C0RU.createAndThrow();
                            }
                            break;
                        case 1322647522:
                            i2 = 260;
                            if (strA05.equals(AbstractC36434HSp.A00(i2))) {
                            }
                            break;
                    }
                }
                return AnonymousClass001.A0K();
            case 46:
                C39658Ism c39658Ism2 = (C39658Ism) this.A00;
                c37463HrAA0J2 = c39658Ism2.A02;
                if (c37463HrAA0J2 != null) {
                    strA0L = C39658Ism.A00(c39658Ism2);
                    strA0M = C39658Ism.A01(c39658Ism2);
                    c37463HrAA0J2.A08(strA0L, strA0M, null);
                    return C0Es.A00;
                }
                C24750yX.A0O("feedbackViewModel");
                throw C0RU.createAndThrow();
            case 47:
                c37463HrAA0J = ((C39658Ism) this.A00).A02;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C39658Ism c39658Ism3 = (C39658Ism) this.A00;
                AbstractC41978Jt9.A06(null, c39658Ism3, c39658Ism3.A0G(), AbstractC36434HSp.A00(92), new C43982KoZ(c39658Ism3, 41));
                C39658Ism.A03(c39658Ism3);
                return C0Es.A00;
            case 49:
                C39658Ism.A02((C39658Ism) this.A00);
                return C0Es.A00;
        }
    }
}
