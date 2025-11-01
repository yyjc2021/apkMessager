package p000X;

import com.facebook.common.callercontext.CallerContextable;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* renamed from: X.2hj */
/* loaded from: classes2.dex */
public final class C57412hj implements CallerContextable {
    public static final String __redex_internal_original_name = "ZeroBalanceRequestMaker";
    public final C273418w A01 = C273518x.A00(16397);
    public final C273418w A02 = C273318u.A00(132698);
    public final C273418w A00 = C273318u.A00(132697);

    public final ListenableFuture A00(final String str) {
        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) C273418w.A0D(this.A01)).submit(new Callable() { // from class: X.5F4
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                return ((C5F5) C273418w.A0D(this.A00.A02)).A00(str);
            }
        });
        C24750yX.A0C(listenableFutureSubmit);
        return listenableFutureSubmit;
    }
}
