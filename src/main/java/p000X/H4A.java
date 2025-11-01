package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4A implements InterfaceC36431HSl, Serializable, Cloneable {
    public String messageId;
    public C35772H1o suggestionsData;
    public C35827H3r threadKey;
    public static final C58942lE A02 = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A00 = ECK.A0k();
    public static final C58942lE A01 = ECK.A0w("suggestionsData", (byte) 12);

    public static void A00(H4A h4a) {
        if (h4a.threadKey == null) {
            throw FEj.A00(h4a);
        }
        if (h4a.messageId == null) {
            throw FEj.A02(h4a, "Required field 'messageId' was not present! Struct: ");
        }
        if (h4a.suggestionsData == null) {
            throw FEj.A02(h4a, "Required field 'suggestionsData' was not present! Struct: ");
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
        if (this.suggestionsData != null) {
            abstractC30253EFc.A0y(A01);
            this.suggestionsData.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4A) {
                    H4A h4a = (H4A) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h4a.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.messageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h4a.messageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            C35772H1o c35772H1o = this.suggestionsData;
                            boolean zA1S3 = AnonymousClass001.A1S(c35772H1o);
                            C35772H1o c35772H1o2 = h4a.suggestionsData;
                            if (!GTE.A05(c35772H1o, c35772H1o2, zA1S3, AnonymousClass001.A1S(c35772H1o2))) {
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
        return ECK.A06(this.threadKey, this.messageId, this.suggestionsData);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
