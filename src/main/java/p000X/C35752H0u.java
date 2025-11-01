package p000X;

import java.io.Serializable;

/* renamed from: X.H0u, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35752H0u implements InterfaceC36431HSl, Serializable, Cloneable {
    public String groupAdminModelStatus;
    public C35827H3r threadKey;
    public static final C58942lE A01 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("groupAdminModelStatus", (byte) 11, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.groupAdminModelStatus == null) {
            throw FEj.A02(this, "Required field 'groupAdminModelStatus' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A01);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.groupAdminModelStatus != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.groupAdminModelStatus);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35752H0u) {
                    C35752H0u c35752H0u = (C35752H0u) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35752H0u.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.groupAdminModelStatus;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35752H0u.groupAdminModelStatus;
                        if (!GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.threadKey, this.groupAdminModelStatus);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
