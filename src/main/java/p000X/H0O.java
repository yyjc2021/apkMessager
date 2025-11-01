package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H0O implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("newMessageCount", (byte) 10, 1);
    public Long newMessageCount;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.newMessageCount == null) {
            throw FEj.A01(this, "Required field 'newMessageCount' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.newMessageCount != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.newMessageCount);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H0O) {
                    Long l = this.newMessageCount;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = ((H0O) obj).newMessageCount;
                    if (!GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.newMessageCount);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
