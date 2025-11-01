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
public final class InspirationCommunityReshareInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(27);
    public String A00;
    public String A01;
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
        /* JADX WARN: Removed duplicated region for block: B:7:0x001b A[Catch: Exception -> 0x00cf, TryCatch #0 {Exception -> 0x00cf, blocks: (B:3:0x0008, B:5:0x0010, B:6:0x0018, B:7:0x001b, B:11:0x0027, B:13:0x0030, B:14:0x003b, B:16:0x0043, B:17:0x004d, B:19:0x0055, B:20:0x005f, B:22:0x0067, B:23:0x006c, B:25:0x0074, B:26:0x007e, B:28:0x0087, B:29:0x008c, B:31:0x0094, B:8:0x001e), top: B:37:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = "";
            String strA044 = "";
            String strA045 = "";
            String strA046 = "";
            String strA047 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1679569615:
                                if (!strA0q.equals("community_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "communityId");
                                    break;
                                }
                            case -1562235024:
                                if (strA0q.equals("thread_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -877823864:
                                if (strA0q.equals("image_uri")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA046, "imageUri");
                                    break;
                                }
                                break;
                            case -799136893:
                                if (strA0q.equals("entry_point")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 311010966:
                                if (strA0q.equals("community_intro")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "communityIntro");
                                    break;
                                }
                                break;
                            case 841452833:
                                if (strA0q.equals("community_name")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "communityName");
                                    break;
                                }
                                break;
                            case 1930845088:
                                if (strA0q.equals("thread_name")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA047, "threadName");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationCommunityReshareInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationCommunityReshareInfo inspirationCommunityReshareInfo = new InspirationCommunityReshareInfo();
            C2N6.A07(strA043, "communityId");
            inspirationCommunityReshareInfo.A00 = strA043;
            C2N6.A07(strA044, "communityIntro");
            inspirationCommunityReshareInfo.A01 = strA044;
            C2N6.A07(strA045, "communityName");
            inspirationCommunityReshareInfo.A02 = strA045;
            inspirationCommunityReshareInfo.A03 = strA04;
            C2N6.A07(strA046, "imageUri");
            inspirationCommunityReshareInfo.A04 = strA046;
            inspirationCommunityReshareInfo.A05 = strA042;
            C2N6.A07(strA047, "threadName");
            inspirationCommunityReshareInfo.A06 = strA047;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationCommunityReshareInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationCommunityReshareInfo inspirationCommunityReshareInfo = (InspirationCommunityReshareInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "community_id", inspirationCommunityReshareInfo.A00);
            AbstractC39481nm.A0E(c4mk, "community_intro", inspirationCommunityReshareInfo.A01);
            AbstractC39481nm.A0E(c4mk, "community_name", inspirationCommunityReshareInfo.A02);
            AbstractC39481nm.A0E(c4mk, "entry_point", inspirationCommunityReshareInfo.A03);
            AbstractC39481nm.A0E(c4mk, "image_uri", inspirationCommunityReshareInfo.A04);
            AbstractC39481nm.A0E(c4mk, "thread_id", inspirationCommunityReshareInfo.A05);
            AbstractC39481nm.A0E(c4mk, "thread_name", inspirationCommunityReshareInfo.A06);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationCommunityReshareInfo) {
                InspirationCommunityReshareInfo inspirationCommunityReshareInfo = (InspirationCommunityReshareInfo) obj;
                if (!C24750yX.areEqual(this.A00, inspirationCommunityReshareInfo.A00) || !C24750yX.areEqual(this.A01, inspirationCommunityReshareInfo.A01) || !C24750yX.areEqual(this.A02, inspirationCommunityReshareInfo.A02) || !C24750yX.areEqual(this.A03, inspirationCommunityReshareInfo.A03) || !C24750yX.areEqual(this.A04, inspirationCommunityReshareInfo.A04) || !C24750yX.areEqual(this.A05, inspirationCommunityReshareInfo.A05) || !C24750yX.areEqual(this.A06, inspirationCommunityReshareInfo.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        C18P.A10(parcel, this.A03);
        parcel.writeString(this.A04);
        C18P.A10(parcel, this.A05);
        parcel.writeString(this.A06);
    }
}
