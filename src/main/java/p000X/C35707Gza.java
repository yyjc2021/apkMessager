package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* renamed from: X.Gza, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35707Gza implements InterfaceC16100gU {
    public String A00;

    @Override // p000X.InterfaceC16100gU
    public Intent DJr(Context context, Uri uri) {
        C24750yX.A0G(uri, 0);
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.notify.SECURE_VIEW");
        intentA08.setData(uri);
        intentA08.setFlags(67108864);
        intentA08.putExtra("prefer_chat_if_possible", false);
        intentA08.putExtra("trigger", C18M.A00(345));
        String str = this.A00;
        if (str != null) {
            intentA08.putExtra("thread_key_string", str);
        }
        return intentA08;
    }
}
