package p000X;

import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.GtW, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35507GtW implements C4FM {
    public final /* synthetic */ C37061is A00;
    public final /* synthetic */ SettableFuture A01;
    public final /* synthetic */ AtomicBoolean A02;

    public C35507GtW(C37061is c37061is, SettableFuture settableFuture, AtomicBoolean atomicBoolean) {
        this.A02 = atomicBoolean;
        this.A00 = c37061is;
        this.A01 = settableFuture;
    }

    @Override // p000X.C4FM
    public final void Bt1(CancellationException cancellationException) {
        if (this.A02.getAndSet(true)) {
            this.A01.setException(cancellationException);
            return;
        }
        C18960nH.A0F(C34679GdX.__redex_internal_original_name, "Operation cancelled. Retry ThreadListLoader.startLoad.");
        this.A00.A0A(C28L.A00(C34679GdX.A09, EnumC28201Db.A02, 0, false, false, false));
    }
}
