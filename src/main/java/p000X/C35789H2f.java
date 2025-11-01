package p000X;

import java.io.Serializable;

/* renamed from: X.H2f, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35789H2f implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long businessPageId;
    public String ctaText;
    public String subtitle;
    public String targetUrl;
    public String title;
    public static final C58942lE A00 = ECF.A0z("businessPageId", (byte) 10, 1);
    public static final C58942lE A04 = ECK.A11("title", HIL.A00(31), (byte) 11);
    public static final C58942lE A02 = ECK.A12("subtitle", HIL.A00(32), (byte) 11);
    public static final C58942lE A01 = ECH.A0X("ctaText", (byte) 11);
    public static final C58942lE A03 = new C58942lE("targetUrl", HIL.A00(33), (byte) 11, 5);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.businessPageId == null) {
            throw FEj.A01(this, "Required field 'businessPageId' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.businessPageId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.businessPageId);
        }
        if (this.title != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.title);
        }
        if (this.subtitle != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.subtitle);
        }
        if (this.ctaText != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.ctaText);
        }
        if (this.targetUrl != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.targetUrl);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35789H2f) {
                    C35789H2f c35789H2f = (C35789H2f) obj;
                    Long l = this.businessPageId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35789H2f.businessPageId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.title;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35789H2f.title;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.subtitle;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c35789H2f.subtitle;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                String str5 = this.ctaText;
                                boolean zA1S4 = AnonymousClass001.A1S(str5);
                                String str6 = c35789H2f.ctaText;
                                if (GTE.A0D(str5, str6, zA1S4, AnonymousClass001.A1S(str6))) {
                                    String str7 = this.targetUrl;
                                    boolean zA1S5 = AnonymousClass001.A1S(str7);
                                    String str8 = c35789H2f.targetUrl;
                                    if (!GTE.A0D(str7, str8, zA1S5, AnonymousClass001.A1S(str8))) {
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
        return ECK.A08(this.businessPageId, this.title, this.subtitle, this.ctaText, this.targetUrl);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
