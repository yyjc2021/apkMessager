package p000X;

import android.content.Context;
import java.util.UUID;

/* renamed from: X.TEf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58415TEf {
    public static final C32541aD A01;
    public Context A00;

    static {
        C32551aE c32551aEA0s = AbstractC56225RyY.A0s(C58415TEf.class);
        AbstractC56225RyY.A1F(c32551aEA0s, TS2.class, 1);
        AbstractC56225RyY.A1F(c32551aEA0s, Context.class, 1);
        A01 = AbstractC56225RyY.A0t(c32551aEA0s, C59403Tnk.A00);
    }

    public synchronized String A00() {
        String string;
        string = this.A00.getSharedPreferences("com.google.mlkit.internal", 0).getString("ml_sdk_instance_id", null);
        if (string == null) {
            string = UUID.randomUUID().toString();
            this.A00.getSharedPreferences("com.google.mlkit.internal", 0).edit().putString("ml_sdk_instance_id", string).apply();
        }
        return string;
    }
}
