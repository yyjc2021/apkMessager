package p000X;

import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes11.dex */
public final class SLh extends HU3 {
    public final /* synthetic */ TF2 A00;

    public SLh(TF2 tf2) {
        this.A00 = tf2;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        SettableFuture settableFuture = this.A00.A03;
        if (settableFuture != null) {
            settableFuture.set(null);
        }
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVX(C113475Ty c113475Ty) {
        SettableFuture settableFuture;
        if (c113475Ty.A0C()) {
            if (Math.abs(c113475Ty.A09.A00 - c113475Ty.A01) > c113475Ty.A00 || (settableFuture = this.A00.A03) == null) {
                return;
            }
            settableFuture.set(null);
        }
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        this.A00.A00.setAlpha((float) c113475Ty.A09.A00);
    }
}
