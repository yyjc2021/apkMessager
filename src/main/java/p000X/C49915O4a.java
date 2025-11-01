package p000X;

import org.apache.http.HttpResponse;
import redex.C$StoreFenceHelper;

/* renamed from: X.O4a, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49915O4a implements C4LW {
    public final /* synthetic */ C48356Mzu A00;
    public final /* synthetic */ ND7 A01;

    public C49915O4a(C48356Mzu c48356Mzu, ND7 nd7) {
        this.A01 = nd7;
        this.A00 = c48356Mzu;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        this.A00.A00(th);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HttpResponse httpResponse = (HttpResponse) obj;
        try {
            String strA00 = ND7.A00(httpResponse);
            int statusCode = (httpResponse == null || httpResponse.getStatusLine() == null) ? 0 : httpResponse.getStatusLine().getStatusCode();
            C48356Mzu c48356Mzu = this.A00;
            U8U u8u = c48356Mzu.A00;
            C46465M2x c46465M2x = new C46465M2x(c48356Mzu.A01);
            c46465M2x.A02 = strA00;
            c46465M2x.A00 = statusCode;
            c46465M2x.A03 = true;
            c46465M2x.A01 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            u8u.AOu(c46465M2x);
        } catch (Throwable th) {
            this.A00.A00(th);
        }
    }
}
