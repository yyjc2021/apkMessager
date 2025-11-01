package p000X;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: X.QFp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53398QFp {
    public final SharedPreferences A00;

    public C53398QFp(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.smartcapture.selfie", 0);
        C24750yX.A0C(sharedPreferences);
        this.A00 = sharedPreferences;
    }
}
