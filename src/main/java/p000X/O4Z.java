package p000X;

import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;

/* loaded from: classes9.dex */
public final class O4Z implements C4LW {
    public final /* synthetic */ C48640NDu A00;

    public O4Z(C48640NDu c48640NDu) {
        this.A00 = c48640NDu;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C48640NDu c48640NDu = this.A00;
        C48640NDu.A01(c48640NDu, C0RG.A0C);
        C48640NDu.A00(c48640NDu);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C48640NDu c48640NDu;
        Integer num;
        StatusLine statusLine;
        HttpResponse httpResponse = (HttpResponse) obj;
        if (httpResponse == null || (statusLine = httpResponse.getStatusLine()) == null || statusLine.getStatusCode() != 200) {
            c48640NDu = this.A00;
            num = C0RG.A0C;
        } else {
            c48640NDu = this.A00;
            num = C0RG.A01;
        }
        C48640NDu.A01(c48640NDu, num);
        C48640NDu.A00(c48640NDu);
    }
}
