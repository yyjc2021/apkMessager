package p000X;

import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.ABr, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21187ABr implements InterfaceC75783dc {
    public final /* synthetic */ String A00;
    public final /* synthetic */ String A01;

    public C21187ABr(String str, String str2) {
        this.A01 = str;
        this.A00 = str2;
    }

    @Override // p000X.InterfaceC75783dc
    public ListenableFuture ATJ(ImmutableList immutableList) {
        C1CP c1cp = new C1CP();
        c1cp.A04(this.A01);
        String str = this.A00;
        c1cp.A0P = str != null ? C1CR.A05 : C1CR.A03;
        c1cp.A1O = str;
        ListenableFuture listenableFutureA09 = C1E6.A09(ImmutableList.m411of((Object) new User(c1cp)));
        C24750yX.A0C(listenableFutureA09);
        return listenableFutureA09;
    }
}
