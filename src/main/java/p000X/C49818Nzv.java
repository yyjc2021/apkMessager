package p000X;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebView;

/* renamed from: X.Nzv */
/* loaded from: classes9.dex */
public final class C49818Nzv implements InterfaceC15950gF {
    public final /* synthetic */ WebView A00;
    public final /* synthetic */ LJD A01;

    public C49818Nzv(WebView webView, LJD ljd) {
        this.A01 = ljd;
        this.A00 = webView;
    }

    @Override // p000X.InterfaceC15950gF
    public boolean Bd4(Context context, Uri uri) {
        C47826Mot c47826Mot = this.A01.A02.A0A;
        if (c47826Mot == null) {
            return false;
        }
        String string = uri.toString();
        LTC ltc = c47826Mot.A00;
        if (LTC.A02(ltc, ltc.A07.A05, string)) {
            ltc.A0C.A06(ltc.A04, string, "redirect_url");
            LTC.A01(ltc, "payflows_success");
            InterfaceC50538OXm interfaceC50538OXm = ltc.A05;
            if (interfaceC50538OXm == null) {
                return true;
            }
            interfaceC50538OXm.onSuccess(string);
            return true;
        }
        if (!LTC.A02(ltc, ltc.A07.A01, string)) {
            return false;
        }
        ltc.A0C.A06(ltc.A04, string, "redirect_url");
        LTC.A01(ltc, "payflows_fail");
        InterfaceC50538OXm interfaceC50538OXm2 = ltc.A05;
        if (interfaceC50538OXm2 == null) {
            return true;
        }
        interfaceC50538OXm2.C4R();
        return true;
    }
}
