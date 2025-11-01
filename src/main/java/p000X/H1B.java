package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H1B implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean isLazy;
    public Long threadFbid;
    public static final C58942lE A01 = ECF.A0z("threadFbid", (byte) 10, 1);
    public static final C58942lE A00 = ECK.A0u("isLazy");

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
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.threadFbid);
        }
        if (this.isLazy != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isLazy);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H1B) {
                    H1B h1b = (H1B) obj;
                    Long l = this.threadFbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h1b.threadFbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Boolean bool = this.isLazy;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = h1b.isLazy;
                        if (!GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.threadFbid, this.isLazy);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
