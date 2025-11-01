package p000X;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.4E6, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4E6 extends C4AL {
    public static C4E6 A03(ListenableFuture future) {
        return future instanceof C4E6 ? (C4E6) future : new C120275lg(future);
    }
}
