package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H1E implements InterfaceC36431HSl, Serializable, Cloneable {
    public FPE muteState;
    public C35827H3r threadKey;
    public static final C58942lE A01 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("muteState", (byte) 8, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.muteState == null) {
            throw FEj.A02(this, "Required field 'muteState' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A01);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.muteState != null) {
            abstractC30253EFc.A0y(A00);
            FPE fpe = this.muteState;
            abstractC30253EFc.A0w(fpe == null ? 0 : fpe.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H1E) {
                    H1E h1e = (H1E) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h1e.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        FPE fpe = this.muteState;
                        boolean zA1S2 = AnonymousClass001.A1S(fpe);
                        FPE fpe2 = h1e.muteState;
                        if (!GTE.A06(fpe, fpe2, zA1S2, AnonymousClass001.A1S(fpe2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.threadKey, this.muteState);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
