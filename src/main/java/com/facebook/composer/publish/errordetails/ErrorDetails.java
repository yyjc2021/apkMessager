package com.facebook.composer.publish.errordetails;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93724aA;
import p000X.AbstractC93764aE;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53728QZr;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ErrorDetails implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(22);
    public int A00;
    public Boolean A01;
    public Integer A02;
    public Long A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0121, TryCatch #0 {Exception -> 0x0121, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x002d, B:14:0x0034, B:16:0x003d, B:17:0x004a, B:19:0x0052, B:20:0x0059, B:22:0x0061, B:23:0x0068, B:25:0x0074, B:26:0x007b, B:28:0x0083, B:29:0x008a, B:31:0x0092, B:32:0x0099, B:34:0x00a1, B:35:0x00a9, B:37:0x00b1, B:38:0x00b9, B:40:0x00c1, B:41:0x00ca, B:43:0x00d2, B:44:0x00da, B:46:0x00e2, B:47:0x00ea, B:49:0x00f2, B:50:0x00fa, B:52:0x0103, B:53:0x010b, B:55:0x0113, B:8:0x001b), top: B:61:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53728QZr c53728QZr = new C53728QZr();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1897381278:
                                if (!strA0q.equals("is_network_error")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c53728QZr.A0C = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1814390893:
                                if (strA0q.equals("user_message")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53728QZr.A08 = strA04;
                                    C2N6.A07(strA04, "userMessage");
                                    break;
                                }
                                break;
                            case -1770495876:
                                if (strA0q.equals("sentry_block_data")) {
                                    c53728QZr.A07 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1735525789:
                                if (strA0q.equals("non_retriable_reason")) {
                                    c53728QZr.A05 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1090636345:
                                if (strA0q.equals(AbstractC93724aA.A00(15))) {
                                    c53728QZr.A03 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -466797322:
                                if (strA0q.equals("error_subcode")) {
                                    c53728QZr.A02 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -438288118:
                                if (strA0q.equals("is_silent")) {
                                    c53728QZr.A0E = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -74071991:
                                if (strA0q.equals("is_automatic_retriable")) {
                                    c53728QZr.A0B = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 215507138:
                                if (strA0q.equals("is_video_transcoding_error")) {
                                    c53728QZr.A01 = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 693552652:
                                if (strA0q.equals("log_message")) {
                                    c53728QZr.A00(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case 719582079:
                                if (strA0q.equals("has_no_network_available")) {
                                    c53728QZr.A0A = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1302907070:
                                if (strA0q.equals("request_hash")) {
                                    c53728QZr.A06 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1635686852:
                                if (strA0q.equals(TraceFieldType.ErrorCode)) {
                                    c53728QZr.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1935420644:
                                if (strA0q.equals("user_title")) {
                                    c53728QZr.A09 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1962592029:
                                if (strA0q.equals("is_retriable")) {
                                    c53728QZr.A0D = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ErrorDetails.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ErrorDetails(c53728QZr);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ErrorDetails errorDetails = (ErrorDetails) obj;
            c4mk.A0m();
            int i = errorDetails.A00;
            c4mk.A16(TraceFieldType.ErrorCode);
            c4mk.A0q(i);
            AbstractC39481nm.A0C(c4mk, errorDetails.A02, "error_subcode");
            boolean z = errorDetails.A0A;
            c4mk.A16("has_no_network_available");
            c4mk.A1D(z);
            AbstractC39481nm.A0D(c4mk, errorDetails.A03, AbstractC93724aA.A00(15));
            boolean z2 = errorDetails.A0B;
            c4mk.A16("is_automatic_retriable");
            c4mk.A1D(z2);
            boolean z3 = errorDetails.A0C;
            c4mk.A16("is_network_error");
            c4mk.A1D(z3);
            boolean z4 = errorDetails.A0D;
            c4mk.A16("is_retriable");
            c4mk.A1D(z4);
            boolean z5 = errorDetails.A0E;
            c4mk.A16("is_silent");
            c4mk.A1D(z5);
            AbstractC39481nm.A09(c4mk, errorDetails.A01, "is_video_transcoding_error");
            AbstractC39481nm.A0E(c4mk, "log_message", errorDetails.A04);
            AbstractC39481nm.A0E(c4mk, "non_retriable_reason", errorDetails.A05);
            AbstractC39481nm.A0E(c4mk, "request_hash", errorDetails.A06);
            AbstractC39481nm.A0E(c4mk, "sentry_block_data", errorDetails.A07);
            AbstractC39481nm.A0E(c4mk, "user_message", errorDetails.A08);
            AbstractC39481nm.A0E(c4mk, "user_title", errorDetails.A09);
            c4mk.A0j();
        }
    }

    public ErrorDetails(C53728QZr c53728QZr) {
        this.A00 = c53728QZr.A00;
        this.A02 = c53728QZr.A02;
        this.A0A = c53728QZr.A0A;
        this.A03 = c53728QZr.A03;
        this.A0B = c53728QZr.A0B;
        this.A0C = c53728QZr.A0C;
        this.A0D = c53728QZr.A0D;
        this.A0E = c53728QZr.A0E;
        this.A01 = c53728QZr.A01;
        String str = c53728QZr.A04;
        C2N6.A07(str, "logMessage");
        this.A04 = str;
        this.A05 = c53728QZr.A05;
        this.A06 = c53728QZr.A06;
        this.A07 = c53728QZr.A07;
        String str2 = c53728QZr.A08;
        C2N6.A07(str2, "userMessage");
        this.A08 = str2;
        this.A09 = c53728QZr.A09;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ErrorDetails) {
                ErrorDetails errorDetails = (ErrorDetails) obj;
                if (this.A00 != errorDetails.A00 || !C24750yX.areEqual(this.A02, errorDetails.A02) || this.A0A != errorDetails.A0A || !C24750yX.areEqual(this.A03, errorDetails.A03) || this.A0B != errorDetails.A0B || this.A0C != errorDetails.A0C || this.A0D != errorDetails.A0D || this.A0E != errorDetails.A0E || !C24750yX.areEqual(this.A01, errorDetails.A01) || !C24750yX.areEqual(this.A04, errorDetails.A04) || !C24750yX.areEqual(this.A05, errorDetails.A05) || !C24750yX.areEqual(this.A06, errorDetails.A06) || !C24750yX.areEqual(this.A07, errorDetails.A07) || !C24750yX.areEqual(this.A08, errorDetails.A08) || !C24750yX.areEqual(this.A09, errorDetails.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A02, this.A00 + 31), this.A0A)), this.A0B), this.A0C), this.A0D), this.A0E))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        C18P.A0y(parcel, this.A02);
        parcel.writeInt(this.A0A ? 1 : 0);
        C18P.A0z(parcel, this.A03);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        AbstractC93764aE.A0o(parcel, this.A01);
        parcel.writeString(this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        parcel.writeString(this.A08);
        String str = this.A09;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }

    public ErrorDetails(String str, String str2, boolean z, boolean z2, boolean z3) {
        this.A00 = 0;
        this.A02 = null;
        this.A0A = false;
        this.A03 = null;
        this.A0B = z;
        this.A0C = z2;
        this.A0D = z3;
        this.A0E = false;
        this.A01 = null;
        this.A04 = str;
        this.A05 = str2;
        this.A06 = null;
        this.A07 = null;
        this.A08 = "";
        this.A09 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
