package p000X;

import java.util.concurrent.Future;

/* loaded from: classes10.dex */
public final class P06 extends AbstractC88564Au {
    public final /* synthetic */ P05 A00;
    public final /* synthetic */ InterfaceC55861RrF A01;
    public final /* synthetic */ Future A02;

    public P06(P05 p05, InterfaceC55861RrF interfaceC55861RrF, Future future) {
        this.A00 = p05;
        this.A02 = future;
        this.A01 = interfaceC55861RrF;
    }

    @Override // p000X.AbstractC88564Au
    public void A00() {
        if (this.A02.cancel(false)) {
            this.A01.BtI();
        }
    }
}
