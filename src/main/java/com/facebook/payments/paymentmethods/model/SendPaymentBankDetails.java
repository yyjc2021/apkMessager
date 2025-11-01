package com.facebook.payments.paymentmethods.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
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
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class SendPaymentBankDetails implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(22);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: Exception -> 0x00b8, TryCatch #0 {Exception -> 0x00b8, blocks: (B:3:0x0009, B:5:0x0011, B:6:0x0019, B:7:0x001c, B:11:0x0028, B:13:0x0030, B:14:0x0035, B:16:0x003d, B:17:0x0042, B:19:0x004a, B:20:0x004f, B:22:0x0057, B:23:0x005c, B:25:0x0064, B:26:0x0069, B:28:0x0071, B:29:0x0076, B:31:0x007e, B:32:0x0083, B:34:0x008b, B:8:0x001f), top: B:40:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            String strA0z = "";
            String strA0z2 = "";
            String strA0z3 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -179772667:
                                if (!strA1q.equals("failure_dismiss_url")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case 3059181:
                                if (strA1q.equals("code")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "code");
                                    break;
                                }
                                break;
                            case 3076010:
                                if (strA1q.equals("data")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3373707:
                                if (strA1q.equals("name")) {
                                    strA0z3 = ECH.A0z(abstractC78133k5, "name");
                                    break;
                                }
                                break;
                            case 100313435:
                                if (strA1q.equals("image")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "image");
                                    break;
                                }
                                break;
                            case 820747384:
                                if (strA1q.equals(TraceFieldType.HTTPMethod)) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 951230092:
                                if (strA1q.equals("redirect_url")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1066075134:
                                if (strA1q.equals("success_dismiss_url")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SendPaymentBankDetails.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            SendPaymentBankDetails sendPaymentBankDetails = new SendPaymentBankDetails();
            C2N6.A07(strA0z, "code");
            sendPaymentBankDetails.A00 = strA0z;
            sendPaymentBankDetails.A01 = strA04;
            sendPaymentBankDetails.A02 = strA042;
            sendPaymentBankDetails.A03 = strA043;
            C2N6.A07(strA0z2, "image");
            sendPaymentBankDetails.A04 = strA0z2;
            C2N6.A07(strA0z3, "name");
            sendPaymentBankDetails.A05 = strA0z3;
            sendPaymentBankDetails.A06 = strA044;
            sendPaymentBankDetails.A07 = strA045;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return sendPaymentBankDetails;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SendPaymentBankDetails sendPaymentBankDetails = (SendPaymentBankDetails) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "code", sendPaymentBankDetails.A00);
            AbstractC39481nm.A0E(c4mk, "data", sendPaymentBankDetails.A01);
            AbstractC39481nm.A0E(c4mk, "failure_dismiss_url", sendPaymentBankDetails.A02);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.HTTPMethod, sendPaymentBankDetails.A03);
            AbstractC39481nm.A0E(c4mk, "image", sendPaymentBankDetails.A04);
            AbstractC39481nm.A0E(c4mk, "name", sendPaymentBankDetails.A05);
            AbstractC39481nm.A0E(c4mk, "redirect_url", sendPaymentBankDetails.A06);
            AbstractC39481nm.A0E(c4mk, "success_dismiss_url", sendPaymentBankDetails.A07);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SendPaymentBankDetails) {
                SendPaymentBankDetails sendPaymentBankDetails = (SendPaymentBankDetails) obj;
                if (!C24750yX.areEqual(this.A00, sendPaymentBankDetails.A00) || !C24750yX.areEqual(this.A01, sendPaymentBankDetails.A01) || !C24750yX.areEqual(this.A02, sendPaymentBankDetails.A02) || !C24750yX.areEqual(this.A03, sendPaymentBankDetails.A03) || !C24750yX.areEqual(this.A04, sendPaymentBankDetails.A04) || !C24750yX.areEqual(this.A05, sendPaymentBankDetails.A05) || !C24750yX.areEqual(this.A06, sendPaymentBankDetails.A06) || !C24750yX.areEqual(this.A07, sendPaymentBankDetails.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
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
