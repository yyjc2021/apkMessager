package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass000;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.EnumC52224Pgn;
import p000X.Pj8;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationChannelMessageReshareInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(24);
    public int A00;
    public EnumC52224Pgn A01;
    public Pj8 A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:60:0x001f A[Catch: Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:56:0x000c, B:58:0x0014, B:59:0x001c, B:60:0x001f, B:64:0x002c, B:66:0x0034, B:67:0x0039, B:69:0x0041, B:70:0x0046, B:72:0x004e, B:73:0x0058, B:75:0x0060, B:76:0x006a, B:78:0x0072, B:79:0x0077, B:81:0x007f, B:82:0x0088, B:84:0x0090, B:85:0x009a, B:87:0x00a6, B:88:0x00b0, B:90:0x00b8, B:91:0x00be, B:93:0x00c7, B:94:0x00d3, B:96:0x00db, B:61:0x0022), top: B:102:0x000c }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Pj8 pj8 = null;
            int iA1y = 0;
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            EnumC52224Pgn enumC52224Pgn = null;
            String strA044 = "";
            String strA045 = "";
            String strA046 = "";
            String strA047 = "";
            String strA048 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1690722221:
                                if (!strA0q.equals("message_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA047, "messageId");
                                    break;
                                }
                            case -1562235024:
                                if (strA0q.equals("thread_id")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA048, "threadId");
                                    break;
                                }
                                break;
                            case -1286083995:
                                if (strA0q.equals("message_text")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1286065038:
                                if (strA0q.equals(AnonymousClass000.A00(48))) {
                                    enumC52224Pgn = (EnumC52224Pgn) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52224Pgn.class);
                                    break;
                                }
                                break;
                            case -1221605300:
                                if (strA0q.equals("channel_image_uri")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "channelImageUri");
                                    break;
                                }
                                break;
                            case -799136893:
                                if (strA0q.equals("entry_point")) {
                                    pj8 = (Pj8) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pj8.class);
                                    break;
                                }
                                break;
                            case -732277168:
                                if (strA0q.equals("message_image_uri")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -561442520:
                                if (strA0q.equals("message_author_profile_pic_url")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA046, "messageAuthorProfilePicUrl");
                                    break;
                                }
                                break;
                            case -81305529:
                                if (strA0q.equals("channel_name")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "channelName");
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
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationChannelMessageReshareInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationChannelMessageReshareInfo inspirationChannelMessageReshareInfo = new InspirationChannelMessageReshareInfo();
            C2N6.A07(strA044, "channelImageUri");
            inspirationChannelMessageReshareInfo.A03 = strA044;
            C2N6.A07(strA045, "channelName");
            inspirationChannelMessageReshareInfo.A04 = strA045;
            inspirationChannelMessageReshareInfo.A02 = pj8;
            inspirationChannelMessageReshareInfo.A00 = iA1y;
            inspirationChannelMessageReshareInfo.A05 = strA04;
            C2N6.A07(strA046, "messageAuthorProfilePicUrl");
            inspirationChannelMessageReshareInfo.A06 = strA046;
            C2N6.A07(strA047, "messageId");
            inspirationChannelMessageReshareInfo.A07 = strA047;
            inspirationChannelMessageReshareInfo.A08 = strA042;
            inspirationChannelMessageReshareInfo.A09 = strA043;
            inspirationChannelMessageReshareInfo.A01 = enumC52224Pgn;
            C2N6.A07(strA048, "threadId");
            inspirationChannelMessageReshareInfo.A0A = strA048;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationChannelMessageReshareInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationChannelMessageReshareInfo inspirationChannelMessageReshareInfo = (InspirationChannelMessageReshareInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "channel_image_uri", inspirationChannelMessageReshareInfo.A03);
            AbstractC39481nm.A0E(c4mk, "channel_name", inspirationChannelMessageReshareInfo.A04);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationChannelMessageReshareInfo.A02, "entry_point");
            int i = inspirationChannelMessageReshareInfo.A00;
            c4mk.A16("member_count");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "message_author", inspirationChannelMessageReshareInfo.A05);
            AbstractC39481nm.A0E(c4mk, "message_author_profile_pic_url", inspirationChannelMessageReshareInfo.A06);
            AbstractC39481nm.A0E(c4mk, "message_id", inspirationChannelMessageReshareInfo.A07);
            AbstractC39481nm.A0E(c4mk, "message_image_uri", inspirationChannelMessageReshareInfo.A08);
            AbstractC39481nm.A0E(c4mk, "message_text", inspirationChannelMessageReshareInfo.A09);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationChannelMessageReshareInfo.A01, AnonymousClass000.A00(48));
            AbstractC39481nm.A0E(c4mk, "thread_id", inspirationChannelMessageReshareInfo.A0A);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationChannelMessageReshareInfo) {
                InspirationChannelMessageReshareInfo inspirationChannelMessageReshareInfo = (InspirationChannelMessageReshareInfo) obj;
                if (!C24750yX.areEqual(this.A03, inspirationChannelMessageReshareInfo.A03) || !C24750yX.areEqual(this.A04, inspirationChannelMessageReshareInfo.A04) || this.A02 != inspirationChannelMessageReshareInfo.A02 || this.A00 != inspirationChannelMessageReshareInfo.A00 || !C24750yX.areEqual(this.A05, inspirationChannelMessageReshareInfo.A05) || !C24750yX.areEqual(this.A06, inspirationChannelMessageReshareInfo.A06) || !C24750yX.areEqual(this.A07, inspirationChannelMessageReshareInfo.A07) || !C24750yX.areEqual(this.A08, inspirationChannelMessageReshareInfo.A08) || !C24750yX.areEqual(this.A09, inspirationChannelMessageReshareInfo.A09) || this.A01 != inspirationChannelMessageReshareInfo.A01 || !C24750yX.areEqual(this.A0A, inspirationChannelMessageReshareInfo.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0A, (C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, (((C2N6.A04(this.A04, C2N6.A03(this.A03)) * 31) + AbstractC165647oU.A08(this.A02)) * 31) + this.A00))))) * 31) + ECJ.A01(this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        C18P.A0x(parcel, this.A02);
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        C18P.A0x(parcel, this.A01);
        parcel.writeString(this.A0A);
    }
}
