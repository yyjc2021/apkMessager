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
public final class MediaAccuracyMultiMediaDetail {
    public final MediaAccuracyMultiMediaPhotoDetail A00;
    public final MediaAccuracyMultiMediaVideoDetail A01;
    public final MediaAccuracyOverlayParamsListDetail A02;
    public final String A03;
    public final boolean A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x007e, TryCatch #0 {Exception -> 0x007e, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0036, B:16:0x003e, B:17:0x0043, B:19:0x004c, B:20:0x0055, B:22:0x005d, B:23:0x0067, B:25:0x006f, B:8:0x001c), top: B:31:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            MediaAccuracyOverlayParamsListDetail mediaAccuracyOverlayParamsListDetail = null;
            MediaAccuracyMultiMediaPhotoDetail mediaAccuracyMultiMediaPhotoDetail = null;
            MediaAccuracyMultiMediaVideoDetail mediaAccuracyMultiMediaVideoDetail = null;
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1039870424:
                                if (!strA0q.equals("overlay_params_list_detail")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    mediaAccuracyOverlayParamsListDetail = (MediaAccuracyOverlayParamsListDetail) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyOverlayParamsListDetail.class);
                                    break;
                                }
                            case -843789090:
                                if (strA0q.equals("is_edited")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -438562667:
                                if (strA0q.equals("video_detail")) {
                                    mediaAccuracyMultiMediaVideoDetail = (MediaAccuracyMultiMediaVideoDetail) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyMultiMediaVideoDetail.class);
                                    break;
                                }
                                break;
                            case -84625186:
                                if (strA0q.equals("source_type")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "sourceType");
                                    break;
                                }
                                break;
                            case 1375197950:
                                if (strA0q.equals("photo_detail")) {
                                    mediaAccuracyMultiMediaPhotoDetail = (MediaAccuracyMultiMediaPhotoDetail) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyMultiMediaPhotoDetail.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyMultiMediaDetail.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracyMultiMediaDetail(mediaAccuracyMultiMediaPhotoDetail, mediaAccuracyMultiMediaVideoDetail, mediaAccuracyOverlayParamsListDetail, strA04, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyMultiMediaDetail mediaAccuracyMultiMediaDetail = (MediaAccuracyMultiMediaDetail) obj;
            c4mk.A0m();
            boolean z = mediaAccuracyMultiMediaDetail.A04;
            c4mk.A16("is_edited");
            c4mk.A1D(z);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyMultiMediaDetail.A02, "overlay_params_list_detail");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyMultiMediaDetail.A00, "photo_detail");
            AbstractC39481nm.A0E(c4mk, "source_type", mediaAccuracyMultiMediaDetail.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyMultiMediaDetail.A01, "video_detail");
            c4mk.A0j();
        }
    }

    public MediaAccuracyMultiMediaDetail(MediaAccuracyMultiMediaPhotoDetail mediaAccuracyMultiMediaPhotoDetail, MediaAccuracyMultiMediaVideoDetail mediaAccuracyMultiMediaVideoDetail, MediaAccuracyOverlayParamsListDetail mediaAccuracyOverlayParamsListDetail, String str, boolean z) {
        this.A04 = z;
        this.A02 = mediaAccuracyOverlayParamsListDetail;
        this.A00 = mediaAccuracyMultiMediaPhotoDetail;
        C2N6.A07(str, "sourceType");
        this.A03 = str;
        this.A01 = mediaAccuracyMultiMediaVideoDetail;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyMultiMediaDetail) {
                MediaAccuracyMultiMediaDetail mediaAccuracyMultiMediaDetail = (MediaAccuracyMultiMediaDetail) obj;
                if (this.A04 != mediaAccuracyMultiMediaDetail.A04 || !C24750yX.areEqual(this.A02, mediaAccuracyMultiMediaDetail.A02) || !C24750yX.areEqual(this.A00, mediaAccuracyMultiMediaDetail.A00) || !C24750yX.areEqual(this.A03, mediaAccuracyMultiMediaDetail.A03) || !C24750yX.areEqual(this.A01, mediaAccuracyMultiMediaDetail.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A03, C2N6.A04(this.A00, C2N6.A04(this.A02, C2N6.A05(this.A04)))));
    }
}
