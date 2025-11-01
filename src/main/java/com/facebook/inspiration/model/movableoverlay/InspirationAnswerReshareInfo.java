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
public final class InspirationAnswerReshareInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(21);
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0037, B:16:0x003f, B:17:0x0044, B:19:0x004c, B:20:0x0051, B:22:0x0059, B:23:0x005e, B:25:0x0066, B:8:0x001c), top: B:31:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            int iA1y2 = 0;
            String strA04 = "";
            String strA0z = "";
            String strA0z2 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1165870106:
                                if (!strA0q.equals("question")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA0z = ECH.A0z(abstractC78133k5, "question");
                                    break;
                                }
                            case -340323263:
                                if (strA0q.equals("response")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "response");
                                    break;
                                }
                                break;
                            case -115735539:
                                if (strA0q.equals("media_background_color")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -61047733:
                                if (strA0q.equals("question_background_color")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1693528380:
                                if (strA0q.equals("answer_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "answerId");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationAnswerReshareInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationAnswerReshareInfo inspirationAnswerReshareInfo = new InspirationAnswerReshareInfo();
            C2N6.A07(strA04, "answerId");
            inspirationAnswerReshareInfo.A02 = strA04;
            inspirationAnswerReshareInfo.A00 = iA1y;
            C2N6.A07(strA0z, "question");
            inspirationAnswerReshareInfo.A03 = strA0z;
            inspirationAnswerReshareInfo.A01 = iA1y2;
            C2N6.A07(strA0z2, "response");
            inspirationAnswerReshareInfo.A04 = strA0z2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationAnswerReshareInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationAnswerReshareInfo inspirationAnswerReshareInfo = (InspirationAnswerReshareInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "answer_id", inspirationAnswerReshareInfo.A02);
            int i = inspirationAnswerReshareInfo.A00;
            c4mk.A16("media_background_color");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "question", inspirationAnswerReshareInfo.A03);
            int i2 = inspirationAnswerReshareInfo.A01;
            c4mk.A16("question_background_color");
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, "response", inspirationAnswerReshareInfo.A04);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationAnswerReshareInfo) {
                InspirationAnswerReshareInfo inspirationAnswerReshareInfo = (InspirationAnswerReshareInfo) obj;
                if (!C24750yX.areEqual(this.A02, inspirationAnswerReshareInfo.A02) || this.A00 != inspirationAnswerReshareInfo.A00 || !C24750yX.areEqual(this.A03, inspirationAnswerReshareInfo.A03) || this.A01 != inspirationAnswerReshareInfo.A01 || !C24750yX.areEqual(this.A04, inspirationAnswerReshareInfo.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, (C2N6.A04(this.A03, (C2N6.A03(this.A02) * 31) + this.A00) * 31) + this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A04);
    }
}
