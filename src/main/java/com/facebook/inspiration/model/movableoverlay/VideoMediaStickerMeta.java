package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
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
public final class VideoMediaStickerMeta implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(88);
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x0087, TryCatch #0 {Exception -> 0x0087, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002b, B:14:0x0030, B:16:0x0038, B:17:0x003d, B:19:0x0046, B:20:0x004b, B:22:0x0053, B:23:0x0058, B:25:0x0060, B:26:0x0065, B:28:0x006d, B:8:0x001c), top: B:34:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            Integer numA0l = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case 3355:
                                if (!AbstractC44810L6p.A1V(strA0q)) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case 3373707:
                                if (strA0q.equals("name")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3575610:
                                if (strA0q.equals("type")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 100346066:
                                if (strA0q.equals("index")) {
                                    numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 109780401:
                                if (strA0q.equals("style")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1412775726:
                                if (strA0q.equals("image_asset_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, VideoMediaStickerMeta.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            VideoMediaStickerMeta videoMediaStickerMeta = new VideoMediaStickerMeta();
            videoMediaStickerMeta.A01 = strA04;
            videoMediaStickerMeta.A02 = strA042;
            videoMediaStickerMeta.A00 = numA0l;
            videoMediaStickerMeta.A03 = strA043;
            videoMediaStickerMeta.A04 = strA044;
            videoMediaStickerMeta.A05 = strA045;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return videoMediaStickerMeta;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            VideoMediaStickerMeta videoMediaStickerMeta = (VideoMediaStickerMeta) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "id", videoMediaStickerMeta.A01);
            AbstractC39481nm.A0E(c4mk, "image_asset_id", videoMediaStickerMeta.A02);
            AbstractC39481nm.A0C(c4mk, videoMediaStickerMeta.A00, "index");
            AbstractC39481nm.A0E(c4mk, "name", videoMediaStickerMeta.A03);
            AbstractC39481nm.A0E(c4mk, "style", videoMediaStickerMeta.A04);
            AbstractC39481nm.A0E(c4mk, "type", videoMediaStickerMeta.A05);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoMediaStickerMeta) {
                VideoMediaStickerMeta videoMediaStickerMeta = (VideoMediaStickerMeta) obj;
                if (!C24750yX.areEqual(this.A01, videoMediaStickerMeta.A01) || !C24750yX.areEqual(this.A02, videoMediaStickerMeta.A02) || !C24750yX.areEqual(this.A00, videoMediaStickerMeta.A00) || !C24750yX.areEqual(this.A03, videoMediaStickerMeta.A03) || !C24750yX.areEqual(this.A04, videoMediaStickerMeta.A04) || !C24750yX.areEqual(this.A05, videoMediaStickerMeta.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A00, C2N6.A04(this.A02, C2N6.A03(this.A01))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoMediaStickerMeta{id=");
        sbA0k.append(this.A01);
        sbA0k.append(", imageAssetId=");
        sbA0k.append(this.A02);
        sbA0k.append(", index=");
        sbA0k.append(this.A00);
        sbA0k.append(", name=");
        sbA0k.append(this.A03);
        sbA0k.append(AbstractC36434HSp.A00(70));
        sbA0k.append(this.A04);
        sbA0k.append(", type=");
        return AbstractC165647oU.A0b(this.A05, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A0y(parcel, this.A00);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        String str = this.A05;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
