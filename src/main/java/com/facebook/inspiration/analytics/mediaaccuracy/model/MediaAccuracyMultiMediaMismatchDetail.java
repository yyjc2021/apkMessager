package com.facebook.inspiration.analytics.mediaaccuracy.model;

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
public final class MediaAccuracyMultiMediaMismatchDetail {
    public final MediaAccuracyMultiMediaDetail A00;
    public final MediaAccuracyMultiMediaDetail A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x0047 A[Catch: Exception -> 0x0051, TRY_LEAVE, TryCatch #0 {Exception -> 0x0051, blocks: (B:3:0x0002, B:5:0x000a, B:13:0x002e, B:15:0x0036, B:19:0x0047, B:10:0x001d, B:12:0x0025, B:16:0x003e), top: B:25:0x0002 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            MediaAccuracyMultiMediaDetail mediaAccuracyMultiMediaDetail = null;
            MediaAccuracyMultiMediaDetail mediaAccuracyMultiMediaDetail2 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1701270493) {
                            if (iHashCode == -1628499885 && strA0q.equals("media_accuracy_multi_media_detail_base")) {
                                mediaAccuracyMultiMediaDetail = (MediaAccuracyMultiMediaDetail) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyMultiMediaDetail.class);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("media_accuracy_multi_media_detail_compare")) {
                            mediaAccuracyMultiMediaDetail2 = (MediaAccuracyMultiMediaDetail) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyMultiMediaDetail.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyMultiMediaMismatchDetail.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracyMultiMediaMismatchDetail(mediaAccuracyMultiMediaDetail, mediaAccuracyMultiMediaDetail2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyMultiMediaMismatchDetail mediaAccuracyMultiMediaMismatchDetail = (MediaAccuracyMultiMediaMismatchDetail) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyMultiMediaMismatchDetail.A00, "media_accuracy_multi_media_detail_base");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyMultiMediaMismatchDetail.A01, "media_accuracy_multi_media_detail_compare");
            c4mk.A0j();
        }
    }

    public MediaAccuracyMultiMediaMismatchDetail(MediaAccuracyMultiMediaDetail mediaAccuracyMultiMediaDetail, MediaAccuracyMultiMediaDetail mediaAccuracyMultiMediaDetail2) {
        this.A00 = mediaAccuracyMultiMediaDetail;
        this.A01 = mediaAccuracyMultiMediaDetail2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyMultiMediaMismatchDetail) {
                MediaAccuracyMultiMediaMismatchDetail mediaAccuracyMultiMediaMismatchDetail = (MediaAccuracyMultiMediaMismatchDetail) obj;
                if (!C24750yX.areEqual(this.A00, mediaAccuracyMultiMediaMismatchDetail.A00) || !C24750yX.areEqual(this.A01, mediaAccuracyMultiMediaMismatchDetail.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }
}
