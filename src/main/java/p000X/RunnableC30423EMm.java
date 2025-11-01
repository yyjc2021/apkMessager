package p000X;

import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.EMm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC30423EMm implements Runnable {
    public static final String __redex_internal_original_name = "MsysContactAdapterImpl$3";
    public final /* synthetic */ C477928l A00;
    public final /* synthetic */ C475527g A01;
    public final /* synthetic */ InterfaceC90764Lk A02;
    public final /* synthetic */ InterfaceC76223ei A03;
    public final /* synthetic */ SettableFuture A04;

    public RunnableC30423EMm(C477928l c477928l, C475527g c475527g, InterfaceC90764Lk interfaceC90764Lk, InterfaceC76223ei interfaceC76223ei, SettableFuture settableFuture) {
        this.A01 = c475527g;
        this.A03 = interfaceC76223ei;
        this.A00 = c477928l;
        this.A04 = settableFuture;
        this.A02 = interfaceC90764Lk;
    }

    @Override // java.lang.Runnable
    public void run() {
        C475527g c475527g = this.A01;
        ((C23K) c475527g.A03.get()).A01(this.A03);
        C475527g.A03(this.A00, c475527g, ECr.A00(this, 56), null);
    }
}
