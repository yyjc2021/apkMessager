package p000X;

import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public final class HX0 extends AbstractC36510HWl {
    public WeakReference A00;
    public boolean A01;
    public final C22639Ap1 A02;
    public final HX1 A03;
    public final String A04;
    public final WeakHashMap A05;
    public final InterfaceC12750aj A06;
    public final InterfaceC12750aj A07;

    public HX0(C22639Ap1 c22639Ap1, InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2) {
        this.A02 = c22639Ap1;
        this.A06 = interfaceC12750aj;
        this.A07 = interfaceC12750aj2;
        String name = HX0.class.getName();
        C24750yX.A0C(name);
        this.A04 = name;
        this.A00 = AbstractC93734aB.A1C(null);
        this.A05 = new WeakHashMap();
        this.A03 = new HX1();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.HX0) */
    public static final synchronized void A00(InterfaceC44160Ks4 interfaceC44160Ks4, HX0 hx0, boolean z) {
        synchronized (hx0) {
            HUZ huz = (HUZ) interfaceC44160Ks4;
            if (huz != null) {
                HXA hxa = ((C1071251k) hx0.A07.get()).A01;
                if (hxa != null) {
                    hxa.A01.A01(huz);
                }
                if (z) {
                    hx0.A05.remove(interfaceC44160Ks4);
                }
            }
        }
    }
}
