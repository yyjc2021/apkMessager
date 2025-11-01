package p000X;

import android.webkit.JavascriptInterface;

/* renamed from: X.MyW, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48279MyW {
    public final /* synthetic */ LTC A00;

    public C48279MyW(LTC ltc) {
        this.A00 = ltc;
    }

    @JavascriptInterface
    public void processHTML(String str) {
        InterfaceC50538OXm interfaceC50538OXm = this.A00.A05;
        if (interfaceC50538OXm != null) {
            interfaceC50538OXm.COE(str);
        }
    }
}
