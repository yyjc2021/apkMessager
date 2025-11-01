package p000X;

import android.os.SystemClock;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.1Qo */
/* loaded from: classes2.dex */
public final class C30951Qo implements InterfaceC09760Mm {
    public static boolean A00;
    public static final C30951Qo A01 = new C30951Qo();
    public static final Map A03 = new LinkedHashMap();
    public static final Map A02 = new LinkedHashMap();

    @NeverInline
    public static final Long A00(Map map, int i, int i2) {
        return (Long) map.remove(new C03R(Integer.valueOf(i), Integer.valueOf(i2)));
    }

    @Override // p000X.InterfaceC09760Mm
    public void Cn7(int i, int i2, String str, int i3) {
    }

    @Override // p000X.InterfaceC09760Mm
    public void Cn8(int i, int i2, String str, String str2) {
    }

    @Override // p000X.InterfaceC09760Mm
    public void Cn9(int i, int i2) {
        CnA(i, i2);
    }

    @Override // p000X.InterfaceC09760Mm
    public void CnA(int i, int i2) {
        if (A00) {
            synchronized (this) {
                A00(A02, i, i2);
                A00(A03, i, i2);
            }
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public void CnB(int i, int i2, String str, long j) {
    }

    @Override // p000X.InterfaceC09760Mm
    public void CnC(int i, int i2, boolean z) {
        Map map;
        Long lValueOf;
        C03R c03r;
        if (A00) {
            synchronized (this) {
                if (z) {
                    map = A02;
                    lValueOf = Long.valueOf(SystemClock.elapsedRealtimeNanos());
                    c03r = new C03R(Integer.valueOf(i), Integer.valueOf(i2));
                } else {
                    map = A03;
                    lValueOf = Long.valueOf(SystemClock.elapsedRealtimeNanos());
                    c03r = new C03R(Integer.valueOf(i), Integer.valueOf(i2));
                }
                map.put(c03r, lValueOf);
            }
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public void CnD() {
        if (A00) {
            synchronized (this) {
                A02.clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0016 A[PHI: r4
      0x0016: PHI (r4v1 java.lang.Long) = (r4v0 java.lang.Long), (r4v2 java.lang.Long) binds: [B:25:0x0011, B:27:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC09760Mm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CnE(int i, int i2, boolean z) {
        if (A00) {
            synchronized (this) {
                Map map = A02;
                Long lA00 = A00(map, i, i2);
                Map map2 = A03;
                Long lA002 = A00(map2, i, i2);
                if (lA00 == null) {
                    lA00 = lA002;
                    if (lA002 != null) {
                        if (z) {
                            map.put(C18O.A0y(Integer.valueOf(i), i2), lA00);
                        } else {
                            map2.put(new C03R(Integer.valueOf(i), Integer.valueOf(i2)), lA00);
                        }
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public void D3k(C0N2 c0n2) {
    }
}
