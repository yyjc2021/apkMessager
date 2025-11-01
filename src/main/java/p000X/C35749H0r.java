package p000X;

import java.io.Serializable;

/* renamed from: X.H0r, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35749H0r implements InterfaceC36431HSl, Serializable, Cloneable {
    public SLm data;
    public EnumC32567FPr type;
    public static final C58942lE A01 = ECF.A0z("type", (byte) 8, 1);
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
            EnumC32567FPr enumC32567FPr = this.type;
            abstractC30253EFc.A0w(enumC32567FPr == null ? 0 : enumC32567FPr.value);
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
                if (obj instanceof C35749H0r) {
                    C35749H0r c35749H0r = (C35749H0r) obj;
                    EnumC32567FPr enumC32567FPr = this.type;
                    boolean zA1S = AnonymousClass001.A1S(enumC32567FPr);
                    EnumC32567FPr enumC32567FPr2 = c35749H0r.type;
                    if (GTE.A06(enumC32567FPr, enumC32567FPr2, zA1S, AnonymousClass001.A1S(enumC32567FPr2))) {
                        SLm sLm = this.data;
                        boolean zA1S2 = AnonymousClass001.A1S(sLm);
                        SLm sLm2 = c35749H0r.data;
                        if (!GTE.A05(sLm, sLm2, zA1S2, AnonymousClass001.A1S(sLm2))) {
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
