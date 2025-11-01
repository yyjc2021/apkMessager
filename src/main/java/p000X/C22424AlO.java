package p000X;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.aibot.aistudiotab.plugins.tab.tabcontent.AiStudioTabContentImplementation;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiEntryPointEvent;
import com.facebook.messaging.navigation.home.drawer.model.AiHomeDrawerFolderKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.composer.text.event.TextFieldExpandEvent;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.Reference;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.AlO */
/* loaded from: classes6.dex */
public final class C22424AlO extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f900$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22424AlO(Object obj, int i) {
        super(0);
        this.f900$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C22424AlO(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:289:0x0325  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C146726t2 c146726t2;
        boolean z;
        Application applicationA0C;
        Application applicationA0C2;
        Application applicationA0C3;
        Application applicationA0C4;
        Function0 function0;
        String string;
        C0X0 c0x0BH4;
        switch (this.f900$t) {
            case 0:
                ((C4H5) this.A00).ARf(new WriteWithAiEntryPointEvent(C70z.A0A, "", "", 0, "".length(), true));
                return C0Es.A00;
            case 1:
                AbstractC167517se.A02(((C1512972b) this.A00).A05, TextFieldExpandEvent.A00);
                return C0Es.A00;
            case 2:
                C71A c71a = (C71A) this.A00;
                C146716t1 c146716t1 = c71a.A04;
                if (c146716t1 == null || (c146726t2 = c71a.A03) == null) {
                    return null;
                }
                Context contextA08 = AbstractC22353AkE.A08(c71a.A02.A0C);
                C146356sR c146356sR = c71a.A06;
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                if (c146726t2.A01) {
                    C146726t2.A00(new AnonymousClass723(c146726t2.A00, c146356sR), AnonymousClass724.A05, linkedHashMapA10, 2132035570);
                }
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                if (mobileConfigUnsafeContext.Ac4(36322589961899148L) || mobileConfigUnsafeContext.Ac4(36322976508956234L)) {
                    AnonymousClass728 anonymousClass728 = new AnonymousClass728(c146356sR);
                    C146726t2.A00(anonymousClass728, AnonymousClass724.A02, linkedHashMapA10, 2132031836);
                    C146726t2.A00(anonymousClass728, AnonymousClass724.A03, linkedHashMapA10, 2132031837);
                    C146726t2.A00(anonymousClass728, AnonymousClass724.A04, linkedHashMapA10, 2132031838);
                }
                return new C72A(contextA08, c146716t1, linkedHashMapA10);
            case 3:
                ((View) this.A00).setBackground(null);
                return C0Es.A00;
            case 4:
                Bundle bundle = ((Fragment) this.A00).mArguments;
                if (bundle != null) {
                    return bundle.getParcelable("on_thread_open_load_preview_metadata");
                }
                return null;
            case 5:
                C9OS c9os = (C9OS) this.A00;
                FbUserSession fbUserSession = c9os.A04;
                Uri uri = c9os.A02;
                C272118f.A01(67762);
                boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72341104829274636L);
                if (uri == null || !zA1X) {
                    z = false;
                } else {
                    List listA01 = D1F.A01(uri);
                    if (!listA01.isEmpty()) {
                        String str = ((AISearchSource) listA01.get(0)).A01;
                        z = true;
                        if (str == null) {
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 6:
            case 18:
            case 23:
            case 29:
                return this.A00;
            case 7:
            case 19:
            case 24:
            case 30:
                return AbstractC22353AkE.A0t(this.A00);
            case 8:
            case 20:
            case 25:
            case 31:
            default:
                return AbstractC22360AkL.A0I(this.A00);
            case 9:
                AbstractC272018e.A05(147650);
                C27848D9r c27848D9r = (C27848D9r) AbstractC272018e.A05(82520);
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A00;
                FbUserSession fbUserSession2 = baseMigBottomSheetDialogFragment.fbUserSession;
                long j = baseMigBottomSheetDialogFragment.requireArguments().getLong("thread_key_id");
                String string2 = baseMigBottomSheetDialogFragment.requireArguments().getString("product_type");
                if (string2 != null) {
                    return new C27975DGx(fbUserSession2, c27848D9r, string2, j);
                }
                throw AnonymousClass001.A0O();
            case 10:
                ((C27641CzB) AbstractC272018e.A05(82525)).A01((Context) this.A00, "AI_STUDIO_ENGAGEMENT_NUX_CONSENT");
                return C0Es.A00;
            case 11:
                ((AiStudioTabContentImplementation) this.A00).A07.Cg4(EnumC34711eb.A0A);
                return C0Es.A00;
            case 12:
                C27847D9o c27847D9o = (C27847D9o) this.A00;
                return new C41241rD((C41221rB) C1Y5.A00("com_facebook_messaging_navigation_plugins_interfaces_threadviewlauncher_ThreadViewLauncherSpec", "All", new Object[]{c27847D9o.A00, c27847D9o.A01}));
            case 13:
                return AbstractC29061Hl.A06(((C07) this.A00).A02, 82613);
            case 14:
                return Integer.valueOf(((C25225Bsc) this.A00).A0A.AbE());
            case 15:
                C25194Brz c25194Brz = (C25194Brz) this.A00;
                BRN brn = c25194Brz.A06;
                if (brn.A04 && !brn.A05) {
                    function0 = c25194Brz.A09;
                    function0.invoke();
                }
                return C0Es.A00;
            case 16:
                C24716BkH c24716BkH = (C24716BkH) this.A00;
                BTG btg = c24716BkH.A02;
                if (btg.A01 && !btg.A02) {
                    function0 = c24716BkH.A07;
                    function0.invoke();
                }
                return C0Es.A00;
            case 17:
            case 22:
            case 28:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return AbstractC165627oS.A0L().A05((Fragment) this.A00);
            case 21:
                AbstractC272018e.A05(82526);
                B5O b5o = (B5O) this.A00;
                FragmentActivity activity = b5o.getActivity();
                if (activity == null || (applicationA0C = activity.getApplication()) == null) {
                    applicationA0C = AbstractC22360AkL.A0C();
                }
                return C27675Czk.A00(applicationA0C, AbstractC165607oQ.A0C(b5o.A06), null);
            case 26:
                B5K b5k = (B5K) this.A00;
                ((C23099Ax6) b5k.A07.getValue()).A02(b5k.getViewLifecycleOwner());
                return C0Es.A00;
            case 27:
                AbstractC272018e.A05(82526);
                B5K b5k2 = (B5K) this.A00;
                FragmentActivity activity2 = b5k2.getActivity();
                if (activity2 == null || (applicationA0C2 = activity2.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                return C27675Czk.A00(applicationA0C2, AbstractC165607oQ.A0C(b5k2.A06), AbstractC165627oS.A0o(b5k2.A03));
            case 32:
                B5E b5e = (B5E) this.A00;
                Bundle bundle2 = b5e.mArguments;
                if (bundle2 != null && (string = bundle2.getString("UgcAiBotPickerSeeAllFragment.section_id")) != null) {
                    ((C23085Awq) b5e.A05.getValue()).A00(b5e.getViewLifecycleOwner(), string);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AbstractC272018e.A05(82526);
                B5E b5e2 = (B5E) this.A00;
                FragmentActivity activity3 = b5e2.getActivity();
                if (activity3 == null || (applicationA0C3 = activity3.getApplication()) == null) {
                    applicationA0C3 = AbstractC22360AkL.A0C();
                }
                return C27675Czk.A00(applicationA0C3, AbstractC165607oQ.A0C(b5e2.A04), null);
            case 34:
                ((RecyclerView) this.A00).A19(null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                B4J b4j = (B4J) ((Reference) this.A00).get();
                if (b4j != null) {
                    if (b4j instanceof C09) {
                        C09 c09 = (C09) b4j;
                        ((GRh) C272118f.A01(101295)).A02(AbstractC165607oQ.A0C(c09.A02), new AiHomeDrawerFolderKey(EnumC28011By.A08), false);
                        C2ON c2onA1X = c09.A1X();
                        C2ON c2on = C2ON.A0d;
                        C4CP c4cp = c09.A00;
                        if (c2onA1X == c2on) {
                            if (c4cp != null) {
                                c4cp.AGS(EnumC680738j.MENU_TAB);
                            }
                        } else if (c4cp != null) {
                            c4cp.CfX(C0RG.A00);
                        }
                    } else {
                        FragmentActivity activity4 = b4j.getActivity();
                        if (activity4 == null || (c0x0BH4 = activity4.BH4()) == null || c0x0BH4.A0T() != 0) {
                            InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(b4j.mView);
                            if (interfaceC875145mA00.Baj()) {
                                interfaceC875145mA00.Coh(B4J.__redex_internal_original_name);
                            }
                        } else {
                            FragmentActivity activity5 = b4j.getActivity();
                            if (activity5 != null) {
                                activity5.finish();
                            }
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case 49:
                return AbstractC22359AkK.A0G(this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                AbstractC272018e.A05(82469);
                B5C b5c = (B5C) this.A00;
                FragmentActivity activity6 = b5c.getActivity();
                if (activity6 == null || (applicationA0C4 = activity6.getApplication()) == null) {
                    applicationA0C4 = AbstractC22360AkL.A0C();
                }
                return C27676Czl.A00(applicationA0C4, AbstractC165607oQ.A0C(b5c.A03), EnumC25885CIf.A03);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                String string3 = AbstractC22353AkE.A0E(this.A00).getString("persona_id");
                if (string3 == null) {
                    throw AnonymousClass001.A0O();
                }
                return string3;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                String string4 = AbstractC22353AkE.A0E(this.A00).getString("profile_fbid");
                if (string4 == null) {
                    throw AnonymousClass001.A0O();
                }
                return string4;
            case 44:
                C23354B5a c23354B5a = (C23354B5a) this.A00;
                DA3 da3A0X = AbstractC22358AkJ.A0X(c23354B5a.A02);
                C0K4 c0k4 = c23354B5a.A04;
                c0k4.getValue();
                C0K4 c0k42 = c23354B5a.A05;
                String strA0w = AbstractC22356AkH.A0w(c0k42.getValue());
                C56332fO c56332fOA01 = DA3.A01(da3A0X);
                if (C0JZ.A00(c56332fOA01)) {
                    AbstractC22352AkD.A1B(c56332fOA01, "settings_content_view_drafts_button_clicked");
                    AbstractC22356AkH.A18(c56332fOA01, AbstractC18180ln.A0g(strA0w));
                }
                Context contextRequireContext = c23354B5a.requireContext();
                c23354B5a.requireActivity();
                AbstractC26249CaK.A00(contextRequireContext, AbstractC165607oQ.A0C(c0k4), (String) c0k42.getValue(), (String) c23354B5a.A06.getValue(), null);
                return C0Es.A00;
            case 45:
                return AbstractC12100Xa.A0g(((C25195Bs0) this.A00).A07);
            case 46:
                return ((C25195Bs0) this.A00).A04;
            case 47:
                return ((C25195Bs0) this.A00).A06;
        }
    }
}
