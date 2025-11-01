package com.facebook.inspiration.analytics.mediaaccuracy.model;

import com.facebook.proxygen.TraceFieldType;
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
public final class MediaAccuracyTrimmedVideoDetail {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public String A04;
    public String A05;
    public String A06;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001b A[Catch: Exception -> 0x00a3, TryCatch #0 {Exception -> 0x00a3, blocks: (B:3:0x0008, B:5:0x0010, B:6:0x0018, B:7:0x001b, B:11:0x0027, B:13:0x002f, B:14:0x0034, B:16:0x003c, B:17:0x0046, B:19:0x004e, B:20:0x0053, B:22:0x005b, B:23:0x0060, B:25:0x0068, B:26:0x006d, B:28:0x0075, B:29:0x007a, B:31:0x0082, B:8:0x001e), top: B:37:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            String strA04 = null;
            int iA1y2 = 0;
            String strA042 = null;
            String strA043 = "";
            int iA1y3 = -1;
            int iA1y4 = -1;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1641680548:
                                if (!strA1q.equals("video_trim_start_ms")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    iA1y4 = abstractC78133k5.A1y();
                                    break;
                                }
                            case -832567165:
                                if (strA1q.equals("video_trim_end_ms")) {
                                    iA1y3 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 90461619:
                                if (strA1q.equals("player_state")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 311680621:
                                if (strA1q.equals("video_duration_ms")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1151387487:
                                if (strA1q.equals(TraceFieldType.VideoId)) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1346888724:
                                if (strA1q.equals("video_player_type")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "videoPlayerType");
                                    break;
                                }
                                break;
                            case 1843402833:
                                if (strA1q.equals("out_of_range_playback_position_ms")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyTrimmedVideoDetail.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            MediaAccuracyTrimmedVideoDetail mediaAccuracyTrimmedVideoDetail = new MediaAccuracyTrimmedVideoDetail();
            mediaAccuracyTrimmedVideoDetail.A00 = iA1y;
            mediaAccuracyTrimmedVideoDetail.A04 = strA04;
            mediaAccuracyTrimmedVideoDetail.A01 = iA1y2;
            mediaAccuracyTrimmedVideoDetail.A05 = strA042;
            C2N6.A07(strA043, "videoPlayerType");
            mediaAccuracyTrimmedVideoDetail.A06 = strA043;
            mediaAccuracyTrimmedVideoDetail.A02 = iA1y3;
            mediaAccuracyTrimmedVideoDetail.A03 = iA1y4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return mediaAccuracyTrimmedVideoDetail;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyTrimmedVideoDetail mediaAccuracyTrimmedVideoDetail = (MediaAccuracyTrimmedVideoDetail) obj;
            c4mk.A0m();
            int i = mediaAccuracyTrimmedVideoDetail.A00;
            c4mk.A16("out_of_range_playback_position_ms");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "player_state", mediaAccuracyTrimmedVideoDetail.A04);
            int i2 = mediaAccuracyTrimmedVideoDetail.A01;
            c4mk.A16("video_duration_ms");
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.VideoId, mediaAccuracyTrimmedVideoDetail.A05);
            AbstractC39481nm.A0E(c4mk, "video_player_type", mediaAccuracyTrimmedVideoDetail.A06);
            int i3 = mediaAccuracyTrimmedVideoDetail.A02;
            c4mk.A16("video_trim_end_ms");
            c4mk.A0q(i3);
            int i4 = mediaAccuracyTrimmedVideoDetail.A03;
            c4mk.A16("video_trim_start_ms");
            c4mk.A0q(i4);
            c4mk.A0j();
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyTrimmedVideoDetail) {
                MediaAccuracyTrimmedVideoDetail mediaAccuracyTrimmedVideoDetail = (MediaAccuracyTrimmedVideoDetail) obj;
                if (this.A00 != mediaAccuracyTrimmedVideoDetail.A00 || !C24750yX.areEqual(this.A04, mediaAccuracyTrimmedVideoDetail.A04) || this.A01 != mediaAccuracyTrimmedVideoDetail.A01 || !C24750yX.areEqual(this.A05, mediaAccuracyTrimmedVideoDetail.A05) || !C24750yX.areEqual(this.A06, mediaAccuracyTrimmedVideoDetail.A06) || this.A02 != mediaAccuracyTrimmedVideoDetail.A02 || this.A03 != mediaAccuracyTrimmedVideoDetail.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C2N6.A04(this.A06, C2N6.A04(this.A05, (C2N6.A04(this.A04, this.A00 + 31) * 31) + this.A01)) * 31) + this.A02) * 31) + this.A03;
    }
}
