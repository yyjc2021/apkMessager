package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import org.json.JSONObject;

/* renamed from: X.0Cg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC07790Cg {
    @NeverInline
    public static C07780Cf A00(Context context, JSONObject jSONObject) {
        String packageName = context.getPackageName();
        return (packageName.contains("com.instagram.lite") || packageName.contains("com.instagram.android")) ? new C12E(jSONObject) : new C07780Cf(jSONObject);
    }
}
