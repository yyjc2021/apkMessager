package com.facebook.payments.checkout.errors.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C40883JWm;
import p000X.C48404N3c;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.EnumC46669MKv;
import p000X.L8J;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class PaymentsError implements Parcelable {
    public static volatile CallToAction A0A;
    public static volatile PaymentItemType A0B;
    public static final Parcelable.Creator CREATOR = L8J.A00(82);
    public int A00;
    public CallToAction A01;
    public CallToAction A02;
    public EnumC46669MKv A03;
    public PaymentItemType A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public Set A09;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0018 A[Catch: Exception -> 0x00ce, TryCatch #0 {Exception -> 0x00ce, blocks: (B:50:0x0005, B:52:0x000d, B:53:0x0015, B:54:0x0018, B:58:0x0025, B:60:0x002d, B:61:0x0039, B:63:0x0041, B:64:0x004c, B:66:0x0054, B:67:0x0060, B:69:0x0068, B:70:0x0070, B:72:0x0078, B:73:0x0080, B:75:0x0088, B:76:0x0093, B:78:0x009b, B:79:0x00a3, B:81:0x00ab, B:82:0x00b3, B:84:0x00bb, B:55:0x001b), top: B:90:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C48404N3c c48404N3c = new C48404N3c();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1499968707:
                                if (!strA1q.equals("flow_step")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    c48404N3c.A08 = strA04;
                                    C2N6.A07(strA04, "flowStep");
                                    break;
                                }
                            case -869054267:
                                if (strA1q.equals("secondary_cta")) {
                                    c48404N3c.A02 = (CallToAction) AbstractC39481nm.A03(abstractC78133k5, c4mv, CallToAction.class);
                                    break;
                                }
                                break;
                            case -867242413:
                                if (strA1q.equals("primary_cta")) {
                                    c48404N3c.A00((CallToAction) AbstractC39481nm.A03(abstractC78133k5, c4mv, CallToAction.class));
                                    break;
                                }
                                break;
                            case -817778335:
                                if (strA1q.equals("error_title")) {
                                    c48404N3c.A03(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case -481040315:
                                if (strA1q.equals(TraceFieldType.Error)) {
                                    c48404N3c.A02(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case 100313435:
                                if (strA1q.equals("image")) {
                                    c48404N3c.A03 = (EnumC46669MKv) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC46669MKv.class);
                                    break;
                                }
                                break;
                            case 747380345:
                                if (strA1q.equals("extra_data")) {
                                    c48404N3c.A07 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1635686852:
                                if (strA1q.equals(TraceFieldType.ErrorCode)) {
                                    c48404N3c.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1845730797:
                                if (strA1q.equals("payment_item_type")) {
                                    c48404N3c.A01((PaymentItemType) AbstractC39481nm.A03(abstractC78133k5, c4mv, PaymentItemType.class));
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, PaymentsError.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new PaymentsError(c48404N3c);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            PaymentsError paymentsError = (PaymentsError) obj;
            c4mk.A0m();
            int i = paymentsError.A00;
            c4mk.A16(TraceFieldType.ErrorCode);
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.Error, paymentsError.A05);
            AbstractC39481nm.A0E(c4mk, "error_title", paymentsError.A06);
            AbstractC39481nm.A0E(c4mk, "extra_data", paymentsError.A07);
            AbstractC39481nm.A0E(c4mk, "flow_step", paymentsError.A08);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, paymentsError.A03, "image");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, paymentsError.A01(), "payment_item_type");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, paymentsError.A00(), "primary_cta");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, paymentsError.A02, "secondary_cta");
            c4mk.A0j();
        }
    }

    public PaymentsError(C48404N3c c48404N3c) {
        this.A00 = c48404N3c.A00;
        String str = c48404N3c.A05;
        C2N6.A07(str, "errorDescription");
        this.A05 = str;
        String str2 = c48404N3c.A06;
        C2N6.A07(str2, "errorTitle");
        this.A06 = str2;
        this.A07 = c48404N3c.A07;
        String str3 = c48404N3c.A08;
        C2N6.A07(str3, "flowStep");
        this.A08 = str3;
        this.A03 = c48404N3c.A03;
        this.A04 = c48404N3c.A04;
        this.A01 = c48404N3c.A01;
        this.A02 = c48404N3c.A02;
        this.A09 = Collections.unmodifiableSet(c48404N3c.A09);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public CallToAction A00() {
        if (this.A09.contains("primaryCta")) {
            return this.A01;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = new CallToAction(new C40883JWm());
                }
            }
        }
        return A0A;
    }

    public PaymentItemType A01() {
        if (this.A09.contains("paymentItemType")) {
            return this.A04;
        }
        if (A0B == null) {
            synchronized (this) {
                if (A0B == null) {
                    A0B = PaymentItemType.A0H;
                }
            }
        }
        return A0B;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PaymentsError) {
                PaymentsError paymentsError = (PaymentsError) obj;
                if (this.A00 != paymentsError.A00 || !C24750yX.areEqual(this.A05, paymentsError.A05) || !C24750yX.areEqual(this.A06, paymentsError.A06) || !C24750yX.areEqual(this.A07, paymentsError.A07) || !C24750yX.areEqual(this.A08, paymentsError.A08) || this.A03 != paymentsError.A03 || A01() != paymentsError.A01() || !C24750yX.areEqual(A00(), paymentsError.A00()) || !C24750yX.areEqual(this.A02, paymentsError.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(A00(), (((C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, this.A00 + 31)))) * 31) + AbstractC165647oU.A08(this.A03)) * 31) + ECJ.A01(A01())));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        C18P.A10(parcel, this.A07);
        parcel.writeString(this.A08);
        C18P.A0x(parcel, this.A03);
        C18P.A0x(parcel, this.A04);
        C18P.A0w(parcel, this.A01, i);
        C18P.A0w(parcel, this.A02, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A09);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
