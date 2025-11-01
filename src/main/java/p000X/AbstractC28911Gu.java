package p000X;

import android.os.Build;
import android.os.Trace;
import java.util.Locale;

/* renamed from: X.1Gu */
/* loaded from: classes2.dex */
public abstract class AbstractC28911Gu {
    public static AnonymousClass444 A00;
    public static boolean A01;

    public static void A00() {
        if (A00 != null) {
            if (A01) {
                A03("qpl.scroll_health.method_trace_end");
            }
            if (A01) {
                A01();
            }
        }
        if (A01) {
            A01();
        }
    }

    public static void A01() {
        int i;
        if (A01) {
            if (Build.VERSION.SDK_INT < 29) {
                i = 1937994639;
            } else if (!Trace.isEnabled()) {
                return;
            } else {
                i = 2002104839;
            }
            C0T6.A00(i);
        }
    }

    public static void A02(String str) {
        if (A00 != null) {
            if (A01) {
                A03("qpl.scroll_health.method_trace_start");
            }
            if (A01) {
                A01();
            }
        }
        if (A01) {
            A03(str);
        }
    }

    public static void A03(String str) {
        int i;
        if (A01) {
            if (Build.VERSION.SDK_INT < 29) {
                i = -72189877;
            } else if (!Trace.isEnabled()) {
                return;
            } else {
                i = 530087396;
            }
            C0T6.A01(str, i);
        }
    }

    public static void A04(String str, Object obj) {
        int i;
        if (A00 != null) {
            if (A01) {
                A03("qpl.scroll_health.method_trace_start");
            }
            if (A01) {
                A01();
            }
        }
        if (A01) {
            if (Build.VERSION.SDK_INT < 29) {
                i = 709895514;
            } else {
                if (!Trace.isEnabled()) {
                    return;
                }
                str = String.format(Locale.US, str, obj);
                i = -338370499;
            }
            C0T6.A01(str, i);
        }
    }
}
