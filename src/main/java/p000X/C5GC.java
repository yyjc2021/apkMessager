package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.5GC */
/* loaded from: classes4.dex */
public final class C5GC implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = new C58942lE("traceInfo", (byte) 11, 1);
    public final String traceInfo;

    public C5GC(String str) {
        this.traceInfo = str;
    }

    public static C5GC A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0n();
        String strA0l = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                return new C5GC(strA0l);
            }
            if (c58942lEA0h.A03 == 1 && b == 11) {
                strA0l = abstractC30253EFc.A0l();
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.traceInfo != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.traceInfo);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C5GC) {
                    String str = this.traceInfo;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = ((C5GC) obj).traceInfo;
                    if (!GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.traceInfo});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
