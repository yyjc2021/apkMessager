package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4W implements InterfaceC36431HSl, Serializable, Cloneable {
    public String suggestionContent;
    public String suggestionType;
    public C35827H3r threadKey;
    public String triggerId;
    public Long triggeredTimestamp;
    public static final C58942lE A02 = ECK.A0l();
    public static final C58942lE A00 = ECF.A0z("suggestionContent", (byte) 11, 2);
    public static final C58942lE A01 = ECK.A0w("suggestionType", (byte) 11);
    public static final C58942lE A03 = ECF.A0z("triggeredTimestamp", (byte) 10, 4);
    public static final C58942lE A04 = ECH.A0Y("triggerId", (byte) 11);

    public static void A00(H4W h4w) {
        if (h4w.threadKey == null) {
            throw FEj.A00(h4w);
        }
        if (h4w.suggestionContent == null) {
            throw FEj.A02(h4w, "Required field 'suggestionContent' was not present! Struct: ");
        }
        if (h4w.suggestionType == null) {
            throw FEj.A02(h4w, "Required field 'suggestionType' was not present! Struct: ");
        }
        if (h4w.triggeredTimestamp == null) {
            throw FEj.A02(h4w, "Required field 'triggeredTimestamp' was not present! Struct: ");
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
        if (this.suggestionContent != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.suggestionContent);
        }
        if (this.suggestionType != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.suggestionType);
        }
        if (this.triggeredTimestamp != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.triggeredTimestamp);
        }
        if (this.triggerId != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.triggerId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4W) {
                    H4W h4w = (H4W) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h4w.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.suggestionContent;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h4w.suggestionContent;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.suggestionType;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = h4w.suggestionType;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                Long l = this.triggeredTimestamp;
                                boolean zA1S4 = AnonymousClass001.A1S(l);
                                Long l2 = h4w.triggeredTimestamp;
                                if (GTE.A0B(l, l2, zA1S4, AnonymousClass001.A1S(l2))) {
                                    String str5 = this.triggerId;
                                    boolean zA1S5 = AnonymousClass001.A1S(str5);
                                    String str6 = h4w.triggerId;
                                    if (!GTE.A0D(str5, str6, zA1S5, AnonymousClass001.A1S(str6))) {
                                    }
                                }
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
        return ECK.A08(this.threadKey, this.suggestionContent, this.suggestionType, this.triggeredTimestamp, this.triggerId);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
