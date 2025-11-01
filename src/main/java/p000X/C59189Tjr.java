package p000X;

import java.io.Serializable;

/* renamed from: X.Tjr */
/* loaded from: classes11.dex */
public final class C59189Tjr implements InterfaceC36431HSl, Serializable, Cloneable {
    public SLl data;
    public SY5 type;
    public static final C58942lE A01 = AbstractC56226RyZ.A0Z();
    public static final C58942lE A00 = ECF.A0z("data", (byte) 12, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.type != null) {
            abstractC30253EFc.A0y(A01);
            SY5 sy5 = this.type;
            abstractC30253EFc.A0w(sy5 == null ? 0 : sy5.value);
        }
        if (this.data != null) {
            abstractC30253EFc.A0y(A00);
            this.data.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59189Tjr) {
                    C59189Tjr c59189Tjr = (C59189Tjr) obj;
                    SY5 sy5 = this.type;
                    boolean zA1S = AnonymousClass001.A1S(sy5);
                    SY5 sy52 = c59189Tjr.type;
                    if (GTE.A06(sy5, sy52, zA1S, AnonymousClass001.A1S(sy52))) {
                        SLl sLl = this.data;
                        boolean zA1S2 = AnonymousClass001.A1S(sLl);
                        SLl sLl2 = c59189Tjr.data;
                        if (!GTE.A05(sLl, sLl2, zA1S2, AnonymousClass001.A1S(sLl2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.type, this.data);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
