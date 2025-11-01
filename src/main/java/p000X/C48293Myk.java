package p000X;

import android.content.Context;
import android.content.Intent;

/* renamed from: X.Myk */
/* loaded from: classes9.dex */
public final class C48293Myk {
    public final C0M4 A00 = AbstractC36439HSu.A0Q();

    public void A00(Context context, Intent intent, String str, String str2) {
        Intent intent2 = new Intent(intent);
        if (str2 == null) {
            intent2.setPackage(str);
        } else {
            intent2.setClassName(str, str2);
        }
        intent2.setFlags(268435456);
        AbstractC36435HSq.A10(this.A00).A02().A0B(context, intent2);
    }
}
