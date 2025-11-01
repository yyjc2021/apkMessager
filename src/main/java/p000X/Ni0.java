package p000X;

import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes9.dex */
public final class Ni0 implements OTP {
    public final /* synthetic */ SettableFuture A00;

    public Ni0(SettableFuture settableFuture) {
        this.A00 = settableFuture;
    }

    @Override // p000X.OTP
    public final void C2b(NjK njK) {
        C24750yX.A0G(njK, 0);
        this.A00.set(njK);
    }
}
