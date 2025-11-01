package p000X;

import android.os.Bundle;

/* renamed from: X.Cb1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26292Cb1 {
    public static final C25722C6t A00(String str, String str2, long j, boolean z) {
        Bundle bundleA0C = AbstractC22356AkH.A0C(str, 2);
        bundleA0C.putLong("b2p_call_consent_fragment_thread_key", j);
        bundleA0C.putBoolean("isToggled", z);
        bundleA0C.putString("pageId", str);
        bundleA0C.putString("pageName", str2);
        C25722C6t c25722C6t = new C25722C6t();
        c25722C6t.setArguments(bundleA0C);
        return c25722C6t;
    }
}
