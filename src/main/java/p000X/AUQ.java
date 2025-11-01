package p000X;

import android.view.ViewGroup;

/* loaded from: classes5.dex */
public final class AUQ implements Runnable {
    public static final String __redex_internal_original_name = "FbGrootPlayer$prepareWithVideoState$1";
    public final /* synthetic */ ViewGroup A00;
    public final /* synthetic */ C167327sI A01;
    public final /* synthetic */ InterfaceC162837jT A02;

    public AUQ(ViewGroup viewGroup, C167327sI c167327sI, InterfaceC162837jT interfaceC162837jT) {
        this.A01 = c167327sI;
        this.A00 = viewGroup;
        this.A02 = interfaceC162837jT;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C167327sI.A0I(this.A00, EnumC1736588z.A03, this.A01, null, null, null);
    }
}
