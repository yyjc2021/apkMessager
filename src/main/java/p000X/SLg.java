package p000X;

import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes11.dex */
public final class SLg extends HU3 {
    public final /* synthetic */ C56628SMg A00;

    public SLg(C56628SMg c56628SMg) {
        this.A00 = c56628SMg;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVU(C113475Ty c113475Ty) {
        this.A00.setVisibility(0);
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        if (c113475Ty.A09.A00 == 0.0d) {
            this.A00.setVisibility(8);
        }
        C56628SMg c56628SMg = this.A00;
        SettableFuture settableFuture = c56628SMg.A08;
        if (settableFuture != null) {
            settableFuture.set(null);
            c56628SMg.A08 = null;
        }
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        C56628SMg.A01(this.A00);
    }
}
