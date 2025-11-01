package com.facebook.media.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MimeType;
import com.facebook.proxygen.TraceFieldType;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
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
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.HVy;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes8.dex */
public final class MediaModel implements Parcelable {
    public static volatile MimeType A0A;
    public static volatile String A0B;
    public static final Parcelable.Creator CREATOR = HVy.A00(15);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public MimeType A05;
    public String A06;
    public String A07;
    public String A08;
    public Set A09;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0022 A[Catch: Exception -> 0x00f1, TryCatch #0 {Exception -> 0x00f1, blocks: (B:3:0x000f, B:5:0x0017, B:6:0x001f, B:7:0x0022, B:11:0x002f, B:13:0x0037, B:14:0x003c, B:16:0x0044, B:17:0x0049, B:19:0x0051, B:20:0x005b, B:22:0x0063, B:23:0x0068, B:25:0x0070, B:26:0x0075, B:28:0x007d, B:29:0x0091, B:31:0x0099, B:32:0x00a1, B:34:0x00a9, B:35:0x00af, B:37:0x00b7, B:8:0x0025), top: B:43:0x000f }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            int iA1y2 = 0;
            String strA04 = null;
            MimeType mimeType = null;
            int iA1y3 = 0;
            long jA16 = 0;
            int iA1y4 = 0;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA042 = "";
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1992012396:
                                if (!strA1q.equals(TraceFieldType.Duration)) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                            case -1439500848:
                                if (strA1q.equals("orientation")) {
                                    iA1y3 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1333500491:
                                if (strA1q.equals("file_path_uri")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "filePathUri");
                                    break;
                                }
                                break;
                            case -1221029593:
                                if (strA1q.equals(Property.ICON_TEXT_FIT_HEIGHT)) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1113676169:
                                if (strA1q.equals("time_added_ms")) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case -196041627:
                                if (strA1q.equals("mime_type")) {
                                    mimeType = (MimeType) AbstractC39481nm.A03(abstractC78133k5, c4mv, MimeType.class);
                                    C2N6.A07(mimeType, "mimeType");
                                    hashSetA0x = AbstractC22362AkN.A13("mimeType", hashSetA0x);
                                    break;
                                }
                                break;
                            case 3355:
                                if (strA1q.equals("id")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "id");
                                    break;
                                }
                                break;
                            case 113126854:
                                if (strA1q.equals(Property.ICON_TEXT_FIT_WIDTH)) {
                                    iA1y4 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1939875509:
                                if (strA1q.equals("media_type")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "mediaType");
                                    hashSetA0x = AbstractC22362AkN.A13("mediaType", hashSetA0x);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            MediaModel mediaModel = new MediaModel();
            mediaModel.A00 = iA1y;
            C2N6.A07(strA042, "filePathUri");
            mediaModel.A06 = strA042;
            mediaModel.A01 = iA1y2;
            C2N6.A07(strA043, "id");
            mediaModel.A07 = strA043;
            mediaModel.A08 = strA04;
            mediaModel.A05 = mimeType;
            mediaModel.A02 = iA1y3;
            mediaModel.A04 = jA16;
            mediaModel.A03 = iA1y4;
            mediaModel.A09 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return mediaModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaModel mediaModel = (MediaModel) obj;
            c4mk.A0m();
            int i = mediaModel.A00;
            c4mk.A16(TraceFieldType.Duration);
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "file_path_uri", mediaModel.A06);
            int i2 = mediaModel.A01;
            c4mk.A16(Property.ICON_TEXT_FIT_HEIGHT);
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, "id", mediaModel.A07);
            AbstractC39481nm.A0E(c4mk, "media_type", mediaModel.A01());
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaModel.A00(), "mime_type");
            int i3 = mediaModel.A02;
            c4mk.A16("orientation");
            c4mk.A0q(i3);
            long j = mediaModel.A04;
            c4mk.A16("time_added_ms");
            c4mk.A0u(j);
            int i4 = mediaModel.A03;
            c4mk.A16(Property.ICON_TEXT_FIT_WIDTH);
            c4mk.A0q(i4);
            c4mk.A0j();
        }
    }

    public MimeType A00() {
        if (this.A09.contains("mimeType")) {
            return this.A05;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = MimeType.A02;
                }
            }
        }
        return A0A;
    }

    public String A01() {
        if (this.A09.contains("mediaType")) {
            return this.A08;
        }
        if (A0B == null) {
            synchronized (this) {
                if (A0B == null) {
                    A0B = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                }
            }
        }
        return A0B;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaModel) {
                MediaModel mediaModel = (MediaModel) obj;
                if (this.A00 != mediaModel.A00 || !C24750yX.areEqual(this.A06, mediaModel.A06) || this.A01 != mediaModel.A01 || !C24750yX.areEqual(this.A07, mediaModel.A07) || !C24750yX.areEqual(A01(), mediaModel.A01()) || !C24750yX.areEqual(A00(), mediaModel.A00()) || this.A02 != mediaModel.A02 || this.A04 != mediaModel.A04 || this.A03 != mediaModel.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A01((C2N6.A04(A00(), C2N6.A04(A01(), C2N6.A04(this.A07, (C2N6.A04(this.A06, this.A00 + 31) * 31) + this.A01))) * 31) + this.A02, this.A04) * 31) + this.A03;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeString(this.A06);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A07);
        C18P.A10(parcel, this.A08);
        MimeType mimeType = this.A05;
        if (mimeType == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mimeType.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A02);
        parcel.writeLong(this.A04);
        parcel.writeInt(this.A03);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A09);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
