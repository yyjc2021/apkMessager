package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2L implements InterfaceC36431HSl, Serializable, Cloneable {
    public H2K replyToItemId;
    public C35736H0e replyToMessageId;
    public EnumC32555FPf status;
    public static final C58942lE A01 = ECF.A0z("replyToMessageId", (byte) 12, 1);
    public static final C58942lE A02 = ECF.A0z("status", (byte) 8, 2);
    public static final C58942lE A00 = ECK.A0w("replyToItemId", (byte) 12);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.replyToMessageId == null) {
            throw FEj.A02(this, "Required field 'replyToMessageId' was not present! Struct: ");
        }
        if (this.status == null) {
            throw FEj.A02(this, "Required field 'status' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.replyToMessageId != null) {
            abstractC30253EFc.A0y(A01);
            this.replyToMessageId.DM3(abstractC30253EFc);
        }
        if (this.status != null) {
            abstractC30253EFc.A0y(A02);
            EnumC32555FPf enumC32555FPf = this.status;
            abstractC30253EFc.A0w(enumC32555FPf == null ? 0 : enumC32555FPf.value);
        }
        if (this.replyToItemId != null) {
            abstractC30253EFc.A0y(A00);
            this.replyToItemId.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2L) {
                    H2L h2l = (H2L) obj;
                    C35736H0e c35736H0e = this.replyToMessageId;
                    boolean zA1S = AnonymousClass001.A1S(c35736H0e);
                    C35736H0e c35736H0e2 = h2l.replyToMessageId;
                    if (GTE.A05(c35736H0e, c35736H0e2, zA1S, AnonymousClass001.A1S(c35736H0e2))) {
                        EnumC32555FPf enumC32555FPf = this.status;
                        boolean zA1S2 = AnonymousClass001.A1S(enumC32555FPf);
                        EnumC32555FPf enumC32555FPf2 = h2l.status;
                        if (GTE.A06(enumC32555FPf, enumC32555FPf2, zA1S2, AnonymousClass001.A1S(enumC32555FPf2))) {
                            H2K h2k = this.replyToItemId;
                            boolean zA1S3 = AnonymousClass001.A1S(h2k);
                            H2K h2k2 = h2l.replyToItemId;
                            if (!GTE.A05(h2k, h2k2, zA1S3, AnonymousClass001.A1S(h2k2))) {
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
        return ECK.A06(this.replyToMessageId, this.status, this.replyToItemId);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
