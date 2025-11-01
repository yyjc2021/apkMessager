package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4Y implements InterfaceC36431HSl, Serializable, Cloneable {
    public Double confidence;
    public String sourceLanguage;
    public String targetLanguage;
    public String translatedText;
    public String translationId;
    public static final C58942lE A03 = new C58942lE("translatedText", HIL.A00(26), (byte) 11, 1);
    public static final C58942lE A01 = ECK.A11("sourceLanguage", HIL.A00(27), (byte) 11);
    public static final C58942lE A02 = ECK.A12("targetLanguage", HIL.A00(28), (byte) 11);
    public static final C58942lE A04 = ECF.A0z("translationId", (byte) 11, 4);
    public static final C58942lE A00 = ECH.A0Y("confidence", (byte) 4);

    public static void A00(H4Y h4y) {
        if (h4y.translatedText == null) {
            throw FEj.A02(h4y, "Required field 'translatedText' was not present! Struct: ");
        }
        if (h4y.sourceLanguage == null) {
            throw FEj.A02(h4y, "Required field 'sourceLanguage' was not present! Struct: ");
        }
        if (h4y.targetLanguage == null) {
            throw FEj.A02(h4y, "Required field 'targetLanguage' was not present! Struct: ");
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
        if (this.translatedText != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.translatedText);
        }
        if (this.sourceLanguage != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.sourceLanguage);
        }
        if (this.targetLanguage != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.targetLanguage);
        }
        if (this.translationId != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.translationId);
        }
        if (this.confidence != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A0u(this.confidence.doubleValue());
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4Y) {
                    H4Y h4y = (H4Y) obj;
                    String str = this.translatedText;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h4y.translatedText;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.sourceLanguage;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = h4y.sourceLanguage;
                        if (GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                            String str5 = this.targetLanguage;
                            boolean zA1S3 = AnonymousClass001.A1S(str5);
                            String str6 = h4y.targetLanguage;
                            if (GTE.A0D(str5, str6, zA1S3, AnonymousClass001.A1S(str6))) {
                                String str7 = this.translationId;
                                boolean zA1S4 = AnonymousClass001.A1S(str7);
                                String str8 = h4y.translationId;
                                if (GTE.A0D(str7, str8, zA1S4, AnonymousClass001.A1S(str8))) {
                                    Double d = this.confidence;
                                    boolean zA1S5 = AnonymousClass001.A1S(d);
                                    Double d2 = h4y.confidence;
                                    if (!GTE.A08(d, d2, zA1S5, AnonymousClass001.A1S(d2))) {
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
        return ECK.A08(this.translatedText, this.sourceLanguage, this.targetLanguage, this.translationId, this.confidence);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
