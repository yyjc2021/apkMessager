package p000X;

import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.H3s */
/* loaded from: classes7.dex */
public final class C35828H3s implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("first64Bits", (byte) 10, 1);
    public static final C58942lE A01 = ECK.A0v("second64Bits", (byte) 10);
    public Long first64Bits;
    public Long second64Bits;

    public static C35828H3s A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        Long lA0C = null;
        Long lA0C2 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                break;
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s == 2 && b == 10) {
                    lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 10) {
                lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
        abstractC30253EFc.A0p();
        C35828H3s c35828H3s = new C35828H3s();
        c35828H3s.first64Bits = lA0C;
        c35828H3s.second64Bits = lA0C2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (lA0C != null) {
            return c35828H3s;
        }
        throw FEj.A01(c35828H3s, "Required field 'first64Bits' was not present! Struct: ");
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.first64Bits == null) {
            throw FEj.A01(this, "Required field 'first64Bits' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.first64Bits != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.first64Bits);
        }
        if (this.second64Bits != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.second64Bits);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35828H3s) {
                    C35828H3s c35828H3s = (C35828H3s) obj;
                    Long l = this.first64Bits;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35828H3s.first64Bits;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.second64Bits;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c35828H3s.second64Bits;
                        if (!GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.first64Bits, this.second64Bits);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
