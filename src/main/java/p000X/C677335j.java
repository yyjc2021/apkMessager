package p000X;

import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.tigon.TigonBodyStream;
import com.facebook.tigon.TigonXplatBodyProvider;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;
import org.apache.http.HttpEntity;

/* renamed from: X.35j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C677335j extends TigonXplatBodyProvider {
    public final int A00;
    public final Executor A01;
    public final HttpEntity A02;

    @NeverInline
    public C677335j(Executor executor, HttpEntity httpEntity, int i) {
        this.A02 = httpEntity;
        this.A01 = executor;
        this.A00 = i;
    }

    public long A01() {
        long contentLength = this.A02.getContentLength();
        if (contentLength > 2147483647L) {
            return 2147483647L;
        }
        return contentLength;
    }

    @Override // com.facebook.tigon.TigonBodyProvider
    public void beginStream(TigonBodyStream tigonBodyStream) {
        this.A01.execute(C0w1.A01(new OEE(tigonBodyStream, this, this.A00), "TigonHttpEntityBodyProvider", ReqContextTypeResolver.sProvider == null ? 0 : 7));
    }
}
