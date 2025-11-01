package p000X;

import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes6.dex */
public final class DM2 implements InterfaceC75783dc {
    public final /* synthetic */ String A00;

    public DM2(String str) {
        this.A00 = str;
    }

    @Override // p000X.InterfaceC75783dc
    public ListenableFuture ATJ(ImmutableList immutableList) {
        C1CP c1cpA0g = AbstractC22352AkD.A0g();
        c1cpA0g.A04(this.A00);
        c1cpA0g.A0P = C1CR.A03;
        ListenableFuture listenableFutureA09 = C1E6.A09(ImmutableList.m411of((Object) new User(c1cpA0g)));
        C24750yX.A0C(listenableFutureA09);
        return listenableFutureA09;
    }
}
