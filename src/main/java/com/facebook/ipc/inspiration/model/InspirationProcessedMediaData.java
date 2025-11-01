package com.facebook.ipc.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.photos.creativeediting.model.VideoTrimParams;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93764aE;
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
public final class InspirationProcessedMediaData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(81);
    public MediaData A00;
    public VideoTrimParams A01;
    public Boolean A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0057 A[Catch: Exception -> 0x006a, TRY_LEAVE, TryCatch #0 {Exception -> 0x006a, blocks: (B:3:0x0003, B:5:0x000b, B:18:0x0042, B:20:0x004a, B:24:0x0057, B:12:0x0023, B:14:0x002c, B:15:0x0035, B:17:0x003d, B:21:0x004e), top: B:30:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Boolean boolA0h = null;
            MediaData mediaDataA0U = null;
            VideoTrimParams videoTrimParams = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1403676616) {
                            if (iHashCode != 863068691) {
                                if (iHashCode == 1361189354 && strA0q.equals("is_muted_before_processing")) {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("video_trim_params_before_processing")) {
                                videoTrimParams = (VideoTrimParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, VideoTrimParams.class);
                            }
                        } else if (strA0q.equals("media_before_processing")) {
                            mediaDataA0U = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationProcessedMediaData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationProcessedMediaData inspirationProcessedMediaData = new InspirationProcessedMediaData();
            inspirationProcessedMediaData.A02 = boolA0h;
            inspirationProcessedMediaData.A00 = mediaDataA0U;
            inspirationProcessedMediaData.A01 = videoTrimParams;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationProcessedMediaData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationProcessedMediaData inspirationProcessedMediaData = (InspirationProcessedMediaData) obj;
            c4mk.A0m();
            AbstractC39481nm.A09(c4mk, inspirationProcessedMediaData.A02, "is_muted_before_processing");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationProcessedMediaData.A00, "media_before_processing");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationProcessedMediaData.A01, "video_trim_params_before_processing");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationProcessedMediaData) {
                InspirationProcessedMediaData inspirationProcessedMediaData = (InspirationProcessedMediaData) obj;
                if (!C24750yX.areEqual(this.A02, inspirationProcessedMediaData.A02) || !C24750yX.areEqual(this.A00, inspirationProcessedMediaData.A00) || !C24750yX.areEqual(this.A01, inspirationProcessedMediaData.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A03(this.A02)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC93764aE.A0o(parcel, this.A02);
        AbstractC50866Og1.A0z(parcel, this.A00, i);
        VideoTrimParams videoTrimParams = this.A01;
        if (videoTrimParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            videoTrimParams.writeToParcel(parcel, i);
        }
    }
}
