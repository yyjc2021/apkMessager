package com.facebook.audience.model.interfaces;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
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
public final class StoryDestinationConfiguration implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(9);
    public FanWallStoryData A00;
    public GroupStoryData A01;
    public MomentsStoryData A02;
    public SharesheetPageStoryData A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001a A[Catch: Exception -> 0x0097, TryCatch #0 {Exception -> 0x0097, blocks: (B:3:0x0007, B:5:0x000f, B:6:0x0017, B:7:0x001a, B:11:0x0026, B:13:0x002e, B:14:0x0037, B:16:0x003f, B:17:0x0044, B:19:0x004c, B:20:0x0055, B:22:0x005d, B:23:0x0062, B:25:0x006a, B:26:0x0073, B:28:0x007b, B:29:0x0080, B:31:0x0088, B:8:0x001d), top: B:37:0x0007 }] */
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
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -575784919:
                                if (!strA1q.equals("moments_story")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    momentsStoryData = (MomentsStoryData) AbstractC39481nm.A03(abstractC78133k5, c4mv, MomentsStoryData.class);
                                    break;
                                }
                            case 720092649:
                                if (strA1q.equals("should_deselect_birthday_story")) {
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
                            case 1115794008:
                                if (strA1q.equals("should_deselect_my_story")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1629837125:
                                if (strA1q.equals("page_story")) {
                                    sharesheetPageStoryData = (SharesheetPageStoryData) AbstractC39481nm.A03(abstractC78133k5, c4mv, SharesheetPageStoryData.class);
                                    break;
                                }
                                break;
                            case 1889348936:
                                if (strA1q.equals("should_deselect_send_to_page_story")) {
                                    zA1S3 = abstractC78133k5.A1S();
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
                    AbstractC53796QbS.A01(abstractC78133k5, StoryDestinationConfiguration.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new StoryDestinationConfiguration(fanWallStoryData, groupStoryData, momentsStoryData, sharesheetPageStoryData, zA1S, zA1S2, zA1S3);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            StoryDestinationConfiguration storyDestinationConfiguration = (StoryDestinationConfiguration) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, storyDestinationConfiguration.A00, "fan_wall_story");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, storyDestinationConfiguration.A01, "group_story");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, storyDestinationConfiguration.A02, "moments_story");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, storyDestinationConfiguration.A03, "page_story");
            boolean z = storyDestinationConfiguration.A04;
            c4mk.A16("should_deselect_birthday_story");
            c4mk.A1D(z);
            boolean z2 = storyDestinationConfiguration.A05;
            c4mk.A16("should_deselect_my_story");
            c4mk.A1D(z2);
            boolean z3 = storyDestinationConfiguration.A06;
            c4mk.A16("should_deselect_send_to_page_story");
            c4mk.A1D(z3);
            c4mk.A0j();
        }
    }

    public StoryDestinationConfiguration(FanWallStoryData fanWallStoryData, GroupStoryData groupStoryData, MomentsStoryData momentsStoryData, SharesheetPageStoryData sharesheetPageStoryData, boolean z, boolean z2, boolean z3) {
        this.A00 = fanWallStoryData;
        this.A01 = groupStoryData;
        this.A02 = momentsStoryData;
        this.A03 = sharesheetPageStoryData;
        this.A04 = z;
        this.A05 = z2;
        this.A06 = z3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StoryDestinationConfiguration) {
                StoryDestinationConfiguration storyDestinationConfiguration = (StoryDestinationConfiguration) obj;
                if (!C24750yX.areEqual(this.A00, storyDestinationConfiguration.A00) || !C24750yX.areEqual(this.A01, storyDestinationConfiguration.A01) || !C24750yX.areEqual(this.A02, storyDestinationConfiguration.A02) || !C24750yX.areEqual(this.A03, storyDestinationConfiguration.A03) || this.A04 != storyDestinationConfiguration.A04 || this.A05 != storyDestinationConfiguration.A05 || this.A06 != storyDestinationConfiguration.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))), this.A04), this.A05), this.A06);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A00, i);
        C18P.A0w(parcel, this.A01, i);
        C18P.A0w(parcel, this.A02, i);
        C18P.A0w(parcel, this.A03, i);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
    }
}
