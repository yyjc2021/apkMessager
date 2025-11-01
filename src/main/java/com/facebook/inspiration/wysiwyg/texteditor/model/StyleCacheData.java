package com.facebook.inspiration.wysiwyg.texteditor.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.fonts.InspirationFont;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class StyleCacheData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(1);
    public InspirationFont A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0023 A[Catch: Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:3:0x000e, B:5:0x0018, B:6:0x0020, B:7:0x0023, B:11:0x0030, B:13:0x0038, B:14:0x0042, B:16:0x004a, B:17:0x0054, B:19:0x005c, B:20:0x0066, B:22:0x006e, B:23:0x0078, B:25:0x0080, B:26:0x0085, B:28:0x008e, B:29:0x0099, B:31:0x00a2, B:32:0x00ae, B:34:0x00b7, B:35:0x00c3, B:37:0x00cb, B:38:0x00d1, B:40:0x00d9, B:41:0x00df, B:43:0x00e7, B:44:0x00f3, B:46:0x00fb, B:47:0x0106, B:49:0x010e, B:8:0x0026), top: B:55:0x000e }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            InspirationFont inspirationFont = null;
            String strA042 = null;
            String strA043 = "";
            String strA044 = "";
            String strA045 = "";
            String strA046 = "";
            String strA0z = "";
            String strA047 = "";
            String strA048 = "";
            String strA049 = "";
            String strA0410 = "";
            String strA0411 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1145048242:
                                if (!strA0q.equals("custom_thumbnail_url")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA047, "customThumbnailUrl");
                                    break;
                                }
                            case -921784709:
                                if (strA0q.equals("preset_id")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA048, "presetId");
                                    break;
                                }
                                break;
                            case -877259807:
                                if (strA0q.equals("background_gradient_direction")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "backgroundGradientDirection");
                                    break;
                                }
                                break;
                            case -168253766:
                                if (strA0q.equals("background_image_url")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA046, "backgroundImageUrl");
                                    break;
                                }
                                break;
                            case 94842723:
                                if (strA0q.equals("color")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "color");
                                    break;
                                }
                                break;
                            case 545798615:
                                if (strA0q.equals("text_align_name")) {
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA049, "textAlignName");
                                    break;
                                }
                                break;
                            case 549057345:
                                if (strA0q.equals("theme_name")) {
                                    strA0410 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA0410, "themeName");
                                    break;
                                }
                                break;
                            case 862817528:
                                if (strA0q.equals("thumbnail_image_url")) {
                                    strA0411 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA0411, "thumbnailImageUrl");
                                    break;
                                }
                                break;
                            case 971957470:
                                if (strA0q.equals("portrait_background_image_url")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1567482475:
                                if (strA0q.equals("background_description")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1911135364:
                                if (strA0q.equals("inspiration_font")) {
                                    inspirationFont = (InspirationFont) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationFont.class);
                                    break;
                                }
                                break;
                            case 2036780306:
                                if (strA0q.equals("background_color")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "backgroundColor");
                                    break;
                                }
                                break;
                            case 2045164741:
                                if (strA0q.equals("background_gradient_color")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "backgroundGradientColor");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, StyleCacheData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new StyleCacheData(inspirationFont, strA043, strA04, strA044, strA045, strA046, strA0z, strA047, strA042, strA048, strA049, strA0410, strA0411);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            StyleCacheData styleCacheData = (StyleCacheData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "background_color", styleCacheData.A01);
            AbstractC39481nm.A0E(c4mk, "background_description", styleCacheData.A02);
            AbstractC39481nm.A0E(c4mk, "background_gradient_color", styleCacheData.A03);
            AbstractC39481nm.A0E(c4mk, "background_gradient_direction", styleCacheData.A04);
            AbstractC39481nm.A0E(c4mk, "background_image_url", styleCacheData.A05);
            AbstractC39481nm.A0E(c4mk, "color", styleCacheData.A06);
            AbstractC39481nm.A0E(c4mk, "custom_thumbnail_url", styleCacheData.A07);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, styleCacheData.A00, "inspiration_font");
            AbstractC39481nm.A0E(c4mk, "portrait_background_image_url", styleCacheData.A08);
            AbstractC39481nm.A0E(c4mk, "preset_id", styleCacheData.A09);
            AbstractC39481nm.A0E(c4mk, "text_align_name", styleCacheData.A0A);
            AbstractC39481nm.A0E(c4mk, "theme_name", styleCacheData.A0B);
            AbstractC39481nm.A0E(c4mk, "thumbnail_image_url", styleCacheData.A0C);
            c4mk.A0j();
        }
    }

    public StyleCacheData(InspirationFont inspirationFont, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        C2N6.A07(str, "backgroundColor");
        this.A01 = str;
        this.A02 = str2;
        C2N6.A07(str3, "backgroundGradientColor");
        this.A03 = str3;
        C2N6.A07(str4, "backgroundGradientDirection");
        this.A04 = str4;
        C2N6.A07(str5, "backgroundImageUrl");
        this.A05 = str5;
        C2N6.A07(str6, "color");
        this.A06 = str6;
        C2N6.A07(str7, "customThumbnailUrl");
        this.A07 = str7;
        this.A00 = inspirationFont;
        this.A08 = str8;
        C2N6.A07(str9, "presetId");
        this.A09 = str9;
        C2N6.A07(str10, "textAlignName");
        this.A0A = str10;
        C2N6.A07(str11, "themeName");
        this.A0B = str11;
        C2N6.A07(str12, "thumbnailImageUrl");
        this.A0C = str12;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StyleCacheData) {
                StyleCacheData styleCacheData = (StyleCacheData) obj;
                if (!C24750yX.areEqual(this.A01, styleCacheData.A01) || !C24750yX.areEqual(this.A02, styleCacheData.A02) || !C24750yX.areEqual(this.A03, styleCacheData.A03) || !C24750yX.areEqual(this.A04, styleCacheData.A04) || !C24750yX.areEqual(this.A05, styleCacheData.A05) || !C24750yX.areEqual(this.A06, styleCacheData.A06) || !C24750yX.areEqual(this.A07, styleCacheData.A07) || !C24750yX.areEqual(this.A00, styleCacheData.A00) || !C24750yX.areEqual(this.A08, styleCacheData.A08) || !C24750yX.areEqual(this.A09, styleCacheData.A09) || !C24750yX.areEqual(this.A0A, styleCacheData.A0A) || !C24750yX.areEqual(this.A0B, styleCacheData.A0B) || !C24750yX.areEqual(this.A0C, styleCacheData.A0C)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A00, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01)))))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        C18P.A10(parcel, this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        InspirationFont inspirationFont = this.A00;
        if (inspirationFont == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationFont.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A08);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0C);
    }
}
