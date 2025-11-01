package p000X;

import android.net.Uri;
import android.webkit.ValueCallback;

/* renamed from: X.Nxk */
/* loaded from: classes9.dex */
public final class C49756Nxk implements InterfaceC50537OXl {
    public final /* synthetic */ ValueCallback A00;
    public final /* synthetic */ LJ9 A01;

    public C49756Nxk(ValueCallback valueCallback, LJ9 lj9) {
        this.A01 = lj9;
        this.A00 = valueCallback;
    }

    @Override // p000X.InterfaceC50537OXl
    public void BtF(Uri uri) {
        this.A00.onReceiveValue(uri);
    }

    @Override // p000X.InterfaceC50537OXl
    public void CEV(Uri uri) {
        this.A00.onReceiveValue(uri);
    }

    @Override // p000X.InterfaceC50537OXl
    public void CJk() {
        this.A00.onReceiveValue(null);
    }
}
