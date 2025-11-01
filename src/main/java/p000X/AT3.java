package p000X;

import android.view.ViewGroup;

/* loaded from: classes5.dex */
public final class AT3 implements Runnable {
    public static final String __redex_internal_original_name = "FbGrootPlayer$detachPlayerViewInternal$1";
    public final /* synthetic */ ViewGroup A00;
    public final /* synthetic */ InterfaceC22337Ajy A01;

    public AT3(ViewGroup viewGroup, InterfaceC22337Ajy interfaceC22337Ajy) {
        this.A01 = interfaceC22337Ajy;
        this.A00 = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC22337Ajy interfaceC22337Ajy = this.A01;
        if (interfaceC22337Ajy != null) {
            interfaceC22337Ajy.AO4(this.A00);
        }
    }
}
