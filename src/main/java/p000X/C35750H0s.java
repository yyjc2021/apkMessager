package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H0s, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35750H0s implements InterfaceC36431HSl, Serializable, Cloneable {
    public List entities;
    public FPO type;
    public static final C58942lE A01 = ECF.A0z("type", (byte) 8, 1);
    public static final C58942lE A00 = ECF.A0z("entities", (byte) 15, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.type != null) {
            abstractC30253EFc.A0y(A01);
            FPO fpo = this.type;
            abstractC30253EFc.A0w(fpo == null ? 0 : fpo.value);
        }
        if (this.entities != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.entities);
            Iterator it = this.entities.iterator();
            while (it.hasNext()) {
                ((C35825H3p) it.next()).DM3(abstractC30253EFc);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35750H0s) {
                    C35750H0s c35750H0s = (C35750H0s) obj;
                    FPO fpo = this.type;
                    boolean zA1S = AnonymousClass001.A1S(fpo);
                    FPO fpo2 = c35750H0s.type;
                    if (GTE.A06(fpo, fpo2, zA1S, AnonymousClass001.A1S(fpo2))) {
                        List list = this.entities;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = c35750H0s.entities;
                        if (!GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.type, this.entities);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
