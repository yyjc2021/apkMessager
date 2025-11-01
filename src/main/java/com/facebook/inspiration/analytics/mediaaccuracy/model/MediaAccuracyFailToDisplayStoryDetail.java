package com.facebook.inspiration.analytics.mediaaccuracy.model;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class MediaAccuracyFailToDisplayStoryDetail {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0036, B:16:0x003e, B:17:0x0043, B:19:0x004b, B:20:0x0050, B:22:0x0058, B:8:0x001b), top: B:28:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2035870471:
                                if (!strA1q.equals("raw_error_message")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1840544998:
                                if (strA1q.equals("debug_info")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1346888724:
                                if (strA1q.equals("video_player_type")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1525378708:
                                if (strA1q.equals("story_viewer_error_type")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "storyViewerErrorType");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyFailToDisplayStoryDetail.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            MediaAccuracyFailToDisplayStoryDetail mediaAccuracyFailToDisplayStoryDetail = new MediaAccuracyFailToDisplayStoryDetail();
            mediaAccuracyFailToDisplayStoryDetail.A00 = strA04;
            mediaAccuracyFailToDisplayStoryDetail.A01 = strA042;
            C2N6.A07(strA044, "storyViewerErrorType");
            mediaAccuracyFailToDisplayStoryDetail.A02 = strA044;
            mediaAccuracyFailToDisplayStoryDetail.A03 = strA043;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return mediaAccuracyFailToDisplayStoryDetail;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyFailToDisplayStoryDetail mediaAccuracyFailToDisplayStoryDetail = (MediaAccuracyFailToDisplayStoryDetail) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "debug_info", mediaAccuracyFailToDisplayStoryDetail.A00);
            AbstractC39481nm.A0E(c4mk, "raw_error_message", mediaAccuracyFailToDisplayStoryDetail.A01);
            AbstractC39481nm.A0E(c4mk, "story_viewer_error_type", mediaAccuracyFailToDisplayStoryDetail.A02);
            AbstractC39481nm.A0E(c4mk, "video_player_type", mediaAccuracyFailToDisplayStoryDetail.A03);
            c4mk.A0j();
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyFailToDisplayStoryDetail) {
                MediaAccuracyFailToDisplayStoryDetail mediaAccuracyFailToDisplayStoryDetail = (MediaAccuracyFailToDisplayStoryDetail) obj;
                if (!C24750yX.areEqual(this.A00, mediaAccuracyFailToDisplayStoryDetail.A00) || !C24750yX.areEqual(this.A01, mediaAccuracyFailToDisplayStoryDetail.A01) || !C24750yX.areEqual(this.A02, mediaAccuracyFailToDisplayStoryDetail.A02) || !C24750yX.areEqual(this.A03, mediaAccuracyFailToDisplayStoryDetail.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))));
    }
}
