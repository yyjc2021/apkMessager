package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93764aE;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECE;
import p000X.EnumC39391nP;
import p000X.Pdk;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationAIGeneratedTextInputParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(19);
    public Pdk A00;
    public Boolean A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:54:0x001c A[Catch: Exception -> 0x00ae, TryCatch #0 {Exception -> 0x00ae, blocks: (B:50:0x0009, B:52:0x0011, B:53:0x0019, B:54:0x001c, B:58:0x0029, B:60:0x0035, B:61:0x003a, B:63:0x0042, B:64:0x0047, B:66:0x004f, B:67:0x0054, B:69:0x005c, B:70:0x0061, B:72:0x0069, B:73:0x006e, B:75:0x0076, B:76:0x007f, B:78:0x0087, B:79:0x008c, B:81:0x0094, B:82:0x0099, B:84:0x00a2, B:55:0x001f), top: B:90:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            String strA04 = null;
            Boolean boolA0h = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            Pdk pdk = null;
            String strA045 = null;
            String strA046 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1248642762:
                                if (!strA0q.equals(ECE.A00(20))) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -236732607:
                                if (strA0q.equals("is_pregenerated")) {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 203667419:
                                if (strA0q.equals("added_from_suggestion_tray")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 762863301:
                                if (strA0q.equals("metagen_response_id")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 879628474:
                                if (strA0q.equals("ai_generated_text_ent_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1014577290:
                                if (strA0q.equals("product_type")) {
                                    pdk = (Pdk) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pdk.class);
                                    break;
                                }
                                break;
                            case 1102146309:
                                if (strA0q.equals("original_unedited_ai_generated_text")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1387593311:
                                if (strA0q.equals("metagen_request_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1910426181:
                                if (strA0q.equals("write_with_ai_tracking_id")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationAIGeneratedTextInputParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationAIGeneratedTextInputParams(pdk, boolA0h, strA04, strA042, strA043, strA044, strA045, strA046, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationAIGeneratedTextInputParams inspirationAIGeneratedTextInputParams = (InspirationAIGeneratedTextInputParams) obj;
            c4mk.A0m();
            boolean z = inspirationAIGeneratedTextInputParams.A08;
            c4mk.A16("added_from_suggestion_tray");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "ai_generated_text_ent_id", inspirationAIGeneratedTextInputParams.A02);
            AbstractC39481nm.A09(c4mk, inspirationAIGeneratedTextInputParams.A01, "is_pregenerated");
            AbstractC39481nm.A0E(c4mk, "metagen_request_id", inspirationAIGeneratedTextInputParams.A03);
            AbstractC39481nm.A0E(c4mk, "metagen_response_id", inspirationAIGeneratedTextInputParams.A04);
            AbstractC39481nm.A0E(c4mk, "original_unedited_ai_generated_text", inspirationAIGeneratedTextInputParams.A05);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationAIGeneratedTextInputParams.A00, "product_type");
            AbstractC39481nm.A0E(c4mk, ECE.A00(20), inspirationAIGeneratedTextInputParams.A06);
            AbstractC39481nm.A0E(c4mk, "write_with_ai_tracking_id", inspirationAIGeneratedTextInputParams.A07);
            c4mk.A0j();
        }
    }

    public InspirationAIGeneratedTextInputParams(Pdk pdk, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.A08 = z;
        this.A02 = str;
        this.A01 = bool;
        this.A03 = str2;
        this.A04 = str3;
        this.A05 = str4;
        this.A00 = pdk;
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
            if (obj instanceof InspirationAIGeneratedTextInputParams) {
                InspirationAIGeneratedTextInputParams inspirationAIGeneratedTextInputParams = (InspirationAIGeneratedTextInputParams) obj;
                if (this.A08 != inspirationAIGeneratedTextInputParams.A08 || !C24750yX.areEqual(this.A02, inspirationAIGeneratedTextInputParams.A02) || !C24750yX.areEqual(this.A01, inspirationAIGeneratedTextInputParams.A01) || !C24750yX.areEqual(this.A03, inspirationAIGeneratedTextInputParams.A03) || !C24750yX.areEqual(this.A04, inspirationAIGeneratedTextInputParams.A04) || !C24750yX.areEqual(this.A05, inspirationAIGeneratedTextInputParams.A05) || this.A00 != inspirationAIGeneratedTextInputParams.A00 || !C24750yX.areEqual(this.A06, inspirationAIGeneratedTextInputParams.A06) || !C24750yX.areEqual(this.A07, inspirationAIGeneratedTextInputParams.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, (C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A01, C2N6.A04(this.A02, C2N6.A05(this.A08)))))) * 31) + AbstractC165647oU.A08(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A08 ? 1 : 0);
        C18P.A10(parcel, this.A02);
        AbstractC93764aE.A0o(parcel, this.A01);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A0x(parcel, this.A00);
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
