package p000X;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.1FI, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1FI implements Runnable {
    public static final String __redex_internal_original_name = "AbstractFuture$SetFuture";
    public final AbstractC62992t9 A00;
    public final ListenableFuture A01;

    public C1FI(AbstractC62992t9 owner, ListenableFuture future) {
        this.A00 = owner;
        this.A01 = future;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC62992t9 abstractC62992t9 = this.A00;
        boolean z = AbstractC62992t9.GENERATE_CANCELLATION_CAUSES;
        if (abstractC62992t9.value == this) {
            if (AbstractC62992t9.ATOMIC_HELPER.A06(abstractC62992t9, this, AbstractC62992t9.getFutureValue(this.A01))) {
                AbstractC62992t9.complete(abstractC62992t9, false);
            }
        }
    }
}
