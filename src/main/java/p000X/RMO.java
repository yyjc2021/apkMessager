package p000X;

/* loaded from: classes10.dex */
public final class RMO implements Runnable {
    public static final String __redex_internal_original_name = "UploadJobImpl$registerNetworkMonitor$1";
    public final /* synthetic */ C51309Oq8 A00;

    public RMO(C51309Oq8 c51309Oq8) {
        this.A00 = c51309Oq8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.A00.A0A;
        synchronized (obj) {
            C24750yX.A0K(obj, C18M.A00(224));
            obj.notifyAll();
        }
    }
}
