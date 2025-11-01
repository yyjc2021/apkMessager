package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.tigon.tigonhuc.HucClient;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC165637oT;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50865Og0;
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
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class VideoMediaTextMeta implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(89);
    public Double A00;
    public Double A01;
    public Double A02;
    public Double A03;
    public Double A04;
    public Double A05;
    public Double A06;
    public Double A07;
    public String A08;
    public String A09;
    public String A0A;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[Catch: Exception -> 0x00de, TryCatch #0 {Exception -> 0x00de, blocks: (B:3:0x000b, B:5:0x0013, B:6:0x001b, B:7:0x001e, B:11:0x002b, B:13:0x0033, B:14:0x0038, B:16:0x0040, B:17:0x0045, B:19:0x004d, B:20:0x0052, B:22:0x005a, B:23:0x005f, B:25:0x0068, B:26:0x006d, B:28:0x0076, B:29:0x007b, B:31:0x0083, B:32:0x0088, B:34:0x0090, B:35:0x0095, B:37:0x009d, B:38:0x00a2, B:40:0x00ab, B:41:0x00b1, B:43:0x00b9, B:8:0x0021), top: B:49:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            Double dA0h = null;
            String strA043 = null;
            Double dA0h2 = null;
            Double dA0h3 = null;
            Double dA0h4 = null;
            Double dA0h5 = null;
            Double dA0h6 = null;
            Double dA0h7 = null;
            Double dA0h8 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2128957708:
                                if (!strA0q.equals("start_sec")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    dA0h5 = AbstractC50865Og0.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                            case -1606906131:
                                if (strA0q.equals("end_sec")) {
                                    dA0h = AbstractC50865Og0.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1221029593:
                                if (strA0q.equals(Property.ICON_TEXT_FIT_HEIGHT)) {
                                    dA0h2 = AbstractC50865Og0.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -40300674:
                                if (strA0q.equals("rotation")) {
                                    dA0h3 = AbstractC50865Og0.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                                if (strA0q.equals("x")) {
                                    dA0h7 = AbstractC50865Og0.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 121:
                                if (strA0q.equals("y")) {
                                    dA0h8 = AbstractC50865Og0.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 3148879:
                                if (strA0q.equals("font")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 94842723:
                                if (strA0q.equals("color")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 109250890:
                                if (strA0q.equals("scale")) {
                                    dA0h4 = AbstractC50865Og0.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 113126854:
                                if (strA0q.equals(Property.ICON_TEXT_FIT_WIDTH)) {
                                    dA0h6 = AbstractC50865Og0.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 951530617:
                                if (strA0q.equals("content")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, VideoMediaTextMeta.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            VideoMediaTextMeta videoMediaTextMeta = new VideoMediaTextMeta();
            videoMediaTextMeta.A08 = strA04;
            videoMediaTextMeta.A09 = strA042;
            videoMediaTextMeta.A00 = dA0h;
            videoMediaTextMeta.A0A = strA043;
            videoMediaTextMeta.A01 = dA0h2;
            videoMediaTextMeta.A02 = dA0h3;
            videoMediaTextMeta.A03 = dA0h4;
            videoMediaTextMeta.A04 = dA0h5;
            videoMediaTextMeta.A05 = dA0h6;
            videoMediaTextMeta.A06 = dA0h7;
            videoMediaTextMeta.A07 = dA0h8;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return videoMediaTextMeta;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            VideoMediaTextMeta videoMediaTextMeta = (VideoMediaTextMeta) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "color", videoMediaTextMeta.A08);
            AbstractC39481nm.A0E(c4mk, "content", videoMediaTextMeta.A09);
            AbstractC39481nm.A0A(c4mk, videoMediaTextMeta.A00, "end_sec");
            AbstractC39481nm.A0E(c4mk, "font", videoMediaTextMeta.A0A);
            AbstractC39481nm.A0A(c4mk, videoMediaTextMeta.A01, Property.ICON_TEXT_FIT_HEIGHT);
            AbstractC39481nm.A0A(c4mk, videoMediaTextMeta.A02, "rotation");
            AbstractC39481nm.A0A(c4mk, videoMediaTextMeta.A03, "scale");
            AbstractC39481nm.A0A(c4mk, videoMediaTextMeta.A04, "start_sec");
            AbstractC39481nm.A0A(c4mk, videoMediaTextMeta.A05, Property.ICON_TEXT_FIT_WIDTH);
            AbstractC39481nm.A0A(c4mk, videoMediaTextMeta.A06, "x");
            AbstractC39481nm.A0A(c4mk, videoMediaTextMeta.A07, "y");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoMediaTextMeta) {
                VideoMediaTextMeta videoMediaTextMeta = (VideoMediaTextMeta) obj;
                if (!C24750yX.areEqual(this.A08, videoMediaTextMeta.A08) || !C24750yX.areEqual(this.A09, videoMediaTextMeta.A09) || !C24750yX.areEqual(this.A00, videoMediaTextMeta.A00) || !C24750yX.areEqual(this.A0A, videoMediaTextMeta.A0A) || !C24750yX.areEqual(this.A01, videoMediaTextMeta.A01) || !C24750yX.areEqual(this.A02, videoMediaTextMeta.A02) || !C24750yX.areEqual(this.A03, videoMediaTextMeta.A03) || !C24750yX.areEqual(this.A04, videoMediaTextMeta.A04) || !C24750yX.areEqual(this.A05, videoMediaTextMeta.A05) || !C24750yX.areEqual(this.A06, videoMediaTextMeta.A06) || !C24750yX.areEqual(this.A07, videoMediaTextMeta.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A0A, C2N6.A04(this.A00, C2N6.A04(this.A09, C2N6.A03(this.A08)))))))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoMediaTextMeta{color=");
        sbA0k.append(this.A08);
        sbA0k.append(", content=");
        sbA0k.append(this.A09);
        sbA0k.append(", endSec=");
        sbA0k.append(this.A00);
        sbA0k.append(", font=");
        sbA0k.append(this.A0A);
        sbA0k.append(", height=");
        sbA0k.append(this.A01);
        sbA0k.append(", rotation=");
        sbA0k.append(this.A02);
        sbA0k.append(", scale=");
        sbA0k.append(this.A03);
        sbA0k.append(", startSec=");
        sbA0k.append(this.A04);
        sbA0k.append(", width=");
        sbA0k.append(this.A05);
        sbA0k.append(", x=");
        sbA0k.append(this.A06);
        sbA0k.append(", y=");
        return AbstractC165637oT.A0v(this.A07, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        AbstractC44815L6u.A10(parcel, this.A00);
        C18P.A10(parcel, this.A0A);
        AbstractC44815L6u.A10(parcel, this.A01);
        AbstractC44815L6u.A10(parcel, this.A02);
        AbstractC44815L6u.A10(parcel, this.A03);
        AbstractC44815L6u.A10(parcel, this.A04);
        AbstractC44815L6u.A10(parcel, this.A05);
        AbstractC44815L6u.A10(parcel, this.A06);
        Double d = this.A07;
        if (d == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d.doubleValue());
        }
    }
}
