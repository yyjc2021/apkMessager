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
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationAIStylesInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(20);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0082, TryCatch #0 {Exception -> 0x0082, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0036, B:16:0x003e, B:17:0x0043, B:19:0x004b, B:20:0x0050, B:22:0x0058, B:8:0x001b), top: B:28:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = "";
            String strA0z = "";
            String strA0z2 = "";
            String strA0z3 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1109722326:
                                if (!strA0q.equals("layout")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA0z = ECH.A0z(abstractC78133k5, "layout");
                                    break;
                                }
                            case -934914674:
                                if (strA0q.equals("recipe")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "recipe");
                                    break;
                                }
                                break;
                            case 109780401:
                                if (strA0q.equals("style")) {
                                    strA0z3 = ECH.A0z(abstractC78133k5, "style");
                                    break;
                                }
                                break;
                            case 2083788458:
                                if (strA0q.equals("campaign_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "campaignId");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationAIStylesInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationAIStylesInfo inspirationAIStylesInfo = new InspirationAIStylesInfo();
            C2N6.A07(strA04, "campaignId");
            inspirationAIStylesInfo.A00 = strA04;
            C2N6.A07(strA0z, "layout");
            inspirationAIStylesInfo.A01 = strA0z;
            C2N6.A07(strA0z2, "recipe");
            inspirationAIStylesInfo.A02 = strA0z2;
            C2N6.A07(strA0z3, "style");
            inspirationAIStylesInfo.A03 = strA0z3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationAIStylesInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationAIStylesInfo inspirationAIStylesInfo = (InspirationAIStylesInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "campaign_id", inspirationAIStylesInfo.A00);
            AbstractC39481nm.A0E(c4mk, "layout", inspirationAIStylesInfo.A01);
            AbstractC39481nm.A0E(c4mk, "recipe", inspirationAIStylesInfo.A02);
            AbstractC39481nm.A0E(c4mk, "style", inspirationAIStylesInfo.A03);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationAIStylesInfo) {
                InspirationAIStylesInfo inspirationAIStylesInfo = (InspirationAIStylesInfo) obj;
                if (!C24750yX.areEqual(this.A00, inspirationAIStylesInfo.A00) || !C24750yX.areEqual(this.A01, inspirationAIStylesInfo.A01) || !C24750yX.areEqual(this.A02, inspirationAIStylesInfo.A02) || !C24750yX.areEqual(this.A03, inspirationAIStylesInfo.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
