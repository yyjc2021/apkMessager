package com.facebook.audience.model.interfaces;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.L85;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class DirectShareAudience implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(4);
    public FanWallStoryData A00;
    public GroupStoryData A01;
    public MomentsStoryData A02;
    public SharesheetPageStoryData A03;
    public String A04;
    public boolean A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001a A[Catch: Exception -> 0x008f, TryCatch #0 {Exception -> 0x008f, blocks: (B:3:0x0007, B:5:0x000f, B:6:0x0017, B:7:0x001a, B:11:0x0026, B:13:0x002e, B:14:0x0038, B:16:0x0040, B:17:0x0049, B:19:0x0051, B:20:0x0056, B:22:0x005e, B:23:0x0067, B:25:0x006f, B:26:0x0078, B:28:0x0080, B:8:0x001d), top: B:34:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            FanWallStoryData fanWallStoryData = null;
            GroupStoryData groupStoryData = null;
            MomentsStoryData momentsStoryData = null;
            SharesheetPageStoryData sharesheetPageStoryData = null;
            boolean zA1S = false;
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1272961740:
                                if (!strA1q.equals("story_audience_mode")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "storyAudienceMode");
                                    break;
                                }
                            case -575784919:
                                if (strA1q.equals("moments_story")) {
                                    momentsStoryData = (MomentsStoryData) AbstractC39481nm.A03(abstractC78133k5, c4mv, MomentsStoryData.class);
                                    break;
                                }
                                break;
                            case 568640979:
                                if (strA1q.equals("should_post_to_my_story")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1102001973:
                                if (strA1q.equals("group_story")) {
                                    groupStoryData = (GroupStoryData) AbstractC39481nm.A03(abstractC78133k5, c4mv, GroupStoryData.class);
                                    break;
                                }
                                break;
                            case 1629837125:
                                if (strA1q.equals("page_story")) {
                                    sharesheetPageStoryData = (SharesheetPageStoryData) AbstractC39481nm.A03(abstractC78133k5, c4mv, SharesheetPageStoryData.class);
                                    break;
                                }
                                break;
                            case 1980767980:
                                if (strA1q.equals("fan_wall_story")) {
                                    fanWallStoryData = (FanWallStoryData) AbstractC39481nm.A03(abstractC78133k5, c4mv, FanWallStoryData.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, DirectShareAudience.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new DirectShareAudience(fanWallStoryData, groupStoryData, momentsStoryData, sharesheetPageStoryData, strA04, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            DirectShareAudience directShareAudience = (DirectShareAudience) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, directShareAudience.A00, "fan_wall_story");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, directShareAudience.A01, "group_story");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, directShareAudience.A02, "moments_story");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, directShareAudience.A03, "page_story");
            boolean z = directShareAudience.A05;
            c4mk.A16("should_post_to_my_story");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "story_audience_mode", directShareAudience.A04);
            c4mk.A0j();
        }
    }

    public DirectShareAudience(FanWallStoryData fanWallStoryData, GroupStoryData groupStoryData, MomentsStoryData momentsStoryData, SharesheetPageStoryData sharesheetPageStoryData, String str, boolean z) {
        this.A00 = fanWallStoryData;
        this.A01 = groupStoryData;
        this.A02 = momentsStoryData;
        this.A03 = sharesheetPageStoryData;
        this.A05 = z;
        C2N6.A07(str, "storyAudienceMode");
        this.A04 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DirectShareAudience) {
                DirectShareAudience directShareAudience = (DirectShareAudience) obj;
                if (!C24750yX.areEqual(this.A00, directShareAudience.A00) || !C24750yX.areEqual(this.A01, directShareAudience.A01) || !C24750yX.areEqual(this.A02, directShareAudience.A02) || !C24750yX.areEqual(this.A03, directShareAudience.A03) || this.A05 != directShareAudience.A05 || !C24750yX.areEqual(this.A04, directShareAudience.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A02(C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))), this.A05));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DirectShareAudience{fanWallStory=");
        sbA0k.append(this.A00);
        sbA0k.append(", groupStory=");
        sbA0k.append(this.A01);
        sbA0k.append(", momentsStory=");
        sbA0k.append(this.A02);
        sbA0k.append(", pageStory=");
        sbA0k.append(this.A03);
        sbA0k.append(", shouldPostToMyStory=");
        sbA0k.append(this.A05);
        sbA0k.append(", storyAudienceMode=");
        return AbstractC165647oU.A0b(this.A04, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A00, i);
        C18P.A0w(parcel, this.A01, i);
        C18P.A0w(parcel, this.A02, i);
        C18P.A0w(parcel, this.A03, i);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeString(this.A04);
    }
}
