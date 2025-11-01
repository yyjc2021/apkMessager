package p000X;

import com.facebook.messaging.memories.model.MemoryListItemModel;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.3U9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3U9 implements InterfaceC76023eN {
    public ImmutableList A00;

    @Override // p000X.InterfaceC76023eN
    public ListenableFuture ATr(String str) {
        ListenableFuture listenableFutureA09 = C1E6.A09(((MemoryListItemModel) C18N.A0p(this.A00)).A03);
        C24750yX.A0C(listenableFutureA09);
        return listenableFutureA09;
    }
}
