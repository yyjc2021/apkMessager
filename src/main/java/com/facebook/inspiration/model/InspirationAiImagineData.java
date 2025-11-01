package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.photos.creativeediting.model.AiImagineParams;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC36434HSp;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.ECG;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.EnumC40013Iyc;
import p000X.EnumC46553MFe;
import p000X.SXC;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class InspirationAiImagineData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C54144QqG(58);
    public SXC A00;
    public EnumC46553MFe A01;
    public MediaData A02;
    public AiImagineParams A03;
    public EnumC40013Iyc A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public boolean A0D;
    public boolean A0E;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x002b A[Catch: Exception -> 0x013d, TryCatch #0 {Exception -> 0x013d, blocks: (B:3:0x0014, B:5:0x001e, B:6:0x0028, B:7:0x002b, B:11:0x0038, B:13:0x0041, B:14:0x0046, B:16:0x004e, B:17:0x0057, B:19:0x005f, B:20:0x0068, B:22:0x0070, B:23:0x007a, B:25:0x0082, B:26:0x008b, B:28:0x0093, B:29:0x009d, B:31:0x00a5, B:32:0x00ae, B:34:0x00b6, B:35:0x00bc, B:37:0x00c8, B:38:0x00d4, B:40:0x00dc, B:41:0x00e2, B:43:0x00ea, B:44:0x00f0, B:46:0x00fc, B:47:0x0107, B:49:0x010f, B:50:0x0115, B:52:0x011d, B:53:0x0127, B:55:0x012f, B:8:0x002e), top: B:61:0x0014 }] */
        /* JADX WARN: Type inference failed for: r1v1, types: [X.3k5] */
        /* JADX WARN: Type inference failed for: r1v2, types: [X.3k5] */
        /* JADX WARN: Type inference failed for: r1v3, types: [X.1nP] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ?? r1;
            EnumC39391nP enumC39391nPA00;
            EnumC46553MFe enumC46553MFe = null;
            EnumC40013Iyc enumC40013Iyc = null;
            boolean zA1S = false;
            boolean zA1S2 = false;
            MediaData mediaData = null;
            AiImagineParams aiImagineParams = null;
            SXC sxc = null;
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = "";
            String strA046 = "";
            String strA047 = "";
            String strA048 = "";
            do {
                try {
                    r1 = abstractC78133k5;
                    if (r1.A19() == EnumC39391nP.A03) {
                        String strA1q = r1.A1q();
                        switch (ECG.A03(r1, strA1q)) {
                            case -2021814613:
                                if (!strA1q.equals("user_interaction_info_id")) {
                                    r1.A2B();
                                    break;
                                } else {
                                    strA044 = AbstractC39481nm.A04(r1);
                                    break;
                                }
                            case -2011796634:
                                if (strA1q.equals("edit_tools")) {
                                    enumC46553MFe = (EnumC46553MFe) AbstractC39481nm.A03(r1, c4mv, EnumC46553MFe.class);
                                    break;
                                }
                                break;
                            case -1587890499:
                                if (strA1q.equals("original_imagine_params")) {
                                    aiImagineParams = (AiImagineParams) AbstractC39481nm.A03(r1, c4mv, AiImagineParams.class);
                                    break;
                                }
                                break;
                            case -877823861:
                                if (strA1q.equals("image_url")) {
                                    strA047 = AbstractC39481nm.A04(r1);
                                    C2N6.A07(strA047, "imageUrl");
                                    break;
                                }
                                break;
                            case -861072765:
                                if (strA1q.equals("imagine_type")) {
                                    enumC40013Iyc = (EnumC40013Iyc) AbstractC39481nm.A03(r1, c4mv, EnumC40013Iyc.class);
                                    break;
                                }
                                break;
                            case -859601281:
                                if (strA1q.equals("image_id")) {
                                    strA046 = AbstractC39481nm.A04(r1);
                                    C2N6.A07(strA046, "imageId");
                                    break;
                                }
                                break;
                            case -391325471:
                                if (strA1q.equals("platform_surface")) {
                                    sxc = (SXC) AbstractC39481nm.A03(r1, c4mv, SXC.class);
                                    break;
                                }
                                break;
                            case -318025478:
                                if (strA1q.equals("is_uploaded_media")) {
                                    zA1S2 = r1.A1S();
                                    break;
                                }
                                break;
                            case -237854632:
                                if (strA1q.equals(AbstractC36434HSp.A00(57))) {
                                    strA048 = AbstractC39481nm.A04(r1);
                                    C2N6.A07(strA048, "userPrompt");
                                    break;
                                }
                                break;
                            case 37109963:
                                if (strA1q.equals(TraceFieldType.RequestID)) {
                                    strA042 = AbstractC39481nm.A04(r1);
                                    break;
                                }
                                break;
                            case 1014577290:
                                if (strA1q.equals("product_type")) {
                                    strA04 = AbstractC39481nm.A04(r1);
                                    break;
                                }
                                break;
                            case 1609243096:
                                if (strA1q.equals(AbstractC36434HSp.A00(19))) {
                                    strA045 = AbstractC39481nm.A04(r1);
                                    C2N6.A07(strA045, "bottomSheetSessionId");
                                    break;
                                }
                                break;
                            case 1847552473:
                                if (strA1q.equals("response_id")) {
                                    strA043 = AbstractC39481nm.A04(r1);
                                    break;
                                }
                                break;
                            case 1920284013:
                                if (strA1q.equals("original_image")) {
                                    mediaData = (MediaData) AbstractC39481nm.A03(r1, c4mv, MediaData.class);
                                    break;
                                }
                                break;
                            case 1921327075:
                                if (strA1q.equals("is_initial_ueg_image")) {
                                    zA1S = r1.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                    enumC39391nPA00 = AbstractC39461ni.A00(r1);
                    r1 = EnumC39391nP.A02;
                } catch (Exception e) {
                    AbstractC53796QbS.A01(r1, InspirationAiImagineData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (enumC39391nPA00 != r1);
            return new InspirationAiImagineData(sxc, enumC46553MFe, mediaData, aiImagineParams, enumC40013Iyc, strA045, strA046, strA047, strA04, strA042, strA043, strA044, strA048, zA1S, zA1S2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationAiImagineData inspirationAiImagineData = (InspirationAiImagineData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, AbstractC36434HSp.A00(19), inspirationAiImagineData.A05);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationAiImagineData.A01, "edit_tools");
            AbstractC39481nm.A0E(c4mk, "image_id", inspirationAiImagineData.A06);
            AbstractC39481nm.A0E(c4mk, "image_url", inspirationAiImagineData.A07);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationAiImagineData.A04, "imagine_type");
            boolean z = inspirationAiImagineData.A0D;
            c4mk.A16("is_initial_ueg_image");
            c4mk.A1D(z);
            boolean z2 = inspirationAiImagineData.A0E;
            c4mk.A16("is_uploaded_media");
            c4mk.A1D(z2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationAiImagineData.A02, "original_image");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationAiImagineData.A03, "original_imagine_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationAiImagineData.A00, "platform_surface");
            AbstractC39481nm.A0E(c4mk, "product_type", inspirationAiImagineData.A08);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.RequestID, inspirationAiImagineData.A09);
            AbstractC39481nm.A0E(c4mk, "response_id", inspirationAiImagineData.A0A);
            AbstractC39481nm.A0E(c4mk, "user_interaction_info_id", inspirationAiImagineData.A0B);
            AbstractC39481nm.A0E(c4mk, AbstractC36434HSp.A00(57), inspirationAiImagineData.A0C);
            c4mk.A0j();
        }
    }

    public InspirationAiImagineData(SXC sxc, EnumC46553MFe enumC46553MFe, MediaData mediaData, AiImagineParams aiImagineParams, EnumC40013Iyc enumC40013Iyc, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, boolean z2) {
        C2N6.A07(str, "bottomSheetSessionId");
        this.A05 = str;
        this.A01 = enumC46553MFe;
        C2N6.A07(str2, "imageId");
        this.A06 = str2;
        C2N6.A07(str3, "imageUrl");
        this.A07 = str3;
        this.A04 = enumC40013Iyc;
        this.A0D = z;
        this.A0E = z2;
        this.A02 = mediaData;
        this.A03 = aiImagineParams;
        this.A00 = sxc;
        this.A08 = str4;
        this.A09 = str5;
        this.A0A = str6;
        this.A0B = str7;
        C2N6.A07(str8, "userPrompt");
        this.A0C = str8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationAiImagineData) {
                InspirationAiImagineData inspirationAiImagineData = (InspirationAiImagineData) obj;
                if (!C24750yX.areEqual(this.A05, inspirationAiImagineData.A05) || this.A01 != inspirationAiImagineData.A01 || !C24750yX.areEqual(this.A06, inspirationAiImagineData.A06) || !C24750yX.areEqual(this.A07, inspirationAiImagineData.A07) || this.A04 != inspirationAiImagineData.A04 || this.A0D != inspirationAiImagineData.A0D || this.A0E != inspirationAiImagineData.A0E || !C24750yX.areEqual(this.A02, inspirationAiImagineData.A02) || !C24750yX.areEqual(this.A03, inspirationAiImagineData.A03) || this.A00 != inspirationAiImagineData.A00 || !C24750yX.areEqual(this.A08, inspirationAiImagineData.A08) || !C24750yX.areEqual(this.A09, inspirationAiImagineData.A09) || !C24750yX.areEqual(this.A0A, inspirationAiImagineData.A0A) || !C24750yX.areEqual(this.A0B, inspirationAiImagineData.A0B) || !C24750yX.areEqual(this.A0C, inspirationAiImagineData.A0C)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, (C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A02(C2N6.A02((C2N6.A04(this.A07, C2N6.A04(this.A06, (C2N6.A03(this.A05) * 31) + AbstractC165647oU.A08(this.A01))) * 31) + AbstractC165647oU.A08(this.A04), this.A0D), this.A0E))) * 31) + ECJ.A01(this.A00))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A05);
        C18P.A0x(parcel, this.A01);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        C18P.A0x(parcel, this.A04);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        MediaData mediaData = this.A02;
        if (mediaData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaData.writeToParcel(parcel, i);
        }
        AiImagineParams aiImagineParams = this.A03;
        if (aiImagineParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            aiImagineParams.writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        C18P.A10(parcel, this.A0B);
        parcel.writeString(this.A0C);
    }
}
