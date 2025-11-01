package com.facebook.inspiration.analytics.mediaaccuracy.model;

import com.facebook.musicpicker.player.config.MusicPickerPlayerConfig;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C6IX;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.EnumC52206Pfv;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class MediaAccuracyMusicDetail {
    public static volatile MusicPickerPlayerConfig A0A;
    public int A00;
    public MusicPickerPlayerConfig A01;
    public EnumC52206Pfv A02;
    public C6IX A03;
    public C6IX A04;
    public Float A05;
    public String A06;
    public String A07;
    public String A08;
    public Set A09;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0020 A[Catch: Exception -> 0x00df, TryCatch #0 {Exception -> 0x00df, blocks: (B:3:0x000d, B:5:0x0015, B:6:0x001d, B:7:0x0020, B:11:0x002d, B:13:0x0035, B:14:0x003e, B:16:0x0046, B:17:0x004f, B:19:0x0057, B:20:0x005c, B:22:0x0064, B:23:0x0069, B:25:0x0071, B:26:0x0076, B:28:0x007e, B:29:0x0087, B:31:0x008f, B:32:0x0098, B:34:0x00a0, B:35:0x00b0, B:37:0x00b8, B:8:0x0023), top: B:43:0x000d }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            MusicPickerPlayerConfig musicPickerPlayerConfig = null;
            Float f = null;
            C6IX c6ix = null;
            int iA1y = 0;
            String strA042 = null;
            String strA043 = null;
            EnumC52206Pfv enumC52206Pfv = null;
            C6IX c6ix2 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1609714291:
                                if (!strA1q.equals("music_player_state")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c6ix = (C6IX) AbstractC39481nm.A03(abstractC78133k5, c4mv, C6IX.class);
                                    break;
                                }
                            case -1197208841:
                                if (strA1q.equals("video_player_state")) {
                                    c6ix2 = (C6IX) AbstractC39481nm.A03(abstractC78133k5, c4mv, C6IX.class);
                                    break;
                                }
                                break;
                            case -582466885:
                                if (strA1q.equals("progressive_url")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -525433118:
                                if (strA1q.equals("r_v_p_error_stage")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1128191036:
                                if (strA1q.equals("dash_manifest")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1174571238:
                                if (strA1q.equals("music_player_invalid_volume")) {
                                    f = (Float) AbstractC39481nm.A03(abstractC78133k5, c4mv, Float.class);
                                    break;
                                }
                                break;
                            case 1372635460:
                                if (strA1q.equals("video_error")) {
                                    enumC52206Pfv = (EnumC52206Pfv) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52206Pfv.class);
                                    break;
                                }
                                break;
                            case 1432536649:
                                if (strA1q.equals("music_picker_player_config")) {
                                    musicPickerPlayerConfig = (MusicPickerPlayerConfig) AbstractC39481nm.A03(abstractC78133k5, c4mv, MusicPickerPlayerConfig.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(musicPickerPlayerConfig, "musicPickerPlayerConfig", hashSetA0x);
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
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyMusicDetail.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            MediaAccuracyMusicDetail mediaAccuracyMusicDetail = new MediaAccuracyMusicDetail();
            mediaAccuracyMusicDetail.A06 = strA04;
            mediaAccuracyMusicDetail.A01 = musicPickerPlayerConfig;
            mediaAccuracyMusicDetail.A05 = f;
            mediaAccuracyMusicDetail.A03 = c6ix;
            mediaAccuracyMusicDetail.A00 = iA1y;
            mediaAccuracyMusicDetail.A07 = strA042;
            mediaAccuracyMusicDetail.A08 = strA043;
            mediaAccuracyMusicDetail.A02 = enumC52206Pfv;
            mediaAccuracyMusicDetail.A04 = c6ix2;
            mediaAccuracyMusicDetail.A09 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return mediaAccuracyMusicDetail;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyMusicDetail mediaAccuracyMusicDetail = (MediaAccuracyMusicDetail) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "dash_manifest", mediaAccuracyMusicDetail.A06);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyMusicDetail.A00(), "music_picker_player_config");
            AbstractC39481nm.A0B(c4mk, mediaAccuracyMusicDetail.A05, "music_player_invalid_volume");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyMusicDetail.A03, "music_player_state");
            int i = mediaAccuracyMusicDetail.A00;
            c4mk.A16("out_of_range_playback_position_ms");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "progressive_url", mediaAccuracyMusicDetail.A07);
            AbstractC39481nm.A0E(c4mk, "r_v_p_error_stage", mediaAccuracyMusicDetail.A08);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyMusicDetail.A02, "video_error");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyMusicDetail.A04, "video_player_state");
            c4mk.A0j();
        }
    }

    public MusicPickerPlayerConfig A00() {
        if (this.A09.contains("musicPickerPlayerConfig")) {
            return this.A01;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = new MusicPickerPlayerConfig(null, 1.0f, 1.0f, 90000, 0, 0, 90000, 0, true);
                }
            }
        }
        return A0A;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyMusicDetail) {
                MediaAccuracyMusicDetail mediaAccuracyMusicDetail = (MediaAccuracyMusicDetail) obj;
                if (!C24750yX.areEqual(this.A06, mediaAccuracyMusicDetail.A06) || !C24750yX.areEqual(A00(), mediaAccuracyMusicDetail.A00()) || !C24750yX.areEqual(this.A05, mediaAccuracyMusicDetail.A05) || this.A03 != mediaAccuracyMusicDetail.A03 || this.A00 != mediaAccuracyMusicDetail.A00 || !C24750yX.areEqual(this.A07, mediaAccuracyMusicDetail.A07) || !C24750yX.areEqual(this.A08, mediaAccuracyMusicDetail.A08) || this.A02 != mediaAccuracyMusicDetail.A02 || this.A04 != mediaAccuracyMusicDetail.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (C2N6.A04(this.A08, C2N6.A04(this.A07, (((C2N6.A04(this.A05, C2N6.A04(A00(), C2N6.A03(this.A06))) * 31) + AbstractC165647oU.A08(this.A03)) * 31) + this.A00)) * 31) + AbstractC165647oU.A08(this.A02);
        C6IX c6ix = this.A04;
        return (iA04 * 31) + (c6ix != null ? c6ix.ordinal() : -1);
    }
}
