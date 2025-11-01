package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* loaded from: classes9.dex */
public final class O6R implements Runnable {
    public static final String __redex_internal_original_name = "ToContinuation";
    public ListenableFuture A00;
    public InterfaceC89104Dm A01;

    @Override // java.lang.Runnable
    public void run() {
        ListenableFuture listenableFuture = this.A00;
        if (listenableFuture.isCancelled()) {
            this.A01.ADx(null);
            return;
        }
        try {
            this.A01.resumeWith(C0St.A01(listenableFuture));
        } catch (ExecutionException e) {
            InterfaceC89104Dm interfaceC89104Dm = this.A01;
            Throwable cause = e.getCause();
            C24750yX.A0F(cause);
            interfaceC89104Dm.resumeWith(C0AX.A00(cause));
        }
    }
}
