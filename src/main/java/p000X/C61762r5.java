package p000X;

import android.content.Context;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2r5 */
/* loaded from: classes2.dex */
public final class C61762r5 extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f107$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61762r5(Object obj, int i) {
        super(0);
        this.f107$t = i;
        this.A00 = obj;
    }

    @NeverInline
    public static C28051Cd A00(C61762r5 c61762r5) {
        return ((C28991He) c61762r5.A00).A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00c3 A[RETURN] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C4JC c4jcA00;
        String str;
        Integer num;
        Pattern patternCompile;
        InterfaceC89164Ds hv1;
        boolean z;
        Integer num2;
        Pattern patternCompile2;
        HV1 hv12;
        int i;
        InterfaceC88924Cq interfaceC88924CqA08;
        long j;
        Context context;
        C37391jR c37391jR;
        Object parentFile;
        switch (this.f107$t) {
            case 0:
                C32101Ya c32101Ya = (C32101Ya) this.A00;
                Object obj = c32101Ya.A04.get();
                C24750yX.A0C(obj);
                C4DV c4dv = c32101Ya.A03;
                InterfaceC12540aG interfaceC12540aG = c32101Ya.A01;
                return new C110935If(c32101Ya.A00, interfaceC12540aG, c32101Ya.A02, (InterfaceC162717jF) obj, c4dv);
            case 1:
                ((C32101Ya) this.A00).A05.get();
                return null;
            case 2:
                ((C32101Ya) this.A00).A07.get();
                C24750yX.A0C(C17980lP.A00);
                throw AnonymousClass001.A0R("getLightSharedPreferencesFactory");
            case 3:
                parentFile = ((C49632Go) this.A00).A00;
                if (parentFile == null) {
                    throw AnonymousClass001.A0P("Trying to access the LayoutCache from outside a layout call");
                }
                return parentFile;
            case 4:
                interfaceC88924CqA08 = C1CO.A08();
                j = 36324750330582902L;
                return Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC88924CqA08).Ac4(j));
            case 5:
                Context context2 = ((C37391jR) this.A00).A00;
                parentFile = context2.getDatabasePath("ignore").getParentFile();
                if (parentFile == null) {
                    return AnonymousClass001.A0F(C28891Gs.A00(context2), AbstractC93724aA.A00(329));
                }
                return parentFile;
            case 6:
                context = ((C36651i7) this.A00).A00;
                c37391jR = C37391jR.A02;
                if (c37391jR == null) {
                    return c37391jR;
                }
                Context applicationContext = context.getApplicationContext();
                C24750yX.A0C(applicationContext);
                C37391jR c37391jR2 = new C37391jR(applicationContext);
                C37391jR.A02 = c37391jR2;
                return c37391jR2;
            case 7:
                ((C37381jQ) this.A00).A01.A00.get();
                C24750yX.A0G(C0RG.A01, 0);
                return AbstractC272018e.A05(16419);
            case 8:
                context = ((C37381jQ) this.A00).A00;
                C24750yX.A0G(context, 0);
                c37391jR = C37391jR.A02;
                if (c37391jR == null) {
                }
                break;
            case 9:
                return ((C37621jq) ((C32411Zu) ((C37381jQ) this.A00).A01.A00.get()).A01.A00.get()).A01("db_provider_internals", "v1", "user_scope");
            case 10:
                interfaceC88924CqA08 = (C1Ed) ((C29081Hn) this.A00).A00.A00.get();
                j = 18298845605731200L;
                return Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC88924CqA08).Ac4(j));
            case 11:
                interfaceC88924CqA08 = (C1Ed) ((C29081Hn) this.A00).A00.A00.get();
                j = 18298845605665663L;
                return Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC88924CqA08).Ac4(j));
            case 12:
                interfaceC88924CqA08 = (C1Ed) ((C29081Hn) this.A00).A00.A00.get();
                j = 18298845605600126L;
                return Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC88924CqA08).Ac4(j));
            case 13:
                interfaceC88924CqA08 = (C1Ed) ((C29081Hn) this.A00).A00.A00.get();
                j = 18298845605796737L;
                return Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC88924CqA08).Ac4(j));
            case 14:
                interfaceC88924CqA08 = (C1Ed) ((C29081Hn) this.A00).A00.A00.get();
                j = 18298845605206909L;
                return Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC88924CqA08).Ac4(j));
            case 15:
                return ((C29181Hz) this.A00).A00.A00();
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            default:
                return ((Function0) this.A00).invoke();
            case 22:
                num = C0RG.A00;
                patternCompile = Pattern.compile("(?<=[\\s_~'\"(]|^)(\\*)(\\S(?:.*?\\S)??)(\\*)(?=[\\s_~,.;:!?'\")]|$)");
                C24750yX.A0C(patternCompile);
                hv1 = C54302bU.A00;
                z = true;
                return new C54312bV(C54312bV.A07, hv1, num, patternCompile, z, z, z);
            case 23:
                Integer num3 = C0RG.A01;
                Pattern patternCompile3 = Pattern.compile("(^ *[*-]\\s.*$)", 8);
                C24750yX.A0C(patternCompile3);
                return new C54312bV(new C64572wD(0), new HV1(this.A00, 0), num3, patternCompile3, true, false, true);
            case 24:
                C54212bL c54212bL = (C54212bL) this.A00;
                return AbstractC12100Xa.A0e((Iterable) c54212bL.A0H.getValue(), (Collection) c54212bL.A08.getValue());
            case 25:
                num = C0RG.A0Y;
                patternCompile = Pattern.compile("(?<=[\\s*~'\"(]|^)(_)(\\S(?:.*?\\S)??)(_)(?=[\\s*~,.;:!?'\")]|$)");
                C24750yX.A0C(patternCompile);
                hv1 = C54352bZ.A00;
                z = true;
                return new C54312bV(C54312bV.A07, hv1, num, patternCompile, z, z, z);
            case 26:
                Integer num4 = C0RG.A04;
                Pattern patternCompile4 = Pattern.compile("\\[([^]]+?)]\\(([^)]+)\\)");
                C24750yX.A0C(patternCompile4);
                return new C54312bV(new C64572wD(1), new HV1(this.A00, 1), num4, patternCompile4, true, false, true);
            case 27:
                C54212bL c54212bL2 = (C54212bL) this.A00;
                if (c54212bL2.A03 == null) {
                    return null;
                }
                num2 = C0RG.A0N;
                patternCompile2 = Pattern.compile("(^ *([1-9][0-9]?)\\.\\s.*$)", 8);
                C24750yX.A0C(patternCompile2);
                hv12 = new HV1(c54212bL2, 2);
                i = 3;
                return new C54312bV(new C64572wD(i), hv12, num2, patternCompile2, true, false, true);
            case 28:
                num2 = C0RG.A0C;
                patternCompile2 = Pattern.compile("(^([1-9][0-9]?)\\.\\s.*$)", 8);
                C24750yX.A0C(patternCompile2);
                hv12 = new HV1(this.A00, 3);
                i = 4;
                return new C54312bV(new C64572wD(i), hv12, num2, patternCompile2, true, false, true);
            case 29:
                num = C0RG.A04;
                patternCompile = Pattern.compile("https?://(?:[-\\w]+\\.)+[a-zA-Z]{2,}(?:/\\S*)?");
                C24750yX.A0C(patternCompile);
                hv1 = new HV1(this.A00, 4);
                z = false;
                return new C54312bV(C54312bV.A07, hv1, num, patternCompile, z, z, z);
            case 30:
                num = C0RG.A0j;
                patternCompile = Pattern.compile("(?<=[\\s*_'\"(]|^)(~)(\\S(?:.*?\\S)??)(~)(?=[\\s*_,.;:!?'\")]|$)");
                C24750yX.A0C(patternCompile);
                hv1 = C54372bb.A00;
                z = true;
                return new C54312bV(C54312bV.A07, hv1, num, patternCompile, z, z, z);
            case 31:
                c4jcA00 = A00(this);
                str = "allow_carrier_pings_on_wifi";
                C4JC c4jcA06 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA06);
                return c4jcA06;
            case 32:
                c4jcA00 = ((C28991He) this.A00).A00();
                str = "allow_zero_rating_on_wifi";
                C4JC c4jcA062 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA062);
                return c4jcA062;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c4jcA00 = A00(this);
                str = "autoflex_optin/";
                C4JC c4jcA0622 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA0622);
                return c4jcA0622;
            case 34:
                c4jcA00 = (C4JC) ((C28991He) this.A00).A03.getValue();
                str = "autoflex_optin_last_shown_time";
                C4JC c4jcA06222 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA06222);
                return c4jcA06222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c4jcA00 = A00(this);
                str = "banner_notifications_content_history";
                C4JC c4jcA062222 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA062222);
                return c4jcA062222;
            case 36:
                c4jcA00 = A00(this);
                str = "blurred_photo_contextual_message_education_impression";
                C4JC c4jcA0622222 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA0622222);
                return c4jcA0622222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c4jcA00 = A00(this);
                str = "carrier_notifications_entry_last_seen";
                C4JC c4jcA06222222 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA06222222);
                return c4jcA06222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c4jcA00 = A00(this);
                str = "carrier_signal_last_ping_times";
                C4JC c4jcA062222222 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA062222222);
                return c4jcA062222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c4jcA00 = A00(this);
                str = "carrier_signal_ping_url";
                C4JC c4jcA0622222222 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA0622222222);
                return c4jcA0622222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return ((C29051Hk) ((C28991He) this.A00).A00.A00.get()).A05((C28051Cd) C28991He.A15.getValue(), "clearable/", true);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c4jcA00 = A00(this);
                str = "code_pairs";
                C4JC c4jcA06222222222 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA06222222222);
                return c4jcA06222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c4jcA00 = A00(this);
                str = "data_purchase_pending_zbd";
                C4JC c4jcA062222222222 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA062222222222);
                return c4jcA062222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c4jcA00 = A00(this);
                str = "debug_bypass_zero_balance_cooldown";
                C4JC c4jcA0622222222222 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA0622222222222);
                return c4jcA0622222222222;
            case 44:
                c4jcA00 = A00(this);
                str = "debug_bypass_zero_optin_cooldown";
                C4JC c4jcA06222222222222 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA06222222222222);
                return c4jcA06222222222222;
            case 45:
                c4jcA00 = A00(this);
                str = "default_optin/";
                C4JC c4jcA062222222222222 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA062222222222222);
                return c4jcA062222222222222;
            case 46:
                c4jcA00 = ((C28991He) this.A00).A00();
                str = "dialogs/";
                C4JC c4jcA0622222222222222 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA0622222222222222);
                return c4jcA0622222222222222;
            case 47:
                c4jcA00 = A00(this);
                str = "dialtone_optin/";
                C4JC c4jcA06222222222222222 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA06222222222222222);
                return c4jcA06222222222222222;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c4jcA00 = ((C28991He) this.A00).A00();
                str = "dialtone_sticky_mode";
                C4JC c4jcA062222222222222222 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA062222222222222222);
                return c4jcA062222222222222222;
            case 49:
                c4jcA00 = ((C28991He) this.A00).A00();
                str = "easy_dogfooding";
                C4JC c4jcA0622222222222222222 = c4jcA00.A06(str);
                C24750yX.A0C(c4jcA0622222222222222222);
                return c4jcA0622222222222222222;
        }
    }
}
