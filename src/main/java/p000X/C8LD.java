package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* renamed from: X.8LD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8LD {
    public final ListenableFuture A00;
    public final boolean A01;

    public C8LD(InterfaceC22266Aim interfaceC22266Aim) {
        this.A00 = C1E6.A09(interfaceC22266Aim);
        this.A01 = true;
    }

    @NeverInline
    public final InterfaceC22266Aim A00() {
        try {
            return (InterfaceC22266Aim) this.A00.get();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (CancellationException e2) {
            C18960nH.A0H("ConferenceCallPromise", "getConferenceCall canceled. ", e2);
            return null;
        } catch (ExecutionException e3) {
            throw new RuntimeException(e3);
        }
    }

    public C8LD(ListenableFuture listenableFuture, boolean z) {
        this.A00 = listenableFuture;
        this.A01 = !z;
    }
}
