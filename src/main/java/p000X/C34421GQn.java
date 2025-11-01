package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.GQn */
/* loaded from: classes7.dex */
public final class C34421GQn {
    public final C273418w A00 = AbstractC165607oQ.A0L();
    public final Map A01 = AnonymousClass001.A0w();

    public static final QuickPerformanceLogger A00(C34421GQn c34421GQn) {
        return C273418w.A0C(c34421GQn.A00);
    }

    public static final String A01() {
        if (C18N.A1X(C1CO.A03(), 72339915124117061L)) {
            return C18O.A0e();
        }
        return null;
    }

    public final void A02(ThreadKey threadKey, String str, String str2, int i, boolean z, boolean z2) {
        Number numberA0m;
        if (str == null || (numberA0m = C18N.A0m(str, this.A01)) == null) {
            return;
        }
        int iIntValue = numberA0m.intValue();
        C273418w.A0C(this.A00).markerAnnotate(268767160, iIntValue, AbstractC93724aA.A00(216), i);
        if (str2 != null) {
            C273418w.A0C(this.A00).markerAnnotate(268767160, iIntValue, "xma_cta_type", str2);
        }
        if (threadKey != null) {
            C273418w.A0C(this.A00).markerAnnotate(268767160, iIntValue, "thread_type", threadKey.A06.toString());
        }
        C273418w.A0C(this.A00).markerAnnotate(268767160, iIntValue, "is_rf_xma", z);
        C273418w.A0C(this.A00).markerAnnotate(268767160, iIntValue, "is_stax", z2);
    }

    public final void A03(Integer num, String str, String str2, boolean z) {
        Map map;
        Number numberA0m;
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        short s;
        String strA00;
        if (str == null || (numberA0m = C18N.A0m(str, (map = this.A01))) == null) {
            return;
        }
        int iIntValue = numberA0m.intValue();
        QuickPerformanceLogger quickPerformanceLoggerA0C2 = C273418w.A0C(this.A00);
        if (z) {
            if (num != null) {
                switch (num.intValue()) {
                    case 1:
                        strA00 = "iab";
                        break;
                    case 2:
                        strA00 = "messenger";
                        break;
                    case 3:
                        strA00 = "generic_launcher";
                        break;
                    case 4:
                        strA00 = "biship";
                        break;
                    case 5:
                        strA00 = "instagram";
                        break;
                    case 6:
                        strA00 = "threads";
                        break;
                    case 7:
                        strA00 = "stella";
                        break;
                    case 8:
                        strA00 = "gaming";
                        break;
                    case 9:
                        strA00 = "same_key";
                        break;
                    case 10:
                        strA00 = "dot_me";
                        break;
                    case 11:
                        strA00 = "external_browser";
                        break;
                    case 12:
                        strA00 = C18M.A00(409);
                        break;
                    case 13:
                        strA00 = "call_to_action_handler";
                        break;
                    case 14:
                        strA00 = "3pic";
                        break;
                    case 15:
                        strA00 = "family";
                        break;
                    case 16:
                        strA00 = "inline_youtube";
                        break;
                    case 17:
                        strA00 = "user_cancel";
                        break;
                    case 18:
                        strA00 = "horizon";
                        break;
                    case 19:
                        strA00 = "fblite";
                        break;
                    default:
                        strA00 = "fb";
                        break;
                }
            } else {
                strA00 = null;
            }
            quickPerformanceLoggerA0C2.markerAnnotate(268767160, iIntValue, "redirection_type", strA00);
            quickPerformanceLoggerA0C = C273418w.A0C(this.A00);
            s = 2;
        } else {
            quickPerformanceLoggerA0C2.markerAnnotate(268767160, iIntValue, "fail_reason", str2);
            quickPerformanceLoggerA0C = C273418w.A0C(this.A00);
            s = 3;
        }
        quickPerformanceLoggerA0C.markerEnd(268767160, iIntValue, s);
        C07260Aa.A02(map).remove(str);
    }

    public final void A04(String str, String str2) {
        Number numberA0m;
        if (str == null || (numberA0m = C18N.A0m(str, this.A01)) == null) {
            return;
        }
        C273418w.A0C(this.A00).markerPoint(268767160, numberA0m.intValue(), str2);
    }

    public final void A05(String str, String str2) {
        if (str != null) {
            Map map = this.A01;
            Object objValueOf = map.get(str);
            if (objValueOf == null) {
                objValueOf = Integer.valueOf(AbstractC17160jp.A00());
                map.put(str, objValueOf);
            }
            Number number = (Number) objValueOf;
            if (number != null) {
                int iIntValue = number.intValue();
                if (str2 == null || str2.length() == 0) {
                    C273418w.A0C(this.A00).markerStart(268767160, iIntValue);
                } else {
                    AbstractC85643yp.A00(C273418w.A0C(this.A00), new C85633yo(str2, true), TimeUnit.NANOSECONDS, 268767160, iIntValue, -1L, true);
                }
            }
        }
    }

    public final void A06(String str, String str2, String str3) {
        Number numberA0m;
        C24750yX.A0G(str3, 2);
        if (str == null || (numberA0m = C18N.A0m(str, this.A01)) == null) {
            return;
        }
        C273418w.A0C(this.A00).markerAnnotate(268767160, numberA0m.intValue(), str2, str3);
    }

    public final void A07(String str, String str2, boolean z) {
        Number numberA0m;
        if (str == null || (numberA0m = C18N.A0m(str, this.A01)) == null) {
            return;
        }
        C273418w.A0C(this.A00).markerAnnotate(268767160, numberA0m.intValue(), str2, z);
    }
}
