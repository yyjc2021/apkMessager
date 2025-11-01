package p000X;

import android.net.Uri;
import java.net.URL;

/* loaded from: classes8.dex */
public final class KHR implements InterfaceC56077RvR {
    public final C54551RAm A00;
    public final /* synthetic */ JXQ A01;

    public KHR(JXQ jxq) {
        this.A01 = jxq;
        this.A00 = new C54551RAm(jxq.A00, false);
    }

    @Override // p000X.InterfaceC56077RvR
    public C53733QZw AT2(Uri uri) {
        C24750yX.A0G(uri, 0);
        C53733QZw c53733QZwAT2 = this.A00.AT2(uri);
        JVO jvo = this.A01.A03;
        if (jvo != null) {
            jvo.A00(c53733QZwAT2);
        }
        return c53733QZwAT2;
    }

    @Override // p000X.InterfaceC56077RvR
    public C53733QZw AT3(URL url) {
        C24750yX.A0G(url, 0);
        C53733QZw c53733QZwAT3 = this.A00.AT3(url);
        JVO jvo = this.A01.A03;
        if (jvo != null) {
            jvo.A00(c53733QZwAT3);
        }
        return c53733QZwAT3;
    }
}
