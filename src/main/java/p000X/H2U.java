package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2U implements InterfaceC36431HSl, Serializable, Cloneable {
    public String bottomColor;
    public String captionFontColor;
    public String dominantColor;
    public String topColor;
    public static final C58942lE A00 = ECF.A0z("bottomColor", (byte) 11, 1);
    public static final C58942lE A03 = ECK.A0v("topColor", (byte) 11);
    public static final C58942lE A01 = ECK.A0w("captionFontColor", (byte) 11);
    public static final C58942lE A02 = ECH.A0X("dominantColor", (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.bottomColor != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.bottomColor);
        }
        if (this.topColor != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.topColor);
        }
        if (this.captionFontColor != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.captionFontColor);
        }
        if (this.dominantColor != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.dominantColor);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2U) {
                    H2U h2u = (H2U) obj;
                    String str = this.bottomColor;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h2u.bottomColor;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.topColor;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = h2u.topColor;
                        if (GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                            String str5 = this.captionFontColor;
                            boolean zA1S3 = AnonymousClass001.A1S(str5);
                            String str6 = h2u.captionFontColor;
                            if (GTE.A0D(str5, str6, zA1S3, AnonymousClass001.A1S(str6))) {
                                String str7 = this.dominantColor;
                                boolean zA1S4 = AnonymousClass001.A1S(str7);
                                String str8 = h2u.dominantColor;
                                if (!GTE.A0D(str7, str8, zA1S4, AnonymousClass001.A1S(str8))) {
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
        return ECK.A07(this.bottomColor, this.topColor, this.captionFontColor, this.dominantColor);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
