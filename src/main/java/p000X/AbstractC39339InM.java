package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.InM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC39339InM extends C45Z implements ListenableFuture {
    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable listener, Executor exec) {
        ((AbstractC39338InL) this).A00.addListener(listener, exec);
    }
}
