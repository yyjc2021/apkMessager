package com.facebook.composer.stories.camerarollinspiration.logging.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C38151ky;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECJ;
import p000X.ECK;
import p000X.ECL;
import p000X.EnumC39391nP;
import p000X.Pf5;
import p000X.PiX;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class CameraRollInspirationLoggerModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(23);
    public PiX A00;
    public Pf5 A01;
    public ImmutableMap A02;
    public Long A03;
    public Long A04;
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
        /* JADX WARN: Removed duplicated region for block: B:7:0x0025 A[Catch: Exception -> 0x0113, TryCatch #0 {Exception -> 0x0113, blocks: (B:3:0x000e, B:5:0x0018, B:6:0x0022, B:7:0x0025, B:11:0x0032, B:13:0x003a, B:14:0x003f, B:16:0x0047, B:17:0x0050, B:19:0x0058, B:20:0x005d, B:22:0x0065, B:23:0x006a, B:25:0x0072, B:26:0x0077, B:28:0x007f, B:29:0x0088, B:31:0x0090, B:32:0x0095, B:34:0x009d, B:35:0x00a2, B:37:0x00aa, B:38:0x00b6, B:40:0x00be, B:41:0x00c4, B:43:0x00cc, B:44:0x00d2, B:46:0x00da, B:47:0x00e0, B:49:0x00e8, B:8:0x0028), top: B:55:0x000e }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            PiX piX = null;
            ImmutableMap immutableMapA0Z = null;
            String strA043 = null;
            Long lA19 = null;
            Long lA192 = null;
            String strA044 = null;
            Pf5 pf5 = null;
            String strA045 = null;
            String strA046 = null;
            String strA047 = null;
            String strA048 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2075288831:
                                if (!strA0q.equals("number_of_medias")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    lA19 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                            case -1981558914:
                                if (strA0q.equals("recommendation_level")) {
                                    pf5 = (Pf5) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pf5.class);
                                    break;
                                }
                                break;
                            case -934964668:
                                if (strA0q.equals("reason")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -934426595:
                                if (strA0q.equals("result")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -813702189:
                                if (strA0q.equals("suggestion_selected_data")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -799136893:
                                if (strA0q.equals("entry_point")) {
                                    piX = (PiX) AbstractC39481nm.A03(abstractC78133k5, c4mv, PiX.class);
                                    break;
                                }
                                break;
                            case -530634061:
                                if (strA0q.equals("inspiration_category")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -422014236:
                                if (strA0q.equals("composer_entry_point")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 96965648:
                                if (strA0q.equals("extra")) {
                                    immutableMapA0Z = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), String.class);
                                    break;
                                }
                                break;
                            case 668219944:
                                if (strA0q.equals("number_of_recommendations")) {
                                    lA192 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 730545180:
                                if (strA0q.equals("suggestion_total_score")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1674018787:
                                if (strA0q.equals("composer_session_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2095759202:
                                if (strA0q.equals("suggestion_display_data")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, CameraRollInspirationLoggerModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            CameraRollInspirationLoggerModel cameraRollInspirationLoggerModel = new CameraRollInspirationLoggerModel();
            cameraRollInspirationLoggerModel.A05 = strA04;
            cameraRollInspirationLoggerModel.A06 = strA042;
            cameraRollInspirationLoggerModel.A00 = piX;
            cameraRollInspirationLoggerModel.A02 = immutableMapA0Z;
            cameraRollInspirationLoggerModel.A07 = strA043;
            cameraRollInspirationLoggerModel.A03 = lA19;
            cameraRollInspirationLoggerModel.A04 = lA192;
            cameraRollInspirationLoggerModel.A08 = strA044;
            cameraRollInspirationLoggerModel.A01 = pf5;
            cameraRollInspirationLoggerModel.A09 = strA045;
            cameraRollInspirationLoggerModel.A0A = strA046;
            cameraRollInspirationLoggerModel.A0B = strA047;
            cameraRollInspirationLoggerModel.A0C = strA048;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return cameraRollInspirationLoggerModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            CameraRollInspirationLoggerModel cameraRollInspirationLoggerModel = (CameraRollInspirationLoggerModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "composer_entry_point", cameraRollInspirationLoggerModel.A05);
            AbstractC39481nm.A0E(c4mk, "composer_session_id", cameraRollInspirationLoggerModel.A06);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, cameraRollInspirationLoggerModel.A00, "entry_point");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, cameraRollInspirationLoggerModel.A02, "extra");
            AbstractC39481nm.A0E(c4mk, "inspiration_category", cameraRollInspirationLoggerModel.A07);
            AbstractC39481nm.A0D(c4mk, cameraRollInspirationLoggerModel.A03, "number_of_medias");
            AbstractC39481nm.A0D(c4mk, cameraRollInspirationLoggerModel.A04, "number_of_recommendations");
            AbstractC39481nm.A0E(c4mk, "reason", cameraRollInspirationLoggerModel.A08);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, cameraRollInspirationLoggerModel.A01, "recommendation_level");
            AbstractC39481nm.A0E(c4mk, "result", cameraRollInspirationLoggerModel.A09);
            AbstractC39481nm.A0E(c4mk, "suggestion_display_data", cameraRollInspirationLoggerModel.A0A);
            AbstractC39481nm.A0E(c4mk, "suggestion_selected_data", cameraRollInspirationLoggerModel.A0B);
            AbstractC39481nm.A0E(c4mk, "suggestion_total_score", cameraRollInspirationLoggerModel.A0C);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CameraRollInspirationLoggerModel) {
                CameraRollInspirationLoggerModel cameraRollInspirationLoggerModel = (CameraRollInspirationLoggerModel) obj;
                if (!C24750yX.areEqual(this.A05, cameraRollInspirationLoggerModel.A05) || !C24750yX.areEqual(this.A06, cameraRollInspirationLoggerModel.A06) || this.A00 != cameraRollInspirationLoggerModel.A00 || !C24750yX.areEqual(this.A02, cameraRollInspirationLoggerModel.A02) || !C24750yX.areEqual(this.A07, cameraRollInspirationLoggerModel.A07) || !C24750yX.areEqual(this.A03, cameraRollInspirationLoggerModel.A03) || !C24750yX.areEqual(this.A04, cameraRollInspirationLoggerModel.A04) || !C24750yX.areEqual(this.A08, cameraRollInspirationLoggerModel.A08) || this.A01 != cameraRollInspirationLoggerModel.A01 || !C24750yX.areEqual(this.A09, cameraRollInspirationLoggerModel.A09) || !C24750yX.areEqual(this.A0A, cameraRollInspirationLoggerModel.A0A) || !C24750yX.areEqual(this.A0B, cameraRollInspirationLoggerModel.A0B) || !C24750yX.areEqual(this.A0C, cameraRollInspirationLoggerModel.A0C)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, (C2N6.A04(this.A08, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A07, C2N6.A04(this.A02, (C2N6.A04(this.A06, C2N6.A03(this.A05)) * 31) + AbstractC165647oU.A08(this.A00)))))) * 31) + ECJ.A01(this.A01)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A0x(parcel, this.A00);
        ImmutableMap immutableMap = this.A02;
        if (immutableMap == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y = ECJ.A0Y(parcel, immutableMap);
            while (c4ggA0Y.hasNext()) {
                parcel.writeString((String) ECL.A0B(parcel, c4ggA0Y));
            }
        }
        C18P.A10(parcel, this.A07);
        C18P.A0z(parcel, this.A03);
        C18P.A0z(parcel, this.A04);
        C18P.A10(parcel, this.A08);
        C18P.A0x(parcel, this.A01);
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        C18P.A10(parcel, this.A0B);
        String str = this.A0C;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
