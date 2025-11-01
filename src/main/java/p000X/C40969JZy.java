package p000X;

import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.creation.model.StoryPromptMetadata;

/* renamed from: X.JZy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40969JZy {
    public final int A00;
    public final int A01;
    public final EnumC39826IvX A02;
    public final EnumC40013Iyc A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final boolean A0C;
    public final PromptSummaryData A0D;
    public final StoryPromptMetadata A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final boolean A0I;

    public C40969JZy(EnumC39826IvX enumC39826IvX, EnumC40013Iyc enumC40013Iyc, PromptSummaryData promptSummaryData, StoryPromptMetadata storyPromptMetadata, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, int i2, boolean z, boolean z2) {
        AbstractC22363AkO.A1U(str, str2, str3, str4);
        AbstractC165617oR.A1V(enumC39826IvX, 7, str7);
        this.A05 = str;
        this.A07 = str2;
        this.A06 = str3;
        this.A08 = str4;
        this.A09 = str5;
        this.A0A = str6;
        this.A02 = enumC39826IvX;
        this.A01 = i;
        this.A00 = i2;
        this.A03 = enumC40013Iyc;
        this.A0F = str7;
        this.A0H = str8;
        this.A0B = str9;
        this.A0C = z;
        this.A0I = z2;
        this.A0D = promptSummaryData;
        this.A0E = storyPromptMetadata;
        this.A0G = str10;
        this.A04 = str11;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40969JZy) {
                C40969JZy c40969JZy = (C40969JZy) obj;
                if (!C24750yX.areEqual(this.A05, c40969JZy.A05) || !C24750yX.areEqual(this.A07, c40969JZy.A07) || !C24750yX.areEqual(this.A06, c40969JZy.A06) || !C24750yX.areEqual(this.A08, c40969JZy.A08) || !C24750yX.areEqual(this.A09, c40969JZy.A09) || !C24750yX.areEqual(this.A0A, c40969JZy.A0A) || this.A02 != c40969JZy.A02 || this.A01 != c40969JZy.A01 || this.A00 != c40969JZy.A00 || this.A03 != c40969JZy.A03 || !C24750yX.areEqual(this.A0F, c40969JZy.A0F) || !C24750yX.areEqual(this.A0H, c40969JZy.A0H) || !C24750yX.areEqual(this.A0B, c40969JZy.A0B) || this.A0C != c40969JZy.A0C || this.A0I != c40969JZy.A0I || !C24750yX.areEqual(this.A0D, c40969JZy.A0D) || !C24750yX.areEqual(this.A0E, c40969JZy.A0E) || !C24750yX.areEqual(this.A0G, c40969JZy.A0G) || !C24750yX.areEqual(this.A04, c40969JZy.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0C((((AbstractC56782gY.A01(AbstractC56782gY.A01((((AnonymousClass001.A04(this.A0F, AnonymousClass002.A03(this.A03, (((AnonymousClass002.A03(this.A02, (((AnonymousClass001.A04(this.A08, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A07, AbstractC93734aB.A03(this.A05)))) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A0A)) * 31) + this.A01) * 31) + this.A00) * 31)) + C18P.A05(this.A0H)) * 31) + C18P.A05(this.A0B)) * 31, this.A0C), this.A0I) + AnonymousClass001.A00(this.A0D)) * 31) + AnonymousClass001.A00(this.A0E)) * 31, C18P.A05(this.A0G)) + AbstractC93734aB.A04(this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineCreateImage(imageId=");
        AbstractC36440HSv.A1J(sbA0k, this.A05);
        sbA0k.append(this.A07);
        sbA0k.append(", imageRemoteUrl=");
        AbstractC36440HSv.A1H(sbA0k, this.A06);
        AbstractC36440HSv.A1M(sbA0k, this.A08);
        AbstractC36440HSv.A1N(sbA0k, this.A09);
        AbstractC36440HSv.A1L(sbA0k, this.A0A);
        sbA0k.append(this.A02);
        sbA0k.append(", mediaWidth=");
        sbA0k.append(this.A01);
        sbA0k.append(", mediaHeight=");
        sbA0k.append(this.A00);
        sbA0k.append(", imagineType=");
        sbA0k.append(this.A03);
        sbA0k.append(", bottomsheetSessionId=");
        sbA0k.append(this.A0F);
        sbA0k.append(", trackingToken=");
        sbA0k.append(this.A0H);
        sbA0k.append(", userInteractionInfoId=");
        sbA0k.append(this.A0B);
        sbA0k.append(", hasBeenEdited=");
        sbA0k.append(this.A0C);
        sbA0k.append(", hasBeenRegenerated=");
        sbA0k.append(this.A0I);
        sbA0k.append(", promptSummaryData=");
        sbA0k.append(this.A0D);
        sbA0k.append(", storyPromptMetadata=");
        sbA0k.append(this.A0E);
        sbA0k.append(", recipeCaption=");
        sbA0k.append(this.A0G);
        AbstractC36440HSv.A1S(sbA0k, ", ifyContentId=");
        sbA0k.append(", backgroundId=");
        return AbstractC22360AkL.A0t(this.A04, sbA0k);
    }
}
