package com.facebook.inspiration.analytics.mediaaccuracy.model;

import com.facebook.photos.creativeediting.model.VideoTrimParams;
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
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MediaAccuracyMultiMediaVideoDetail {
    public final VideoTrimParams A00;
    public final boolean A01;
    public final boolean A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:58:0x0057 A[Catch: Exception -> 0x0061, TRY_LEAVE, TryCatch #0 {Exception -> 0x0061, blocks: (B:37:0x0003, B:39:0x000b, B:52:0x0042, B:54:0x004a, B:58:0x0057, B:46:0x0023, B:48:0x002c, B:49:0x0035, B:51:0x003d, B:55:0x004e), top: B:64:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            VideoTrimParams videoTrimParams = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -953258837) {
                            if (iHashCode != -529233281) {
                                if (iHashCode == 119233046 && strA0q.equals("is_muted")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("video_trim_params")) {
                                videoTrimParams = (VideoTrimParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, VideoTrimParams.class);
                            }
                        } else if (strA0q.equals("has_renderers")) {
                            zA1S = abstractC78133k5.A1S();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyMultiMediaVideoDetail.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracyMultiMediaVideoDetail(videoTrimParams, zA1S, zA1S2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyMultiMediaVideoDetail mediaAccuracyMultiMediaVideoDetail = (MediaAccuracyMultiMediaVideoDetail) obj;
            c4mk.A0m();
            boolean z = mediaAccuracyMultiMediaVideoDetail.A01;
            c4mk.A16("has_renderers");
            c4mk.A1D(z);
            boolean z2 = mediaAccuracyMultiMediaVideoDetail.A02;
            c4mk.A16("is_muted");
            c4mk.A1D(z2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyMultiMediaVideoDetail.A00, "video_trim_params");
            c4mk.A0j();
        }
    }

    public MediaAccuracyMultiMediaVideoDetail(VideoTrimParams videoTrimParams, boolean z, boolean z2) {
        this.A01 = z;
        this.A02 = z2;
        this.A00 = videoTrimParams;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyMultiMediaVideoDetail) {
                MediaAccuracyMultiMediaVideoDetail mediaAccuracyMultiMediaVideoDetail = (MediaAccuracyMultiMediaVideoDetail) obj;
                if (this.A01 != mediaAccuracyMultiMediaVideoDetail.A01 || this.A02 != mediaAccuracyMultiMediaVideoDetail.A02 || !C24750yX.areEqual(this.A00, mediaAccuracyMultiMediaVideoDetail.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A02(C2N6.A05(this.A01), this.A02));
    }
}
