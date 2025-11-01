package com.facebook.inspiration.model.movableoverlay;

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
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationFundraiserReshareInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(34);
    public double A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: Exception -> 0x00b8, TryCatch #0 {Exception -> 0x00b8, blocks: (B:3:0x0009, B:5:0x0011, B:6:0x0019, B:7:0x001c, B:11:0x0028, B:13:0x0030, B:14:0x003a, B:16:0x0042, B:17:0x0047, B:19:0x004f, B:20:0x0054, B:22:0x005c, B:23:0x0061, B:25:0x0069, B:26:0x0073, B:28:0x007b, B:29:0x0080, B:31:0x0088, B:8:0x001f), top: B:37:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            int iA1y = 0;
            double dA12 = 0.0d;
            String strA042 = null;
            String strA043 = "";
            String strA044 = "";
            String strA045 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2077552321:
                                if (!strA0q.equals("fundraiser_name")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "fundraiserName");
                                    break;
                                }
                            case -1322045823:
                                if (strA0q.equals("percent_of_goal")) {
                                    dA12 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case -761937713:
                                if (strA0q.equals("fundraiser_id")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "fundraiserId");
                                    break;
                                }
                                break;
                            case 193076726:
                                if (strA0q.equals("donor_count")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 781160447:
                                if (strA0q.equals("progress_text")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 947088199:
                                if (strA0q.equals("beneficiary_profile_pic_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1523404155:
                                if (strA0q.equals("creation_source")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "creationSource");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationFundraiserReshareInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationFundraiserReshareInfo inspirationFundraiserReshareInfo = new InspirationFundraiserReshareInfo();
            inspirationFundraiserReshareInfo.A02 = strA04;
            C2N6.A07(strA043, "creationSource");
            inspirationFundraiserReshareInfo.A03 = strA043;
            inspirationFundraiserReshareInfo.A01 = iA1y;
            C2N6.A07(strA044, "fundraiserId");
            inspirationFundraiserReshareInfo.A04 = strA044;
            C2N6.A07(strA045, "fundraiserName");
            inspirationFundraiserReshareInfo.A05 = strA045;
            inspirationFundraiserReshareInfo.A00 = dA12;
            inspirationFundraiserReshareInfo.A06 = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationFundraiserReshareInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationFundraiserReshareInfo inspirationFundraiserReshareInfo = (InspirationFundraiserReshareInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "beneficiary_profile_pic_uri", inspirationFundraiserReshareInfo.A02);
            AbstractC39481nm.A0E(c4mk, "creation_source", inspirationFundraiserReshareInfo.A03);
            int i = inspirationFundraiserReshareInfo.A01;
            c4mk.A16("donor_count");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "fundraiser_id", inspirationFundraiserReshareInfo.A04);
            AbstractC39481nm.A0E(c4mk, "fundraiser_name", inspirationFundraiserReshareInfo.A05);
            double d = inspirationFundraiserReshareInfo.A00;
            c4mk.A16("percent_of_goal");
            c4mk.A0o(d);
            AbstractC39481nm.A0E(c4mk, "progress_text", inspirationFundraiserReshareInfo.A06);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationFundraiserReshareInfo) {
                InspirationFundraiserReshareInfo inspirationFundraiserReshareInfo = (InspirationFundraiserReshareInfo) obj;
                if (!C24750yX.areEqual(this.A02, inspirationFundraiserReshareInfo.A02) || !C24750yX.areEqual(this.A03, inspirationFundraiserReshareInfo.A03) || this.A01 != inspirationFundraiserReshareInfo.A01 || !C24750yX.areEqual(this.A04, inspirationFundraiserReshareInfo.A04) || !C24750yX.areEqual(this.A05, inspirationFundraiserReshareInfo.A05) || this.A00 != inspirationFundraiserReshareInfo.A00 || !C24750yX.areEqual(this.A06, inspirationFundraiserReshareInfo.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A00(this.A00, C2N6.A04(this.A05, C2N6.A04(this.A04, (C2N6.A04(this.A03, C2N6.A03(this.A02)) * 31) + this.A01))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeDouble(this.A00);
        String str = this.A06;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
