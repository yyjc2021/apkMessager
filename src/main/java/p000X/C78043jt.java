package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.zero.cms.ZeroCmsUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.3jt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78043jt {
    public Map A00 = new HashMap();
    public final List A01 = new ArrayList();
    public final AbstractC90794Lp A02;
    public final C0M4 A03;
    public final C0M4 A04;

    public C78043jt(AbstractC90794Lp abstractC90794Lp, C0M4 c0m4, C0M4 c0m42) {
        this.A02 = abstractC90794Lp;
        this.A04 = c0m4;
        this.A03 = c0m42;
    }

    public static String A00(Integer num) {
        String str;
        switch (num.intValue()) {
            case 1:
                str = "TOGGLE_PAID_TO_FREE";
                break;
            case 2:
                str = "OPEN_UPSELL_SCREEN";
                break;
            case 3:
                str = "OPEN_CARRIER_PAGE";
                break;
            case 4:
                str = "OPEN_TOOLTIP_DIALOG";
                break;
            case 5:
                str = "OPEN_SWITCH_MODE_PAGE_EXPERIMENT";
                break;
            default:
                str = "TOGGLE_FREE_TO_PAID";
                break;
        }
        return str.toLowerCase(Locale.US);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r14v0 X.3jt) */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004a A[Catch: all -> 0x01b6, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0029, B:6:0x002b, B:7:0x0031, B:9:0x0036, B:10:0x003f, B:12:0x004a, B:13:0x004d, B:15:0x005b, B:16:0x005e, B:18:0x006b, B:21:0x0072, B:24:0x007d, B:27:0x0084, B:30:0x008f, B:33:0x0096, B:95:0x01b5, B:45:0x00c3, B:47:0x00cb, B:48:0x00cf, B:50:0x00d7, B:51:0x00db, B:53:0x00e3, B:55:0x00ec, B:56:0x00f0, B:58:0x00f8, B:60:0x0101, B:61:0x0105, B:63:0x010d, B:65:0x0119, B:67:0x0122, B:68:0x0126, B:70:0x012e, B:72:0x0134, B:73:0x0136, B:75:0x013a, B:76:0x015e, B:78:0x0164, B:79:0x0166, B:81:0x016c, B:87:0x019b, B:82:0x0174, B:83:0x018c, B:85:0x0195, B:86:0x0198, B:88:0x01a0, B:90:0x01a8, B:91:0x01ac), top: B:101:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005b A[Catch: all -> 0x01b6, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0029, B:6:0x002b, B:7:0x0031, B:9:0x0036, B:10:0x003f, B:12:0x004a, B:13:0x004d, B:15:0x005b, B:16:0x005e, B:18:0x006b, B:21:0x0072, B:24:0x007d, B:27:0x0084, B:30:0x008f, B:33:0x0096, B:95:0x01b5, B:45:0x00c3, B:47:0x00cb, B:48:0x00cf, B:50:0x00d7, B:51:0x00db, B:53:0x00e3, B:55:0x00ec, B:56:0x00f0, B:58:0x00f8, B:60:0x0101, B:61:0x0105, B:63:0x010d, B:65:0x0119, B:67:0x0122, B:68:0x0126, B:70:0x012e, B:72:0x0134, B:73:0x0136, B:75:0x013a, B:76:0x015e, B:78:0x0164, B:79:0x0166, B:81:0x016c, B:87:0x019b, B:82:0x0174, B:83:0x018c, B:85:0x0195, B:86:0x0198, B:88:0x01a0, B:90:0x01a8, B:91:0x01ac), top: B:101:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006b A[Catch: all -> 0x01b6, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0029, B:6:0x002b, B:7:0x0031, B:9:0x0036, B:10:0x003f, B:12:0x004a, B:13:0x004d, B:15:0x005b, B:16:0x005e, B:18:0x006b, B:21:0x0072, B:24:0x007d, B:27:0x0084, B:30:0x008f, B:33:0x0096, B:95:0x01b5, B:45:0x00c3, B:47:0x00cb, B:48:0x00cf, B:50:0x00d7, B:51:0x00db, B:53:0x00e3, B:55:0x00ec, B:56:0x00f0, B:58:0x00f8, B:60:0x0101, B:61:0x0105, B:63:0x010d, B:65:0x0119, B:67:0x0122, B:68:0x0126, B:70:0x012e, B:72:0x0134, B:73:0x0136, B:75:0x013a, B:76:0x015e, B:78:0x0164, B:79:0x0166, B:81:0x016c, B:87:0x019b, B:82:0x0174, B:83:0x018c, B:85:0x0195, B:86:0x0198, B:88:0x01a0, B:90:0x01a8, B:91:0x01ac), top: B:101:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0072 A[Catch: all -> 0x01b6, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0029, B:6:0x002b, B:7:0x0031, B:9:0x0036, B:10:0x003f, B:12:0x004a, B:13:0x004d, B:15:0x005b, B:16:0x005e, B:18:0x006b, B:21:0x0072, B:24:0x007d, B:27:0x0084, B:30:0x008f, B:33:0x0096, B:95:0x01b5, B:45:0x00c3, B:47:0x00cb, B:48:0x00cf, B:50:0x00d7, B:51:0x00db, B:53:0x00e3, B:55:0x00ec, B:56:0x00f0, B:58:0x00f8, B:60:0x0101, B:61:0x0105, B:63:0x010d, B:65:0x0119, B:67:0x0122, B:68:0x0126, B:70:0x012e, B:72:0x0134, B:73:0x0136, B:75:0x013a, B:76:0x015e, B:78:0x0164, B:79:0x0166, B:81:0x016c, B:87:0x019b, B:82:0x0174, B:83:0x018c, B:85:0x0195, B:86:0x0198, B:88:0x01a0, B:90:0x01a8, B:91:0x01ac), top: B:101:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007d A[Catch: all -> 0x01b6, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0029, B:6:0x002b, B:7:0x0031, B:9:0x0036, B:10:0x003f, B:12:0x004a, B:13:0x004d, B:15:0x005b, B:16:0x005e, B:18:0x006b, B:21:0x0072, B:24:0x007d, B:27:0x0084, B:30:0x008f, B:33:0x0096, B:95:0x01b5, B:45:0x00c3, B:47:0x00cb, B:48:0x00cf, B:50:0x00d7, B:51:0x00db, B:53:0x00e3, B:55:0x00ec, B:56:0x00f0, B:58:0x00f8, B:60:0x0101, B:61:0x0105, B:63:0x010d, B:65:0x0119, B:67:0x0122, B:68:0x0126, B:70:0x012e, B:72:0x0134, B:73:0x0136, B:75:0x013a, B:76:0x015e, B:78:0x0164, B:79:0x0166, B:81:0x016c, B:87:0x019b, B:82:0x0174, B:83:0x018c, B:85:0x0195, B:86:0x0198, B:88:0x01a0, B:90:0x01a8, B:91:0x01ac), top: B:101:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084 A[Catch: all -> 0x01b6, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0029, B:6:0x002b, B:7:0x0031, B:9:0x0036, B:10:0x003f, B:12:0x004a, B:13:0x004d, B:15:0x005b, B:16:0x005e, B:18:0x006b, B:21:0x0072, B:24:0x007d, B:27:0x0084, B:30:0x008f, B:33:0x0096, B:95:0x01b5, B:45:0x00c3, B:47:0x00cb, B:48:0x00cf, B:50:0x00d7, B:51:0x00db, B:53:0x00e3, B:55:0x00ec, B:56:0x00f0, B:58:0x00f8, B:60:0x0101, B:61:0x0105, B:63:0x010d, B:65:0x0119, B:67:0x0122, B:68:0x0126, B:70:0x012e, B:72:0x0134, B:73:0x0136, B:75:0x013a, B:76:0x015e, B:78:0x0164, B:79:0x0166, B:81:0x016c, B:87:0x019b, B:82:0x0174, B:83:0x018c, B:85:0x0195, B:86:0x0198, B:88:0x01a0, B:90:0x01a8, B:91:0x01ac), top: B:101:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f A[Catch: all -> 0x01b6, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0029, B:6:0x002b, B:7:0x0031, B:9:0x0036, B:10:0x003f, B:12:0x004a, B:13:0x004d, B:15:0x005b, B:16:0x005e, B:18:0x006b, B:21:0x0072, B:24:0x007d, B:27:0x0084, B:30:0x008f, B:33:0x0096, B:95:0x01b5, B:45:0x00c3, B:47:0x00cb, B:48:0x00cf, B:50:0x00d7, B:51:0x00db, B:53:0x00e3, B:55:0x00ec, B:56:0x00f0, B:58:0x00f8, B:60:0x0101, B:61:0x0105, B:63:0x010d, B:65:0x0119, B:67:0x0122, B:68:0x0126, B:70:0x012e, B:72:0x0134, B:73:0x0136, B:75:0x013a, B:76:0x015e, B:78:0x0164, B:79:0x0166, B:81:0x016c, B:87:0x019b, B:82:0x0174, B:83:0x018c, B:85:0x0195, B:86:0x0198, B:88:0x01a0, B:90:0x01a8, B:91:0x01ac), top: B:101:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0096 A[Catch: all -> 0x01b6, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0029, B:6:0x002b, B:7:0x0031, B:9:0x0036, B:10:0x003f, B:12:0x004a, B:13:0x004d, B:15:0x005b, B:16:0x005e, B:18:0x006b, B:21:0x0072, B:24:0x007d, B:27:0x0084, B:30:0x008f, B:33:0x0096, B:95:0x01b5, B:45:0x00c3, B:47:0x00cb, B:48:0x00cf, B:50:0x00d7, B:51:0x00db, B:53:0x00e3, B:55:0x00ec, B:56:0x00f0, B:58:0x00f8, B:60:0x0101, B:61:0x0105, B:63:0x010d, B:65:0x0119, B:67:0x0122, B:68:0x0126, B:70:0x012e, B:72:0x0134, B:73:0x0136, B:75:0x013a, B:76:0x015e, B:78:0x0164, B:79:0x0166, B:81:0x016c, B:87:0x019b, B:82:0x0174, B:83:0x018c, B:85:0x0195, B:86:0x0198, B:88:0x01a0, B:90:0x01a8, B:91:0x01ac), top: B:101:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void A01(FbUserSession fbUserSession, C78043jt c78043jt) {
        Integer num;
        Object objA05;
        Boolean boolValueOf;
        String str;
        synchronized (c78043jt) {
            AbstractC90794Lp abstractC90794Lp = c78043jt.A02;
            C40691qE c40691qE = (C40691qE) c78043jt.A04.get();
            AnonymousClass539 anonymousClass539 = (AnonymousClass539) c78043jt.A03.get();
            Integer num2 = null;
            Integer num3 = null;
            Integer num4 = null;
            boolean z = false;
            String strA02 = "";
            String strA03 = "";
            String strA032 = "";
            HashMap map = new HashMap();
            if (c40691qE.A05("freemium_models_banner")) {
                num = C0RG.A1G;
            } else if (c40691qE.A05("freemium_models_fup_banner")) {
                num = C0RG.A1O;
            } else if (c40691qE.A05("zorp_paid_mode_banner")) {
                num = C0RG.A02;
            } else if (c40691qE.A05("special_pricing_free_photo_banner") && !C18P.A1Q(114732)) {
                num = C0RG.A0j;
            } else if (c40691qE.A05("special_pricing_free_photo_video_banner") && !C18P.A1Q(114732)) {
                num = C0RG.A0u;
            } else if (c40691qE.A05("product_autoflex") && !c40691qE.A05(C18M.A00(1945)) && C18P.A1Q(114732)) {
                num = C0RG.A0N;
            } else if (c40691qE.A05("manual_switcher_mode")) {
                num = abstractC90794Lp.A0S() ? C0RG.A0C : C18P.A1Q(114732) ? C0RG.A00 : C0RG.A01;
                num2 = C0RG.A01;
                if (num == num2) {
                    C0M4 c0m4 = anonymousClass539.A01;
                    strA02 = ((ZeroCmsUtil) c0m4.get()).A03(fbUserSession, AbstractC36434HSp.A00(312), 2132022791);
                    strA03 = ((ZeroCmsUtil) c0m4.get()).A03(fbUserSession, "toggle_flex_banner_button_on", 2132034631);
                } else {
                    strA02 = anonymousClass539.A02(fbUserSession);
                    strA03 = ((ZeroCmsUtil) anonymousClass539.A01.get()).A03(fbUserSession, "toggle_flex_banner_button_off", 2132034631);
                    num2 = C0RG.A00;
                }
                if (anonymousClass539.A06()) {
                    num = C0RG.A03;
                }
                if (anonymousClass539.A09()) {
                    num4 = C0RG.A0N;
                    strA032 = anonymousClass539.A03(fbUserSession);
                } else {
                    z = true;
                    num3 = C0RG.A0N;
                }
            } else {
                if (c40691qE.A05("zero_state")) {
                    num = C0RG.A15;
                }
                objA05 = AbstractC272018e.A05(114732);
                if (objA05 != null) {
                    map.put("isInFreeMode_DO_NOT_USE", objA05);
                }
                map.put("showBloksRefreshDebugSetting", false);
                if (strA02 != null) {
                    map.put("bannerTitleText", strA02);
                }
                map.put("bannerSubtitleText", "");
                boolValueOf = Boolean.valueOf(z);
                if (boolValueOf != null) {
                    map.put("shouldAddTitleQuestionPostfix", boolValueOf);
                }
                if (num3 != null) {
                    map.put("onClickTitleActionType", A00(num3));
                }
                if (strA03 != null) {
                    map.put("switchModeButtonText", strA03);
                }
                if (num2 != null) {
                    map.put("onClickSwitchModeActionType", A00(num2));
                }
                if (strA032 != null) {
                    map.put("upsellButtonText", strA032);
                }
                if (num4 != null) {
                    map.put("onClickUpsellActionType", A00(num4));
                }
                c78043jt.A00 = Collections.unmodifiableMap(map);
            }
            switch (num.intValue()) {
                case 0:
                    str = "FLEX_FREE";
                    break;
                case 1:
                    str = "FLEX_PAID";
                    break;
                case 2:
                    str = "FLEX_PLUS";
                    break;
                case 3:
                    str = "AUTO_FLEX_ZERO_BALANCE";
                    break;
                case 4:
                    str = "FUP";
                    break;
                case 5:
                    str = "SPECIAL_PRICING_FREE_PHOTOS";
                    break;
                case 6:
                    str = "SPECIAL_PRICING_FREE_PHOTOS_VIDEOS";
                    break;
                case 7:
                    str = "FULL_FREE";
                    break;
                case 8:
                    str = "FREEMIUM";
                    break;
                case 9:
                    str = "FREEMIUM_FUP";
                    break;
                case 10:
                    str = "ZORP_PAID_MODE_BANNER";
                    break;
                default:
                    str = "FLEX_NEW_DESIGN";
                    break;
            }
            map.put("bannerType", str.toLowerCase(Locale.US));
            objA05 = AbstractC272018e.A05(114732);
            if (objA05 != null) {
            }
            map.put("showBloksRefreshDebugSetting", false);
            if (strA02 != null) {
            }
            map.put("bannerSubtitleText", "");
            boolValueOf = Boolean.valueOf(z);
            if (boolValueOf != null) {
            }
            if (num3 != null) {
            }
            if (strA03 != null) {
            }
            if (num2 != null) {
            }
            if (strA032 != null) {
            }
            if (num4 != null) {
            }
            c78043jt.A00 = Collections.unmodifiableMap(map);
        }
    }

    public synchronized void A02() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A01(C1BN.A06(interfaceC90234Iy), this);
        Iterator it = this.A01.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onZeroRatingStateChanged");
        }
    }
}
