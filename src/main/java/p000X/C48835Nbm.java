package p000X;

import android.webkit.ValueCallback;

/* renamed from: X.Nbm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48835Nbm implements ValueCallback {
    public final /* synthetic */ C48158Mus A00;

    public C48835Nbm(C48158Mus c48158Mus) {
        this.A00 = c48158Mus;
    }

    @Override // android.webkit.ValueCallback
    public /* bridge */ /* synthetic */ void onReceiveValue(Object obj) {
        C48158Mus c48158Mus = this.A00;
        if (AnonymousClass001.A1U(obj)) {
            C48408N3o c48408N3o = c48158Mus.A02;
            if (c48408N3o == null || !c48408N3o.A0g || c48408N3o.A0j) {
                return;
            }
            c48408N3o.A0j = true;
            c48408N3o.A0B = C48408N3o.A00(c48408N3o);
            return;
        }
        String str = c48158Mus.A04;
        String strA00 = C18M.A00(456);
        NHI.A00(c48158Mus.A00, str.startsWith(strA00) ? str.replaceFirst(strA00, "https://") : !str.startsWith("https://") ? AbstractC10760Rg.A0Z("https://", str) : str);
        C49101NgX c49101NgX = c48158Mus.A01;
        c49101NgX.Cxs(str, c48158Mus.A03);
        if (c48158Mus.A05) {
            NHI.A01(c49101NgX);
        }
    }
}
