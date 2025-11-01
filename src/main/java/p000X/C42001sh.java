package p000X;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: X.1sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C42001sh {
    public static C42001sh A01;
    public final SharedPreferences A00;

    public C42001sh(Context context) {
        this.A00 = context.getSharedPreferences("msys-preferences", 0);
    }

    public static synchronized C42001sh A00() {
        return A01;
    }

    public static synchronized void A01(Context context) {
        if (A01 == null) {
            A01 = new C42001sh(context);
        }
    }
}
