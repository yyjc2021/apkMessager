package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H14 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean isAllUnreadMessageMissedCallXma;
    public C35827H3r threadKey;
    public static final C58942lE A01 = ECK.A0l();
    public static final C58942lE A00 = ECK.A0u("isAllUnreadMessageMissedCallXma");

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.isAllUnreadMessageMissedCallXma == null) {
            throw FEj.A02(this, "Required field 'isAllUnreadMessageMissedCallXma' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A01);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.isAllUnreadMessageMissedCallXma != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isAllUnreadMessageMissedCallXma);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H14) {
                    H14 h14 = (H14) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h14.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Boolean bool = this.isAllUnreadMessageMissedCallXma;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = h14.isAllUnreadMessageMissedCallXma;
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
        return ECK.A05(this.threadKey, this.isAllUnreadMessageMissedCallXma);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
