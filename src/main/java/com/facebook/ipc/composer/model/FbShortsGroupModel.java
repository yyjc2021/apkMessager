package com.facebook.ipc.composer.model;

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
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class FbShortsGroupModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(23);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[Catch: Exception -> 0x00ee, TryCatch #0 {Exception -> 0x00ee, blocks: (B:3:0x000a, B:5:0x0012, B:6:0x001a, B:7:0x001d, B:11:0x002a, B:13:0x0032, B:14:0x0037, B:16:0x003f, B:17:0x0049, B:19:0x0051, B:20:0x0056, B:22:0x005e, B:23:0x0068, B:25:0x0070, B:26:0x007a, B:28:0x0082, B:29:0x0087, B:31:0x008f, B:32:0x0099, B:34:0x00a1, B:35:0x00a7, B:37:0x00af, B:8:0x0020), top: B:43:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            String strA04 = "";
            String strA042 = "";
            String strA043 = "";
            String strA044 = "";
            String strA045 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1979623044:
                                if (!strA0q.equals("reel_privacy_title")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "reelPrivacyTitle");
                                    break;
                                }
                            case -1403587541:
                                if (strA0q.equals("if_viewer_can_enable_remix_for_group_reels")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1096174395:
                                if (strA0q.equals("reel_privacy_icon_id")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "reelPrivacyIconId");
                                    break;
                                }
                                break;
                            case -640516592:
                                if (strA0q.equals("if_viewer_can_create_reels")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -33697760:
                                if (strA0q.equals("reel_privacy_description")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "reelPrivacyDescription");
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
                            case 650637879:
                                if (strA0q.equals("if_viewer_can_post_with_approval")) {
                                    zA1S3 = abstractC78133k5.A1S();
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
                            case 1496211807:
                                if (strA0q.equals("if_viewer_can_post_without_approval")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, FbShortsGroupModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            FbShortsGroupModel fbShortsGroupModel = new FbShortsGroupModel();
            C2N6.A07(strA04, "groupId");
            fbShortsGroupModel.A00 = strA04;
            C2N6.A07(strA042, "groupName");
            fbShortsGroupModel.A01 = strA042;
            fbShortsGroupModel.A05 = zA1S;
            fbShortsGroupModel.A06 = zA1S2;
            fbShortsGroupModel.A07 = zA1S3;
            fbShortsGroupModel.A08 = zA1S4;
            C2N6.A07(strA043, "reelPrivacyDescription");
            fbShortsGroupModel.A02 = strA043;
            C2N6.A07(strA044, "reelPrivacyIconId");
            fbShortsGroupModel.A03 = strA044;
            C2N6.A07(strA045, "reelPrivacyTitle");
            fbShortsGroupModel.A04 = strA045;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return fbShortsGroupModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            FbShortsGroupModel fbShortsGroupModel = (FbShortsGroupModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "group_id", fbShortsGroupModel.A00);
            AbstractC39481nm.A0E(c4mk, "group_name", fbShortsGroupModel.A01);
            boolean z = fbShortsGroupModel.A05;
            c4mk.A16("if_viewer_can_create_reels");
            c4mk.A1D(z);
            boolean z2 = fbShortsGroupModel.A06;
            c4mk.A16("if_viewer_can_enable_remix_for_group_reels");
            c4mk.A1D(z2);
            boolean z3 = fbShortsGroupModel.A07;
            c4mk.A16("if_viewer_can_post_with_approval");
            c4mk.A1D(z3);
            boolean z4 = fbShortsGroupModel.A08;
            c4mk.A16("if_viewer_can_post_without_approval");
            c4mk.A1D(z4);
            AbstractC39481nm.A0E(c4mk, "reel_privacy_description", fbShortsGroupModel.A02);
            AbstractC39481nm.A0E(c4mk, "reel_privacy_icon_id", fbShortsGroupModel.A03);
            AbstractC39481nm.A0E(c4mk, "reel_privacy_title", fbShortsGroupModel.A04);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FbShortsGroupModel) {
                FbShortsGroupModel fbShortsGroupModel = (FbShortsGroupModel) obj;
                if (!C24750yX.areEqual(this.A00, fbShortsGroupModel.A00) || !C24750yX.areEqual(this.A01, fbShortsGroupModel.A01) || this.A05 != fbShortsGroupModel.A05 || this.A06 != fbShortsGroupModel.A06 || this.A07 != fbShortsGroupModel.A07 || this.A08 != fbShortsGroupModel.A08 || !C24750yX.areEqual(this.A02, fbShortsGroupModel.A02) || !C24750yX.areEqual(this.A03, fbShortsGroupModel.A03) || !C24750yX.areEqual(this.A04, fbShortsGroupModel.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A01, C2N6.A03(this.A00)), this.A05), this.A06), this.A07), this.A08))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
    }
}
