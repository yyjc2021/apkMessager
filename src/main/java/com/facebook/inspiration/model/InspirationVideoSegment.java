package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.audiosharing.model.AudioTranscriptionParam;
import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.ipc.media.data.metaverse.MetaGalleryMetadata;
import com.facebook.photos.creativeediting.model.VideoTrimParams;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C2N6;
import p000X.C38151ky;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51155Ol7;
import p000X.C54144QqG;
import p000X.ECJ;
import p000X.ECL;
import p000X.EnumC39391nP;
import p000X.InterfaceC09250Jq;
import p000X.PeB;
import p000X.PhT;
import p000X.Qj1;
import p000X.QlH;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationVideoSegment implements Parcelable {
    public static volatile PhT A0a;
    public static volatile VideoSegmentContext A0b;
    public static volatile MediaData A0c;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(89);
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public InspirationEffectWithSource A04;
    public PhT A05;
    public VideoSegmentContext A06;
    public InspirationZoomCropParams A07;
    public InspirationZoomCropParams A08;
    public InspirationZoomCropParams A09;
    public MediaData A0A;
    public MediaData A0B;
    public MediaData A0C;
    public MetaGalleryMetadata A0D;
    public VideoTrimParams A0E;
    public VideoTrimParams A0F;
    public ImmutableList A0G;
    public ImmutableMap A0H;
    public Boolean A0I;
    public Integer A0J;
    public Integer A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public Set A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:132:0x0018 A[Catch: Exception -> 0x028e, TryCatch #0 {Exception -> 0x028e, blocks: (B:128:0x0005, B:130:0x000d, B:131:0x0015, B:132:0x0018, B:136:0x0025, B:138:0x002d, B:139:0x0035, B:141:0x003e, B:142:0x0049, B:144:0x0051, B:145:0x0058, B:147:0x0061, B:148:0x0068, B:150:0x0070, B:151:0x0077, B:153:0x007f, B:154:0x0086, B:156:0x008e, B:157:0x0095, B:159:0x009e, B:160:0x00a6, B:162:0x00ae, B:163:0x00b6, B:165:0x00be, B:166:0x00c6, B:168:0x00cf, B:169:0x00d7, B:171:0x00df, B:172:0x00e7, B:174:0x00ef, B:175:0x00f7, B:177:0x00ff, B:178:0x0107, B:180:0x010f, B:181:0x0117, B:183:0x0120, B:184:0x0128, B:186:0x0130, B:187:0x0138, B:189:0x0140, B:190:0x0148, B:192:0x0150, B:193:0x0158, B:195:0x0160, B:196:0x0170, B:198:0x0179, B:199:0x0181, B:201:0x018a, B:202:0x0196, B:204:0x019e, B:205:0x01a6, B:207:0x01ae, B:208:0x01b6, B:210:0x01bf, B:211:0x01c7, B:213:0x01d0, B:214:0x01dd, B:216:0x01e6, B:217:0x01ee, B:219:0x01f7, B:220:0x0207, B:222:0x020f, B:223:0x0217, B:225:0x021f, B:226:0x0227, B:228:0x022f, B:229:0x0237, B:231:0x023f, B:232:0x0247, B:234:0x024f, B:235:0x0257, B:237:0x025f, B:238:0x026b, B:240:0x0273, B:133:0x001b), top: B:246:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Qj1 qj1 = new Qj1();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2089127268:
                                if (!strA0q.equals("audio_transcription_params")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    ImmutableMap immutableMapA0Z = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), AudioTranscriptionParam.class);
                                    qj1.A0H = immutableMapA0Z;
                                    C2N6.A07(immutableMapA0Z, "audioTranscriptionParams");
                                    break;
                                }
                            case -2013362483:
                                if (strA0q.equals("smart_trim_params")) {
                                    qj1.A0E = (VideoTrimParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, VideoTrimParams.class);
                                    break;
                                }
                                break;
                            case -2009520474:
                                if (strA0q.equals("captured_speed")) {
                                    qj1.A00 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -1717596118:
                                if (strA0q.equals("selected_effect_with_source")) {
                                    qj1.A04 = AbstractC50866Og1.A0M(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1477285131:
                                if (strA0q.equals("is_camera_front_facing")) {
                                    qj1.A0I = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1468661111:
                                if (strA0q.equals("effect_id")) {
                                    qj1.A0L = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1399009967:
                                if (strA0q.equals("is_auto_enhance_applied")) {
                                    qj1.A0S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1367159727:
                                if (strA0q.equals("video_crop_params")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoCropParams.class);
                                    qj1.A0G = immutableListA01;
                                    C2N6.A07(immutableListA01, "videoCropParams");
                                    break;
                                }
                                break;
                            case -1061235957:
                                if (strA0q.equals("transition_in_id")) {
                                    qj1.A0M = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1002066721:
                                if (strA0q.equals("video_segment_context")) {
                                    qj1.A01((VideoSegmentContext) AbstractC39481nm.A03(abstractC78133k5, c4mv, VideoSegmentContext.class));
                                    break;
                                }
                                break;
                            case -973056833:
                                if (strA0q.equals("transition_duration_in_ms")) {
                                    qj1.A0J = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -930302381:
                                if (strA0q.equals("original_media_data")) {
                                    qj1.A0C = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -744754989:
                                if (strA0q.equals("is_recorded_with_music_track_params")) {
                                    qj1.A0T = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -529233281:
                                if (strA0q.equals("video_trim_params")) {
                                    qj1.A0F = (VideoTrimParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, VideoTrimParams.class);
                                    break;
                                }
                                break;
                            case -497438517:
                                if (strA0q.equals("underlay_gradient_bottom_color")) {
                                    qj1.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -481912821:
                                if (strA0q.equals("inspiration_media_source")) {
                                    PhT phTA0O = AbstractC50866Og1.A0O(abstractC78133k5, c4mv);
                                    qj1.A05 = phTA0O;
                                    C2N6.A07(phTA0O, "inspirationMediaSource");
                                    Qj1.A00(qj1, "inspirationMediaSource");
                                    break;
                                }
                                break;
                            case -470399902:
                                if (strA0q.equals("is_reshot")) {
                                    qj1.A0V = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -353472868:
                                if (strA0q.equals("is_video_from_a_c_r")) {
                                    qj1.A0X = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -222301871:
                                if (strA0q.equals("pending_zoom_crop_params")) {
                                    qj1.A08 = AbstractC50866Og1.A0R(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 78860888:
                                if (strA0q.equals("transition_duration_out_ms")) {
                                    qj1.A0K = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 124617669:
                                if (strA0q.equals("is_split")) {
                                    qj1.A0W = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 360732281:
                                if (strA0q.equals("is_reset_zoom_crop_enabled")) {
                                    qj1.A0U = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 432382871:
                                if (strA0q.equals("is_video_mirrored")) {
                                    qj1.A0Y = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 515222405:
                                if (strA0q.equals("backup_manual_zoom_crop_params")) {
                                    qj1.A07 = AbstractC50866Og1.A0R(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 812409085:
                                if (strA0q.equals("underlay_gradient_top_color")) {
                                    qj1.A03 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1034049345:
                                if (strA0q.equals("did_have_speed_tool_impression")) {
                                    qj1.A0P = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1154224509:
                                if (strA0q.equals("has_audio_track")) {
                                    qj1.A0Q = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1291294633:
                                if (strA0q.equals("zoom_crop_params")) {
                                    qj1.A09 = AbstractC50866Og1.A0R(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1297158776:
                                if (strA0q.equals("is_a_c_r_from_memories")) {
                                    qj1.A0R = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1469368202:
                                if (strA0q.equals("custom_preview_media_data")) {
                                    qj1.A0A = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1514587547:
                                if (strA0q.equals("is_video_segment_added")) {
                                    qj1.A0Z = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1640279510:
                                if (strA0q.equals("transition_out_id")) {
                                    qj1.A0N = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1860737858:
                                if (strA0q.equals("auto_enhance_strength")) {
                                    qj1.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1887920817:
                                if (strA0q.equals("video_meta_gallery_info")) {
                                    qj1.A0D = (MetaGalleryMetadata) AbstractC39481nm.A03(abstractC78133k5, c4mv, MetaGalleryMetadata.class);
                                    break;
                                }
                                break;
                            case 1939375909:
                                if (strA0q.equals("media_data")) {
                                    qj1.A03(AbstractC50866Og1.A0U(abstractC78133k5, c4mv));
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationVideoSegment.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationVideoSegment(qj1);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationVideoSegment inspirationVideoSegment = (InspirationVideoSegment) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoSegment.A0H, "audio_transcription_params");
            int i = inspirationVideoSegment.A01;
            c4mk.A16("auto_enhance_strength");
            c4mk.A0q(i);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoSegment.A07, "backup_manual_zoom_crop_params");
            float f = inspirationVideoSegment.A00;
            c4mk.A16("captured_speed");
            c4mk.A0p(f);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoSegment.A0A, "custom_preview_media_data");
            boolean z = inspirationVideoSegment.A0P;
            c4mk.A16("did_have_speed_tool_impression");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "effect_id", inspirationVideoSegment.A0L);
            boolean z2 = inspirationVideoSegment.A0Q;
            c4mk.A16("has_audio_track");
            c4mk.A1D(z2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoSegment.A00(), "inspiration_media_source");
            boolean z3 = inspirationVideoSegment.A0R;
            c4mk.A16("is_a_c_r_from_memories");
            c4mk.A1D(z3);
            boolean z4 = inspirationVideoSegment.A0S;
            c4mk.A16("is_auto_enhance_applied");
            c4mk.A1D(z4);
            AbstractC39481nm.A09(c4mk, inspirationVideoSegment.A0I, "is_camera_front_facing");
            boolean z5 = inspirationVideoSegment.A0T;
            c4mk.A16("is_recorded_with_music_track_params");
            c4mk.A1D(z5);
            boolean z6 = inspirationVideoSegment.A0U;
            c4mk.A16("is_reset_zoom_crop_enabled");
            c4mk.A1D(z6);
            boolean z7 = inspirationVideoSegment.A0V;
            c4mk.A16("is_reshot");
            c4mk.A1D(z7);
            boolean z8 = inspirationVideoSegment.A0W;
            c4mk.A16("is_split");
            c4mk.A1D(z8);
            boolean z9 = inspirationVideoSegment.A0X;
            c4mk.A16("is_video_from_a_c_r");
            c4mk.A1D(z9);
            boolean z10 = inspirationVideoSegment.A0Y;
            c4mk.A16("is_video_mirrored");
            c4mk.A1D(z10);
            boolean z11 = inspirationVideoSegment.A0Z;
            c4mk.A16("is_video_segment_added");
            c4mk.A1D(z11);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoSegment.A02(), "media_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoSegment.A0C, "original_media_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoSegment.A08, "pending_zoom_crop_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoSegment.A04, "selected_effect_with_source");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoSegment.A0E, "smart_trim_params");
            AbstractC39481nm.A0C(c4mk, inspirationVideoSegment.A0J, "transition_duration_in_ms");
            AbstractC39481nm.A0C(c4mk, inspirationVideoSegment.A0K, "transition_duration_out_ms");
            AbstractC39481nm.A0E(c4mk, "transition_in_id", inspirationVideoSegment.A0M);
            AbstractC39481nm.A0E(c4mk, "transition_out_id", inspirationVideoSegment.A0N);
            int i2 = inspirationVideoSegment.A02;
            c4mk.A16("underlay_gradient_bottom_color");
            c4mk.A0q(i2);
            int i3 = inspirationVideoSegment.A03;
            c4mk.A16("underlay_gradient_top_color");
            c4mk.A0q(i3);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "video_crop_params", inspirationVideoSegment.A0G);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoSegment.A0D, "video_meta_gallery_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoSegment.A01(), "video_segment_context");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoSegment.A0F, "video_trim_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoSegment.A09, "zoom_crop_params");
            c4mk.A0j();
        }
    }

    public InspirationVideoSegment(Qj1 qj1) {
        InterfaceC09250Jq interfaceC09250JqA01;
        ImmutableMap immutableMap = qj1.A0H;
        C2N6.A07(immutableMap, "audioTranscriptionParams");
        this.A0H = immutableMap;
        this.A01 = qj1.A01;
        this.A07 = qj1.A07;
        this.A00 = qj1.A00;
        this.A0A = qj1.A0A;
        this.A0P = qj1.A0P;
        this.A0L = qj1.A0L;
        this.A0Q = qj1.A0Q;
        this.A05 = qj1.A05;
        this.A0R = qj1.A0R;
        this.A0S = qj1.A0S;
        this.A0I = qj1.A0I;
        this.A0T = qj1.A0T;
        this.A0U = qj1.A0U;
        this.A0V = qj1.A0V;
        this.A0W = qj1.A0W;
        this.A0X = qj1.A0X;
        this.A0Y = qj1.A0Y;
        this.A0Z = qj1.A0Z;
        this.A0B = qj1.A0B;
        this.A0C = qj1.A0C;
        this.A08 = qj1.A08;
        this.A04 = qj1.A04;
        this.A0E = qj1.A0E;
        this.A0J = qj1.A0J;
        this.A0K = qj1.A0K;
        this.A0M = qj1.A0M;
        this.A0N = qj1.A0N;
        this.A02 = qj1.A02;
        this.A03 = qj1.A03;
        ImmutableList immutableList = qj1.A0G;
        C2N6.A07(immutableList, "videoCropParams");
        this.A0G = immutableList;
        this.A0D = qj1.A0D;
        this.A06 = qj1.A06;
        this.A0F = qj1.A0F;
        this.A09 = qj1.A09;
        this.A0O = Collections.unmodifiableSet(qj1.A0O);
        MediaData mediaDataA02 = A02();
        if (mediaDataA02.type == PeB.A04 && mediaDataA02.videoDurationMs <= 0 && (interfaceC09250JqA01 = ((C51155Ol7) C272118f.A01(99493)).A01("invalid_video_duration", "InspirationVideoSegment")) != null) {
            interfaceC09250JqA01.A8b(TraceFieldType.Duration, mediaDataA02.videoDurationMs);
            interfaceC09250JqA01.report();
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PhT A00() {
        if (this.A0O.contains("inspirationMediaSource")) {
            return this.A05;
        }
        if (A0a == null) {
            synchronized (this) {
                if (A0a == null) {
                    A0a = PhT.A0a;
                }
            }
        }
        return A0a;
    }

    public VideoSegmentContext A01() {
        if (this.A0O.contains("videoSegmentContext")) {
            return this.A06;
        }
        if (A0b == null) {
            synchronized (this) {
                if (A0b == null) {
                    A0b = new VideoSegmentContext(null, null, null, null, 0, 0);
                }
            }
        }
        return A0b;
    }

    public MediaData A02() {
        if (this.A0O.contains("mediaData")) {
            return this.A0B;
        }
        if (A0c == null) {
            synchronized (this) {
                if (A0c == null) {
                    A0c = QlH.A00();
                }
            }
        }
        return A0c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationVideoSegment) {
                InspirationVideoSegment inspirationVideoSegment = (InspirationVideoSegment) obj;
                if (!C24750yX.areEqual(this.A0H, inspirationVideoSegment.A0H) || this.A01 != inspirationVideoSegment.A01 || !C24750yX.areEqual(this.A07, inspirationVideoSegment.A07) || this.A00 != inspirationVideoSegment.A00 || !C24750yX.areEqual(this.A0A, inspirationVideoSegment.A0A) || this.A0P != inspirationVideoSegment.A0P || !C24750yX.areEqual(this.A0L, inspirationVideoSegment.A0L) || this.A0Q != inspirationVideoSegment.A0Q || A00() != inspirationVideoSegment.A00() || this.A0R != inspirationVideoSegment.A0R || this.A0S != inspirationVideoSegment.A0S || !C24750yX.areEqual(this.A0I, inspirationVideoSegment.A0I) || this.A0T != inspirationVideoSegment.A0T || this.A0U != inspirationVideoSegment.A0U || this.A0V != inspirationVideoSegment.A0V || this.A0W != inspirationVideoSegment.A0W || this.A0X != inspirationVideoSegment.A0X || this.A0Y != inspirationVideoSegment.A0Y || this.A0Z != inspirationVideoSegment.A0Z || !C24750yX.areEqual(A02(), inspirationVideoSegment.A02()) || !C24750yX.areEqual(this.A0C, inspirationVideoSegment.A0C) || !C24750yX.areEqual(this.A08, inspirationVideoSegment.A08) || !C24750yX.areEqual(this.A04, inspirationVideoSegment.A04) || !C24750yX.areEqual(this.A0E, inspirationVideoSegment.A0E) || !C24750yX.areEqual(this.A0J, inspirationVideoSegment.A0J) || !C24750yX.areEqual(this.A0K, inspirationVideoSegment.A0K) || !C24750yX.areEqual(this.A0M, inspirationVideoSegment.A0M) || !C24750yX.areEqual(this.A0N, inspirationVideoSegment.A0N) || this.A02 != inspirationVideoSegment.A02 || this.A03 != inspirationVideoSegment.A03 || !C24750yX.areEqual(this.A0G, inspirationVideoSegment.A0G) || !C24750yX.areEqual(this.A0D, inspirationVideoSegment.A0D) || !C24750yX.areEqual(A01(), inspirationVideoSegment.A01()) || !C24750yX.areEqual(this.A0F, inspirationVideoSegment.A0F) || !C24750yX.areEqual(this.A09, inspirationVideoSegment.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A09, C2N6.A04(this.A0F, C2N6.A04(A01(), C2N6.A04(this.A0D, C2N6.A04(this.A0G, (((C2N6.A04(this.A0N, C2N6.A04(this.A0M, C2N6.A04(this.A0K, C2N6.A04(this.A0J, C2N6.A04(this.A0E, C2N6.A04(this.A04, C2N6.A04(this.A08, C2N6.A04(this.A0C, C2N6.A04(A02(), C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0I, C2N6.A02(C2N6.A02((C2N6.A02(C2N6.A04(this.A0L, C2N6.A02(C2N6.A04(this.A0A, AbstractC36440HSv.A05(C2N6.A04(this.A07, (C2N6.A03(this.A0H) * 31) + this.A01), this.A00)), this.A0P)), this.A0Q) * 31) + AbstractC165647oU.A08(A00()), this.A0R), this.A0S)), this.A0T), this.A0U), this.A0V), this.A0W), this.A0X), this.A0Y), this.A0Z)))))))))) * 31) + this.A02) * 31) + this.A03)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0Y = ECJ.A0Y(parcel, this.A0H);
        while (c4ggA0Y.hasNext()) {
            ((AudioTranscriptionParam) ECL.A0B(parcel, c4ggA0Y)).writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A01);
        AbstractC50866Og1.A0y(parcel, this.A07, i);
        parcel.writeFloat(this.A00);
        AbstractC50866Og1.A0z(parcel, this.A0A, i);
        parcel.writeInt(this.A0P ? 1 : 0);
        C18P.A10(parcel, this.A0L);
        parcel.writeInt(this.A0Q ? 1 : 0);
        C18P.A0x(parcel, this.A05);
        parcel.writeInt(this.A0R ? 1 : 0);
        parcel.writeInt(this.A0S ? 1 : 0);
        AbstractC93764aE.A0o(parcel, this.A0I);
        parcel.writeInt(this.A0T ? 1 : 0);
        parcel.writeInt(this.A0U ? 1 : 0);
        parcel.writeInt(this.A0V ? 1 : 0);
        parcel.writeInt(this.A0W ? 1 : 0);
        parcel.writeInt(this.A0X ? 1 : 0);
        parcel.writeInt(this.A0Y ? 1 : 0);
        parcel.writeInt(this.A0Z ? 1 : 0);
        AbstractC50866Og1.A0z(parcel, this.A0B, i);
        AbstractC50866Og1.A0z(parcel, this.A0C, i);
        AbstractC50866Og1.A0y(parcel, this.A08, i);
        C18P.A0w(parcel, this.A04, i);
        AbstractC50866Og1.A11(parcel, this.A0E, i);
        C18P.A0y(parcel, this.A0J);
        C18P.A0y(parcel, this.A0K);
        C18P.A10(parcel, this.A0M);
        C18P.A10(parcel, this.A0N);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A0G);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((InspirationVideoCropParams) c4ggA0a.next(), i);
        }
        MetaGalleryMetadata metaGalleryMetadata = this.A0D;
        if (metaGalleryMetadata == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            metaGalleryMetadata.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A06, i);
        AbstractC50866Og1.A11(parcel, this.A0F, i);
        AbstractC50866Og1.A0y(parcel, this.A09, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0O);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
