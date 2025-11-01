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
public final class InspirationGroupEntityReshareInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(37);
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
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x0097, TryCatch #0 {Exception -> 0x0097, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0037, B:16:0x003f, B:17:0x0044, B:19:0x004c, B:20:0x0056, B:22:0x005e, B:23:0x0063, B:25:0x006b, B:8:0x001c), top: B:31:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            int iA1y2 = 0;
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case 3617006:
                                if (!strA0q.equals("group_picture_url")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "groupPictureUrl");
                                    break;
                                }
                            case 268850001:
                                if (strA0q.equals("group_privacy_type")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 506361563:
                                if (strA0q.equals("group_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "groupId");
                                    break;
                                }
                                break;
                            case 838573290:
                                if (strA0q.equals("group_member_count")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1282307147:
                                if (strA0q.equals("group_name")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "groupName");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationGroupEntityReshareInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationGroupEntityReshareInfo inspirationGroupEntityReshareInfo = new InspirationGroupEntityReshareInfo();
            C2N6.A07(strA04, "groupId");
            inspirationGroupEntityReshareInfo.A02 = strA04;
            inspirationGroupEntityReshareInfo.A00 = iA1y;
            C2N6.A07(strA042, "groupName");
            inspirationGroupEntityReshareInfo.A03 = strA042;
            C2N6.A07(strA043, "groupPictureUrl");
            inspirationGroupEntityReshareInfo.A04 = strA043;
            inspirationGroupEntityReshareInfo.A01 = iA1y2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationGroupEntityReshareInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationGroupEntityReshareInfo inspirationGroupEntityReshareInfo = (InspirationGroupEntityReshareInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "group_id", inspirationGroupEntityReshareInfo.A02);
            int i = inspirationGroupEntityReshareInfo.A00;
            c4mk.A16("group_member_count");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "group_name", inspirationGroupEntityReshareInfo.A03);
            AbstractC39481nm.A0E(c4mk, "group_picture_url", inspirationGroupEntityReshareInfo.A04);
            ECK.A1W(c4mk, "group_privacy_type", inspirationGroupEntityReshareInfo.A01);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationGroupEntityReshareInfo) {
                InspirationGroupEntityReshareInfo inspirationGroupEntityReshareInfo = (InspirationGroupEntityReshareInfo) obj;
                if (!C24750yX.areEqual(this.A02, inspirationGroupEntityReshareInfo.A02) || this.A00 != inspirationGroupEntityReshareInfo.A00 || !C24750yX.areEqual(this.A03, inspirationGroupEntityReshareInfo.A03) || !C24750yX.areEqual(this.A04, inspirationGroupEntityReshareInfo.A04) || this.A01 != inspirationGroupEntityReshareInfo.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A04, C2N6.A04(this.A03, (C2N6.A03(this.A02) * 31) + this.A00)) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A01);
    }
}
