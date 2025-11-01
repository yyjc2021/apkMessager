package p000X;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Tjj, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59181Tjj implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("ranges", (byte) 15, 1);
    public List ranges;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.ranges != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.ranges);
            Iterator it = this.ranges.iterator();
            while (it.hasNext()) {
                ((C59212TkG) it.next()).DM3(abstractC30253EFc);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59181Tjj) {
                    List list = this.ranges;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = ((C59181Tjj) obj).ranges;
                    if (!GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.ranges);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
