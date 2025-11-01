package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93724aA;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EDQ;
import p000X.EnumC39391nP;
import p000X.G63;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class AdsConversionsQPData implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(37);
    public double A00;
    public long A01;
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
    public String A0D;
    public String A0E;
    public boolean A0F;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:75:0x0018 A[Catch: Exception -> 0x013e, TryCatch #0 {Exception -> 0x013e, blocks: (B:71:0x0005, B:73:0x000d, B:74:0x0015, B:75:0x0018, B:79:0x0025, B:81:0x0031, B:82:0x0038, B:84:0x0040, B:85:0x0047, B:87:0x004f, B:88:0x0056, B:90:0x0062, B:91:0x0069, B:93:0x0071, B:94:0x0078, B:96:0x0080, B:97:0x0087, B:99:0x0093, B:100:0x009a, B:102:0x00a6, B:103:0x00ae, B:105:0x00b6, B:106:0x00be, B:108:0x00c6, B:109:0x00d3, B:111:0x00db, B:112:0x00e3, B:114:0x00eb, B:115:0x00f8, B:117:0x0100, B:118:0x0108, B:120:0x0110, B:121:0x0118, B:123:0x0120, B:124:0x0128, B:126:0x0130, B:76:0x001b), top: B:132:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            G63 g63 = new G63();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1595528053:
                                if (!strA1q.equals(AbstractC93724aA.A00(486))) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    g63.A0B = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1324558330:
                                if (strA1q.equals("upsell_title")) {
                                    g63.A0E = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -634286772:
                                if (strA1q.equals("is_eligible")) {
                                    g63.A0F = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -467109298:
                                if (strA1q.equals(AbstractC93724aA.A00(487))) {
                                    g63.A0C = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -133689903:
                                if (strA1q.equals("tracking_number")) {
                                    g63.A08 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 55126294:
                                if (strA1q.equals("timestamp")) {
                                    g63.A01 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 208888189:
                                if (strA1q.equals(AbstractC93724aA.A00(488))) {
                                    g63.A0D = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 277108806:
                                if (strA1q.equals(AbstractC93724aA.A00(13))) {
                                    g63.A00 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case 455204194:
                                if (strA1q.equals("shipping_provider")) {
                                    g63.A07 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 624279747:
                                if (strA1q.equals("conversion_type")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    g63.A02 = strA04;
                                    C2N6.A07(strA04, "conversionType");
                                    break;
                                }
                                break;
                            case 928726729:
                                if (strA1q.equals("icebreaker_message")) {
                                    g63.A05 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1108728155:
                                if (strA1q.equals("currency_code")) {
                                    String strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    g63.A03 = strA042;
                                    C2N6.A07(strA042, "currencyCode");
                                    break;
                                }
                                break;
                            case 1175371562:
                                if (strA1q.equals("upsell_description")) {
                                    g63.A0A = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1363517698:
                                if (strA1q.equals("trigger_id")) {
                                    g63.A09 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1548979745:
                                if (strA1q.equals("icebreaker_key")) {
                                    g63.A04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1628467514:
                                if (strA1q.equals("page_reply")) {
                                    g63.A06 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AdsConversionsQPData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new AdsConversionsQPData(g63);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AdsConversionsQPData adsConversionsQPData = (AdsConversionsQPData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "conversion_type", adsConversionsQPData.A02);
            String strA00 = AbstractC93724aA.A00(13);
            double d = adsConversionsQPData.A00;
            c4mk.A16(strA00);
            c4mk.A0o(d);
            AbstractC39481nm.A0E(c4mk, "currency_code", adsConversionsQPData.A03);
            AbstractC39481nm.A0E(c4mk, "icebreaker_key", adsConversionsQPData.A04);
            AbstractC39481nm.A0E(c4mk, "icebreaker_message", adsConversionsQPData.A05);
            boolean z = adsConversionsQPData.A0F;
            c4mk.A16("is_eligible");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "page_reply", adsConversionsQPData.A06);
            AbstractC39481nm.A0E(c4mk, "shipping_provider", adsConversionsQPData.A07);
            long j = adsConversionsQPData.A01;
            c4mk.A16("timestamp");
            c4mk.A0u(j);
            AbstractC39481nm.A0E(c4mk, "tracking_number", adsConversionsQPData.A08);
            AbstractC39481nm.A0E(c4mk, "trigger_id", adsConversionsQPData.A09);
            AbstractC39481nm.A0E(c4mk, "upsell_description", adsConversionsQPData.A0A);
            AbstractC39481nm.A0E(c4mk, AbstractC93724aA.A00(486), adsConversionsQPData.A0B);
            AbstractC39481nm.A0E(c4mk, AbstractC93724aA.A00(487), adsConversionsQPData.A0C);
            AbstractC39481nm.A0E(c4mk, AbstractC93724aA.A00(488), adsConversionsQPData.A0D);
            AbstractC39481nm.A0E(c4mk, "upsell_title", adsConversionsQPData.A0E);
            c4mk.A0j();
        }
    }

    public AdsConversionsQPData(G63 g63) {
        String str = g63.A02;
        C2N6.A07(str, "conversionType");
        this.A02 = str;
        this.A00 = g63.A00;
        String str2 = g63.A03;
        C2N6.A07(str2, "currencyCode");
        this.A03 = str2;
        this.A04 = g63.A04;
        this.A05 = g63.A05;
        this.A0F = g63.A0F;
        this.A06 = g63.A06;
        this.A07 = g63.A07;
        this.A01 = g63.A01;
        this.A08 = g63.A08;
        this.A09 = g63.A09;
        this.A0A = g63.A0A;
        this.A0B = g63.A0B;
        this.A0C = g63.A0C;
        this.A0D = g63.A0D;
        this.A0E = g63.A0E;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AdsConversionsQPData) {
                AdsConversionsQPData adsConversionsQPData = (AdsConversionsQPData) obj;
                if (!C24750yX.areEqual(this.A02, adsConversionsQPData.A02) || this.A00 != adsConversionsQPData.A00 || !C24750yX.areEqual(this.A03, adsConversionsQPData.A03) || !C24750yX.areEqual(this.A04, adsConversionsQPData.A04) || !C24750yX.areEqual(this.A05, adsConversionsQPData.A05) || this.A0F != adsConversionsQPData.A0F || !C24750yX.areEqual(this.A06, adsConversionsQPData.A06) || !C24750yX.areEqual(this.A07, adsConversionsQPData.A07) || this.A01 != adsConversionsQPData.A01 || !C24750yX.areEqual(this.A08, adsConversionsQPData.A08) || !C24750yX.areEqual(this.A09, adsConversionsQPData.A09) || !C24750yX.areEqual(this.A0A, adsConversionsQPData.A0A) || !C24750yX.areEqual(this.A0B, adsConversionsQPData.A0B) || !C24750yX.areEqual(this.A0C, adsConversionsQPData.A0C) || !C24750yX.areEqual(this.A0D, adsConversionsQPData.A0D) || !C24750yX.areEqual(this.A0E, adsConversionsQPData.A0E)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A01(C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A02(C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A00(this.A00, C2N6.A03(this.A02))))), this.A0F))), this.A01))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeDouble(this.A00);
        parcel.writeString(this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        parcel.writeInt(this.A0F ? 1 : 0);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        parcel.writeLong(this.A01);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        C18P.A10(parcel, this.A0B);
        C18P.A10(parcel, this.A0C);
        C18P.A10(parcel, this.A0D);
        String str = this.A0E;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
