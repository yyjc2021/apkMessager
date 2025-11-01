package p000X;

import android.app.Application;
import android.content.Context;
import android.media.AudioManager;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.profile.UgcProfileEducationalBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dwb */
/* loaded from: classes6.dex */
public final class C29682Dwb extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1512$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29682Dwb(Object obj, int i) {
        super(0);
        this.f1512$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C29682Dwb(obj, i));
    }

    public static C29682Dwb A01(Object obj, int i) {
        return new C29682Dwb(obj, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Application applicationA0C;
        Integer numValueOf;
        int iIntValue;
        Context applicationContext;
        C23169AyL c23169AyL;
        Application applicationA0C2;
        C0K4 c0k4;
        FbUserSession fbUserSessionA0C;
        switch (this.f1512$t) {
            case 0:
                AbstractC272018e.A05(82469);
                B5P b5p = (B5P) this.A00;
                FragmentActivity activity = b5p.getActivity();
                if (activity == null || (applicationA0C2 = activity.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = b5p.A06;
                fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, EnumC25885CIf.A02);
            case 1:
            case 4:
            case 9:
            case 13:
            case 16:
            case 27:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case 46:
                return AbstractC165627oS.A0L().A05((Fragment) this.A00);
            case 2:
            case 5:
            case 7:
            case 10:
            case 14:
            case 17:
            case 23:
            case 28:
            default:
                return AbstractC22359AkK.A0G(this.A00);
            case 3:
                AbstractC272018e.A05(82469);
                B5H b5h = (B5H) this.A00;
                FragmentActivity activity2 = b5h.getActivity();
                if (activity2 == null || (applicationA0C2 = activity2.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = b5h.A06;
                fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, EnumC25885CIf.A02);
            case 6:
                AbstractC272018e.A05(82469);
                B5I b5i = (B5I) this.A00;
                FragmentActivity activity3 = b5i.getActivity();
                if (activity3 == null || (applicationA0C2 = activity3.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = b5i.A06;
                fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, EnumC25885CIf.A02);
            case 8:
            case 25:
                AbstractC272018e.A05(82469);
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A00;
                FragmentActivity activity4 = baseMigBottomSheetDialogFragment.getActivity();
                if (activity4 == null || (applicationA0C2 = activity4.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                fbUserSessionA0C = baseMigBottomSheetDialogFragment.fbUserSession;
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, EnumC25885CIf.A02);
            case 11:
                AbstractC272018e.A05(82469);
                B5J b5j = (B5J) this.A00;
                FragmentActivity activity5 = b5j.getActivity();
                if (activity5 == null || (applicationA0C2 = activity5.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = b5j.A07;
                fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, EnumC25885CIf.A02);
            case 12:
            case 36:
                ((RecyclerView) this.A00).A19(null);
                return C0Es.A00;
            case 15:
                AbstractC272018e.A05(82469);
                B5Q b5q = (B5Q) this.A00;
                FragmentActivity activity6 = b5q.getActivity();
                if (activity6 == null || (applicationA0C2 = activity6.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = b5q.A07;
                fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, EnumC25885CIf.A02);
            case 18:
                AbstractC272018e.A05(82469);
                B5Z b5z = (B5Z) this.A00;
                FragmentActivity activity7 = b5z.getActivity();
                if (activity7 == null || (applicationA0C2 = activity7.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = b5z.A0O;
                fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, EnumC25885CIf.A02);
            case 19:
                ((L9S) this.A00).A0B("MSGR_TEMP_GENAI_IMAGE_");
                return C0Es.A00;
            case 20:
                C28420DaC c28420DaC = (C28420DaC) this.A00;
                Context applicationContext2 = c28420DaC.A00.getApplicationContext();
                C24750yX.A0K(applicationContext2, "null cannot be cast to non-null type android.app.Application");
                Application application = (Application) applicationContext2;
                ThreadKey threadKey = c28420DaC.A09;
                FbUserSession fbUserSession = c28420DaC.A04;
                C18Q.A0W(application, threadKey, fbUserSession);
                C23162AyE c23162AyE = new C23162AyE(application);
                c23162AyE.A00 = application;
                c23162AyE.A02 = threadKey;
                c23162AyE.A01 = fbUserSession;
                c23169AyL = c23162AyE;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23169AyL;
            case 21:
                return ((C28420DaC) this.A00).A03.getViewModelStore();
            case 22:
                C29037Dlz.A01(this.A00, AbstractC93754aD.A10(), 5);
                return C0Es.A00;
            case 24:
                AbstractC22352AkD.A1Q(this.A00);
                return C0Es.A00;
            case 26:
                return Boolean.valueOf(((C24665BjS) this.A00).A06);
            case 29:
                AbstractC272018e.A05(82469);
                B58 b58 = (B58) this.A00;
                FragmentActivity activity8 = b58.getActivity();
                if (activity8 == null || (applicationA0C2 = activity8.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = b58.A03;
                fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                return C27676Czl.A00(applicationA0C2, fbUserSessionA0C, EnumC25885CIf.A02);
            case 30:
                UgcProfileEducationalBottomSheetFragment ugcProfileEducationalBottomSheetFragment = (UgcProfileEducationalBottomSheetFragment) this.A00;
                C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                D9Z d9z = (D9Z) C273418w.A0D(ugcProfileEducationalBottomSheetFragment.A02);
                String str = ugcProfileEducationalBottomSheetFragment.A00;
                C56332fO c56332fOA02 = D9Z.A02(d9z);
                if (C0JZ.A00(c56332fOA02)) {
                    AbstractC22356AkH.A18(c56332fOA02, AbstractC22361AkM.A0k(c56332fOA02, "settings_profile_view_profile_button_clicked", str));
                }
                FbUserSession fbUserSession2 = ugcProfileEducationalBottomSheetFragment.fbUserSession;
                String str2 = ugcProfileEducationalBottomSheetFragment.A01;
                ugcProfileEducationalBottomSheetFragment.requireActivity();
                AbstractC26265Caa.A00(ugcProfileEducationalBottomSheetFragment.requireContext(), fbUserSession2, str2);
                return C0Es.A00;
            case 31:
                ((C0C) this.A00).A0A.A0I();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C4CP c4cp = (C4CP) this.A00;
                if (c4cp != null) {
                    c4cp.CfX(C0RG.A00);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C23341B4m c23341B4m = (C23341B4m) this.A00;
                FragmentActivity activity9 = c23341B4m.A0d.getActivity();
                if (!c23341B4m.isAdded() || activity9 == null) {
                    InterfaceC875145m interfaceC875145m = c23341B4m.A06;
                    if (interfaceC875145m != null) {
                        if (interfaceC875145m.Baj()) {
                            InterfaceC875145m interfaceC875145m2 = c23341B4m.A06;
                            if (interfaceC875145m2 != null) {
                                interfaceC875145m2.Coh(C23341B4m.__redex_internal_original_name);
                            }
                        } else {
                            C18960nH.A0E(C23341B4m.__redex_internal_original_name, "onClickBackOnSingleBot: fragment is not attached when nux dismissed");
                        }
                    }
                    C24750yX.A0O("contentViewManager");
                    throw C0RU.createAndThrow();
                }
                activity9.onBackPressed();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return this.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return AbstractC22353AkE.A0t(this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 49:
                return AbstractC22360AkL.A0I(this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C23341B4m c23341B4m2 = (C23341B4m) this.A00;
                Bundle bundle = c23341B4m2.mArguments;
                ThreadKey threadKey2 = (ThreadKey) AbstractC22359AkK.A0x(bundle != null ? bundle.getParcelable("ai_ugc_immersive_preview_bot_id") : null);
                FragmentActivity activity10 = c23341B4m2.getActivity();
                if (activity10 == null || (applicationA0C = activity10.getApplication()) == null) {
                    applicationA0C = AbstractC22360AkL.A0C();
                }
                FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(c23341B4m2.A0i);
                Context contextRequireContext = c23341B4m2.requireContext();
                EnumC28021Bz enumC28021BzA05 = C23341B4m.A05(c23341B4m2);
                FragmentActivity activity11 = c23341B4m2.getActivity();
                Integer numValueOf2 = null;
                AudioManager audioManager = (AudioManager) ((activity11 == null || (applicationContext = activity11.getApplicationContext()) == null) ? null : applicationContext.getSystemService("audio"));
                if (audioManager != null) {
                    numValueOf = Integer.valueOf(audioManager.getStreamMaxVolume(3));
                    numValueOf2 = Integer.valueOf(audioManager.getStreamVolume(3));
                } else {
                    numValueOf = null;
                }
                boolean z = false;
                if (numValueOf2 != null && numValueOf != null && (iIntValue = numValueOf.intValue()) > 0) {
                    int iIntValue2 = numValueOf2.intValue();
                    float f = iIntValue2 / iIntValue;
                    if (iIntValue2 <= 0 || f < 0.05f) {
                        z = true;
                    }
                }
                C18P.A1I(applicationA0C, fbUserSessionA0C2);
                C23169AyL c23169AyL2 = new C23169AyL(applicationA0C);
                c23169AyL2.A00 = applicationA0C;
                c23169AyL2.A02 = fbUserSessionA0C2;
                c23169AyL2.A01 = contextRequireContext;
                c23169AyL2.A04 = enumC28021BzA05;
                c23169AyL2.A03 = threadKey2;
                c23169AyL2.A05 = z;
                c23169AyL = c23169AyL2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23169AyL;
            case 44:
                Bundle bundleA0E = AbstractC22353AkE.A0E(this.A00);
                Object objA01 = AbstractC069908w.A01(bundleA0E, AiThreadIdentifier.class, "arg_thread_identifier");
                AbstractC26613Cgd.A00(bundleA0E, objA01, "arg_thread_identifier");
                return objA01;
            case 45:
                Bundle bundleA0E2 = AbstractC22353AkE.A0E(this.A00);
                String string = bundleA0E2.getString("arg_entry_point");
                AbstractC26613Cgd.A00(bundleA0E2, string, "arg_entry_point");
                return C2ON.valueOf(string);
            case 47:
                return ((Fragment) this.A00).requireParentFragment();
        }
    }
}
