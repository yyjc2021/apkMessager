package com.facebook.inspiration.analytics.mediaaccuracy.model;

import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC36440HSv;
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
public final class MediaAccuracyVideoMuteDetail {
    public float A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[Catch: Exception -> 0x00c4, TryCatch #0 {Exception -> 0x00c4, blocks: (B:3:0x000a, B:5:0x0012, B:6:0x001a, B:7:0x001d, B:11:0x0029, B:13:0x0031, B:14:0x0036, B:16:0x003e, B:17:0x0048, B:19:0x0050, B:20:0x0055, B:22:0x005d, B:23:0x0062, B:25:0x006a, B:26:0x006f, B:28:0x0077, B:29:0x007c, B:31:0x0084, B:32:0x0089, B:34:0x0091, B:35:0x0096, B:37:0x009e, B:8:0x0020), top: B:43:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            int iA1y = 0;
            String strA04 = null;
            boolean zA1S3 = false;
            String strA042 = null;
            String strA043 = null;
            float fA1e = 0.0f;
            String strA044 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -488940031:
                                if (!strA1q.equals("show_sound_toggle_in_warion")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -125976488:
                                if (strA1q.equals("playback_position_ms")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -105218554:
                                if (strA1q.equals("is_sound_toggle_status_on")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 90461619:
                                if (strA1q.equals("player_state")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 312640259:
                                if (strA1q.equals("is_video_originally_muted")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1115115662:
                                if (strA1q.equals("video_component_history")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1151387487:
                                if (strA1q.equals(TraceFieldType.VideoId)) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1346888724:
                                if (strA1q.equals("video_player_type")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "videoPlayerType");
                                    break;
                                }
                                break;
                            case 1622830452:
                                if (strA1q.equals("video_player_volume")) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyVideoMuteDetail.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            MediaAccuracyVideoMuteDetail mediaAccuracyVideoMuteDetail = new MediaAccuracyVideoMuteDetail();
            mediaAccuracyVideoMuteDetail.A06 = zA1S;
            mediaAccuracyVideoMuteDetail.A07 = zA1S2;
            mediaAccuracyVideoMuteDetail.A01 = iA1y;
            mediaAccuracyVideoMuteDetail.A02 = strA04;
            mediaAccuracyVideoMuteDetail.A08 = zA1S3;
            mediaAccuracyVideoMuteDetail.A03 = strA042;
            mediaAccuracyVideoMuteDetail.A04 = strA043;
            C2N6.A07(strA044, "videoPlayerType");
            mediaAccuracyVideoMuteDetail.A05 = strA044;
            mediaAccuracyVideoMuteDetail.A00 = fA1e;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return mediaAccuracyVideoMuteDetail;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyVideoMuteDetail mediaAccuracyVideoMuteDetail = (MediaAccuracyVideoMuteDetail) obj;
            c4mk.A0m();
            boolean z = mediaAccuracyVideoMuteDetail.A06;
            c4mk.A16("is_sound_toggle_status_on");
            c4mk.A1D(z);
            boolean z2 = mediaAccuracyVideoMuteDetail.A07;
            c4mk.A16("is_video_originally_muted");
            c4mk.A1D(z2);
            int i = mediaAccuracyVideoMuteDetail.A01;
            c4mk.A16("playback_position_ms");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "player_state", mediaAccuracyVideoMuteDetail.A02);
            boolean z3 = mediaAccuracyVideoMuteDetail.A08;
            c4mk.A16("show_sound_toggle_in_warion");
            c4mk.A1D(z3);
            AbstractC39481nm.A0E(c4mk, "video_component_history", mediaAccuracyVideoMuteDetail.A03);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.VideoId, mediaAccuracyVideoMuteDetail.A04);
            AbstractC39481nm.A0E(c4mk, "video_player_type", mediaAccuracyVideoMuteDetail.A05);
            float f = mediaAccuracyVideoMuteDetail.A00;
            c4mk.A16("video_player_volume");
            c4mk.A0p(f);
            c4mk.A0j();
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyVideoMuteDetail) {
                MediaAccuracyVideoMuteDetail mediaAccuracyVideoMuteDetail = (MediaAccuracyVideoMuteDetail) obj;
                if (this.A06 != mediaAccuracyVideoMuteDetail.A06 || this.A07 != mediaAccuracyVideoMuteDetail.A07 || this.A01 != mediaAccuracyVideoMuteDetail.A01 || !C24750yX.areEqual(this.A02, mediaAccuracyVideoMuteDetail.A02) || this.A08 != mediaAccuracyVideoMuteDetail.A08 || !C24750yX.areEqual(this.A03, mediaAccuracyVideoMuteDetail.A03) || !C24750yX.areEqual(this.A04, mediaAccuracyVideoMuteDetail.A04) || !C24750yX.areEqual(this.A05, mediaAccuracyVideoMuteDetail.A05) || this.A00 != mediaAccuracyVideoMuteDetail.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A02, (C2N6.A02(C2N6.A05(this.A06), this.A07) * 31) + this.A01), this.A08)))), this.A00);
    }
}
