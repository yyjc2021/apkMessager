package p000X;

import com.facebook.memorytimeline.MemoryTimeline;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.0zD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0zD {
    public int A00;
    public int A01;
    public boolean A02;
    public final InterfaceC24070ws A03;
    public final InterfaceC09170Jg A04;
    public final C0z9 A05;
    public final InterfaceC09400Kn A06;
    public final Object A07;
    public final C0zA A08;
    public final Object A09;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0027 A[Catch: all -> 0x0031, PHI: r5
      0x0027: PHI (r5v2 com.facebook.memorytimeline.MemoryTimeline) = (r5v0 com.facebook.memorytimeline.MemoryTimeline), (r5v1 com.facebook.memorytimeline.MemoryTimeline) binds: [B:6:0x0007, B:15:0x0021] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:7:0x0009, B:8:0x000d, B:14:0x0020, B:21:0x002f, B:19:0x0026, B:20:0x0027, B:9:0x000e, B:12:0x0014, B:13:0x001e), top: B:27:0x0009, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(MemoryTimeline memoryTimeline, C0zD c0zD) {
        if (c0zD.A01 != 0) {
            synchronized (c0zD.A09) {
                if (memoryTimeline == null) {
                    C0zA c0zA = c0zD.A08;
                    synchronized (C0G2.class) {
                        if (C0G2.A00 == null && c0zA != null) {
                            C0G2.A01.add(new WeakReference(c0zA));
                        }
                        memoryTimeline = C0G2.A00;
                    }
                    if (memoryTimeline != null) {
                        c0zD.A02 = true;
                        memoryTimeline.A7i(c0zD.A03);
                    }
                }
            }
        }
    }

    public void A01() {
        MemoryTimeline memoryTimeline;
        synchronized (this.A07) {
        }
        synchronized (this.A09) {
            if (this.A02) {
                synchronized (C0G2.class) {
                    memoryTimeline = C0G2.A00;
                }
                if (memoryTimeline != null) {
                    memoryTimeline.Cpc(this.A03);
                    this.A02 = false;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0z9] */
    public C0zD(InterfaceC09400Kn interfaceC09400Kn, int i) {
        Object objA0S = AnonymousClass001.A0S();
        this.A07 = objA0S;
        this.A09 = AnonymousClass001.A0S();
        this.A00 = 0;
        this.A01 = 0;
        this.A02 = false;
        this.A05 = new Object() { // from class: X.0z9
        };
        this.A08 = new C0zA(this);
        this.A04 = new InterfaceC09170Jg() { // from class: X.0zB
            @Override // p000X.InterfaceC09840My
            public void BoP(C04O c04o) {
                C0zD c0zD = this.A00;
                if ((c0zD.A00 & 4) == 0 || c04o != C04O.RED) {
                    return;
                }
                c0zD.A06.onTrigger();
                synchronized (C24100wv.class) {
                }
            }

            @Override // p000X.C0JR
            public void CAh(C04O c04o) {
                C0zD c0zD = this.A00;
                if ((c0zD.A00 & 1) == 0 || c04o != C04O.RED) {
                    return;
                }
                c0zD.A06.onTrigger();
                synchronized (C24100wv.class) {
                }
            }

            @Override // p000X.C0KZ
            public void CZ6(C04O c04o) {
                C0zD c0zD = this.A00;
                if ((c0zD.A00 & 2) == 0 || c04o != C04O.RED) {
                    return;
                }
                c0zD.A06.onTrigger();
                synchronized (C24100wv.class) {
                }
            }
        };
        this.A03 = new InterfaceC24070ws() { // from class: X.0zC
            @Override // p000X.InterfaceC24070ws
            public int BAU() {
                return 2;
            }

            @Override // p000X.InterfaceC24070ws
            public void CHT(MemoryTimeline memoryTimeline, C10470Pv c10470Pv) {
                C10460Pt c10460Pt;
                C0G0 c0g0 = C0G0.A16;
                Map map = c10470Pv.A02;
                if (map == null || (c10460Pt = (C10460Pt) map.get(c0g0)) == null) {
                    return;
                }
                double d = (c10460Pt.A00 * 100.0d) / c10460Pt.A01;
                C0zD c0zD = this.A00;
                if (d >= c0zD.A01) {
                    c0zD.A06.onTrigger();
                    memoryTimeline.Cpc(c0zD.A03);
                }
            }

            @Override // p000X.InterfaceC24070ws
            public boolean DLO() {
                return true;
            }

            @Override // p000X.InterfaceC24070ws
            public void C3b(C0QZ c0qz) {
            }
        };
        this.A06 = interfaceC09400Kn;
        if ((i & 1) != 0) {
            int i2 = (i & (-256)) >> 8;
            this.A00 = i2;
            if (i2 != 0) {
                synchronized (objA0S) {
                    C0z9 c0z9 = this.A05;
                    synchronized (C24100wv.class) {
                        if (c0z9 != null) {
                            C24100wv.A00.add(new WeakReference(c0z9));
                        }
                    }
                }
            }
        }
        if ((i & 2) != 0) {
            this.A01 = (i & (-256)) >> 8;
            A00(null, this);
        }
    }
}
