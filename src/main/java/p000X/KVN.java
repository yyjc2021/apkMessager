package p000X;

/* loaded from: classes8.dex */
public final class KVN implements Runnable {
    public static final String __redex_internal_original_name = "SubtitlesRequestAPI$onRequestComplete$1";
    public final /* synthetic */ C40798JSx A00;
    public final /* synthetic */ InterfaceC44537KyJ A01;

    public KVN(C40798JSx c40798JSx, InterfaceC44537KyJ interfaceC44537KyJ) {
        this.A01 = interfaceC44537KyJ;
        this.A00 = c40798JSx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC44537KyJ interfaceC44537KyJ = this.A01;
        if (interfaceC44537KyJ != null) {
            interfaceC44537KyJ.CPb(this.A00);
        }
    }
}
