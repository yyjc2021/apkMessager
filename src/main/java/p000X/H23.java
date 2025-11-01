package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H23 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean isPinned;
    public C35827H3r threadKey;
    public Long timestamp;
    public static final C58942lE A01 = ECK.A0l();
    public static final C58942lE A00 = ECK.A0u("isPinned");
    public static final C58942lE A02 = ECF.A0z("timestamp", (byte) 10, 3);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.isPinned == null) {
            throw FEj.A02(this, "Required field 'isPinned' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A01);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.isPinned != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isPinned);
        }
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H23) {
                    H23 h23 = (H23) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h23.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Boolean bool = this.isPinned;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = h23.isPinned;
                        if (GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                            Long l = this.timestamp;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = h23.timestamp;
                            if (!GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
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
        return ECK.A06(this.threadKey, this.isPinned, this.timestamp);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
