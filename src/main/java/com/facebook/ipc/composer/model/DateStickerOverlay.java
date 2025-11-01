package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.tigon.tigonhuc.HucClient;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class DateStickerOverlay implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(17);
    public double A00;
    public double A01;
    public double A02;
    public double A03;
    public double A04;
    public Integer A05;
    public String A06;
    public String A07;
    public String A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0027 A[Catch: Exception -> 0x00f2, TryCatch #0 {Exception -> 0x00f2, blocks: (B:3:0x0012, B:5:0x001c, B:6:0x0024, B:7:0x0027, B:11:0x0034, B:13:0x003c, B:14:0x0046, B:16:0x004f, B:17:0x0054, B:19:0x005c, B:20:0x0063, B:22:0x006c, B:23:0x0078, B:25:0x0081, B:26:0x0086, B:28:0x008f, B:29:0x0094, B:31:0x009c, B:32:0x00a1, B:34:0x00a9, B:35:0x00b4, B:37:0x00bc, B:8:0x002a), top: B:43:0x0012 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            double dA12 = 0.0d;
            double dA122 = 0.0d;
            double dA123 = 0.0d;
            double dA124 = 0.0d;
            double dA125 = 0.0d;
            String strA0z = "";
            String strA04 = "";
            String strA042 = "";
            Integer numA10 = AbstractC93734aB.A10();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1221029593:
                                if (!strA0q.equals(Property.ICON_TEXT_FIT_HEIGHT)) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    dA12 = abstractC78133k5.A12();
                                    break;
                                }
                            case -669163027:
                                if (strA0q.equals("date_sticker_type")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "dateStickerType");
                                    break;
                                }
                                break;
                            case -40300674:
                                if (strA0q.equals("rotation")) {
                                    dA122 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                                if (strA0q.equals("x")) {
                                    dA124 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case 121:
                                if (strA0q.equals("y")) {
                                    dA125 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case 55126294:
                                if (strA0q.equals("timestamp")) {
                                    numA10 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    C2N6.A07(numA10, "timestamp");
                                    break;
                                }
                                break;
                            case 94842723:
                                if (strA0q.equals("color")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "color");
                                    break;
                                }
                                break;
                            case 113126854:
                                if (strA0q.equals(Property.ICON_TEXT_FIT_WIDTH)) {
                                    dA123 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case 1346899394:
                                if (strA0q.equals("date_string")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "dateString");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, DateStickerOverlay.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            DateStickerOverlay dateStickerOverlay = new DateStickerOverlay();
            C2N6.A07(strA0z, "color");
            dateStickerOverlay.A06 = strA0z;
            C2N6.A07(strA04, "dateStickerType");
            dateStickerOverlay.A07 = strA04;
            C2N6.A07(strA042, "dateString");
            dateStickerOverlay.A08 = strA042;
            dateStickerOverlay.A00 = dA12;
            dateStickerOverlay.A01 = dA122;
            C2N6.A07(numA10, "timestamp");
            dateStickerOverlay.A05 = numA10;
            dateStickerOverlay.A02 = dA123;
            dateStickerOverlay.A03 = dA124;
            dateStickerOverlay.A04 = dA125;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return dateStickerOverlay;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            DateStickerOverlay dateStickerOverlay = (DateStickerOverlay) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "color", dateStickerOverlay.A06);
            AbstractC39481nm.A0E(c4mk, "date_sticker_type", dateStickerOverlay.A07);
            AbstractC39481nm.A0E(c4mk, "date_string", dateStickerOverlay.A08);
            double d = dateStickerOverlay.A00;
            c4mk.A16(Property.ICON_TEXT_FIT_HEIGHT);
            c4mk.A0o(d);
            double d2 = dateStickerOverlay.A01;
            c4mk.A16("rotation");
            c4mk.A0o(d2);
            AbstractC39481nm.A0C(c4mk, dateStickerOverlay.A05, "timestamp");
            double d3 = dateStickerOverlay.A02;
            c4mk.A16(Property.ICON_TEXT_FIT_WIDTH);
            c4mk.A0o(d3);
            double d4 = dateStickerOverlay.A03;
            c4mk.A16("x");
            c4mk.A0o(d4);
            double d5 = dateStickerOverlay.A04;
            c4mk.A16("y");
            c4mk.A0o(d5);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DateStickerOverlay) {
                DateStickerOverlay dateStickerOverlay = (DateStickerOverlay) obj;
                if (!C24750yX.areEqual(this.A06, dateStickerOverlay.A06) || !C24750yX.areEqual(this.A07, dateStickerOverlay.A07) || !C24750yX.areEqual(this.A08, dateStickerOverlay.A08) || this.A00 != dateStickerOverlay.A00 || this.A01 != dateStickerOverlay.A01 || !C24750yX.areEqual(this.A05, dateStickerOverlay.A05) || this.A02 != dateStickerOverlay.A02 || this.A03 != dateStickerOverlay.A03 || this.A04 != dateStickerOverlay.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A00(this.A04, C2N6.A00(this.A03, C2N6.A00(this.A02, C2N6.A04(this.A05, C2N6.A00(this.A01, C2N6.A00(this.A00, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A03(this.A06)))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        parcel.writeDouble(this.A00);
        parcel.writeDouble(this.A01);
        AbstractC44814L6t.A16(parcel, this.A05);
        parcel.writeDouble(this.A02);
        parcel.writeDouble(this.A03);
        parcel.writeDouble(this.A04);
    }
}
