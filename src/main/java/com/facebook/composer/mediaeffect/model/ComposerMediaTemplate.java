package com.facebook.composer.mediaeffect.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerMediaTemplate implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(17);
    public int A00;
    public int A01;
    public ComposerSparkARData A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public boolean A0B;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0020 A[Catch: Exception -> 0x0100, TryCatch #0 {Exception -> 0x0100, blocks: (B:3:0x000d, B:5:0x0015, B:6:0x001d, B:7:0x0020, B:11:0x002d, B:13:0x0035, B:14:0x003a, B:16:0x0043, B:17:0x0048, B:19:0x0051, B:20:0x0056, B:22:0x005e, B:23:0x0063, B:25:0x006b, B:26:0x0075, B:28:0x007d, B:29:0x0082, B:31:0x008a, B:32:0x008f, B:34:0x0097, B:35:0x009c, B:37:0x00a4, B:38:0x00aa, B:40:0x00b2, B:41:0x00b8, B:43:0x00c0, B:44:0x00cc, B:46:0x00d4, B:8:0x0023), top: B:52:0x000d }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            ComposerSparkARData composerSparkARData = null;
            String strA04 = null;
            String strA042 = null;
            int iA1y = 0;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            int iA1y2 = 0;
            String strA046 = null;
            String strA047 = null;
            String strA048 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1392465770:
                                if (!strA0q.equals("error_message_hint")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1076982506:
                                if (strA0q.equals("composer_spark_a_r_data")) {
                                    composerSparkARData = (ComposerSparkARData) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerSparkARData.class);
                                    break;
                                }
                                break;
                            case -117515580:
                                if (strA0q.equals("media_template_type")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 186988006:
                                if (strA0q.equals("media_selection_tip_title")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 620970570:
                                if (strA0q.equals("input_media_type")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1024311943:
                                if (strA0q.equals("min_media_count")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1102274125:
                                if (strA0q.equals("media_selection_tip")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1164959102:
                                if (strA0q.equals("accessibility_text")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA048, "accessibilityText");
                                    break;
                                }
                                break;
                            case 1440573618:
                                if (strA0q.equals("can_process_remotely")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1769642752:
                                if (strA0q.equals("template_id")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1825632153:
                                if (strA0q.equals("thumbnail_uri")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2134750873:
                                if (strA0q.equals("max_media_count")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerMediaTemplate.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerMediaTemplate composerMediaTemplate = new ComposerMediaTemplate();
            C2N6.A07(strA048, "accessibilityText");
            composerMediaTemplate.A03 = strA048;
            composerMediaTemplate.A0B = zA1S;
            composerMediaTemplate.A02 = composerSparkARData;
            composerMediaTemplate.A04 = strA04;
            composerMediaTemplate.A05 = strA042;
            composerMediaTemplate.A00 = iA1y;
            composerMediaTemplate.A06 = strA043;
            composerMediaTemplate.A07 = strA044;
            composerMediaTemplate.A08 = strA045;
            composerMediaTemplate.A01 = iA1y2;
            composerMediaTemplate.A09 = strA046;
            composerMediaTemplate.A0A = strA047;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerMediaTemplate;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerMediaTemplate composerMediaTemplate = (ComposerMediaTemplate) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "accessibility_text", composerMediaTemplate.A03);
            boolean z = composerMediaTemplate.A0B;
            c4mk.A16("can_process_remotely");
            c4mk.A1D(z);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMediaTemplate.A02, "composer_spark_a_r_data");
            AbstractC39481nm.A0E(c4mk, "error_message_hint", composerMediaTemplate.A04);
            AbstractC39481nm.A0E(c4mk, "input_media_type", composerMediaTemplate.A05);
            int i = composerMediaTemplate.A00;
            c4mk.A16("max_media_count");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "media_selection_tip", composerMediaTemplate.A06);
            AbstractC39481nm.A0E(c4mk, "media_selection_tip_title", composerMediaTemplate.A07);
            AbstractC39481nm.A0E(c4mk, "media_template_type", composerMediaTemplate.A08);
            int i2 = composerMediaTemplate.A01;
            c4mk.A16("min_media_count");
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, "template_id", composerMediaTemplate.A09);
            AbstractC39481nm.A0E(c4mk, "thumbnail_uri", composerMediaTemplate.A0A);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerMediaTemplate) {
                ComposerMediaTemplate composerMediaTemplate = (ComposerMediaTemplate) obj;
                if (!C24750yX.areEqual(this.A03, composerMediaTemplate.A03) || this.A0B != composerMediaTemplate.A0B || !C24750yX.areEqual(this.A02, composerMediaTemplate.A02) || !C24750yX.areEqual(this.A04, composerMediaTemplate.A04) || !C24750yX.areEqual(this.A05, composerMediaTemplate.A05) || this.A00 != composerMediaTemplate.A00 || !C24750yX.areEqual(this.A06, composerMediaTemplate.A06) || !C24750yX.areEqual(this.A07, composerMediaTemplate.A07) || !C24750yX.areEqual(this.A08, composerMediaTemplate.A08) || this.A01 != composerMediaTemplate.A01 || !C24750yX.areEqual(this.A09, composerMediaTemplate.A09) || !C24750yX.areEqual(this.A0A, composerMediaTemplate.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0A, C2N6.A04(this.A09, (C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, (C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A02, C2N6.A02(C2N6.A03(this.A03), this.A0B)))) * 31) + this.A00))) * 31) + this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeInt(this.A0B ? 1 : 0);
        C18P.A0w(parcel, this.A02, i);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        parcel.writeInt(this.A01);
        C18P.A10(parcel, this.A09);
        String str = this.A0A;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
