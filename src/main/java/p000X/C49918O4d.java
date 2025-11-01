package p000X;

import com.facebook.auth.usersession.FbUserSession;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;

/* renamed from: X.O4d, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49918O4d implements C4LW {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ NLY A01;

    public C49918O4d(FbUserSession fbUserSession, NLY nly) {
        this.A01 = nly;
        this.A00 = fbUserSession;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        NLY nly = this.A01;
        synchronized (nly.A07) {
            NLY.A02(this.A00, nly, 400);
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HttpResponse httpResponse = (HttpResponse) obj;
        NLY nly = this.A01;
        synchronized (nly.A07) {
            StatusLine statusLine = httpResponse.getStatusLine();
            NLY.A02(this.A00, nly, statusLine == null ? null : Integer.valueOf(statusLine.getStatusCode()));
        }
    }
}
