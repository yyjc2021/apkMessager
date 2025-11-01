package p000X;

import com.facebook.wearable.common.comms.hera.host.applinks.LinkedDeviceManager;
import com.meta.wearable.warp.core.utils.logging.WarpLog;

/* renamed from: X.Aq7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22707Aq7 implements InterfaceC44401Kw4 {
    public final /* synthetic */ LinkedDeviceManager A00;
    public final /* synthetic */ C03G A01;
    public final /* synthetic */ C03G A02;

    public C22707Aq7(LinkedDeviceManager linkedDeviceManager, C03G c03g, C03G c03g2) {
        this.A02 = c03g;
        this.A01 = c03g2;
        this.A00 = linkedDeviceManager;
    }

    @Override // p000X.InterfaceC44401Kw4
    public final void invoke(C46119Lqo c46119Lqo, J1K j1k) {
        WarpLog.Companion.m483i("Hera.MsgrPluginImpl", "Initial device discovery complete.");
        InterfaceC44401Kw4 interfaceC44401Kw4 = (InterfaceC44401Kw4) this.A02.element;
        if (interfaceC44401Kw4 != null) {
            this.A00.removeOnDeviceStateChangedListener(interfaceC44401Kw4);
        }
        C03G c03g = this.A01;
        InterfaceC880948m interfaceC880948m = (InterfaceC880948m) c03g.element;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        c03g.element = null;
    }
}
