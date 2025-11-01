package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H42 implements InterfaceC36431HSl, Serializable, Cloneable {
    public String messageId;
    public String secondaryLanguageBody;
    public C35827H3r threadKey;
    public static final C58942lE A02 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("messageId", (byte) 11, 2);
    public static final C58942lE A01 = ECK.A0w("secondaryLanguageBody", (byte) 11);

    public static void A00(H42 h42) {
        if (h42.threadKey == null) {
            throw FEj.A00(h42);
        }
        if (h42.messageId == null) {
            throw FEj.A02(h42, "Required field 'messageId' was not present! Struct: ");
        }
        if (h42.secondaryLanguageBody == null) {
            throw FEj.A02(h42, "Required field 'secondaryLanguageBody' was not present! Struct: ");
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
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.messageId);
        }
        if (this.secondaryLanguageBody != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.secondaryLanguageBody);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H42) {
                    H42 h42 = (H42) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h42.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.messageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h42.messageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.secondaryLanguageBody;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = h42.secondaryLanguageBody;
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
        return ECK.A06(this.threadKey, this.messageId, this.secondaryLanguageBody);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
