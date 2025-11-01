package p000X;

import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.MXj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46942MXj {
    public InterfaceC50508OVz A00;
    public InterfaceC50508OVz A01;
    public C47902MqC A02;
    public WeakReference A03;
    public Map A04;

    @JavascriptInterface
    public final void sendMessage(String str) {
        C24750yX.A0G(str, 0);
        new C29717DxA(this.A02.A00, null, str, 1).invoke(str);
    }
}
