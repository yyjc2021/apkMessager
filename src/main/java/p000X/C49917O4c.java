package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.http.HttpResponse;

/* renamed from: X.O4c */
/* loaded from: classes9.dex */
public final class C49917O4c implements C4LW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ NN5 A01;

    public C49917O4c(NN5 nn5, int i) {
        this.A01 = nn5;
        this.A00 = i;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        NN5 nn5 = this.A01;
        UserFlowLogger userFlowLogger = nn5.A06;
        int i = this.A00;
        userFlowLogger.flowEndFail(userFlowLogger.generateFlowId(342900598, i), "", "");
        NN5.A03(nn5, "end", "failure", i);
        NN5.A00(EnumC46667MKt.A01, nn5, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0047 A[Catch: all -> 0x004d, TryCatch #0 {, blocks: (B:28:0x000b, B:30:0x0011, B:32:0x001b, B:34:0x0031, B:35:0x0041, B:37:0x004b, B:36:0x0047), top: B:42:0x000b }] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HttpResponse httpResponse = (HttpResponse) obj;
        NN5 nn5 = this.A01;
        synchronized (nn5.A09) {
            if (httpResponse != null) {
                if (httpResponse.getStatusLine() == null || httpResponse.getStatusLine().getStatusCode() >= 400) {
                    onFailure(null);
                } else {
                    UserFlowLogger userFlowLogger = nn5.A06;
                    int i = this.A00;
                    userFlowLogger.flowEndSuccess(userFlowLogger.generateFlowId(342900598, i));
                    AtomicBoolean atomicBoolean = nn5.A0E;
                    if (!atomicBoolean.get()) {
                        NN5.A03(nn5, "end", "success", i);
                        atomicBoolean.set(true);
                        userFlowLogger.flowEndSuccess(nn5.A03);
                    }
                    NN5.A00(EnumC46667MKt.A02, nn5, i);
                }
            }
        }
    }
}
