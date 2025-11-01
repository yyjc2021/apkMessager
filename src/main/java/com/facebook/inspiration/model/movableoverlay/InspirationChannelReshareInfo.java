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
public final class InspirationChannelReshareInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(25);
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[Catch: Exception -> 0x010c, TryCatch #0 {Exception -> 0x010c, blocks: (B:3:0x000b, B:5:0x0013, B:6:0x001b, B:7:0x001e, B:11:0x002b, B:13:0x0033, B:14:0x003d, B:16:0x0045, B:17:0x004a, B:19:0x0052, B:20:0x0057, B:22:0x005f, B:23:0x0069, B:25:0x0071, B:26:0x0076, B:28:0x007e, B:29:0x0088, B:31:0x0090, B:32:0x009a, B:34:0x00a2, B:35:0x00a8, B:37:0x00b0, B:38:0x00bb, B:40:0x00c4, B:8:0x0021), top: B:46:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = "";
            String strA045 = "";
            String strA046 = "";
            String strA047 = "";
            String strA048 = "";
            String strA049 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1562235024:
                                if (!strA0q.equals("thread_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA049, "threadId");
                                    break;
                                }
                            case -1386024256:
                                if (strA0q.equals("channel_description")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "channelDescription");
                                    break;
                                }
                                break;
                            case -1286083995:
                                if (strA0q.equals("message_text")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1221605300:
                                if (strA0q.equals("channel_image_uri")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "channelImageUri");
                                    break;
                                }
                                break;
                            case -799136893:
                                if (strA0q.equals("entry_point")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA047, "entryPoint");
                                    break;
                                }
                                break;
                            case -561442520:
                                if (strA0q.equals("message_author_profile_pic_url")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -81305529:
                                if (strA0q.equals("channel_name")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA046, "channelName");
                                    break;
                                }
                                break;
                            case -59350230:
                                if (strA0q.equals("member_count")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 494557379:
                                if (strA0q.equals("message_author")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1462626351:
                                if (strA0q.equals("sticker_style")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA048, "stickerStyle");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationChannelReshareInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationChannelReshareInfo inspirationChannelReshareInfo = new InspirationChannelReshareInfo();
            C2N6.A07(strA044, "channelDescription");
            inspirationChannelReshareInfo.A01 = strA044;
            C2N6.A07(strA045, "channelImageUri");
            inspirationChannelReshareInfo.A02 = strA045;
            C2N6.A07(strA046, "channelName");
            inspirationChannelReshareInfo.A03 = strA046;
            C2N6.A07(strA047, "entryPoint");
            inspirationChannelReshareInfo.A04 = strA047;
            inspirationChannelReshareInfo.A00 = iA1y;
            inspirationChannelReshareInfo.A05 = strA04;
            inspirationChannelReshareInfo.A06 = strA042;
            inspirationChannelReshareInfo.A07 = strA043;
            C2N6.A07(strA048, "stickerStyle");
            inspirationChannelReshareInfo.A08 = strA048;
            C2N6.A07(strA049, "threadId");
            inspirationChannelReshareInfo.A09 = strA049;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationChannelReshareInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationChannelReshareInfo inspirationChannelReshareInfo = (InspirationChannelReshareInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "channel_description", inspirationChannelReshareInfo.A01);
            AbstractC39481nm.A0E(c4mk, "channel_image_uri", inspirationChannelReshareInfo.A02);
            AbstractC39481nm.A0E(c4mk, "channel_name", inspirationChannelReshareInfo.A03);
            AbstractC39481nm.A0E(c4mk, "entry_point", inspirationChannelReshareInfo.A04);
            int i = inspirationChannelReshareInfo.A00;
            c4mk.A16("member_count");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "message_author", inspirationChannelReshareInfo.A05);
            AbstractC39481nm.A0E(c4mk, "message_author_profile_pic_url", inspirationChannelReshareInfo.A06);
            AbstractC39481nm.A0E(c4mk, "message_text", inspirationChannelReshareInfo.A07);
            AbstractC39481nm.A0E(c4mk, "sticker_style", inspirationChannelReshareInfo.A08);
            AbstractC39481nm.A0E(c4mk, "thread_id", inspirationChannelReshareInfo.A09);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationChannelReshareInfo) {
                InspirationChannelReshareInfo inspirationChannelReshareInfo = (InspirationChannelReshareInfo) obj;
                if (!C24750yX.areEqual(this.A01, inspirationChannelReshareInfo.A01) || !C24750yX.areEqual(this.A02, inspirationChannelReshareInfo.A02) || !C24750yX.areEqual(this.A03, inspirationChannelReshareInfo.A03) || !C24750yX.areEqual(this.A04, inspirationChannelReshareInfo.A04) || this.A00 != inspirationChannelReshareInfo.A00 || !C24750yX.areEqual(this.A05, inspirationChannelReshareInfo.A05) || !C24750yX.areEqual(this.A06, inspirationChannelReshareInfo.A06) || !C24750yX.areEqual(this.A07, inspirationChannelReshareInfo.A07) || !C24750yX.areEqual(this.A08, inspirationChannelReshareInfo.A08) || !C24750yX.areEqual(this.A09, inspirationChannelReshareInfo.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, (C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01)))) * 31) + this.A00)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
    }
}
