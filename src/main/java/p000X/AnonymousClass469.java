package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* renamed from: X.469, reason: invalid class name */
/* loaded from: classes3.dex */
public interface AnonymousClass469 extends ExecutorService {
    ListenableFuture DDl(Runnable task);

    ListenableFuture DDm(Callable task);

    ListenableFuture DDq(Object task, Runnable result);
}
