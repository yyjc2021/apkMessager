package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.movableoverlay.common.InspirationOverlayPosition;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165597oP;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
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
public final class InspirationOverlayChannelInfo implements Parcelable {
    public static volatile InspirationOverlayPosition A0C;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(43);
    public int A00;
    public InspirationOverlayPosition A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public Set A0B;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0023 A[Catch: Exception -> 0x00f9, TryCatch #0 {Exception -> 0x00f9, blocks: (B:3:0x0010, B:5:0x0018, B:6:0x0020, B:7:0x0023, B:11:0x0030, B:13:0x0039, B:14:0x0044, B:16:0x004c, B:17:0x0051, B:19:0x0059, B:20:0x0063, B:22:0x0069, B:23:0x0076, B:25:0x007e, B:26:0x0083, B:28:0x008c, B:29:0x009a, B:31:0x00a3, B:32:0x00af, B:34:0x00b7, B:35:0x00bd, B:37:0x00c5, B:38:0x00cb, B:40:0x00d3, B:41:0x00de, B:43:0x00e7, B:8:0x0026), top: B:49:0x0010 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            InspirationOverlayPosition inspirationOverlayPositionA0M = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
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
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA047, "threadId");
                                    break;
                                }
                            case -1286083995:
                                if (strA0q.equals("message_text")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -799136893:
                                if (strA0q.equals("entry_point")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "entryPoint");
                                    break;
                                }
                                break;
                            case -561815496:
                                if (AbstractC44813L6s.A1R(strA0q)) {
                                    inspirationOverlayPositionA0M = AbstractC44814L6t.A0M(abstractC78133k5, c4mv);
                                    hashSetA0x = AbstractC44815L6u.A0p(inspirationOverlayPositionA0M, "overlayPosition", hashSetA0x);
                                    break;
                                }
                                break;
                            case -561442520:
                                if (strA0q.equals("message_author_profile_pic_url")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -331023210:
                                if (strA0q.equals("thread_image_url")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA048, AbstractC165597oP.A00(109));
                                    break;
                                }
                                break;
                            case -235130553:
                                if (strA0q.equals("thread_description")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA046, "threadDescription");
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
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "stickerStyle");
                                    break;
                                }
                                break;
                            case 1930845088:
                                if (strA0q.equals("thread_name")) {
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA049, "threadName");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationOverlayChannelInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationOverlayChannelInfo(inspirationOverlayPositionA0M, strA044, strA04, strA042, strA043, strA045, strA046, strA047, strA048, strA049, hashSetA0x, iA1y);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationOverlayChannelInfo inspirationOverlayChannelInfo = (InspirationOverlayChannelInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "entry_point", inspirationOverlayChannelInfo.A02);
            int i = inspirationOverlayChannelInfo.A00;
            c4mk.A16("member_count");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "message_author", inspirationOverlayChannelInfo.A03);
            AbstractC39481nm.A0E(c4mk, "message_author_profile_pic_url", inspirationOverlayChannelInfo.A04);
            AbstractC39481nm.A0E(c4mk, "message_text", inspirationOverlayChannelInfo.A05);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayChannelInfo.A00(), "overlay_position");
            AbstractC39481nm.A0E(c4mk, "sticker_style", inspirationOverlayChannelInfo.A06);
            AbstractC39481nm.A0E(c4mk, "thread_description", inspirationOverlayChannelInfo.A07);
            AbstractC39481nm.A0E(c4mk, "thread_id", inspirationOverlayChannelInfo.A08);
            AbstractC39481nm.A0E(c4mk, "thread_image_url", inspirationOverlayChannelInfo.A09);
            AbstractC39481nm.A0E(c4mk, "thread_name", inspirationOverlayChannelInfo.A0A);
            c4mk.A0j();
        }
    }

    public InspirationOverlayChannelInfo(InspirationOverlayPosition inspirationOverlayPosition, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Set set, int i) {
        C2N6.A07(str, "entryPoint");
        this.A02 = str;
        this.A00 = i;
        this.A03 = str2;
        this.A04 = str3;
        this.A05 = str4;
        this.A01 = inspirationOverlayPosition;
        C2N6.A07(str5, "stickerStyle");
        this.A06 = str5;
        C2N6.A07(str6, "threadDescription");
        this.A07 = str6;
        C2N6.A07(str7, "threadId");
        this.A08 = str7;
        C2N6.A07(str8, AbstractC165597oP.A00(109));
        this.A09 = str8;
        C2N6.A07(str9, "threadName");
        this.A0A = str9;
        this.A0B = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public InspirationOverlayPosition A00() {
        if (AbstractC44813L6s.A1S(this.A0B)) {
            return this.A01;
        }
        if (A0C == null) {
            synchronized (this) {
                if (A0C == null) {
                    A0C = AbstractC44814L6t.A0L();
                }
            }
        }
        return A0C;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationOverlayChannelInfo) {
                InspirationOverlayChannelInfo inspirationOverlayChannelInfo = (InspirationOverlayChannelInfo) obj;
                if (!C24750yX.areEqual(this.A02, inspirationOverlayChannelInfo.A02) || this.A00 != inspirationOverlayChannelInfo.A00 || !C24750yX.areEqual(this.A03, inspirationOverlayChannelInfo.A03) || !C24750yX.areEqual(this.A04, inspirationOverlayChannelInfo.A04) || !C24750yX.areEqual(this.A05, inspirationOverlayChannelInfo.A05) || !C24750yX.areEqual(A00(), inspirationOverlayChannelInfo.A00()) || !C24750yX.areEqual(this.A06, inspirationOverlayChannelInfo.A06) || !C24750yX.areEqual(this.A07, inspirationOverlayChannelInfo.A07) || !C24750yX.areEqual(this.A08, inspirationOverlayChannelInfo.A08) || !C24750yX.areEqual(this.A09, inspirationOverlayChannelInfo.A09) || !C24750yX.areEqual(this.A0A, inspirationOverlayChannelInfo.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(A00(), C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, (C2N6.A03(this.A02) * 31) + this.A00)))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        AbstractC44815L6u.A0y(parcel, this.A01, i);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0A);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0B);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
