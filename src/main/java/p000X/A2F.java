package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.HashMap;

/* loaded from: classes5.dex */
public final class A2F {
    public final C273418w A00 = AbstractC165607oQ.A0L();

    public static final void A00(FbUserSession fbUserSession, ThreadKey threadKey, Integer num) {
        String strA00;
        C24750yX.A0I(fbUserSession, threadKey);
        C24750yX.A0G(num, 2);
        C56332fO c56332fOA04 = C56332fO.A04(AbstractC93754aD.A0K());
        if (C0JZ.A00(c56332fOA04)) {
            switch (num.intValue()) {
                case 0:
                    strA00 = "CONTEXT_MENU_ITEM_TRANSLATE_IMPRESSION";
                    break;
                case 1:
                    strA00 = "CONTEXT_MENU_ITEM_TRANSLATE_TAP";
                    break;
                case 2:
                    strA00 = "CONTEXT_MENU_ITEM_ORIGINAL_IMPRESSION";
                    break;
                case 3:
                    strA00 = "CONTEXT_MENU_ITEM_ORIGINAL_TAP";
                    break;
                case 4:
                    strA00 = "MUSTACHE_TEXT_TRANSLATE_IMPRESSION";
                    break;
                case 5:
                    strA00 = "MUSTACHE_TEXT_TRANSLATE_TAP";
                    break;
                case 6:
                    strA00 = "MUSTACHE_TEXT_ORIGINAL_IMPRESSION";
                    break;
                case 7:
                    strA00 = "MUSTACHE_TEXT_ORIGINAL_TAP";
                    break;
                case 8:
                    strA00 = "MUSTACHE_TEXT_TRANSLATING_IMPRESSION";
                    break;
                case 9:
                    strA00 = "MUSTACHE_TEXT_FAILED_IMPRESSION";
                    break;
                case 10:
                    strA00 = AbstractC22351AkC.A00(370);
                    break;
                case 11:
                    strA00 = "NUX_DISMISS";
                    break;
                case 12:
                    strA00 = "NUX_CONFIRMATION_TAP";
                    break;
                default:
                    strA00 = "NUX_HELP_CENTER_ARTICLE_TAP";
                    break;
            }
            HashMap mapA03 = C05A.A03(AbstractC93754aD.A1b("action", strA00));
            if (!threadKey.A1T()) {
                if (threadKey.A15()) {
                    ((C5QX) C1C7.A05(fbUserSession, 100890)).A06(new C190858yi(9, c56332fOA04, mapA03, threadKey), threadKey.A01);
                    return;
                }
                return;
            }
            AbstractC165637oT.A17(c56332fOA04, threadKey, "translation");
            c56332fOA04.A0C(TraceFieldType.TransportType, "MI");
            c56332fOA04.A0E(null);
            AbstractC165637oT.A16(c56332fOA04, threadKey, null);
            c56332fOA04.A0F(mapA03);
            c56332fOA04.Beo();
        }
    }

    public final void A01(C2M9 c2m9, String str) {
        C24750yX.A0G(str, 0);
        C0M4 c0m4 = this.A00.A00;
        QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
        int iHashCode = str.hashCode();
        quickPerformanceLoggerA0W.markerStart(302907393, iHashCode);
        C18N.A0W(c0m4).markerAnnotate(302907393, iHashCode, "thread_type", c2m9.name());
    }

    public final void A02(String str) {
        C24750yX.A0G(str, 1);
        C273418w.A0C(this.A00).markerEnd(302907393, str.hashCode(), (short) 2);
    }

    public final void A03(String str, Integer num) {
        String str2;
        C24750yX.A0I(str, num);
        C0M4 c0m4 = this.A00.A00;
        QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
        int iHashCode = str.hashCode();
        String strA00 = C18M.A00(406);
        switch (num.intValue()) {
            case 0:
                str2 = "translation_failed";
                break;
            case 1:
                str2 = "dialects_are_related";
                break;
            default:
                str2 = "no_network_connection";
                break;
        }
        quickPerformanceLoggerA0W.markerAnnotate(302907393, iHashCode, strA00, str2);
        C18N.A0W(c0m4).markerEnd(302907393, iHashCode, (short) 3);
    }
}
