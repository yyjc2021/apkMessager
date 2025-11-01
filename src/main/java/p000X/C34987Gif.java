package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* renamed from: X.Gif */
/* loaded from: classes7.dex */
public final class C34987Gif implements HMW {
    public Context A00;
    public C1Ae A01;
    public C06I A02;

    @Override // p000X.HMW
    public boolean BPm(Uri uri) {
        if (!AnonymousClass001.A1Q(uri, "fb-messenger") || !"compose".equals(uri.getAuthority())) {
            return false;
        }
        this.A02.A06().A0B(this.A00, new Intent("com.facebook.orca.notify.SECURE_VIEW", uri.buildUpon().authority("autocompose").build()));
        return true;
    }
}
