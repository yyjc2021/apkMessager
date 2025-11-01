package p000X;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* renamed from: X.1ZW, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1ZW {
    public static void A00() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && AbstractC57752iI.A00(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            throw AnonymousClass001.A0P("Must not be called on GoogleApiHandler thread.");
        }
    }

    public static void A01(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A12("Must be called on ", handler.getLooper().getThread().getName(), " thread, but got ", looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper", "."));
        }
    }

    public static void A02(Object obj) {
        if (obj == null) {
            throw AnonymousClass001.A0R("null reference");
        }
    }

    public static void A03(Object obj, Object obj2) {
        if (obj == null) {
            throw AnonymousClass001.A0R(String.valueOf(obj2));
        }
    }

    public static void A04(String str) {
        if (TextUtils.isEmpty(str)) {
            throw AnonymousClass001.A0L("Given String is empty or null");
        }
    }

    public static void A05(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw AnonymousClass001.A0P(str);
        }
    }

    public static void A06(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            throw AnonymousClass001.A0L(String.valueOf(obj));
        }
    }

    public static void A07(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void A08(boolean z, Object obj) {
        if (!z) {
            throw AnonymousClass001.A0L(String.valueOf(obj));
        }
    }

    public static void A09(boolean z, Object obj) {
        if (!z) {
            throw AnonymousClass001.A0P(String.valueOf(obj));
        }
    }
}
