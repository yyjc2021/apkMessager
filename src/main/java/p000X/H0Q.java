package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H0Q implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("threadFbid", (byte) 10, 1);
    public Long threadFbid;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadFbid == null) {
            throw FEj.A01(this, "Required field 'threadFbid' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadFbid != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.threadFbid);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H0Q) {
                    Long l = this.threadFbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = ((H0Q) obj).threadFbid;
                    if (!GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.threadFbid);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
