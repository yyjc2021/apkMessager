package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H1Q implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean shouldShowInviteScreen;
    public C35827H3r threadKey;
    public static final C58942lE A01 = ECK.A0l();
    public static final C58942lE A00 = ECK.A0u("shouldShowInviteScreen");

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.shouldShowInviteScreen == null) {
            throw FEj.A02(this, "Required field 'shouldShowInviteScreen' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A01);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.shouldShowInviteScreen != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.shouldShowInviteScreen);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H1Q) {
                    H1Q h1q = (H1Q) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h1q.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Boolean bool = this.shouldShowInviteScreen;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = h1q.shouldShowInviteScreen;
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
        return ECK.A05(this.threadKey, this.shouldShowInviteScreen);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
