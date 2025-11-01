package p000X;

import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.GGa */
/* loaded from: classes7.dex */
public abstract class AbstractC34277GGa {
    public static final GGZ A00 = GGZ.A00;

    public static final C34799GfW A00(InterfaceC36424HSe interfaceC36424HSe, ScheduledExecutorService scheduledExecutorService) {
        GGZ ggz = A00;
        C34799GfW c34799GfW = new C34799GfW();
        C35311Gpt c35311Gpt = new C35311Gpt(c34799GfW, 0);
        c34799GfW.A02 = c35311Gpt;
        c34799GfW.A03 = new C30239EEm();
        c34799GfW.A00 = interfaceC36424HSe;
        c34799GfW.A05 = scheduledExecutorService;
        c34799GfW.A01 = ggz;
        interfaceC36424HSe.A5S(c35311Gpt);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c34799GfW;
    }
}
