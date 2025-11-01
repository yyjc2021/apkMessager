package com.facebook.ipc.media.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC165597oP;
import p000X.AbstractC165647oU;
import p000X.AbstractC36434HSp;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53504QKp;
import p000X.C54143QqF;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.PeB;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class OriginalMediaData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(89);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public long A06;
    public PeB A07;
    public PersistableRect A08;
    public String A09;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0018 A[Catch: Exception -> 0x00ce, TryCatch #0 {Exception -> 0x00ce, blocks: (B:53:0x0005, B:55:0x000d, B:56:0x0015, B:57:0x0018, B:61:0x0025, B:63:0x002d, B:64:0x0034, B:66:0x003c, B:67:0x0043, B:69:0x004b, B:70:0x0052, B:72:0x005a, B:73:0x0061, B:75:0x0069, B:76:0x0075, B:78:0x007d, B:79:0x0084, B:81:0x008d, B:82:0x0094, B:84:0x009c, B:85:0x00a4, B:87:0x00ac, B:88:0x00b4, B:90:0x00bc, B:58:0x001b), top: B:96:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53504QKp c53504QKp = new C53504QKp();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1700262115:
                                if (!strA0q.equals("crop_box_percentage")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c53504QKp.A08 = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                            case -1544486294:
                                if (strA0q.equals("post_capture_snapshot_height")) {
                                    c53504QKp.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1439500848:
                                if (strA0q.equals("orientation")) {
                                    c53504QKp.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1221029593:
                                if (strA0q.equals(Property.ICON_TEXT_FIT_HEIGHT)) {
                                    c53504QKp.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -900774058:
                                if (strA0q.equals("media_id")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53504QKp.A09 = strA04;
                                    C2N6.A07(strA04, "mediaId");
                                    break;
                                }
                                break;
                            case -661613907:
                                if (strA0q.equals("rotation_degree")) {
                                    c53504QKp.A04 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 113126854:
                                if (strA0q.equals(Property.ICON_TEXT_FIT_WIDTH)) {
                                    c53504QKp.A05 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 241240099:
                                if (strA0q.equals("post_capture_snapshot_width")) {
                                    c53504QKp.A03 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1407525684:
                                if (strA0q.equals("media_store_id")) {
                                    c53504QKp.A06 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 1939875509:
                                if (strA0q.equals("media_type")) {
                                    c53504QKp.A07 = (PeB) AbstractC39481nm.A03(abstractC78133k5, c4mv, PeB.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, OriginalMediaData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new OriginalMediaData(c53504QKp);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            OriginalMediaData originalMediaData = (OriginalMediaData) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, originalMediaData.A08, "crop_box_percentage");
            int i = originalMediaData.A00;
            c4mk.A16(Property.ICON_TEXT_FIT_HEIGHT);
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "media_id", originalMediaData.A09);
            long j = originalMediaData.A06;
            c4mk.A16("media_store_id");
            c4mk.A0u(j);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, originalMediaData.A07, "media_type");
            int i2 = originalMediaData.A01;
            c4mk.A16("orientation");
            c4mk.A0q(i2);
            int i3 = originalMediaData.A02;
            c4mk.A16("post_capture_snapshot_height");
            c4mk.A0q(i3);
            int i4 = originalMediaData.A03;
            c4mk.A16("post_capture_snapshot_width");
            c4mk.A0q(i4);
            int i5 = originalMediaData.A04;
            c4mk.A16("rotation_degree");
            c4mk.A0q(i5);
            ECK.A1W(c4mk, Property.ICON_TEXT_FIT_WIDTH, originalMediaData.A05);
        }
    }

    public OriginalMediaData(PeB peB, PersistableRect persistableRect, String str, int i, int i2, int i3, int i4, int i5, int i6, long j) {
        this.A08 = persistableRect;
        this.A00 = i;
        C2N6.A07(str, "mediaId");
        this.A09 = str;
        this.A06 = j;
        this.A07 = peB;
        this.A01 = i2;
        this.A02 = i3;
        this.A03 = i4;
        this.A04 = i5;
        this.A05 = i6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public OriginalMediaData(C53504QKp c53504QKp) {
        this.A08 = c53504QKp.A08;
        this.A00 = c53504QKp.A00;
        String str = c53504QKp.A09;
        C2N6.A07(str, "mediaId");
        this.A09 = str;
        this.A06 = c53504QKp.A06;
        this.A07 = c53504QKp.A07;
        this.A01 = c53504QKp.A01;
        this.A02 = c53504QKp.A02;
        this.A03 = c53504QKp.A03;
        this.A04 = c53504QKp.A04;
        this.A05 = c53504QKp.A05;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof OriginalMediaData) {
                OriginalMediaData originalMediaData = (OriginalMediaData) obj;
                if (!C24750yX.areEqual(this.A08, originalMediaData.A08) || this.A00 != originalMediaData.A00 || !C24750yX.areEqual(this.A09, originalMediaData.A09) || this.A06 != originalMediaData.A06 || this.A07 != originalMediaData.A07 || this.A01 != originalMediaData.A01 || this.A02 != originalMediaData.A02 || this.A03 != originalMediaData.A03 || this.A04 != originalMediaData.A04 || this.A05 != originalMediaData.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = C2N6.A01(C2N6.A04(this.A09, (C2N6.A03(this.A08) * 31) + this.A00), this.A06);
        return (((((((((((iA01 * 31) + AbstractC165647oU.A08(this.A07)) * 31) + this.A01) * 31) + this.A02) * 31) + this.A03) * 31) + this.A04) * 31) + this.A05;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OriginalMediaData{cropBoxPercentage=");
        sbA0k.append(this.A08);
        sbA0k.append(", height=");
        sbA0k.append(this.A00);
        sbA0k.append(", mediaId=");
        sbA0k.append(this.A09);
        sbA0k.append(", mediaStoreId=");
        sbA0k.append(this.A06);
        sbA0k.append(AbstractC36434HSp.A00(13));
        sbA0k.append(this.A07);
        sbA0k.append(AbstractC165597oP.A00(29));
        sbA0k.append(this.A01);
        sbA0k.append(", postCaptureSnapshotHeight=");
        sbA0k.append(this.A02);
        sbA0k.append(", postCaptureSnapshotWidth=");
        sbA0k.append(this.A03);
        sbA0k.append(", rotationDegree=");
        sbA0k.append(this.A04);
        sbA0k.append(", width=");
        sbA0k.append(this.A05);
        return C18O.A0n(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC50866Og1.A12(parcel, this.A08, i);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A09);
        parcel.writeLong(this.A06);
        C18P.A0x(parcel, this.A07);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A04);
        parcel.writeInt(this.A05);
    }
}
