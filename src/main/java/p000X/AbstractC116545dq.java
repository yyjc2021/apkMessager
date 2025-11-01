package p000X;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* renamed from: X.5dq */
/* loaded from: classes4.dex */
public abstract class AbstractC116545dq {
    public static final Object A01 = new Object();
    public static InterfaceC116555dr A00 = InterfaceC116555dr.A00;

    public static String A00(String str, Throwable th) {
        boolean z;
        String strReplace;
        if (th == null) {
            strReplace = null;
        } else {
            synchronized (A01) {
                Throwable cause = th;
                while (true) {
                    if (cause == null) {
                        z = false;
                        break;
                    }
                    if (cause instanceof UnknownHostException) {
                        z = true;
                        break;
                    }
                    cause = cause.getCause();
                }
                strReplace = z ? "UnknownHostException (no network)" : Log.getStackTraceString(th).trim().replace("\t", "    ");
            }
        }
        return !TextUtils.isEmpty(strReplace) ? AbstractC10760Rg.A0l(str, "\n  ", strReplace.replace("\n", "\n  "), '\n') : str;
    }

    public static void A01(String str) {
        synchronized (A01) {
            A00(str, null);
        }
    }

    public static void A02(String str) {
        synchronized (A01) {
            A00(str, null);
        }
    }

    public static void A03(String str, String str2) {
        synchronized (A01) {
            Log.e(str, A00(str2, null));
        }
    }

    public static void A04(String str, String str2) {
        synchronized (A01) {
            Log.w(str, A00(str2, null));
        }
    }

    public static void A05(String str, String str2, Throwable th) {
        synchronized (A01) {
            Log.e(str, A00(str2, th));
        }
    }

    public static void A06(String str, String str2, Throwable th) {
        synchronized (A01) {
            Log.w(str, A00(str2, th));
        }
    }
}
