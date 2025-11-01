package p000X;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0qf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20850qf {
    public static C20850qf A01;
    public final SharedPreferences A00;

    public static C20850qf A00(Context context) {
        if (A01 == null) {
            synchronized (C20850qf.class) {
                if (A01 == null) {
                    A01 = context instanceof Application ? new C20850qf((Application) context) : new C20850qf((Application) context.getApplicationContext());
                }
            }
        }
        return A01;
    }

    public String A01(String str, String str2) {
        try {
            return this.A00.getString(str, str2);
        } catch (Exception e) {
            C18960nH.A0E("lacrima", "Failed to read from SharedPreferences");
            AbstractC23000uN.A00().C3q("PrefSimpleStore", e, null);
            return str2;
        }
    }

    @NeverInline
    public void A02(String str, String str2) {
        this.A00.edit().putString(str, str2).apply();
    }

    public C20850qf(Application application) {
        this.A00 = application.getSharedPreferences("lacrima", 0);
    }
}
