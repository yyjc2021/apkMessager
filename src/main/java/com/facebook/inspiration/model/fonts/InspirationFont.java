package com.facebook.inspiration.model.fonts;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165597oP;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53758QaR;
import p000X.C54145QqH;
import p000X.ECF;
import p000X.EnumC39391nP;
import p000X.InterfaceC56040Ruo;
import p000X.Pg0;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationFont implements Parcelable, InterfaceC56040Ruo {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(13);
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public Pg0 A04;
    public ImmutableList A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:78:0x0018 A[Catch: Exception -> 0x0153, TryCatch #0 {Exception -> 0x0153, blocks: (B:74:0x0005, B:76:0x000d, B:77:0x0015, B:78:0x0018, B:82:0x0025, B:84:0x002d, B:85:0x0035, B:87:0x003d, B:88:0x0044, B:90:0x004c, B:91:0x0053, B:93:0x005b, B:94:0x0063, B:96:0x006b, B:97:0x0077, B:99:0x007f, B:100:0x008b, B:102:0x0093, B:103:0x009a, B:105:0x00a2, B:106:0x00ad, B:108:0x00b5, B:109:0x00bd, B:111:0x00c5, B:112:0x00d2, B:114:0x00da, B:115:0x00e7, B:117:0x00ef, B:118:0x00f8, B:120:0x0100, B:121:0x0108, B:123:0x0111, B:124:0x011d, B:126:0x0125, B:127:0x012d, B:129:0x0135, B:130:0x013d, B:132:0x0145, B:79:0x001b), top: B:138:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53758QaR c53758QaR = new C53758QaR();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1899685674:
                                if (!strA0q.equals("max_font_size")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c53758QaR.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                            case -1719760179:
                                if (strA0q.equals("style_size_sp")) {
                                    c53758QaR.A03 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1384693630:
                                if (strA0q.equals("is_default_font")) {
                                    c53758QaR.A0F = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1064897719:
                                if (strA0q.equals("text_format")) {
                                    c53758QaR.A04 = (Pg0) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pg0.class);
                                    break;
                                }
                                break;
                            case -912762408:
                                if (strA0q.equals("font_display_name")) {
                                    c53758QaR.A09 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -847335000:
                                if (strA0q.equals("expressive_text_decorations")) {
                                    c53758QaR.A00(AbstractC50865Og0.A0X(abstractC78133k5, c4mv));
                                    break;
                                }
                                break;
                            case -737588055:
                                if (strA0q.equals("icon_url")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53758QaR.A0A = strA04;
                                    C2N6.A07(strA04, "iconUrl");
                                    break;
                                }
                                break;
                            case -135057312:
                                if (strA0q.equals("post_script_name")) {
                                    String strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53758QaR.A0C = strA042;
                                    C2N6.A07(strA042, "postScriptName");
                                    break;
                                }
                                break;
                            case -77379516:
                                if (strA0q.equals("min_font_size")) {
                                    c53758QaR.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 3355:
                                if (strA0q.equals("id")) {
                                    String strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53758QaR.A0B = strA043;
                                    C2N6.A07(strA043, "id");
                                    break;
                                }
                                break;
                            case 641889027:
                                if (strA0q.equals("is_new_font")) {
                                    c53758QaR.A0G = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1315628960:
                                if (strA0q.equals("asset_url")) {
                                    String strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53758QaR.A07 = strA044;
                                    C2N6.A07(strA044, "assetUrl");
                                    break;
                                }
                                break;
                            case 1615086568:
                                if (strA0q.equals("display_name")) {
                                    String strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53758QaR.A08 = strA045;
                                    C2N6.A07(strA045, "displayName");
                                    break;
                                }
                                break;
                            case 1617434550:
                                if (strA0q.equals("style_display_name")) {
                                    c53758QaR.A02(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case 1798380410:
                                if (strA0q.equals("is_all_caps_font")) {
                                    c53758QaR.A0E = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1876296142:
                                if (strA0q.equals("outline_ratio")) {
                                    c53758QaR.A00 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 2129567354:
                                if (strA0q.equals("asset_name")) {
                                    c53758QaR.A01(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationFont.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationFont(c53758QaR);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationFont inspirationFont = (InspirationFont) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "asset_name", inspirationFont.A06);
            AbstractC39481nm.A0E(c4mk, "asset_url", inspirationFont.A07);
            AbstractC39481nm.A0E(c4mk, "display_name", inspirationFont.A08);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "expressive_text_decorations", inspirationFont.A05);
            AbstractC39481nm.A0E(c4mk, "font_display_name", inspirationFont.A09);
            AbstractC39481nm.A0E(c4mk, "icon_url", inspirationFont.A0A);
            AbstractC39481nm.A0E(c4mk, "id", inspirationFont.A0B);
            boolean z = inspirationFont.A0E;
            c4mk.A16("is_all_caps_font");
            c4mk.A1D(z);
            boolean z2 = inspirationFont.A0F;
            c4mk.A16("is_default_font");
            c4mk.A1D(z2);
            boolean z3 = inspirationFont.A0G;
            c4mk.A16("is_new_font");
            c4mk.A1D(z3);
            int i = inspirationFont.A01;
            c4mk.A16("max_font_size");
            c4mk.A0q(i);
            int i2 = inspirationFont.A02;
            c4mk.A16("min_font_size");
            c4mk.A0q(i2);
            float f = inspirationFont.A00;
            c4mk.A16("outline_ratio");
            c4mk.A0p(f);
            AbstractC39481nm.A0E(c4mk, "post_script_name", inspirationFont.A0C);
            AbstractC39481nm.A0E(c4mk, "style_display_name", inspirationFont.A0D);
            int i3 = inspirationFont.A03;
            c4mk.A16("style_size_sp");
            c4mk.A0q(i3);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationFont.A04, "text_format");
            c4mk.A0j();
        }
    }

    public InspirationFont(C53758QaR c53758QaR) {
        String str = c53758QaR.A06;
        C2N6.A07(str, "assetName");
        this.A06 = str;
        String str2 = c53758QaR.A07;
        C2N6.A07(str2, "assetUrl");
        this.A07 = str2;
        String str3 = c53758QaR.A08;
        C2N6.A07(str3, "displayName");
        this.A08 = str3;
        ImmutableList immutableList = c53758QaR.A05;
        C2N6.A07(immutableList, "expressiveTextDecorations");
        this.A05 = immutableList;
        this.A09 = c53758QaR.A09;
        String str4 = c53758QaR.A0A;
        C2N6.A07(str4, "iconUrl");
        this.A0A = str4;
        String str5 = c53758QaR.A0B;
        ECF.A1W(str5);
        this.A0B = str5;
        this.A0E = c53758QaR.A0E;
        this.A0F = c53758QaR.A0F;
        this.A0G = c53758QaR.A0G;
        this.A01 = c53758QaR.A01;
        this.A02 = c53758QaR.A02;
        this.A00 = c53758QaR.A00;
        String str6 = c53758QaR.A0C;
        C2N6.A07(str6, "postScriptName");
        this.A0C = str6;
        String str7 = c53758QaR.A0D;
        C2N6.A07(str7, "styleDisplayName");
        this.A0D = str7;
        this.A03 = c53758QaR.A03;
        this.A04 = c53758QaR.A04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationFont) {
                InspirationFont inspirationFont = (InspirationFont) obj;
                if (!C24750yX.areEqual(this.A06, inspirationFont.A06) || !C24750yX.areEqual(this.A07, inspirationFont.A07) || !C24750yX.areEqual(this.A08, inspirationFont.A08) || !C24750yX.areEqual(this.A05, inspirationFont.A05) || !C24750yX.areEqual(this.A09, inspirationFont.A09) || !C24750yX.areEqual(this.A0A, inspirationFont.A0A) || !C24750yX.areEqual(this.A0B, inspirationFont.A0B) || this.A0E != inspirationFont.A0E || this.A0F != inspirationFont.A0F || this.A0G != inspirationFont.A0G || this.A01 != inspirationFont.A01 || this.A02 != inspirationFont.A02 || this.A00 != inspirationFont.A00 || !C24750yX.areEqual(this.A0C, inspirationFont.A0C) || !C24750yX.areEqual(this.A0D, inspirationFont.A0D) || this.A03 != inspirationFont.A03 || this.A04 != inspirationFont.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (C2N6.A04(this.A0D, C2N6.A04(this.A0C, AbstractC36440HSv.A05((((C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A05, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A03(this.A06))))))), this.A0E), this.A0F), this.A0G) * 31) + this.A01) * 31) + this.A02, this.A00))) * 31) + this.A03;
        return (iA04 * 31) + AbstractC165647oU.A08(this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InspirationFont{assetName=");
        sbA0k.append(this.A06);
        sbA0k.append(", assetUrl=");
        sbA0k.append(this.A07);
        sbA0k.append(AbstractC165597oP.A00(58));
        sbA0k.append(this.A08);
        sbA0k.append(", expressiveTextDecorations=");
        sbA0k.append(this.A05);
        sbA0k.append(", fontDisplayName=");
        sbA0k.append(this.A09);
        sbA0k.append(", iconUrl=");
        sbA0k.append(this.A0A);
        sbA0k.append(", id=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isAllCapsFont=");
        sbA0k.append(this.A0E);
        sbA0k.append(", isDefaultFont=");
        sbA0k.append(this.A0F);
        sbA0k.append(", isNewFont=");
        sbA0k.append(this.A0G);
        sbA0k.append(", maxFontSize=");
        sbA0k.append(this.A01);
        sbA0k.append(", minFontSize=");
        sbA0k.append(this.A02);
        sbA0k.append(", outlineRatio=");
        sbA0k.append(this.A00);
        sbA0k.append(", postScriptName=");
        sbA0k.append(this.A0C);
        sbA0k.append(", styleDisplayName=");
        sbA0k.append(this.A0D);
        sbA0k.append(", styleSizeSp=");
        sbA0k.append(this.A03);
        sbA0k.append(", textFormat=");
        return AbstractC165637oT.A0v(this.A04, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A05);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        C18P.A10(parcel, this.A09);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeFloat(this.A00);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0D);
        parcel.writeInt(this.A03);
        Pg0 pg0 = this.A04;
        if (pg0 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            AbstractC93734aB.A1J(parcel, pg0);
        }
    }
}
