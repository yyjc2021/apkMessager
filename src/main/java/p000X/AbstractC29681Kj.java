package p000X;

import com.facebook.fury.context.ReqContextTypeResolver;
import java.util.concurrent.RunnableFuture;

/* renamed from: X.1Kj */
/* loaded from: classes2.dex */
public abstract class AbstractC29681Kj {
    public static volatile C29671Ki A00;

    public static final RunnableFuture A00(String str, RunnableFuture runnableFuture) {
        if (A00 != null) {
            int i = ReqContextTypeResolver.sProvider == null ? 0 : 1;
            if (C0w1.A00() != C0w0.NONE && !(runnableFuture instanceof C0w3)) {
                return new C0w4(str, runnableFuture, i);
            }
        }
        return runnableFuture;
    }
}
