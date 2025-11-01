package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.aibot.memory.ManageAiMemoryBottomSheetFragment;
import com.facebook.messaging.aibot.memory.activity.ManageAiMemorySettingsActivity;
import com.facebook.messaging.aibot.memu.fragment.MemuSettingFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.ArZ */
/* loaded from: classes6.dex */
public final class C22782ArZ extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1012$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22782ArZ(Object obj, int i) {
        super(0);
        this.f1012$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C22782ArZ(obj, i));
    }

    public static C22782ArZ A01(Object obj, int i) {
        return new C22782ArZ(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0075  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        String str;
        Object value;
        BSU bsu;
        Object value2;
        BSU bsu2;
        Object value3;
        BSU bsu3;
        Object value4;
        BSU bsu4;
        CSB csb;
        boolean z;
        switch (this.f1012$t) {
            case 0:
            case 5:
            case 9:
            case 30:
            case 34:
                return AbstractC22353AkE.A0t(this.A00);
            case 1:
            case 6:
            case 10:
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            default:
                return AbstractC22360AkL.A0I(this.A00);
            case 2:
                return AbstractC22353AkE.A0E(this.A00).getString(AbstractC165597oP.A00(625));
            case 3:
            case 8:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return AbstractC165627oS.A0L().A05((Fragment) this.A00);
            case 4:
            case 29:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return this.A00;
            case 7:
                return AbstractC22356AkH.A0j(AbstractC22353AkE.A0E(this.A00), AbstractC165597oP.A00(626));
            case 11:
                return AbstractC22356AkH.A0j(AbstractC22353AkE.A0E(this.A00), "extra_thread_id");
            case 12:
                return ((Fragment) this.A00).requireParentFragment();
            case 13:
                ((ViewGroup) this.A00).removeAllViews();
                return C0Es.A00;
            case 14:
                return AbstractC22353AkE.A0q(((C196359Ne) this.A00).A01);
            case 15:
                C196359Ne c196359Ne = (C196359Ne) this.A00;
                if (!c196359Ne.A00) {
                    z = c196359Ne.A02 ? false : true;
                }
                return Boolean.valueOf(z);
            case 16:
                C28432DaP c28432DaP = (C28432DaP) this.A00;
                Context context = c28432DaP.A00;
                FbUserSession fbUserSession = c28432DaP.A01;
                CSB csb2 = new CSB();
                csb2.A00 = context;
                csb2.A01 = fbUserSession;
                csb = csb2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return csb;
            case 17:
            case 18:
                AbstractC22358AkJ.A0H().post(new RunnableC28575Dd3((C28439Dac) this.A00));
                return C0Es.A00;
            case 19:
                C25112Bqf c25112Bqf = (C25112Bqf) this.A00;
                GradientDrawable gradientDrawable = new GradientDrawable();
                boolean z2 = c25112Bqf.A08;
                MigColorScheme migColorScheme = c25112Bqf.A06;
                gradientDrawable.setColor(z2 ? migColorScheme.BCJ() : migColorScheme.Abd());
                gradientDrawable.setCornerRadius(90.0f);
                return gradientDrawable;
            case 20:
            case 21:
            case 22:
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case 23:
            case 24:
            case 25:
                Context context2 = (Context) this.A00;
                C24750yX.A0K(context2, C18M.A00(2));
                Activity activity = (Activity) context2;
                activity.setResult(4918);
                activity.finish();
                return C0Es.A00;
            case 26:
                return ((ComponentActivity) this.A00).getViewModelStore();
            case 27:
                AbstractC272018e.A05(82469);
                FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) this.A00;
                Application application = fbFragmentActivity.getApplication();
                if (application == null) {
                    application = AbstractC22360AkL.A0C();
                }
                return C27676Czl.A00(application, fbFragmentActivity.A2g(), EnumC25885CIf.A03);
            case 28:
                ManageAiMemoryBottomSheetFragment manageAiMemoryBottomSheetFragment = (ManageAiMemoryBottomSheetFragment) this.A00;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                manageAiMemoryBottomSheetFragment.A02 = false;
                manageAiMemoryBottomSheetFragment.A0z();
                C273418w.A0G(manageAiMemoryBottomSheetFragment.A06);
                AbstractC22363AkO.A1I(C18O.A0A(AbstractC22354AkF.A04(manageAiMemoryBottomSheetFragment.fbUserSession, 0), "memory_updated_bottomsheet_view_all_clicked"), C24750yX.areEqual(((BSU) C23137Axo.A00(manageAiMemoryBottomSheetFragment.A07)).A01, C34781ei.A0E(manageAiMemoryBottomSheetFragment.fbUserSession)));
                String str2 = ((BSU) C23137Axo.A00(manageAiMemoryBottomSheetFragment.A07)).A01;
                if (str2 != null) {
                    Context contextRequireContext = manageAiMemoryBottomSheetFragment.requireContext();
                    C24750yX.A0I(contextRequireContext, str2);
                    C06I c06iA0q = AbstractC22359AkK.A0q();
                    Intent intentA0E = C18N.A0E(contextRequireContext, ManageAiMemorySettingsActivity.class);
                    intentA0E.putExtra("THREAD_ID", str2);
                    AbstractC22354AkF.A10(contextRequireContext, intentA0E, c06iA0q);
                }
                return C0Es.A00;
            case 32:
                AbstractC272018e.A05(147672);
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A00;
                C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                FbUserSession fbUserSession2 = baseMigBottomSheetDialogFragment.fbUserSession;
                Integer num = C0RG.A01;
                C18P.A1I(fbUserSession2, num);
                DGV dgv = new DGV();
                dgv.A00 = fbUserSession2;
                dgv.A01 = num;
                csb = dgv;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return csb;
            case 36:
                C0WC c0wc = ((C23137Axo) ((C6Z) this.A00).A05.getValue()).A02;
                BSU bsu5 = (BSU) c0wc.getValue();
                int size = bsu5.A05.size();
                List list = bsu5.A04;
                if (size != list.size()) {
                    Set setA0x = AbstractC12100Xa.A0x(list);
                    do {
                        value4 = c0wc.getValue();
                        bsu4 = (BSU) value4;
                    } while (!c0wc.AH4(value4, BSU.A00(bsu4, bsu4.A00, bsu4.A01, setA0x, bsu4.A06)));
                } else {
                    do {
                        value3 = c0wc.getValue();
                        bsu3 = (BSU) value3;
                    } while (!c0wc.AH4(value3, BSU.A00(bsu3, bsu3.A00, bsu3.A01, C18170lm.A00, bsu3.A06)));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C0WC c0wc2 = ((C23137Axo) ((C6Z) this.A00).A05.getValue()).A02;
                do {
                    value2 = c0wc2.getValue();
                    bsu2 = (BSU) value2;
                } while (!c0wc2.AH4(value2, BSU.A00(bsu2, bsu2.A00, bsu2.A01, C18170lm.A00, true)));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C6Z c6z = (C6Z) this.A00;
                C0K4 c0k4 = c6z.A05;
                if (!((BSU) C23137Axo.A00(c0k4)).A06) {
                    InterfaceC875145m interfaceC875145m = c6z.A02;
                    str = "contentViewManager";
                    if (interfaceC875145m != null) {
                        if (interfaceC875145m.Baj()) {
                            InterfaceC875145m interfaceC875145m2 = c6z.A02;
                            if (interfaceC875145m2 != null) {
                                interfaceC875145m2.Coh("ManageAiMemoryFragmentContentTag");
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C0WC c0wc3 = ((C23137Axo) c0k4.getValue()).A02;
                do {
                    value = c0wc3.getValue();
                    bsu = (BSU) value;
                } while (!c0wc3.AH4(value, BSU.A00(bsu, bsu.A00, bsu.A01, C18170lm.A00, false)));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AbstractC272018e.A05(147672);
                FbUserSession fbUserSession3 = ((C6Z) this.A00).A01;
                if (fbUserSession3 == null) {
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                Integer num2 = C0RG.A00;
                C24750yX.A0G(num2, 2);
                DGV dgv2 = new DGV();
                dgv2.A00 = fbUserSession3;
                dgv2.A01 = num2;
                csb = dgv2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return csb;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case 46:
                return AbstractC22359AkK.A0G(this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AbstractC272018e.A05(147674);
                MemuSettingFragment memuSettingFragment = (MemuSettingFragment) this.A00;
                Application application2 = (Application) AbstractC22361AkM.A04(memuSettingFragment);
                FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(memuSettingFragment.A07);
                String strA0e = C18O.A0e();
                C18Q.A0W(application2, fbUserSessionA0C, strA0e);
                C23165AyH c23165AyH = new C23165AyH(application2);
                c23165AyH.A00 = application2;
                c23165AyH.A01 = fbUserSessionA0C;
                c23165AyH.A02 = strA0e;
                csb = c23165AyH;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return csb;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new DDF(this.A00, 19);
            case 44:
                C25717C6o c25717C6o = (C25717C6o) this.A00;
                return AbstractC22361AkM.A0C(c25717C6o, c25717C6o.A01);
            case 45:
                C24750yX.A0G(AbstractC165617oR.A0i(((C25717C6o) this.A00).A02.getValue()), 0);
                C1BN.A0A();
                return Integer.valueOf(C18N.A08(C1CO.A08(), 36605546703101641L));
            case 47:
                return ((Fragment) this.A00).requireActivity().getDefaultViewModelProviderFactory();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C25717C6o c25717C6o2 = (C25717C6o) this.A00;
                Context contextRequireContext2 = c25717C6o2.requireContext();
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) c25717C6o2.A02.getValue();
                C24750yX.A0G(anonymousClass473, 0);
                AbstractC42014Jtp.A05(contextRequireContext2, anonymousClass473, new ImagineMEmuParams(EnumC56830SXs.A06, null, null, C0RG.A0N, null, ((C23098Ax4) c25717C6o2.A04.getValue()).A03, null, null, null, null, C17700kr.A00, null, false, true, false, false, true, true), new C28556Dck(c25717C6o2, 1));
                return C0Es.A00;
            case 49:
                C23098Ax4 c23098Ax4 = (C23098Ax4) this.A00;
                Context contextA08 = AbstractC22353AkE.A08(c23098Ax4.A00);
                FbUserSession fbUserSession4 = c23098Ax4.A01;
                C24750yX.A0G(fbUserSession4, 2);
                CSB csb3 = new CSB();
                csb3.A00 = contextA08;
                csb3.A01 = fbUserSession4;
                csb = csb3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return csb;
        }
    }
}
