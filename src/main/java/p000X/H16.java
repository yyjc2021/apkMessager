package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H16 implements InterfaceC36431HSl, Serializable, Cloneable {
    public FP3 leadIntentType;
    public C35827H3r threadKey;
    public static final C58942lE A01 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("leadIntentType", (byte) 8, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.leadIntentType == null) {
            throw FEj.A02(this, "Required field 'leadIntentType' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A01);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.leadIntentType != null) {
            abstractC30253EFc.A0y(A00);
            FP3 fp3 = this.leadIntentType;
            abstractC30253EFc.A0w(fp3 == null ? 0 : fp3.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H16) {
                    H16 h16 = (H16) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h16.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        FP3 fp3 = this.leadIntentType;
                        boolean zA1S2 = AnonymousClass001.A1S(fp3);
                        FP3 fp32 = h16.leadIntentType;
                        if (!GTE.A06(fp3, fp32, zA1S2, AnonymousClass001.A1S(fp32))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.threadKey, this.leadIntentType);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
