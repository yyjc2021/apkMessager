package p000X;

import java.util.concurrent.Executor;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;

/* loaded from: classes9.dex */
public final class OJl implements ResponseHandler {
    public final /* synthetic */ C48004Mrv A00;
    public final /* synthetic */ C39365Inm A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ Executor A03;

    public OJl(C48004Mrv c48004Mrv, C39365Inm c39365Inm, String str, Executor executor) {
        this.A03 = executor;
        this.A00 = c48004Mrv;
        this.A02 = str;
        this.A01 = c39365Inm;
    }

    @Override // org.apache.http.client.ResponseHandler
    public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) {
        this.A03.execute(new OET(this.A00, this.A01, this.A02, httpResponse));
        return httpResponse;
    }
}
