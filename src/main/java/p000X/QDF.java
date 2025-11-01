package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QDF {
    public static final InterfaceC56034Rui A00;
    public static final InterfaceC56034Rui A01;
    public static final InterfaceC56034Rui A02;
    public static final InterfaceC56034Rui A03;

    static {
        C58677Tap c58677Tap = new C58677Tap();
        c58677Tap.A00 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c58677Tap;
        C58677Tap c58677Tap2 = new C58677Tap();
        c58677Tap2.A00 = 1007;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c58677Tap2;
        C58677Tap c58677Tap3 = new C58677Tap();
        c58677Tap3.A00 = 1008;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c58677Tap3;
        C58677Tap c58677Tap4 = new C58677Tap();
        c58677Tap4.A00 = 1002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c58677Tap4;
    }
}
