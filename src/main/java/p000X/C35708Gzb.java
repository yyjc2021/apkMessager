package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* renamed from: X.Gzb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35708Gzb implements InterfaceC16100gU {
    public String A00;

    @Override // p000X.InterfaceC16100gU
    public Intent DJr(Context context, Uri uri) {
        C24750yX.A0G(uri, 0);
        Intent intentA08 = AnonymousClass001.A08("android.intent.action.SENDTO");
        intentA08.addFlags(268435456);
        intentA08.setType("vnd.android-dir/mms-sms");
        intentA08.setData(uri);
        String str = this.A00;
        intentA08.putExtra("sms_body", str);
        intentA08.putExtra("android.intent.extra.TEXT", str);
        return intentA08;
    }
}
