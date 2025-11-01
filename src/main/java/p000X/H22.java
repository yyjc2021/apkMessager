package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H22 implements InterfaceC36431HSl, Serializable, Cloneable {
    public String messageId;
    public C35827H3r threadKey;
    public C32387FEp violation;
    public static final C58942lE A01 = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A00 = ECK.A0k();
    public static final C58942lE A02 = ECK.A0w("violation", (byte) 12);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A01);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.messageId);
        }
        if (this.violation != null) {
            abstractC30253EFc.A0y(A02);
            this.violation.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H22) {
                    H22 h22 = (H22) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h22.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.messageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h22.messageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            C32387FEp c32387FEp = this.violation;
                            boolean zA1S3 = AnonymousClass001.A1S(c32387FEp);
                            C32387FEp c32387FEp2 = h22.violation;
                            if (!GTE.A05(c32387FEp, c32387FEp2, zA1S3, AnonymousClass001.A1S(c32387FEp2))) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A06(this.threadKey, this.messageId, this.violation);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
