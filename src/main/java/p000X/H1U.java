package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H1U implements InterfaceC36431HSl, Serializable, Cloneable {
    public H5C message;
    public C35827H3r threadKey;
    public static final C58942lE A01 = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A00 = ECK.A0v("message", (byte) 12);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A01(this, "Required field 'threadKey' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A01);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.message != null) {
            abstractC30253EFc.A0y(A00);
            this.message.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H1U) {
                    H1U h1u = (H1U) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h1u.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        H5C h5c = this.message;
                        boolean zA1S2 = AnonymousClass001.A1S(h5c);
                        H5C h5c2 = h1u.message;
                        if (!GTE.A05(h5c, h5c2, zA1S2, AnonymousClass001.A1S(h5c2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.threadKey, this.message);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
