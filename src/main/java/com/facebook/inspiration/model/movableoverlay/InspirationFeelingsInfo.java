package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationFeelingsInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(31);
    public float A00;
    public float A01;
    public ImmutableList A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001f A[Catch: Exception -> 0x00bf, TryCatch #0 {Exception -> 0x00bf, blocks: (B:3:0x000c, B:5:0x0014, B:6:0x001c, B:7:0x001f, B:11:0x002c, B:13:0x0034, B:14:0x003e, B:16:0x0047, B:17:0x0052, B:19:0x005a, B:20:0x0064, B:22:0x006c, B:23:0x0076, B:25:0x007e, B:26:0x0088, B:28:0x0091, B:29:0x009c, B:31:0x00a4, B:32:0x00aa, B:34:0x00b3, B:8:0x0022), top: B:40:0x000c }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            float fA1e = 0.0f;
            float fA1e2 = 0.0f;
            ImmutableList immutableListM410of = ImmutableList.m410of();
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
                            case -1958022062:
                                if (!strA0q.equals("width_ratio")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    fA1e2 = abstractC78133k5.A1e();
                                    break;
                                }
                            case -1939109133:
                                if (strA0q.equals("height_ratio")) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -1902891955:
                                if (strA0q.equals("verb_text")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "verbText");
                                    break;
                                }
                                break;
                            case -1489595877:
                                if (strA0q.equals("object_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "objectId");
                                    break;
                                }
                                break;
                            case -1277195731:
                                if (strA0q.equals("object_text")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "objectText");
                                    break;
                                }
                                break;
                            case 979106935:
                                if (strA0q.equals("bubble_positions")) {
                                    immutableListM410of = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of, "bubblePositions");
                                    break;
                                }
                                break;
                            case 1404348147:
                                if (strA0q.equals("taggable_activity_id")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "taggableActivityId");
                                    break;
                                }
                                break;
                            case 1638774433:
                                if (strA0q.equals("icon_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "iconId");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationFeelingsInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationFeelingsInfo(immutableListM410of, strA04, strA042, strA043, strA044, strA045, fA1e, fA1e2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationFeelingsInfo inspirationFeelingsInfo = (InspirationFeelingsInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "bubble_positions", inspirationFeelingsInfo.A02);
            float f = inspirationFeelingsInfo.A00;
            c4mk.A16("height_ratio");
            c4mk.A0p(f);
            AbstractC39481nm.A0E(c4mk, "icon_id", inspirationFeelingsInfo.A03);
            AbstractC39481nm.A0E(c4mk, "object_id", inspirationFeelingsInfo.A04);
            AbstractC39481nm.A0E(c4mk, "object_text", inspirationFeelingsInfo.A05);
            AbstractC39481nm.A0E(c4mk, "taggable_activity_id", inspirationFeelingsInfo.A06);
            AbstractC39481nm.A0E(c4mk, "verb_text", inspirationFeelingsInfo.A07);
            AbstractC44814L6t.A1M(c4mk, "width_ratio", inspirationFeelingsInfo.A01);
        }
    }

    public InspirationFeelingsInfo(ImmutableList immutableList, String str, String str2, String str3, String str4, String str5, float f, float f2) {
        C2N6.A07(immutableList, "bubblePositions");
        this.A02 = immutableList;
        this.A00 = f;
        C2N6.A07(str, "iconId");
        this.A03 = str;
        C2N6.A07(str2, "objectId");
        this.A04 = str2;
        C2N6.A07(str3, "objectText");
        this.A05 = str3;
        C2N6.A07(str4, "taggableActivityId");
        this.A06 = str4;
        C2N6.A07(str5, "verbText");
        this.A07 = str5;
        this.A01 = f2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationFeelingsInfo) {
                InspirationFeelingsInfo inspirationFeelingsInfo = (InspirationFeelingsInfo) obj;
                if (!C24750yX.areEqual(this.A02, inspirationFeelingsInfo.A02) || this.A00 != inspirationFeelingsInfo.A00 || !C24750yX.areEqual(this.A03, inspirationFeelingsInfo.A03) || !C24750yX.areEqual(this.A04, inspirationFeelingsInfo.A04) || !C24750yX.areEqual(this.A05, inspirationFeelingsInfo.A05) || !C24750yX.areEqual(this.A06, inspirationFeelingsInfo.A06) || !C24750yX.areEqual(this.A07, inspirationFeelingsInfo.A07) || this.A01 != inspirationFeelingsInfo.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, AbstractC36440HSv.A05(C2N6.A03(this.A02), this.A00)))))), this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        parcel.writeFloat(this.A00);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeFloat(this.A01);
    }
}
