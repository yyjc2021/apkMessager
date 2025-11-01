package p000X;

import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Nqo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49573Nqo implements InterfaceC75783dc {
    public final /* synthetic */ User A00;

    public C49573Nqo(User user) {
        this.A00 = user;
    }

    @Override // p000X.InterfaceC75783dc
    public ListenableFuture ATJ(ImmutableList immutableList) {
        ListenableFuture listenableFutureA09 = C1E6.A09(ImmutableList.m411of((Object) this.A00));
        C24750yX.A0C(listenableFutureA09);
        return listenableFutureA09;
    }
}
