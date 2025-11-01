package com.facebook.video.creativeediting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.imagetovideo.model.VideoConversionConfiguration;
import com.facebook.inspiration.model.InspirationVideoTemplateVideoIGLUEffect;
import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.facebook.photos.creativeediting.model.DoodleParams;
import com.facebook.photos.creativeediting.model.MusicSaveParams;
import com.facebook.photos.creativeediting.model.MusicTrackParams;
import com.facebook.photos.creativeediting.model.RemixParams;
import com.facebook.photos.creativeediting.model.StoryBackgroundGradientColor;
import com.facebook.photos.creativeediting.model.VideoTrimParams;
import com.facebook.photos.creativeediting.model.audio.AudioTrackParams;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.facebook.spherical.video.model.KeyframeParams;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51248OoS;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.QLF;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class VideoCreativeEditingData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(88);
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public VideoConversionConfiguration A04;
    public InspirationZoomCropParams A05;
    public MusicSaveParams A06;
    public MusicTrackParams A07;
    public RemixParams A08;
    public StoryBackgroundGradientColor A09;
    public VideoTrimParams A0A;
    public PersistableRect A0B;
    public ImmutableList A0C;
    public ImmutableList A0D;
    public ImmutableList A0E;
    public ImmutableList A0F;
    public ImmutableList A0G;
    public ImmutableList A0H;
    public ImmutableList A0I;
    public Float A0J;
    public Float A0K;
    public Integer A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x025c, TryCatch #0 {Exception -> 0x025c, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x002d, B:14:0x0034, B:16:0x003d, B:17:0x0044, B:19:0x004c, B:20:0x005a, B:22:0x0062, B:23:0x0069, B:25:0x0071, B:26:0x0078, B:28:0x0080, B:29:0x0087, B:31:0x008f, B:32:0x009e, B:34:0x00a6, B:35:0x00ae, B:37:0x00b7, B:38:0x00bf, B:40:0x00c7, B:41:0x00d6, B:43:0x00df, B:44:0x00e7, B:46:0x00ef, B:47:0x00f7, B:49:0x0100, B:50:0x010a, B:52:0x0112, B:53:0x011e, B:55:0x0126, B:56:0x0132, B:58:0x013a, B:59:0x0146, B:61:0x014e, B:62:0x0156, B:64:0x015f, B:65:0x016b, B:67:0x0174, B:68:0x017c, B:70:0x0184, B:71:0x018c, B:73:0x0194, B:74:0x01a3, B:76:0x01ab, B:77:0x01b3, B:79:0x01bb, B:80:0x01c3, B:82:0x01cc, B:83:0x01d4, B:85:0x01dd, B:86:0x01e9, B:88:0x01f1, B:89:0x01f9, B:91:0x0201, B:92:0x020d, B:94:0x0216, B:95:0x0226, B:97:0x022e, B:98:0x0236, B:100:0x023e, B:101:0x0246, B:103:0x024e, B:8:0x001b), top: B:109:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QLF qlf = new QLF();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1952773270:
                                if (!strA0q.equals("overlay_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    qlf.A0P = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1541508650:
                                if (strA0q.equals("camera_capture_mode")) {
                                    qlf.A0M = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1477285131:
                                if (strA0q.equals("is_camera_front_facing")) {
                                    qlf.A0S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1313810151:
                                if (strA0q.equals("video_segments_list")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, VideoSegmentHolder.class);
                                    qlf.A0I = immutableListA01;
                                    C2N6.A07(immutableListA01, "videoSegmentsList");
                                    break;
                                }
                                break;
                            case -1255457938:
                                if (strA0q.equals("music_save_params")) {
                                    qlf.A06 = (MusicSaveParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, MusicSaveParams.class);
                                    break;
                                }
                                break;
                            case -716581678:
                                if (strA0q.equals("rotation_angle")) {
                                    qlf.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -529233281:
                                if (strA0q.equals("video_trim_params")) {
                                    qlf.A0A = (VideoTrimParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, VideoTrimParams.class);
                                    break;
                                }
                                break;
                            case -497438517:
                                if (strA0q.equals("underlay_gradient_bottom_color")) {
                                    qlf.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -406417155:
                                if (strA0q.equals("overlay_uri")) {
                                    qlf.A0Q = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -167584494:
                                if (strA0q.equals("is_video_muted")) {
                                    qlf.A0U = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 23286762:
                                if (strA0q.equals("iglu_effects")) {
                                    ImmutableList immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoTemplateVideoIGLUEffect.class);
                                    qlf.A0E = immutableListA012;
                                    C2N6.A07(immutableListA012, "igluEffects");
                                    break;
                                }
                                break;
                            case 155868238:
                                if (strA0q.equals("audio_enhancement_adjustment_amount")) {
                                    qlf.A0J = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 271800419:
                                if (strA0q.equals("video_volume_adjustment_in_percentage")) {
                                    qlf.A0K = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 305061073:
                                if (strA0q.equals("video_conversion_configuration")) {
                                    qlf.A04 = (VideoConversionConfiguration) AbstractC39481nm.A03(abstractC78133k5, c4mv, VideoConversionConfiguration.class);
                                    break;
                                }
                                break;
                            case 352930088:
                                if (strA0q.equals("ml_media_tracking_id")) {
                                    qlf.A0O = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 374659900:
                                if (strA0q.equals("remix_params")) {
                                    qlf.A08 = (RemixParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, RemixParams.class);
                                    break;
                                }
                                break;
                            case 442930683:
                                if (strA0q.equals("story_background_gradient_color")) {
                                    qlf.A09 = (StoryBackgroundGradientColor) AbstractC39481nm.A03(abstractC78133k5, c4mv, StoryBackgroundGradientColor.class);
                                    break;
                                }
                                break;
                            case 478374612:
                                if (strA0q.equals("music_track_params")) {
                                    qlf.A07 = (MusicTrackParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, MusicTrackParams.class);
                                    break;
                                }
                                break;
                            case 541260895:
                                if (strA0q.equals("video_media_clip_metadata")) {
                                    qlf.A0H = AbstractC39481nm.A01(abstractC78133k5, c4mv, ClipMetaData.class);
                                    break;
                                }
                                break;
                            case 635559906:
                                if (strA0q.equals("output_aspect_ratio")) {
                                    qlf.A00 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 812409085:
                                if (strA0q.equals("underlay_gradient_top_color")) {
                                    qlf.A03 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1149650115:
                                if (strA0q.equals("audio_track_params")) {
                                    ImmutableList immutableListA013 = AbstractC39481nm.A01(abstractC78133k5, c4mv, AudioTrackParams.class);
                                    qlf.A0C = immutableListA013;
                                    C2N6.A07(immutableListA013, "audioTrackParams");
                                    break;
                                }
                                break;
                            case 1291294633:
                                if (strA0q.equals("zoom_crop_params")) {
                                    qlf.A05 = AbstractC50866Og1.A0R(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1293906483:
                                if (strA0q.equals("crop_rect")) {
                                    qlf.A0B = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1327938961:
                                if (strA0q.equals("doodle_params_list")) {
                                    ImmutableList immutableListA014 = AbstractC39481nm.A01(abstractC78133k5, c4mv, DoodleParams.class);
                                    qlf.A0D = immutableListA014;
                                    C2N6.A07(immutableListA014, "doodleParamsList");
                                    break;
                                }
                                break;
                            case 1572217992:
                                if (strA0q.equals("is_optimistic_renderers_disabled")) {
                                    qlf.A0T = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1714674799:
                                if (strA0q.equals("display_uri")) {
                                    qlf.A0N = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1729526711:
                                if (strA0q.equals("should_flip_horizontally")) {
                                    qlf.A0V = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1956085828:
                                if (strA0q.equals("persisted_renderers")) {
                                    ImmutableList immutableListA015 = AbstractC39481nm.A01(abstractC78133k5, c4mv, PersistedGLRenderer.class);
                                    qlf.A0G = immutableListA015;
                                    C2N6.A07(immutableListA015, "persistedRenderers");
                                    break;
                                }
                                break;
                            case 2107996302:
                                if (strA0q.equals("template_style_id")) {
                                    qlf.A0L = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 2144729101:
                                if (strA0q.equals("enable_gradient_background_on_media_composition")) {
                                    qlf.A0R = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, VideoCreativeEditingData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new VideoCreativeEditingData(qlf);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            VideoCreativeEditingData videoCreativeEditingData = (VideoCreativeEditingData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0B(c4mk, videoCreativeEditingData.A0J, "audio_enhancement_adjustment_amount");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "audio_track_params", videoCreativeEditingData.A0C);
            AbstractC39481nm.A0E(c4mk, "camera_capture_mode", videoCreativeEditingData.A0M);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, videoCreativeEditingData.A0B, "crop_rect");
            AbstractC39481nm.A0E(c4mk, "display_uri", videoCreativeEditingData.A0N);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "doodle_params_list", videoCreativeEditingData.A0D);
            boolean z = videoCreativeEditingData.A0R;
            c4mk.A16("enable_gradient_background_on_media_composition");
            c4mk.A1D(z);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "iglu_effects", videoCreativeEditingData.A0E);
            boolean z2 = videoCreativeEditingData.A0S;
            c4mk.A16("is_camera_front_facing");
            c4mk.A1D(z2);
            boolean z3 = videoCreativeEditingData.A0T;
            c4mk.A16("is_optimistic_renderers_disabled");
            c4mk.A1D(z3);
            boolean z4 = videoCreativeEditingData.A0U;
            c4mk.A16("is_video_muted");
            c4mk.A1D(z4);
            AbstractC39481nm.A0E(c4mk, "ml_media_tracking_id", videoCreativeEditingData.A0O);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, videoCreativeEditingData.A06, "music_save_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, videoCreativeEditingData.A07, "music_track_params");
            float f = videoCreativeEditingData.A00;
            c4mk.A16("output_aspect_ratio");
            c4mk.A0p(f);
            AbstractC39481nm.A0E(c4mk, "overlay_id", videoCreativeEditingData.A0P);
            AbstractC39481nm.A0E(c4mk, "overlay_uri", videoCreativeEditingData.A0Q);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "persisted_renderers", videoCreativeEditingData.A0G);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, videoCreativeEditingData.A08, "remix_params");
            int i = videoCreativeEditingData.A01;
            c4mk.A16("rotation_angle");
            c4mk.A0q(i);
            boolean z5 = videoCreativeEditingData.A0V;
            c4mk.A16("should_flip_horizontally");
            c4mk.A1D(z5);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, videoCreativeEditingData.A09, "story_background_gradient_color");
            AbstractC39481nm.A0C(c4mk, videoCreativeEditingData.A0L, "template_style_id");
            int i2 = videoCreativeEditingData.A02;
            c4mk.A16("underlay_gradient_bottom_color");
            c4mk.A0q(i2);
            int i3 = videoCreativeEditingData.A03;
            c4mk.A16("underlay_gradient_top_color");
            c4mk.A0q(i3);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, videoCreativeEditingData.A04, "video_conversion_configuration");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "video_media_clip_metadata", videoCreativeEditingData.A0H);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "video_segments_list", videoCreativeEditingData.A0I);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, videoCreativeEditingData.A0A, "video_trim_params");
            AbstractC39481nm.A0B(c4mk, videoCreativeEditingData.A0K, "video_volume_adjustment_in_percentage");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, videoCreativeEditingData.A05, "zoom_crop_params");
            c4mk.A0j();
        }
    }

    public VideoCreativeEditingData(QLF qlf) {
        this.A0J = qlf.A0J;
        ImmutableList immutableList = qlf.A0C;
        C2N6.A07(immutableList, "audioTrackParams");
        this.A0C = immutableList;
        this.A0M = qlf.A0M;
        this.A0B = qlf.A0B;
        this.A0N = qlf.A0N;
        ImmutableList immutableList2 = qlf.A0D;
        C2N6.A07(immutableList2, "doodleParamsList");
        this.A0D = immutableList2;
        this.A0R = qlf.A0R;
        ImmutableList immutableList3 = qlf.A0E;
        C2N6.A07(immutableList3, "igluEffects");
        this.A0E = immutableList3;
        this.A0S = qlf.A0S;
        this.A0T = qlf.A0T;
        this.A0U = qlf.A0U;
        ImmutableList immutableList4 = qlf.A0F;
        C2N6.A07(immutableList4, "keyframes");
        this.A0F = immutableList4;
        this.A0O = qlf.A0O;
        this.A06 = qlf.A06;
        this.A07 = qlf.A07;
        this.A00 = qlf.A00;
        this.A0P = qlf.A0P;
        this.A0Q = qlf.A0Q;
        ImmutableList immutableList5 = qlf.A0G;
        C2N6.A07(immutableList5, "persistedRenderers");
        this.A0G = immutableList5;
        this.A08 = qlf.A08;
        this.A01 = qlf.A01;
        this.A0V = qlf.A0V;
        this.A09 = qlf.A09;
        this.A0L = qlf.A0L;
        this.A02 = qlf.A02;
        this.A03 = qlf.A03;
        this.A04 = qlf.A04;
        this.A0H = qlf.A0H;
        ImmutableList immutableList6 = qlf.A0I;
        C2N6.A07(immutableList6, "videoSegmentsList");
        this.A0I = immutableList6;
        this.A0A = qlf.A0A;
        this.A0K = qlf.A0K;
        this.A05 = qlf.A05;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static p000X.QLF A00(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r2v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoCreativeEditingData) {
                VideoCreativeEditingData videoCreativeEditingData = (VideoCreativeEditingData) obj;
                if (!C24750yX.areEqual(this.A0J, videoCreativeEditingData.A0J) || !C24750yX.areEqual(this.A0C, videoCreativeEditingData.A0C) || !C24750yX.areEqual(this.A0M, videoCreativeEditingData.A0M) || !C24750yX.areEqual(this.A0B, videoCreativeEditingData.A0B) || !C24750yX.areEqual(this.A0N, videoCreativeEditingData.A0N) || !C24750yX.areEqual(this.A0D, videoCreativeEditingData.A0D) || this.A0R != videoCreativeEditingData.A0R || !C24750yX.areEqual(this.A0E, videoCreativeEditingData.A0E) || this.A0S != videoCreativeEditingData.A0S || this.A0T != videoCreativeEditingData.A0T || this.A0U != videoCreativeEditingData.A0U || !C24750yX.areEqual(this.A0F, videoCreativeEditingData.A0F) || !C24750yX.areEqual(this.A0O, videoCreativeEditingData.A0O) || !C24750yX.areEqual(this.A06, videoCreativeEditingData.A06) || !C24750yX.areEqual(this.A07, videoCreativeEditingData.A07) || this.A00 != videoCreativeEditingData.A00 || !C24750yX.areEqual(this.A0P, videoCreativeEditingData.A0P) || !C24750yX.areEqual(this.A0Q, videoCreativeEditingData.A0Q) || !C24750yX.areEqual(this.A0G, videoCreativeEditingData.A0G) || !C24750yX.areEqual(this.A08, videoCreativeEditingData.A08) || this.A01 != videoCreativeEditingData.A01 || this.A0V != videoCreativeEditingData.A0V || !C24750yX.areEqual(this.A09, videoCreativeEditingData.A09) || !C24750yX.areEqual(this.A0L, videoCreativeEditingData.A0L) || this.A02 != videoCreativeEditingData.A02 || this.A03 != videoCreativeEditingData.A03 || !C24750yX.areEqual(this.A04, videoCreativeEditingData.A04) || !C24750yX.areEqual(this.A0H, videoCreativeEditingData.A0H) || !C24750yX.areEqual(this.A0I, videoCreativeEditingData.A0I) || !C24750yX.areEqual(this.A0A, videoCreativeEditingData.A0A) || !C24750yX.areEqual(this.A0K, videoCreativeEditingData.A0K) || !C24750yX.areEqual(this.A05, videoCreativeEditingData.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A0K, C2N6.A04(this.A0A, C2N6.A04(this.A0I, C2N6.A04(this.A0H, C2N6.A04(this.A04, (((C2N6.A04(this.A0L, C2N6.A04(this.A09, C2N6.A02((C2N6.A04(this.A08, C2N6.A04(this.A0G, C2N6.A04(this.A0Q, C2N6.A04(this.A0P, AbstractC36440HSv.A05(C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A0O, C2N6.A04(this.A0F, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0E, C2N6.A02(C2N6.A04(this.A0D, C2N6.A04(this.A0N, C2N6.A04(this.A0B, C2N6.A04(this.A0M, C2N6.A04(this.A0C, C2N6.A03(this.A0J)))))), this.A0R)), this.A0S), this.A0T), this.A0U))))), this.A00))))) * 31) + this.A01, this.A0V))) * 31) + this.A02) * 31) + this.A03))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC50866Og1.A13(parcel, this.A0J);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A0C);
        while (c4ggA0a.hasNext()) {
            ((AudioTrackParams) c4ggA0a.next()).writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0M);
        AbstractC50866Og1.A12(parcel, this.A0B, i);
        C18P.A10(parcel, this.A0N);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A0D);
        while (c4ggA0a2.hasNext()) {
            ((DoodleParams) c4ggA0a2.next()).writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0R ? 1 : 0);
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A0E);
        while (c4ggA0a3.hasNext()) {
            ((InspirationVideoTemplateVideoIGLUEffect) c4ggA0a3.next()).writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0S ? 1 : 0);
        parcel.writeInt(this.A0T ? 1 : 0);
        parcel.writeInt(this.A0U ? 1 : 0);
        C4GG c4ggA0a4 = C18P.A0a(parcel, this.A0F);
        while (c4ggA0a4.hasNext()) {
            ((KeyframeParams) c4ggA0a4.next()).writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0O);
        MusicSaveParams musicSaveParams = this.A06;
        if (musicSaveParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            musicSaveParams.writeToParcel(parcel, i);
        }
        AbstractC50866Og1.A10(parcel, this.A07, i);
        parcel.writeFloat(this.A00);
        C18P.A10(parcel, this.A0P);
        C18P.A10(parcel, this.A0Q);
        C4GG c4ggA0a5 = C18P.A0a(parcel, this.A0G);
        while (c4ggA0a5.hasNext()) {
            ((PersistedGLRenderer) c4ggA0a5.next()).writeToParcel(parcel, i);
        }
        RemixParams remixParams = this.A08;
        if (remixParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            remixParams.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A0V ? 1 : 0);
        StoryBackgroundGradientColor storyBackgroundGradientColor = this.A09;
        if (storyBackgroundGradientColor == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            storyBackgroundGradientColor.writeToParcel(parcel, i);
        }
        C18P.A0y(parcel, this.A0L);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        VideoConversionConfiguration videoConversionConfiguration = this.A04;
        if (videoConversionConfiguration == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            videoConversionConfiguration.writeToParcel(parcel, i);
        }
        ImmutableList immutableList = this.A0H;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((ClipMetaData) c4ggA16.next(), i);
            }
        }
        C4GG c4ggA0a6 = C18P.A0a(parcel, this.A0I);
        while (c4ggA0a6.hasNext()) {
            parcel.writeParcelable((VideoSegmentHolder) c4ggA0a6.next(), i);
        }
        AbstractC50866Og1.A11(parcel, this.A0A, i);
        AbstractC50866Og1.A13(parcel, this.A0K);
        InspirationZoomCropParams inspirationZoomCropParams = this.A05;
        if (inspirationZoomCropParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationZoomCropParams.writeToParcel(parcel, i);
        }
    }
}
