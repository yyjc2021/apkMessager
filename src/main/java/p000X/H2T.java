package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2T implements InterfaceC36431HSl, Serializable, Cloneable {
    public String emoji;
    public String magicWord;
    public EnumC32557FPh selectionType;
    public String timestampMS;
    public static final C58942lE A01 = ECF.A0z("magicWord", (byte) 11, 1);
    public static final C58942lE A03 = ECK.A0v("timestampMS", (byte) 11);
    public static final C58942lE A00 = ECK.A0w("emoji", (byte) 11);
    public static final C58942lE A02 = ECF.A0z("selectionType", (byte) 8, 4);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.magicWord == null) {
            throw FEj.A02(this, "Required field 'magicWord' was not present! Struct: ");
        }
        if (this.timestampMS == null) {
            throw FEj.A02(this, "Required field 'timestampMS' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.magicWord != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.magicWord);
        }
        if (this.timestampMS != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.timestampMS);
        }
        if (this.emoji != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.emoji);
        }
        if (this.selectionType != null) {
            abstractC30253EFc.A0y(A02);
            EnumC32557FPh enumC32557FPh = this.selectionType;
            abstractC30253EFc.A0w(enumC32557FPh == null ? 0 : enumC32557FPh.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2T) {
                    H2T h2t = (H2T) obj;
                    String str = this.magicWord;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h2t.magicWord;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.timestampMS;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = h2t.timestampMS;
                        if (GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                            String str5 = this.emoji;
                            boolean zA1S3 = AnonymousClass001.A1S(str5);
                            String str6 = h2t.emoji;
                            if (GTE.A0D(str5, str6, zA1S3, AnonymousClass001.A1S(str6))) {
                                EnumC32557FPh enumC32557FPh = this.selectionType;
                                boolean zA1S4 = AnonymousClass001.A1S(enumC32557FPh);
                                EnumC32557FPh enumC32557FPh2 = h2t.selectionType;
                                if (!GTE.A06(enumC32557FPh, enumC32557FPh2, zA1S4, AnonymousClass001.A1S(enumC32557FPh2))) {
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
        return ECK.A07(this.magicWord, this.timestampMS, this.emoji, this.selectionType);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
