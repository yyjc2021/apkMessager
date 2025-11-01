package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* loaded from: classes9.dex */
public final class O8Y implements Runnable {
    public static final String __redex_internal_original_name = "PaymentPinFragmentViewModel$1";
    public final /* synthetic */ C46899MVk A00;

    public O8Y(C46899MVk c46899MVk) {
        this.A00 = c46899MVk;
    }

    @Override // java.lang.Runnable
    public void run() {
        C46899MVk c46899MVk = this.A00;
        C47792MoL c47792MoL = c46899MVk.A06;
        if (c47792MoL != null) {
            c47792MoL.A00.A02.setVisibility(8);
            try {
                ListenableFuture listenableFuture = c46899MVk.A07;
                if (listenableFuture == null || C1E6.A0B(listenableFuture) == null) {
                    return;
                }
                LTY.A05(c46899MVk.A06.A00);
            } catch (ExecutionException e) {
                C18960nH.A0H("PaymentPinFragmentViewModel", "fetch api failed", e);
            }
        }
    }
}
