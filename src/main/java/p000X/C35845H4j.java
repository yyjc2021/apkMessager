package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H4j, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35845H4j implements InterfaceC36431HSl, Serializable, Cloneable {
    public String backgroundColor;
    public H5I bounds;
    public String emoji;
    public String questionText;
    public String questionTextColor;
    public Long sliderPollId;
    public String style;
    public static final C58942lE A05 = ECF.A0z("sliderPollId", (byte) 10, 1);
    public static final C58942lE A06 = ECK.A11("style", HIL.A00(45), (byte) 11);
    public static final C58942lE A04 = ECK.A12("questionText", HIL.A00(46), (byte) 11);
    public static final C58942lE A02 = new C58942lE("emoji", HIL.A00(47), (byte) 11, 4);
    public static final C58942lE A03 = ECH.A0Y("questionTextColor", (byte) 11);
    public static final C58942lE A00 = ECH.A0Z("backgroundColor", (byte) 11);
    public static final C58942lE A01 = ECF.A0z("bounds", (byte) 12, 7);

    public static void A00(C35845H4j c35845H4j) {
        if (c35845H4j.sliderPollId == null) {
            throw FEj.A02(c35845H4j, "Required field 'sliderPollId' was not present! Struct: ");
        }
        if (c35845H4j.style == null) {
            throw FEj.A02(c35845H4j, "Required field 'style' was not present! Struct: ");
        }
        if (c35845H4j.questionText == null) {
            throw FEj.A02(c35845H4j, "Required field 'questionText' was not present! Struct: ");
        }
        if (c35845H4j.emoji == null) {
            throw FEj.A02(c35845H4j, "Required field 'emoji' was not present! Struct: ");
        }
        if (c35845H4j.questionTextColor == null) {
            throw FEj.A02(c35845H4j, "Required field 'questionTextColor' was not present! Struct: ");
        }
        if (c35845H4j.backgroundColor == null) {
            throw FEj.A02(c35845H4j, "Required field 'backgroundColor' was not present! Struct: ");
        }
        if (c35845H4j.bounds == null) {
            throw FEj.A02(c35845H4j, "Required field 'bounds' was not present! Struct: ");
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
        if (this.sliderPollId != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.sliderPollId);
        }
        if (this.style != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A12(this.style);
        }
        if (this.questionText != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.questionText);
        }
        if (this.emoji != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.emoji);
        }
        if (this.questionTextColor != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.questionTextColor);
        }
        if (this.backgroundColor != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.backgroundColor);
        }
        if (this.bounds != null) {
            abstractC30253EFc.A0y(A01);
            this.bounds.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35845H4j) {
                    C35845H4j c35845H4j = (C35845H4j) obj;
                    Long l = this.sliderPollId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35845H4j.sliderPollId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.style;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35845H4j.style;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.questionText;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c35845H4j.questionText;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                String str5 = this.emoji;
                                boolean zA1S4 = AnonymousClass001.A1S(str5);
                                String str6 = c35845H4j.emoji;
                                if (GTE.A0D(str5, str6, zA1S4, AnonymousClass001.A1S(str6))) {
                                    String str7 = this.questionTextColor;
                                    boolean zA1S5 = AnonymousClass001.A1S(str7);
                                    String str8 = c35845H4j.questionTextColor;
                                    if (GTE.A0D(str7, str8, zA1S5, AnonymousClass001.A1S(str8))) {
                                        String str9 = this.backgroundColor;
                                        boolean zA1S6 = AnonymousClass001.A1S(str9);
                                        String str10 = c35845H4j.backgroundColor;
                                        if (GTE.A0D(str9, str10, zA1S6, AnonymousClass001.A1S(str10))) {
                                            H5I h5i = this.bounds;
                                            boolean zA1S7 = AnonymousClass001.A1S(h5i);
                                            H5I h5i2 = c35845H4j.bounds;
                                            if (!GTE.A05(h5i, h5i2, zA1S7, AnonymousClass001.A1S(h5i2))) {
                                            }
                                        }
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
        return Arrays.deepHashCode(new Object[]{this.sliderPollId, this.style, this.questionText, this.emoji, this.questionTextColor, this.backgroundColor, this.bounds});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
