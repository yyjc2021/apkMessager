package p000X;

import android.os.Bundle;

/* renamed from: X.3Di, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC68853Di {
    public static final C667330b A00(AnonymousClass399 anonymousClass399, Integer num, String str, String str2, String str3, String str4, boolean z) {
        C24750yX.A0G(str2, 1);
        C667330b c667330b = new C667330b();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("emoji", str);
        bundleA0G.putString("message_id", str2);
        bundleA0G.putBoolean("is_open_thread", z);
        bundleA0G.putString("challenger_name", str3);
        bundleA0G.putInt("challenger_score", C18P.A03(num));
        bundleA0G.putString("entrypoint", anonymousClass399.toString());
        bundleA0G.putString("chat_name", str4);
        c667330b.setArguments(bundleA0G);
        return c667330b;
    }
}
