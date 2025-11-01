package com.facebook.photos.creativeediting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.musicpicker.models.MusicBeatModel;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165597oP;
import p000X.AbstractC165647oU;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.C48720NNd;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51155Ol7;
import p000X.ECF;
import p000X.ECG;
import p000X.ECJ;
import p000X.ECK;
import p000X.EnumC26022CNw;
import p000X.EnumC39391nP;
import p000X.InterfaceC09250Jq;
import p000X.MJ2;
import p000X.MJ8;
import p000X.OZG;
import p000X.PgT;
import p000X.Pj9;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class MusicTrackParams implements Parcelable, OZG {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(65);
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public PgT A0E;
    public MJ8 A0F;
    public MJ2 A0G;
    public Pj9 A0H;
    public EnumC26022CNw A0I;
    public ImmutableList A0J;
    public ImmutableList A0K;
    public ImmutableList A0L;
    public ImmutableList A0M;
    public Boolean A0N;
    public Long A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public String A0S;
    public String A0T;
    public String A0U;
    public String A0V;
    public String A0W;
    public String A0X;
    public String A0Y;
    public String A0Z;
    public String A0a;
    public String A0b;
    public String A0c;
    public String A0d;
    public String A0e;
    public String A0f;
    public String A0g;
    public String A0h;
    public String A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public boolean A0q;
    public boolean A0r;
    public boolean A0s;
    public boolean A0t;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:195:0x0018 A[Catch: Exception -> 0x03da, TryCatch #0 {Exception -> 0x03da, blocks: (B:191:0x0005, B:193:0x000d, B:194:0x0015, B:195:0x0018, B:199:0x0025, B:201:0x002d, B:202:0x0038, B:204:0x0040, B:205:0x0047, B:207:0x004f, B:208:0x0056, B:210:0x005e, B:211:0x0065, B:213:0x006d, B:214:0x0076, B:216:0x007e, B:217:0x0085, B:219:0x008d, B:220:0x0098, B:222:0x00a0, B:223:0x00a8, B:225:0x00b4, B:226:0x00bd, B:228:0x00c5, B:229:0x00d1, B:231:0x00d9, B:232:0x00e1, B:234:0x00e9, B:235:0x00f2, B:237:0x00fa, B:238:0x0102, B:240:0x010a, B:241:0x0112, B:243:0x011a, B:244:0x0122, B:246:0x012a, B:247:0x0132, B:249:0x013a, B:250:0x0146, B:252:0x014e, B:253:0x015a, B:255:0x0162, B:256:0x016a, B:258:0x0172, B:259:0x017c, B:261:0x0184, B:262:0x018c, B:264:0x0194, B:265:0x019c, B:267:0x01a4, B:268:0x01b0, B:270:0x01b8, B:271:0x01c1, B:273:0x01c9, B:274:0x01d1, B:276:0x01d9, B:277:0x01e6, B:279:0x01ee, B:280:0x01f6, B:282:0x0202, B:283:0x020a, B:285:0x0213, B:286:0x021c, B:288:0x0224, B:289:0x022c, B:291:0x0234, B:292:0x023c, B:294:0x0244, B:295:0x024c, B:297:0x0254, B:298:0x025c, B:300:0x0264, B:301:0x026c, B:303:0x0275, B:304:0x027d, B:306:0x0285, B:307:0x028d, B:309:0x0295, B:310:0x029d, B:312:0x02a5, B:313:0x02ad, B:315:0x02b5, B:316:0x02c0, B:318:0x02c8, B:319:0x02d0, B:321:0x02d8, B:322:0x02e0, B:324:0x02e8, B:325:0x02f0, B:327:0x02f8, B:328:0x0300, B:330:0x0308, B:331:0x0310, B:333:0x0318, B:334:0x0320, B:336:0x0328, B:337:0x0330, B:339:0x0338, B:340:0x0340, B:342:0x0349, B:343:0x0351, B:345:0x0359, B:346:0x0363, B:348:0x036b, B:349:0x0373, B:351:0x037b, B:352:0x0383, B:354:0x038b, B:355:0x0393, B:357:0x039b, B:358:0x03a3, B:360:0x03ab, B:361:0x03b3, B:363:0x03bb, B:364:0x03c4, B:366:0x03cc, B:196:0x001b), top: B:372:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C48720NNd c48720NNd = new C48720NNd();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2028672891:
                                if (!strA1q.equals("song_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c48720NNd.A0g = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1937323901:
                                if (strA1q.equals("artist_name")) {
                                    c48720NNd.A05(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case -1927465350:
                                if (strA1q.equals("section_tag_id")) {
                                    c48720NNd.A0f = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1840920871:
                                if (strA1q.equals("music_track_start_time_in_ms")) {
                                    c48720NNd.A0B = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1512070049:
                                if (strA1q.equals("selection_index")) {
                                    c48720NNd.A0O = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1503288843:
                                if (strA1q.equals("audio_source_type")) {
                                    c48720NNd.A03 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1406128219:
                                if (strA1q.equals("is_music_track_init_complete")) {
                                    c48720NNd.A0p = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1284319839:
                                if (strA1q.equals("background_colors")) {
                                    c48720NNd.A0L = AbstractC39481nm.A01(abstractC78133k5, c4mv, String.class);
                                    break;
                                }
                                break;
                            case -1280645564:
                                if (strA1q.equals("uri_string")) {
                                    c48720NNd.A0i = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1072670157:
                                if (strA1q.equals("music_track_fade_in_time_in_ms")) {
                                    c48720NNd.A09 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1051925603:
                                if (strA1q.equals("music_video_start_time_ms")) {
                                    c48720NNd.A0D = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1019118274:
                                if (strA1q.equals("is_sound_sync_applied")) {
                                    c48720NNd.A0s = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -808865487:
                                if (strA1q.equals("is_auto_added_track")) {
                                    c48720NNd.A0l = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -757853179:
                                if (strA1q.equals("alacorn_session_id")) {
                                    c48720NNd.A0S = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -746481868:
                                if (strA1q.equals("music_volume_adjustment_in_d_b")) {
                                    c48720NNd.A01 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -671023262:
                                if (strA1q.equals("music_video_uri_string")) {
                                    c48720NNd.A0e = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -647500929:
                                if (strA1q.equals("ai_prompt_source")) {
                                    c48720NNd.A0R = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -264155746:
                                if (strA1q.equals("all_highlight_times_in_ms")) {
                                    c48720NNd.A04(AbstractC39481nm.A01(abstractC78133k5, c4mv, Integer.class));
                                    break;
                                }
                                break;
                            case -236945154:
                                if (strA1q.equals("is_internal_track")) {
                                    c48720NNd.A0n = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -170869953:
                                if (strA1q.equals("has_search_text")) {
                                    c48720NNd.A0j = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -98166093:
                                if (strA1q.equals("is_lyrics_available")) {
                                    c48720NNd.A0o = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -25092706:
                                if (strA1q.equals("video_volume_adjustment_in_d_b")) {
                                    c48720NNd.A02 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 70261140:
                                if (strA1q.equals("music_integrated_loudness_in_db")) {
                                    c48720NNd.A00 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 80746441:
                                if (strA1q.equals("is_song_explicit")) {
                                    c48720NNd.A0r = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 99990863:
                                if (strA1q.equals("complete_track_duration_in_ms")) {
                                    c48720NNd.A04 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 100346066:
                                if (strA1q.equals("index")) {
                                    c48720NNd.A06 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 109659572:
                                if (strA1q.equals("cover_image_large_uri_string")) {
                                    c48720NNd.A0W = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 110371416:
                                if (strA1q.equals("title")) {
                                    c48720NNd.A08(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case 296780693:
                                if (strA1q.equals(AbstractC50862Ofx.A00(19))) {
                                    c48720NNd.A07 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 382162484:
                                if (strA1q.equals("music_track_fade_out_time_in_ms")) {
                                    c48720NNd.A0A = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 437646393:
                                if (strA1q.equals("browse_session_id")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    c48720NNd.A0V = strA04;
                                    C2N6.A07(strA04, "browseSessionId");
                                    break;
                                }
                                break;
                            case 450318201:
                                if (strA1q.equals("highlight_time_in_ms")) {
                                    c48720NNd.A05 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 460897700:
                                if (strA1q.equals("music_asset_id")) {
                                    c48720NNd.A07(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case 547376896:
                                if (strA1q.equals("is_post_level_music")) {
                                    c48720NNd.A0N = (Boolean) AbstractC39481nm.A03(abstractC78133k5, c4mv, Boolean.class);
                                    break;
                                }
                                break;
                            case 577296745:
                                if (strA1q.equals("music_track_source")) {
                                    c48720NNd.A0c = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 763088688:
                                if (strA1q.equals("cover_image_uri_string")) {
                                    c48720NNd.A0X = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 778171472:
                                if (strA1q.equals("amplitudes")) {
                                    c48720NNd.A0K = AbstractC39481nm.A01(abstractC78133k5, c4mv, Float.class);
                                    break;
                                }
                                break;
                            case 810732891:
                                if (strA1q.equals("ai_prompt")) {
                                    c48720NNd.A0Q = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 837971229:
                                if (strA1q.equals("save_source")) {
                                    c48720NNd.A0E = (PgT) AbstractC39481nm.A03(abstractC78133k5, c4mv, PgT.class);
                                    break;
                                }
                                break;
                            case 945421114:
                                if (strA1q.equals("song_monetization_info")) {
                                    c48720NNd.A0G = (MJ2) AbstractC39481nm.A03(abstractC78133k5, c4mv, MJ2.class);
                                    break;
                                }
                                break;
                            case 1128191036:
                                if (strA1q.equals("dash_manifest")) {
                                    c48720NNd.A0Y = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1160789910:
                                if (strA1q.equals("music_video_end_time_ms")) {
                                    c48720NNd.A0C = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1167619811:
                                if (strA1q.equals("lyrics_cache_id")) {
                                    c48720NNd.A0Z = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1171396330:
                                if (strA1q.equals("is_volume_manually_adjusted")) {
                                    c48720NNd.A0t = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1202474906:
                                if (strA1q.equals("music_picker_mode")) {
                                    c48720NNd.A02(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case 1283503945:
                                if (strA1q.equals("is_added_from_search")) {
                                    c48720NNd.A0k = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1366351768:
                                if (strA1q.equals("music_picker_product")) {
                                    c48720NNd.A0I = (EnumC26022CNw) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC26022CNw.class);
                                    break;
                                }
                                break;
                            case 1370960642:
                                if (strA1q.equals(AbstractC50862Ofx.A00(14))) {
                                    c48720NNd.A06(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case 1424271535:
                                if (strA1q.equals("is_owner_of_original_audio")) {
                                    c48720NNd.A0q = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1443722424:
                                if (strA1q.equals("cultural_moment_event")) {
                                    c48720NNd.A0F = (MJ8) AbstractC39481nm.A03(abstractC78133k5, c4mv, MJ8.class);
                                    break;
                                }
                                break;
                            case 1536138949:
                                if (strA1q.equals("is_downloading")) {
                                    c48720NNd.A0m = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1573111011:
                                if (strA1q.equals("music_beats")) {
                                    c48720NNd.A0M = AbstractC39481nm.A01(abstractC78133k5, c4mv, MusicBeatModel.class);
                                    break;
                                }
                                break;
                            case 1694075875:
                                if (strA1q.equals("music_track_duration_in_ms")) {
                                    c48720NNd.A08 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1865450130:
                                if (strA1q.equals("ai_product_name")) {
                                    c48720NNd.A0P = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1985487929:
                                if (strA1q.equals("music_video_id")) {
                                    c48720NNd.A0d = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1991605690:
                                if (strA1q.equals("add_inspiration_action_reason")) {
                                    c48720NNd.A0H = (Pj9) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pj9.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MusicTrackParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MusicTrackParams(c48720NNd);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MusicTrackParams musicTrackParams = (MusicTrackParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, musicTrackParams.A0H, "add_inspiration_action_reason");
            AbstractC39481nm.A0E(c4mk, "ai_product_name", musicTrackParams.A0P);
            AbstractC39481nm.A0E(c4mk, "ai_prompt", musicTrackParams.A0Q);
            AbstractC39481nm.A0E(c4mk, "ai_prompt_source", musicTrackParams.A0R);
            AbstractC39481nm.A0E(c4mk, "alacorn_session_id", musicTrackParams.A0S);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "all_highlight_times_in_ms", musicTrackParams.A0J);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "amplitudes", musicTrackParams.A0K);
            AbstractC39481nm.A0E(c4mk, "artist_name", musicTrackParams.A0T);
            AbstractC39481nm.A0E(c4mk, AbstractC50862Ofx.A00(14), musicTrackParams.A0U);
            int i = musicTrackParams.A03;
            c4mk.A16("audio_source_type");
            c4mk.A0q(i);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "background_colors", musicTrackParams.A0L);
            AbstractC39481nm.A0E(c4mk, "browse_session_id", musicTrackParams.A0V);
            int i2 = musicTrackParams.A04;
            c4mk.A16("complete_track_duration_in_ms");
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, "cover_image_large_uri_string", musicTrackParams.A0W);
            AbstractC39481nm.A0E(c4mk, "cover_image_uri_string", musicTrackParams.A0X);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, musicTrackParams.A0F, "cultural_moment_event");
            AbstractC39481nm.A0E(c4mk, "dash_manifest", musicTrackParams.A0Y);
            boolean z = musicTrackParams.A0j;
            c4mk.A16("has_search_text");
            c4mk.A1D(z);
            int i3 = musicTrackParams.A05;
            c4mk.A16("highlight_time_in_ms");
            c4mk.A0q(i3);
            int i4 = musicTrackParams.A06;
            c4mk.A16("index");
            c4mk.A0q(i4);
            boolean z2 = musicTrackParams.A0k;
            c4mk.A16("is_added_from_search");
            c4mk.A1D(z2);
            boolean z3 = musicTrackParams.A0l;
            c4mk.A16("is_auto_added_track");
            c4mk.A1D(z3);
            boolean z4 = musicTrackParams.A0m;
            c4mk.A16("is_downloading");
            c4mk.A1D(z4);
            boolean z5 = musicTrackParams.A0n;
            c4mk.A16("is_internal_track");
            c4mk.A1D(z5);
            boolean z6 = musicTrackParams.A0o;
            c4mk.A16("is_lyrics_available");
            c4mk.A1D(z6);
            boolean z7 = musicTrackParams.A0p;
            c4mk.A16("is_music_track_init_complete");
            c4mk.A1D(z7);
            boolean z8 = musicTrackParams.A0q;
            c4mk.A16("is_owner_of_original_audio");
            c4mk.A1D(z8);
            AbstractC39481nm.A09(c4mk, musicTrackParams.A0N, "is_post_level_music");
            boolean z9 = musicTrackParams.A0r;
            c4mk.A16("is_song_explicit");
            c4mk.A1D(z9);
            boolean z10 = musicTrackParams.A0s;
            c4mk.A16("is_sound_sync_applied");
            c4mk.A1D(z10);
            boolean z11 = musicTrackParams.A0t;
            c4mk.A16("is_volume_manually_adjusted");
            c4mk.A1D(z11);
            AbstractC39481nm.A0E(c4mk, "lyrics_cache_id", musicTrackParams.A0Z);
            AbstractC39481nm.A0E(c4mk, "music_asset_id", musicTrackParams.A0a);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "music_beats", musicTrackParams.A0M);
            float f = musicTrackParams.A00;
            c4mk.A16("music_integrated_loudness_in_db");
            c4mk.A0p(f);
            AbstractC39481nm.A0E(c4mk, "music_picker_mode", musicTrackParams.A0b);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, musicTrackParams.A0I, "music_picker_product");
            String strA00 = AbstractC50862Ofx.A00(19);
            int i5 = musicTrackParams.A07;
            c4mk.A16(strA00);
            c4mk.A0q(i5);
            int i6 = musicTrackParams.A08;
            c4mk.A16("music_track_duration_in_ms");
            c4mk.A0q(i6);
            int i7 = musicTrackParams.A09;
            c4mk.A16("music_track_fade_in_time_in_ms");
            c4mk.A0q(i7);
            int i8 = musicTrackParams.A0A;
            c4mk.A16("music_track_fade_out_time_in_ms");
            c4mk.A0q(i8);
            AbstractC39481nm.A0E(c4mk, "music_track_source", musicTrackParams.A0c);
            int i9 = musicTrackParams.A0B;
            c4mk.A16("music_track_start_time_in_ms");
            c4mk.A0q(i9);
            int i10 = musicTrackParams.A0C;
            c4mk.A16("music_video_end_time_ms");
            c4mk.A0q(i10);
            AbstractC39481nm.A0E(c4mk, "music_video_id", musicTrackParams.A0d);
            int i11 = musicTrackParams.A0D;
            c4mk.A16("music_video_start_time_ms");
            c4mk.A0q(i11);
            AbstractC39481nm.A0E(c4mk, "music_video_uri_string", musicTrackParams.A0e);
            float f2 = musicTrackParams.A01;
            c4mk.A16("music_volume_adjustment_in_d_b");
            c4mk.A0p(f2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, musicTrackParams.A0E, "save_source");
            AbstractC39481nm.A0E(c4mk, "section_tag_id", musicTrackParams.A0f);
            AbstractC39481nm.A0D(c4mk, musicTrackParams.A0O, "selection_index");
            AbstractC39481nm.A0E(c4mk, "song_id", musicTrackParams.A0g);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, musicTrackParams.A0G, "song_monetization_info");
            AbstractC39481nm.A0E(c4mk, "title", musicTrackParams.A0h);
            AbstractC39481nm.A0E(c4mk, "uri_string", musicTrackParams.A0i);
            AbstractC44814L6t.A1M(c4mk, "video_volume_adjustment_in_d_b", musicTrackParams.A02);
        }
    }

    public MusicTrackParams(C48720NNd c48720NNd) {
        String str;
        this.A0H = c48720NNd.A0H;
        this.A0P = c48720NNd.A0P;
        this.A0Q = c48720NNd.A0Q;
        this.A0R = c48720NNd.A0R;
        this.A0S = c48720NNd.A0S;
        ImmutableList immutableList = c48720NNd.A0J;
        C2N6.A07(immutableList, "allHighlightTimesInMs");
        this.A0J = immutableList;
        this.A0K = c48720NNd.A0K;
        String str2 = c48720NNd.A0T;
        C2N6.A07(str2, "artistName");
        this.A0T = str2;
        String str3 = c48720NNd.A0U;
        C2N6.A07(str3, "audioLibraryProduct");
        this.A0U = str3;
        this.A03 = c48720NNd.A03;
        this.A0L = c48720NNd.A0L;
        String str4 = c48720NNd.A0V;
        C2N6.A07(str4, "browseSessionId");
        this.A0V = str4;
        this.A04 = c48720NNd.A04;
        this.A0W = c48720NNd.A0W;
        this.A0X = c48720NNd.A0X;
        this.A0F = c48720NNd.A0F;
        this.A0Y = c48720NNd.A0Y;
        this.A0j = c48720NNd.A0j;
        this.A05 = c48720NNd.A05;
        this.A06 = c48720NNd.A06;
        this.A0k = c48720NNd.A0k;
        this.A0l = c48720NNd.A0l;
        this.A0m = c48720NNd.A0m;
        this.A0n = c48720NNd.A0n;
        this.A0o = c48720NNd.A0o;
        this.A0p = c48720NNd.A0p;
        this.A0q = c48720NNd.A0q;
        this.A0N = c48720NNd.A0N;
        this.A0r = c48720NNd.A0r;
        this.A0s = c48720NNd.A0s;
        this.A0t = c48720NNd.A0t;
        this.A0Z = c48720NNd.A0Z;
        String str5 = c48720NNd.A0a;
        C2N6.A07(str5, "musicAssetId");
        this.A0a = str5;
        this.A0M = c48720NNd.A0M;
        this.A00 = c48720NNd.A00;
        String str6 = c48720NNd.A0b;
        C2N6.A07(str6, "musicPickerMode");
        this.A0b = str6;
        this.A0I = c48720NNd.A0I;
        this.A07 = c48720NNd.A07;
        this.A08 = c48720NNd.A08;
        this.A09 = c48720NNd.A09;
        this.A0A = c48720NNd.A0A;
        this.A0c = c48720NNd.A0c;
        this.A0B = c48720NNd.A0B;
        this.A0C = c48720NNd.A0C;
        this.A0d = c48720NNd.A0d;
        this.A0D = c48720NNd.A0D;
        this.A0e = c48720NNd.A0e;
        this.A01 = c48720NNd.A01;
        this.A0E = c48720NNd.A0E;
        this.A0f = c48720NNd.A0f;
        this.A0O = c48720NNd.A0O;
        this.A0g = c48720NNd.A0g;
        this.A0G = c48720NNd.A0G;
        String str7 = c48720NNd.A0h;
        ECF.A1Y(str7);
        this.A0h = str7;
        String str8 = c48720NNd.A0i;
        this.A0i = str8;
        this.A02 = c48720NNd.A02;
        C271818c c271818cA00 = C271818c.A00(99493);
        if ((str8 == null || str8.length() == 0) && ((str = this.A0Y) == null || str.length() == 0)) {
            A00((C51155Ol7) c271818cA00.get(), this, "illegal_source");
        }
        if (!this.A0m && this.A08 <= 0) {
            A00((C51155Ol7) c271818cA00.get(), this, "illegal_duration");
        }
        int i = this.A0B;
        if (i < 0 && i != -1) {
            A00((C51155Ol7) c271818cA00.get(), this, "illegal_start_time");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(C51155Ol7 c51155Ol7, Object obj, String str) {
        InterfaceC09250Jq interfaceC09250JqA01 = c51155Ol7.A01(str, "MusicTrackParamsSpec");
        if (interfaceC09250JqA01 != null) {
            interfaceC09250JqA01.A8c("model", obj.toString());
            interfaceC09250JqA01.report();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MusicTrackParams) {
                MusicTrackParams musicTrackParams = (MusicTrackParams) obj;
                if (this.A0H != musicTrackParams.A0H || !C24750yX.areEqual(this.A0P, musicTrackParams.A0P) || !C24750yX.areEqual(this.A0Q, musicTrackParams.A0Q) || !C24750yX.areEqual(this.A0R, musicTrackParams.A0R) || !C24750yX.areEqual(this.A0S, musicTrackParams.A0S) || !C24750yX.areEqual(this.A0J, musicTrackParams.A0J) || !C24750yX.areEqual(this.A0K, musicTrackParams.A0K) || !C24750yX.areEqual(this.A0T, musicTrackParams.A0T) || !C24750yX.areEqual(this.A0U, musicTrackParams.A0U) || this.A03 != musicTrackParams.A03 || !C24750yX.areEqual(this.A0L, musicTrackParams.A0L) || !C24750yX.areEqual(this.A0V, musicTrackParams.A0V) || this.A04 != musicTrackParams.A04 || !C24750yX.areEqual(this.A0W, musicTrackParams.A0W) || !C24750yX.areEqual(this.A0X, musicTrackParams.A0X) || this.A0F != musicTrackParams.A0F || !C24750yX.areEqual(this.A0Y, musicTrackParams.A0Y) || this.A0j != musicTrackParams.A0j || this.A05 != musicTrackParams.A05 || this.A06 != musicTrackParams.A06 || this.A0k != musicTrackParams.A0k || this.A0l != musicTrackParams.A0l || this.A0m != musicTrackParams.A0m || this.A0n != musicTrackParams.A0n || this.A0o != musicTrackParams.A0o || this.A0p != musicTrackParams.A0p || this.A0q != musicTrackParams.A0q || !C24750yX.areEqual(this.A0N, musicTrackParams.A0N) || this.A0r != musicTrackParams.A0r || this.A0s != musicTrackParams.A0s || this.A0t != musicTrackParams.A0t || !C24750yX.areEqual(this.A0Z, musicTrackParams.A0Z) || !C24750yX.areEqual(this.A0a, musicTrackParams.A0a) || !C24750yX.areEqual(this.A0M, musicTrackParams.A0M) || this.A00 != musicTrackParams.A00 || !C24750yX.areEqual(this.A0b, musicTrackParams.A0b) || this.A0I != musicTrackParams.A0I || this.A07 != musicTrackParams.A07 || this.A08 != musicTrackParams.A08 || this.A09 != musicTrackParams.A09 || this.A0A != musicTrackParams.A0A || !C24750yX.areEqual(this.A0c, musicTrackParams.A0c) || this.A0B != musicTrackParams.A0B || this.A0C != musicTrackParams.A0C || !C24750yX.areEqual(this.A0d, musicTrackParams.A0d) || this.A0D != musicTrackParams.A0D || !C24750yX.areEqual(this.A0e, musicTrackParams.A0e) || this.A01 != musicTrackParams.A01 || this.A0E != musicTrackParams.A0E || !C24750yX.areEqual(this.A0f, musicTrackParams.A0f) || !C24750yX.areEqual(this.A0O, musicTrackParams.A0O) || !C24750yX.areEqual(this.A0g, musicTrackParams.A0g) || this.A0G != musicTrackParams.A0G || !C24750yX.areEqual(this.A0h, musicTrackParams.A0h) || !C24750yX.areEqual(this.A0i, musicTrackParams.A0i) || this.A02 != musicTrackParams.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(C2N6.A04(this.A0i, C2N6.A04(this.A0h, (C2N6.A04(this.A0g, C2N6.A04(this.A0O, C2N6.A04(this.A0f, (AbstractC36440HSv.A05(C2N6.A04(this.A0e, (C2N6.A04(this.A0d, (((C2N6.A04(this.A0c, (((((((((C2N6.A04(this.A0b, AbstractC36440HSv.A05(C2N6.A04(this.A0M, C2N6.A04(this.A0a, C2N6.A04(this.A0Z, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0N, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((((C2N6.A02(C2N6.A04(this.A0Y, (C2N6.A04(this.A0X, C2N6.A04(this.A0W, (C2N6.A04(this.A0V, C2N6.A04(this.A0L, (C2N6.A04(this.A0U, C2N6.A04(this.A0T, C2N6.A04(this.A0K, C2N6.A04(this.A0J, C2N6.A04(this.A0S, C2N6.A04(this.A0R, C2N6.A04(this.A0Q, C2N6.A04(this.A0P, AbstractC165647oU.A08(this.A0H) + 31)))))))) * 31) + this.A03)) * 31) + this.A04)) * 31) + AbstractC165647oU.A08(this.A0F)), this.A0j) * 31) + this.A05) * 31) + this.A06, this.A0k), this.A0l), this.A0m), this.A0n), this.A0o), this.A0p), this.A0q)), this.A0r), this.A0s), this.A0t)))), this.A00)) * 31) + AbstractC165647oU.A08(this.A0I)) * 31) + this.A07) * 31) + this.A08) * 31) + this.A09) * 31) + this.A0A) * 31) + this.A0B) * 31) + this.A0C) * 31) + this.A0D), this.A01) * 31) + AbstractC165647oU.A08(this.A0E)))) * 31) + ECJ.A01(this.A0G))), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MusicTrackParams{addInspirationActionReason=");
        sbA0k.append(this.A0H);
        sbA0k.append(", aiProductName=");
        sbA0k.append(this.A0P);
        sbA0k.append(", aiPrompt=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", aiPromptSource=");
        sbA0k.append(this.A0R);
        sbA0k.append(", alacornSessionId=");
        sbA0k.append(this.A0S);
        sbA0k.append(", allHighlightTimesInMs=");
        sbA0k.append(this.A0J);
        sbA0k.append(", amplitudes=");
        sbA0k.append(this.A0K);
        sbA0k.append(", artistName=");
        sbA0k.append(this.A0T);
        sbA0k.append(", audioLibraryProduct=");
        sbA0k.append(this.A0U);
        sbA0k.append(", audioSourceType=");
        sbA0k.append(this.A03);
        sbA0k.append(", backgroundColors=");
        sbA0k.append(this.A0L);
        sbA0k.append(", browseSessionId=");
        sbA0k.append(this.A0V);
        sbA0k.append(", completeTrackDurationInMs=");
        sbA0k.append(this.A04);
        sbA0k.append(", coverImageLargeUriString=");
        sbA0k.append(this.A0W);
        sbA0k.append(", coverImageUriString=");
        sbA0k.append(this.A0X);
        sbA0k.append(", culturalMomentEvent=");
        sbA0k.append(this.A0F);
        sbA0k.append(AbstractC165597oP.A00(247));
        sbA0k.append(this.A0Y);
        sbA0k.append(", hasSearchText=");
        sbA0k.append(this.A0j);
        sbA0k.append(", highlightTimeInMs=");
        sbA0k.append(this.A05);
        sbA0k.append(C18M.A00(119));
        sbA0k.append(this.A06);
        sbA0k.append(", isAddedFromSearch=");
        sbA0k.append(this.A0k);
        sbA0k.append(", isAutoAddedTrack=");
        sbA0k.append(this.A0l);
        sbA0k.append(", isDownloading=");
        sbA0k.append(this.A0m);
        sbA0k.append(", isInternalTrack=");
        sbA0k.append(this.A0n);
        sbA0k.append(", isLyricsAvailable=");
        sbA0k.append(this.A0o);
        sbA0k.append(", isMusicTrackInitComplete=");
        sbA0k.append(this.A0p);
        sbA0k.append(", isOwnerOfOriginalAudio=");
        sbA0k.append(this.A0q);
        sbA0k.append(", isPostLevelMusic=");
        sbA0k.append(this.A0N);
        sbA0k.append(", isSongExplicit=");
        sbA0k.append(this.A0r);
        sbA0k.append(", isSoundSyncApplied=");
        sbA0k.append(this.A0s);
        sbA0k.append(", isVolumeManuallyAdjusted=");
        sbA0k.append(this.A0t);
        sbA0k.append(", lyricsCacheId=");
        sbA0k.append(this.A0Z);
        sbA0k.append(", musicAssetId=");
        sbA0k.append(this.A0a);
        sbA0k.append(", musicBeats=");
        sbA0k.append(this.A0M);
        sbA0k.append(", musicIntegratedLoudnessInDb=");
        sbA0k.append(this.A00);
        sbA0k.append(", musicPickerMode=");
        sbA0k.append(this.A0b);
        sbA0k.append(", musicPickerProduct=");
        sbA0k.append(this.A0I);
        sbA0k.append(", musicStickerStyle=");
        sbA0k.append(this.A07);
        sbA0k.append(", musicTrackDurationInMs=");
        sbA0k.append(this.A08);
        sbA0k.append(", musicTrackFadeInTimeInMs=");
        sbA0k.append(this.A09);
        sbA0k.append(", musicTrackFadeOutTimeInMs=");
        sbA0k.append(this.A0A);
        sbA0k.append(", musicTrackSource=");
        sbA0k.append(this.A0c);
        sbA0k.append(", musicTrackStartTimeInMs=");
        sbA0k.append(this.A0B);
        sbA0k.append(", musicVideoEndTimeMs=");
        sbA0k.append(this.A0C);
        sbA0k.append(", musicVideoId=");
        sbA0k.append(this.A0d);
        sbA0k.append(", musicVideoStartTimeMs=");
        sbA0k.append(this.A0D);
        sbA0k.append(", musicVideoUriString=");
        sbA0k.append(this.A0e);
        sbA0k.append(", musicVolumeAdjustmentInDB=");
        sbA0k.append(this.A01);
        sbA0k.append(", saveSource=");
        sbA0k.append(this.A0E);
        sbA0k.append(", sectionTagId=");
        sbA0k.append(this.A0f);
        sbA0k.append(", selectionIndex=");
        sbA0k.append(this.A0O);
        sbA0k.append(", songId=");
        sbA0k.append(this.A0g);
        sbA0k.append(", songMonetizationInfo=");
        sbA0k.append(this.A0G);
        sbA0k.append(", title=");
        sbA0k.append(this.A0h);
        sbA0k.append(", uriString=");
        sbA0k.append(this.A0i);
        sbA0k.append(", videoVolumeAdjustmentInDB=");
        sbA0k.append(this.A02);
        return C18O.A0n(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A0H);
        C18P.A10(parcel, this.A0P);
        C18P.A10(parcel, this.A0Q);
        C18P.A10(parcel, this.A0R);
        C18P.A10(parcel, this.A0S);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A0J);
        while (c4ggA0a.hasNext()) {
            parcel.writeInt(C18P.A08(c4ggA0a));
        }
        ImmutableList immutableList = this.A0K;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                AbstractC36440HSv.A0u(parcel, c4ggA16);
            }
        }
        parcel.writeString(this.A0T);
        parcel.writeString(this.A0U);
        parcel.writeInt(this.A03);
        ImmutableList immutableList2 = this.A0L;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                C18O.A0z(parcel, c4ggA162);
            }
        }
        parcel.writeString(this.A0V);
        parcel.writeInt(this.A04);
        C18P.A10(parcel, this.A0W);
        C18P.A10(parcel, this.A0X);
        C18P.A0x(parcel, this.A0F);
        C18P.A10(parcel, this.A0Y);
        parcel.writeInt(this.A0j ? 1 : 0);
        parcel.writeInt(this.A05);
        parcel.writeInt(this.A06);
        parcel.writeInt(this.A0k ? 1 : 0);
        parcel.writeInt(this.A0l ? 1 : 0);
        parcel.writeInt(this.A0m ? 1 : 0);
        parcel.writeInt(this.A0n ? 1 : 0);
        parcel.writeInt(this.A0o ? 1 : 0);
        parcel.writeInt(this.A0p ? 1 : 0);
        parcel.writeInt(this.A0q ? 1 : 0);
        AbstractC93764aE.A0o(parcel, this.A0N);
        parcel.writeInt(this.A0r ? 1 : 0);
        parcel.writeInt(this.A0s ? 1 : 0);
        parcel.writeInt(this.A0t ? 1 : 0);
        C18P.A10(parcel, this.A0Z);
        parcel.writeString(this.A0a);
        ImmutableList immutableList3 = this.A0M;
        if (immutableList3 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA163 = ECK.A16(parcel, immutableList3);
            while (c4ggA163.hasNext()) {
                ((MusicBeatModel) c4ggA163.next()).writeToParcel(parcel, i);
            }
        }
        parcel.writeFloat(this.A00);
        parcel.writeString(this.A0b);
        C18P.A0x(parcel, this.A0I);
        parcel.writeInt(this.A07);
        parcel.writeInt(this.A08);
        parcel.writeInt(this.A09);
        parcel.writeInt(this.A0A);
        C18P.A10(parcel, this.A0c);
        parcel.writeInt(this.A0B);
        parcel.writeInt(this.A0C);
        C18P.A10(parcel, this.A0d);
        parcel.writeInt(this.A0D);
        C18P.A10(parcel, this.A0e);
        parcel.writeFloat(this.A01);
        C18P.A0x(parcel, this.A0E);
        C18P.A10(parcel, this.A0f);
        C18P.A0z(parcel, this.A0O);
        C18P.A10(parcel, this.A0g);
        C18P.A0x(parcel, this.A0G);
        parcel.writeString(this.A0h);
        C18P.A10(parcel, this.A0i);
        parcel.writeFloat(this.A02);
    }
}
