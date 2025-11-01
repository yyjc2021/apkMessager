package p000X;

import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.H3p, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35825H3p implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("name", (byte) 11, 1);
    public static final C58942lE A01 = ECK.A0v("value", (byte) 11);
    public String name;
    public String value;

    public static C35825H3p A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        String strA0l = null;
        String strA0l2 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                C35825H3p c35825H3p = new C35825H3p();
                c35825H3p.name = strA0l;
                c35825H3p.value = strA0l2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35825H3p;
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s == 2 && b == 11) {
                    strA0l2 = abstractC30253EFc.A0l();
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 11) {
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
        if (this.name != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.name);
        }
        if (this.value != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35825H3p) {
                    C35825H3p c35825H3p = (C35825H3p) obj;
                    String str = this.name;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35825H3p.name;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.value;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = c35825H3p.value;
                        if (!GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.name, this.value);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
