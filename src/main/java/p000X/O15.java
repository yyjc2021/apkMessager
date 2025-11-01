package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ExecutorService;

/* loaded from: classes9.dex */
public final class O15 implements InterfaceC30112E8y {
    public long A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public BTP A04;
    public ExecutorService A05;

    @Override // p000X.InterfaceC30112E8y
    public /* bridge */ /* synthetic */ ListenableFuture DCL(Object obj) {
        BTP btp = this.A04;
        if (btp != null && C273418w.A01(this.A03) - this.A00 < 86400000) {
            return new C1FJ(new C27201CqW((ImmutableList) btp.A01, null));
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        C1E6.A0E(L9u.A00(this, settableFutureA0f, 37), ((C71T) C273418w.A0D(this.A02)).A03(this.A01, 0L), this.A05);
        this.A00 = C273418w.A01(this.A03);
        return settableFutureA0f;
    }
}
