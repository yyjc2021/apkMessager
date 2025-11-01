package p000X;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpHead;

/* renamed from: X.5Wz */
/* loaded from: classes4.dex */
public final class C114115Wz {
    public final C60192oE A00 = (C60192oE) C272118f.A01(16900);

    public final ListenableFuture A00() {
        ListenableFuture listenableFuture = this.A00.A00(AbstractC85523yc.A00("ChannelHealthHttpProber", new ResponseHandler() { // from class: X.5X0
            @Override // org.apache.http.client.ResponseHandler
            public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) {
                C24750yX.A0G(httpResponse, 0);
                StatusLine statusLine = httpResponse.getStatusLine();
                if (statusLine != null) {
                    return Boolean.valueOf(statusLine.getStatusCode() == 200);
                }
                Preconditions.checkNotNull(statusLine);
                throw C0RU.createAndThrow();
            }
        }, new HttpHead("https://gateway.facebook.com/assistant/health-check")).A00()).A02;
        C24750yX.A0C(listenableFuture);
        return listenableFuture;
    }
}
