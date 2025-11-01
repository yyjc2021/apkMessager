package p000X;

import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import redex.C$StoreFenceHelper;

/* renamed from: X.O4b, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49916O4b implements C4LW {
    public final /* synthetic */ InterfaceC89104Dm A00;
    public final /* synthetic */ N35 A01;

    public C49916O4b(InterfaceC89104Dm interfaceC89104Dm, N35 n35) {
        this.A01 = n35;
        this.A00 = interfaceC89104Dm;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        InterfaceC89104Dm interfaceC89104Dm = this.A00;
        String string = th.toString();
        JA0 ja0 = new JA0();
        ja0.A00 = -1;
        ja0.A01 = string;
        ja0.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC89104Dm.resumeWith(ja0);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Header firstHeader;
        StatusLine statusLine;
        HttpResponse httpResponse = (HttpResponse) obj;
        InterfaceC89104Dm interfaceC89104Dm = this.A00;
        int statusCode = (httpResponse == null || (statusLine = httpResponse.getStatusLine()) == null) ? -1 : statusLine.getStatusCode();
        String value = (httpResponse == null || (firstHeader = httpResponse.getFirstHeader("Location")) == null) ? null : firstHeader.getValue();
        JA0 ja0 = new JA0();
        ja0.A00 = statusCode;
        ja0.A01 = null;
        ja0.A02 = value;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC89104Dm.resumeWith(ja0);
    }
}
