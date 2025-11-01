package p000X;

import com.facebook.proxygen.LigerHttpResponseHandler;
import java.util.Map;

/* loaded from: classes9.dex */
public final class MJe extends Enum {
    public static final Map A00;
    public static final /* synthetic */ MJe[] A01;
    public static final MJe A02;
    public static final MJe A03;
    public static final MJe A04;
    public static final MJe A05;
    public static final MJe A06;
    public static final MJe A07;
    public static final MJe A08;
    public static final MJe A09;
    public static final MJe A0A;
    public static final MJe A0B;
    public static final MJe A0C;
    public static final MJe A0D;
    public static final MJe A0E;
    public static final MJe A0F;
    public static final MJe A0G;
    public static final MJe A0H;
    public static final MJe A0I;
    public static final MJe A0J;
    public static final MJe A0K;
    public static final MJe A0L;
    public static final MJe A0M;
    public static final MJe A0N;
    public static final MJe A0O;
    public static final MJe A0P;
    public static final MJe A0Q;
    public static final MJe A0R;
    public static final MJe A0S;
    public static final MJe A0T;
    public static final MJe A0U;
    public static final MJe A0V;
    public static final MJe A0W;
    public static final MJe A0X;
    public static final MJe A0Y;
    public static final MJe A0Z;
    public static final MJe A0a;
    public static final MJe A0b;
    public final String value;

    static {
        MJe mJeA00 = A00("IAB_PERFORMANCE_NAVIGATION", "iab_performance_navigation", 0);
        A0S = mJeA00;
        MJe mJeA002 = A00("IAB_WEBVIEW_END", "iab_webview_end", 1);
        A0b = mJeA002;
        MJe mJeA003 = A00("IAB_LAUNCH", "iab_launch", 2);
        A0K = mJeA003;
        MJe mJeA004 = A00("IAB_LANDING_PAGE_STARTED", "iab_landing_page_started", 3);
        A0I = mJeA004;
        MJe mJeA005 = A00("IAB_LANDING_PAGE_INTERACTIVE", "iab_landing_page_interactive", 4);
        A0H = mJeA005;
        MJe mJeA006 = A00("IAB_LANDING_PAGE_FINISHED", "iab_landing_page_finished", 5);
        A0G = mJeA006;
        MJe mJeA007 = A00("IAB_LANDING_PAGE_VIEW_ENDED", "iab_landing_page_view_ended", 6);
        A0J = mJeA007;
        MJe mJeA008 = A00("IAB_OPEN_EXTERNAL", "iab_open_external", 7);
        A0N = mJeA008;
        MJe mJeA009 = A00("IAB_COPY_LINK", "iab_copy_link", 8);
        A08 = mJeA009;
        MJe mJeA0010 = A00("IAB_OPEN_MENU", "iab_open_menu", 9);
        A0O = mJeA0010;
        MJe mJeA0011 = A00("IAB_SCREENSHOT_IMPRESSION", "iab_screenshot_impression", 10);
        A0X = mJeA0011;
        MJe mJeA0012 = A00("IAB_SHARE", "iab_share", 11);
        A0Y = mJeA0012;
        MJe mJeA0013 = A00("IAB_REPORT_START", "iab_report_start", 12);
        A0W = mJeA0013;
        MJe mJeA0014 = A00("IAB_REFRESH", "iab_refresh", 13);
        A0V = mJeA0014;
        MJe mJeA0015 = A00("IAB_FIRST_PAUSE", "iab_first_pause", 14);
        A0C = mJeA0015;
        MJe mJeA0016 = A00("IAB_PAUSE", "iab_pause", 15);
        A0Q = mJeA0016;
        MJe mJeA0017 = A00("IAB_ENTER_BACKGROUND", "iab_enter_background", 16);
        A0A = mJeA0017;
        MJe mJeA0018 = A00("IAB_DROP_PIXELS", "iab_drop_pixels", 17);
        A09 = mJeA0018;
        MJe mJeA0019 = A00("IAB_REACTIVATE_PIXELS", "iab_reactivate_pixels", 18);
        A0U = mJeA0019;
        MJe mJeA0020 = A00("IAB_OPEN_SECURE_INFO_POPUP", "iab_open_secure_info_popup", 19);
        A0P = mJeA0020;
        MJe mJeA0021 = A00("IAB_HISTORY", "iab_history", 20);
        A0D = mJeA0021;
        MJe mJeA0022 = A00("IAB_HISTORY_SAVE_URL", "iab_history_save_url", 21);
        A0E = mJeA0022;
        MJe mJeA0023 = A00("IAB_HISTORY_UX_INTERACTION", "iab_history_ux_interaction", 22);
        A0F = mJeA0023;
        MJe mJeA0024 = A00("IAB_VIEWABLE", "iab_viewable", 23);
        A0a = mJeA0024;
        MJe mJeA0025 = A00("IAB_NON_VIEWABLE", "iab_non_viewable", 24);
        A0M = mJeA0025;
        MJe mJeA0026 = A00("IAB_CHANGE_VIEW_MODE", "iab_change_view_mode", 25);
        A06 = mJeA0026;
        MJe mJeA0027 = A00("IAB_FIRST_CONTENTFUL_PAINT", "iab_first_contentful_paint", 26);
        A0B = mJeA0027;
        MJe mJeA0028 = A00("IAB_UNIFIED", "iab_unified", 27);
        A0Z = mJeA0028;
        MJe mJeA0029 = A00("IAB_BOOKMARK_CENSORED", "iab_bookmark_censored", 28);
        A05 = mJeA0029;
        MJe mJeA0030 = A00("IAB_CHECKOUT_START", "iab_checkout_start", 29);
        A07 = mJeA0030;
        MJe mJeA0031 = A00("IAB_APM_DETECTED", "iab_apm_detected", 30);
        A03 = mJeA0031;
        MJe mJeA0032 = A00("IAB_APM_SELECTED", "iab_apm_selected", 31);
        A04 = mJeA0032;
        MJe mJeA0033 = A00("IAB_LOGIN_FORM", "iab_login_form", 32);
        A0L = mJeA0033;
        MJe mJeA0034 = A00("IAB_PIXEL", "iab_pixel", 33);
        A0T = mJeA0034;
        MJe mJeA0035 = A00("IAB_PAYMENT_REQUEST", "iab_payment_request", 34);
        A0R = mJeA0035;
        MJe mJeA0036 = A00("EMPTY", LigerHttpResponseHandler.DEFAULT_REASON, 35);
        A02 = mJeA0036;
        MJe[] mJeArr = new MJe[36];
        System.arraycopy(new MJe[]{mJeA00, mJeA002, mJeA003, mJeA004, mJeA005, mJeA006, mJeA007, mJeA008, mJeA009, mJeA0010, mJeA0011, mJeA0012, mJeA0013, mJeA0014, mJeA0015, mJeA0016, mJeA0017, mJeA0018, mJeA0019, mJeA0020, mJeA0021, mJeA0022, mJeA0023, mJeA0024, mJeA0025, mJeA0026, mJeA0027}, 0, mJeArr, 0, 27);
        System.arraycopy(new MJe[]{mJeA0028, mJeA0029, mJeA0030, mJeA0031, mJeA0032, mJeA0033, mJeA0034, mJeA0035, mJeA0036}, 0, mJeArr, 27, 9);
        A01 = mJeArr;
        A00 = AnonymousClass001.A0w();
        for (MJe mJe : values()) {
            A00.put(mJe.value, mJe);
        }
    }

    public MJe(String str, int i, String str2) {
        super(str, i);
        this.value = str2;
    }

    public static MJe A00(String str, String str2, int i) {
        return new MJe(str, i, str2);
    }

    public static MJe valueOf(String str) {
        return (MJe) Enum.valueOf(MJe.class, str);
    }

    public static MJe[] values() {
        return (MJe[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("Type{");
        sbA0o.append("value='");
        sbA0o.append(this.value);
        sbA0o.append('\'');
        return AnonymousClass001.A0f(sbA0o);
    }
}
