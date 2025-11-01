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
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationFundraiserInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(33);
    public int A00;
    public String A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x005d A[Catch: Exception -> 0x0067, TRY_LEAVE, TryCatch #0 {Exception -> 0x0067, blocks: (B:3:0x0004, B:5:0x000c, B:18:0x0048, B:20:0x0050, B:24:0x005d, B:12:0x0024, B:14:0x002c, B:15:0x0036, B:17:0x003e, B:21:0x0054), top: B:30:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            String strA04 = "";
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -2077552321) {
                            if (iHashCode != -761937713) {
                                if (iHashCode == 1938174114 && strA0q.equals("fundraiser_sticker_version")) {
                                    iA1y = abstractC78133k5.A1y();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("fundraiser_id")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                C2N6.A07(strA04, "fundraiserId");
                            }
                        } else if (strA0q.equals("fundraiser_name")) {
                            strA042 = AbstractC39481nm.A04(abstractC78133k5);
                            C2N6.A07(strA042, "fundraiserName");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationFundraiserInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationFundraiserInfo(strA04, strA042, iA1y);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationFundraiserInfo inspirationFundraiserInfo = (InspirationFundraiserInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "fundraiser_id", inspirationFundraiserInfo.A01);
            AbstractC39481nm.A0E(c4mk, "fundraiser_name", inspirationFundraiserInfo.A02);
            ECK.A1W(c4mk, "fundraiser_sticker_version", inspirationFundraiserInfo.A00);
        }
    }

    public InspirationFundraiserInfo(String str, String str2, int i) {
        C2N6.A07(str, "fundraiserId");
        this.A01 = str;
        C2N6.A07(str2, "fundraiserName");
        this.A02 = str2;
        this.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationFundraiserInfo) {
                InspirationFundraiserInfo inspirationFundraiserInfo = (InspirationFundraiserInfo) obj;
                if (!C24750yX.areEqual(this.A01, inspirationFundraiserInfo.A01) || !C24750yX.areEqual(this.A02, inspirationFundraiserInfo.A02) || this.A00 != inspirationFundraiserInfo.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A02, C2N6.A03(this.A01)) * 31) + this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A00);
    }
}
