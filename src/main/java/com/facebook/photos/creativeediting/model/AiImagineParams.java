package com.facebook.photos.creativeediting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECH;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.EnumC46553MFe;
import p000X.SXC;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class AiImagineParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(60);
    public SXC A00;
    public EnumC46553MFe A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[Catch: Exception -> 0x00af, TryCatch #0 {Exception -> 0x00af, blocks: (B:3:0x000a, B:5:0x0012, B:6:0x001a, B:7:0x001d, B:11:0x002a, B:13:0x0033, B:14:0x0038, B:16:0x0040, B:17:0x0049, B:19:0x0051, B:20:0x0056, B:22:0x005e, B:23:0x0067, B:25:0x006f, B:26:0x0074, B:28:0x007c, B:29:0x0081, B:31:0x0089, B:32:0x008e, B:34:0x0096, B:35:0x009b, B:37:0x00a3, B:8:0x0020), top: B:43:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            EnumC46553MFe enumC46553MFe = null;
            String strA04 = null;
            boolean zA1S = false;
            SXC sxc = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2021814613:
                                if (!strA1q.equals("user_interaction_info_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -2011796634:
                                if (strA1q.equals("edit_tools")) {
                                    enumC46553MFe = (EnumC46553MFe) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC46553MFe.class);
                                    break;
                                }
                                break;
                            case -979805852:
                                if (strA1q.equals("prompt")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "prompt");
                                    break;
                                }
                                break;
                            case -391325471:
                                if (strA1q.equals("platform_surface")) {
                                    sxc = (SXC) AbstractC39481nm.A03(abstractC78133k5, c4mv, SXC.class);
                                    break;
                                }
                                break;
                            case -318025478:
                                if (strA1q.equals("is_uploaded_media")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 37109963:
                                if (strA1q.equals(TraceFieldType.RequestID)) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1014577290:
                                if (strA1q.equals("product_type")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1847552473:
                                if (strA1q.equals("response_id")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2076212140:
                                if (strA1q.equals("imagine_a_i_bottomsheet_session_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AiImagineParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new AiImagineParams(sxc, enumC46553MFe, strA04, strA042, strA0z, strA043, strA044, strA045, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AiImagineParams aiImagineParams = (AiImagineParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, aiImagineParams.A01, "edit_tools");
            AbstractC39481nm.A0E(c4mk, "imagine_a_i_bottomsheet_session_id", aiImagineParams.A02);
            boolean z = aiImagineParams.A08;
            c4mk.A16("is_uploaded_media");
            c4mk.A1D(z);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, aiImagineParams.A00, "platform_surface");
            AbstractC39481nm.A0E(c4mk, "product_type", aiImagineParams.A03);
            AbstractC39481nm.A0E(c4mk, "prompt", aiImagineParams.A04);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.RequestID, aiImagineParams.A05);
            AbstractC39481nm.A0E(c4mk, "response_id", aiImagineParams.A06);
            AbstractC39481nm.A0E(c4mk, "user_interaction_info_id", aiImagineParams.A07);
            c4mk.A0j();
        }
    }

    public AiImagineParams(SXC sxc, EnumC46553MFe enumC46553MFe, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.A01 = enumC46553MFe;
        this.A02 = str;
        this.A08 = z;
        this.A00 = sxc;
        this.A03 = str2;
        C2N6.A07(str3, "prompt");
        this.A04 = str3;
        this.A05 = str4;
        this.A06 = str5;
        this.A07 = str6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AiImagineParams) {
                AiImagineParams aiImagineParams = (AiImagineParams) obj;
                if (this.A01 != aiImagineParams.A01 || !C24750yX.areEqual(this.A02, aiImagineParams.A02) || this.A08 != aiImagineParams.A08 || this.A00 != aiImagineParams.A00 || !C24750yX.areEqual(this.A03, aiImagineParams.A03) || !C24750yX.areEqual(this.A04, aiImagineParams.A04) || !C24750yX.areEqual(this.A05, aiImagineParams.A05) || !C24750yX.areEqual(this.A06, aiImagineParams.A06) || !C24750yX.areEqual(this.A07, aiImagineParams.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, (C2N6.A02(C2N6.A04(this.A02, AbstractC165647oU.A08(this.A01) + 31), this.A08) * 31) + ECJ.A01(this.A00))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        parcel.writeInt(this.A08 ? 1 : 0);
        C18P.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A03);
        parcel.writeString(this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        String str = this.A07;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
