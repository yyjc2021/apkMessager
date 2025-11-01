package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H15 implements InterfaceC36431HSl, Serializable, Cloneable {
    public H4N lastMissedCallData;
    public C35827H3r threadKey;
    public static final C58942lE A01 = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A00 = ECK.A0v("lastMissedCallData", (byte) 12);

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
        if (this.lastMissedCallData != null) {
            abstractC30253EFc.A0y(A00);
            this.lastMissedCallData.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H15) {
                    H15 h15 = (H15) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h15.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        H4N h4n = this.lastMissedCallData;
                        boolean zA1S2 = AnonymousClass001.A1S(h4n);
                        H4N h4n2 = h15.lastMissedCallData;
                        if (!GTE.A05(h4n, h4n2, zA1S2, AnonymousClass001.A1S(h4n2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.threadKey, this.lastMissedCallData);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
