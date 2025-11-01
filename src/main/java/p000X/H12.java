package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H12 implements InterfaceC36431HSl, Serializable, Cloneable {
    public Integer groupNotifSettings;
    public C35827H3r threadKey;
    public static final C58942lE A01 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("groupNotifSettings", (byte) 8, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.groupNotifSettings == null) {
            throw FEj.A02(this, "Required field 'groupNotifSettings' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A01);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.groupNotifSettings != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.groupNotifSettings);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H12) {
                    H12 h12 = (H12) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h12.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Integer num = this.groupNotifSettings;
                        boolean zA1S2 = AnonymousClass001.A1S(num);
                        Integer num2 = h12.groupNotifSettings;
                        if (!GTE.A0A(num, num2, zA1S2, AnonymousClass001.A1S(num2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.threadKey, this.groupNotifSettings);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
