package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H40 implements InterfaceC36431HSl, Serializable, Cloneable {
    public String assignedAdminId;
    public String assignedAdminPictureUri;
    public C35827H3r threadKey;
    public static final C58942lE A02 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("assignedAdminId", (byte) 11, 2);
    public static final C58942lE A01 = ECK.A0w("assignedAdminPictureUri", (byte) 11);

    public static void A00(H40 h40) {
        if (h40.threadKey == null) {
            throw FEj.A00(h40);
        }
        if (h40.assignedAdminId == null) {
            throw FEj.A02(h40, "Required field 'assignedAdminId' was not present! Struct: ");
        }
        if (h40.assignedAdminPictureUri == null) {
            throw FEj.A02(h40, "Required field 'assignedAdminPictureUri' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A00(this);
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A02);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.assignedAdminId != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.assignedAdminId);
        }
        if (this.assignedAdminPictureUri != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.assignedAdminPictureUri);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H40) {
                    H40 h40 = (H40) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h40.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.assignedAdminId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h40.assignedAdminId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.assignedAdminPictureUri;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = h40.assignedAdminPictureUri;
                            if (!GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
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
        return ECK.A06(this.threadKey, this.assignedAdminId, this.assignedAdminPictureUri);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
