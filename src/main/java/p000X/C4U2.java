package p000X;

import com.facebook.proxygen.ProxygenRadioMeter;

/* renamed from: X.4U2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4U2 {
    public InterfaceC12540aG A00;
    public C10070Od A01;
    public ProxygenRadioMeter A02;

    public static C14650dx A00(C0JF c0jf, boolean z) {
        C14650dx c14650dxA03 = c0jf.A03();
        ((C0J4) c14650dxA03.A0B(C0J4.class)).isAttributionEnabled = true;
        ((C0Ix) c14650dxA03.A0B(C0Ix.class)).isAttributionEnabled = true;
        ((C0CE) c14650dxA03.A0B(C0CE.class)).isAttributionEnabled = true;
        if (z) {
            C0SJ c0sj = c14650dxA03.mMetricsMap;
            int size = c0sj.size();
            for (int i = 0; i < size; i++) {
                c14650dxA03.A0F((Class) c0sj.A04(i), true);
            }
            ((C0Kd) c0jf.A00.get(C0J2.class)).A04(c14650dxA03.A0B(C0J2.class));
        }
        return c14650dxA03;
    }
}
