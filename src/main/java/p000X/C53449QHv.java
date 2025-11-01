package p000X;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: X.QHv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53449QHv {
    public final SharedPreferences.Editor A00;
    public final String A01;

    public C53449QHv(Context context, String keysetName, String prefFileName) {
        this.A01 = keysetName;
        this.A00 = context.getApplicationContext().getSharedPreferences(prefFileName, 0).edit();
    }
}
