package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EDQ;
import p000X.EnumC39391nP;
import p000X.FMF;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class ThreadPageMessageCustomerTag implements Parcelable {
    public static volatile FMF A08;
    public static final Parcelable.Creator CREATOR = EDQ.A00(58);
    public FMF A00;
    public String A01;
    public String A02;
    public String A03;
    public Set A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001f A[Catch: Exception -> 0x00a8, TryCatch #0 {Exception -> 0x00a8, blocks: (B:3:0x000c, B:5:0x0014, B:6:0x001c, B:7:0x001f, B:11:0x002b, B:13:0x0033, B:14:0x0038, B:16:0x0040, B:17:0x004a, B:19:0x0052, B:20:0x0064, B:22:0x006c, B:23:0x0076, B:25:0x007e, B:26:0x0083, B:28:0x008b, B:29:0x0095, B:31:0x009d, B:8:0x0022), top: B:37:0x000c }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            FMF fmf = null;
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1960017006:
                                if (!strA1q.equals("is_ai_label")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -455314595:
                                if (strA1q.equals("customer_tag_color")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "customerTagColor");
                                    break;
                                }
                                break;
                            case -363404850:
                                if (strA1q.equals("data_silo")) {
                                    fmf = (FMF) AbstractC39481nm.A03(abstractC78133k5, c4mv, FMF.class);
                                    C2N6.A07(fmf, "dataSilo");
                                    hashSetA0x = AbstractC22362AkN.A13("dataSilo", hashSetA0x);
                                    break;
                                }
                                break;
                            case 262721361:
                                if (strA1q.equals("customer_tag_name")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "customerTagName");
                                    break;
                                }
                                break;
                            case 680914910:
                                if (strA1q.equals("is_detected_outcomes_label")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1546640225:
                                if (strA1q.equals("customer_tag_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "customerTagId");
                                    break;
                                }
                                break;
                            case 1989867837:
                                if (strA1q.equals("is_ad_response_label")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ThreadPageMessageCustomerTag.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ThreadPageMessageCustomerTag(fmf, strA04, strA042, strA043, hashSetA0x, zA1S, zA1S2, zA1S3);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ThreadPageMessageCustomerTag threadPageMessageCustomerTag = (ThreadPageMessageCustomerTag) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "customer_tag_color", threadPageMessageCustomerTag.A01);
            AbstractC39481nm.A0E(c4mk, "customer_tag_id", threadPageMessageCustomerTag.A02);
            AbstractC39481nm.A0E(c4mk, "customer_tag_name", threadPageMessageCustomerTag.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, threadPageMessageCustomerTag.A00(), "data_silo");
            boolean z = threadPageMessageCustomerTag.A05;
            c4mk.A16("is_ad_response_label");
            c4mk.A1D(z);
            boolean z2 = threadPageMessageCustomerTag.A06;
            c4mk.A16("is_ai_label");
            c4mk.A1D(z2);
            boolean z3 = threadPageMessageCustomerTag.A07;
            c4mk.A16("is_detected_outcomes_label");
            c4mk.A1D(z3);
            c4mk.A0j();
        }
    }

    public ThreadPageMessageCustomerTag(FMF fmf, String str, String str2, String str3, Set set, boolean z, boolean z2, boolean z3) {
        C2N6.A07(str, "customerTagColor");
        this.A01 = str;
        C2N6.A07(str2, "customerTagId");
        this.A02 = str2;
        C2N6.A07(str3, "customerTagName");
        this.A03 = str3;
        this.A00 = fmf;
        this.A05 = z;
        this.A06 = z2;
        this.A07 = z3;
        this.A04 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public FMF A00() {
        if (this.A04.contains("dataSilo")) {
            return this.A00;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = FMF.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                }
            }
        }
        return A08;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadPageMessageCustomerTag) {
                ThreadPageMessageCustomerTag threadPageMessageCustomerTag = (ThreadPageMessageCustomerTag) obj;
                if (!C24750yX.areEqual(this.A01, threadPageMessageCustomerTag.A01) || !C24750yX.areEqual(this.A02, threadPageMessageCustomerTag.A02) || !C24750yX.areEqual(this.A03, threadPageMessageCustomerTag.A03) || A00() != threadPageMessageCustomerTag.A00() || this.A05 != threadPageMessageCustomerTag.A05 || this.A06 != threadPageMessageCustomerTag.A06 || this.A07 != threadPageMessageCustomerTag.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A02((C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01))) * 31) + AbstractC165647oU.A08(A00()), this.A05), this.A06), this.A07);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(ECK.A02(parcel, this.A00));
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
