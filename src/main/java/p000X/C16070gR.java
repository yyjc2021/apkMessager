package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0gR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16070gR implements InterfaceC16100gU {
    public final int A00;
    public final Bundle A01;
    public final String A02;

    @Override // p000X.InterfaceC16100gU
    public Intent DJr(Context context, Uri uri) {
        Intent intent = new Intent(this.A02, uri);
        intent.setFlags(this.A00);
        intent.replaceExtras(this.A01);
        return intent;
    }

    public C16070gR(String str, int i, Bundle bundle) {
        this.A02 = str;
        this.A00 = i;
        this.A01 = bundle;
    }

    @NeverInline
    public C16070gR(String str) {
        this(str, 0, null);
    }
}
