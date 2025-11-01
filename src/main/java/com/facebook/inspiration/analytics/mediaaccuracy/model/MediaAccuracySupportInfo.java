package com.facebook.inspiration.analytics.mediaaccuracy.model;

import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.facebook.photos.creativeediting.model.OverlayParamsHolder;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44809L6o;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.PhT;
import p000X.TE4;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class MediaAccuracySupportInfo {
    public static volatile PhT A0Z;
    public final float A00;
    public final float A01;
    public final int A02;
    public final int A03;
    public final MediaAccuracyMediaTranscodeParams A04;
    public final InspirationZoomCropParams A05;
    public final PersistableRect A06;
    public final PersistableRect A07;
    public final PersistableRect A08;
    public final PersistableRect A09;
    public final PersistableRect A0A;
    public final ImmutableList A0B;
    public final ImmutableList A0C;
    public final Boolean A0D;
    public final Boolean A0E;
    public final Boolean A0F;
    public final Boolean A0G;
    public final Boolean A0H;
    public final Boolean A0I;
    public final Long A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final String A0P;
    public final String A0Q;
    public final String A0R;
    public final String A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final PhT A0X;
    public final Set A0Y;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0287, TryCatch #0 {Exception -> 0x0287, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x002d, B:14:0x0036, B:16:0x003e, B:17:0x0045, B:19:0x004d, B:20:0x0054, B:22:0x005c, B:23:0x0063, B:25:0x006f, B:26:0x0076, B:28:0x007e, B:29:0x0085, B:31:0x0091, B:32:0x0098, B:34:0x00a0, B:35:0x00a8, B:37:0x00b0, B:38:0x00b8, B:40:0x00c0, B:41:0x00ca, B:43:0x00d2, B:44:0x00da, B:46:0x00e5, B:48:0x00fc, B:49:0x010a, B:51:0x0116, B:52:0x0122, B:54:0x012a, B:55:0x0132, B:57:0x013a, B:58:0x0142, B:60:0x014e, B:61:0x015a, B:63:0x0162, B:64:0x016a, B:66:0x0172, B:67:0x017a, B:69:0x0185, B:70:0x018d, B:72:0x0195, B:73:0x019d, B:75:0x01a5, B:76:0x01ad, B:78:0x01b5, B:79:0x01bd, B:81:0x01c5, B:82:0x01cd, B:84:0x01d5, B:85:0x01dd, B:87:0x01e9, B:88:0x01f1, B:90:0x01f9, B:91:0x0201, B:93:0x0209, B:94:0x0211, B:96:0x0219, B:97:0x0221, B:99:0x0229, B:100:0x0231, B:102:0x0239, B:103:0x0241, B:105:0x0249, B:106:0x0251, B:108:0x0259, B:109:0x0261, B:111:0x0269, B:112:0x0271, B:114:0x0279, B:8:0x001b), top: B:120:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            TE4 te4 = new TE4();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1874422193:
                                if (!strA1q.equals("media_center_fit_display_bounds")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    te4.A08 = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                            case -1736947066:
                                if (strA1q.equals("media_source_product")) {
                                    te4.A0R = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1591863916:
                                if (strA1q.equals("should_crop_to_fit_in_optimistic_video")) {
                                    te4.A0I = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1527936789:
                                if (strA1q.equals("canvas_aspect_ratio")) {
                                    te4.A00 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -1217245335:
                                if (strA1q.equals("media_crop_bounds")) {
                                    te4.A09 = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1065895690:
                                if (strA1q.equals("is_started_in_multi_media_flow")) {
                                    te4.A0W = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -936557134:
                                if (strA1q.equals("media_item_width_px")) {
                                    te4.A03 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -900161191:
                                if (strA1q.equals("time_elapsed_since_creation_seconds")) {
                                    te4.A0K = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -852349326:
                                if (strA1q.equals("is_using_fallback_size_in_optimistic_video")) {
                                    te4.A0H = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -681517650:
                                if (strA1q.equals(AbstractC50862Ofx.A00(88))) {
                                    te4.A0P = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -650637531:
                                if (strA1q.equals("is_post_capture_video_controller_enabled")) {
                                    te4.A0G = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -541961933:
                                if (strA1q.equals("has_flipped_video_dimensions")) {
                                    te4.A0F = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -531779665:
                                if (strA1q.equals("media_item_height_px")) {
                                    te4.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -500348036:
                                if (strA1q.equals("canvas_bounds")) {
                                    te4.A07 = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -457142465:
                                if (strA1q.equals("optimistic_media_uri")) {
                                    te4.A0S = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -422014236:
                                if (strA1q.equals(AbstractC50862Ofx.A00(4))) {
                                    te4.A0L = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -364087778:
                                if (strA1q.equals("video_output_aspect_ratio")) {
                                    te4.A01 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -278634248:
                                if (strA1q.equals("should_auto_zoom_crop")) {
                                    te4.A0X = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -184192746:
                                if (strA1q.equals(AbstractC50862Ofx.A00(94))) {
                                    te4.A04 = (MediaAccuracyMediaTranscodeParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyMediaTranscodeParams.class);
                                    break;
                                }
                                break;
                            case -161392216:
                                if (strA1q.equals("cannot_get_size_from_meta_data")) {
                                    te4.A0E = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 55862869:
                                if (strA1q.equals("fb_story_card_upload_state")) {
                                    te4.A0N = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 100237406:
                                if (strA1q.equals(AbstractC50862Ofx.A00(89))) {
                                    te4.A06 = (InspirationZoomCropParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationZoomCropParams.class);
                                    break;
                                }
                                break;
                            case 166857942:
                                if (strA1q.equals(AbstractC44809L6o.A00(2))) {
                                    PhT phT = (PhT) AbstractC39481nm.A03(abstractC78133k5, c4mv, PhT.class);
                                    te4.A05 = phT;
                                    C2N6.A07(phT, "mediaSource");
                                    if (!te4.A0U.contains("mediaSource")) {
                                        HashSet hashSet = new HashSet(te4.A0U);
                                        te4.A0U = hashSet;
                                        hashSet.add("mediaSource");
                                        break;
                                    }
                                }
                                break;
                            case 244614791:
                                if (strA1q.equals("preview_media_bounds")) {
                                    te4.A0A = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 455338456:
                                if (strA1q.equals("stories_photo_overlay_items")) {
                                    te4.A0D = AbstractC39481nm.A01(abstractC78133k5, c4mv, OverlayParamsHolder.class);
                                    break;
                                }
                                break;
                            case 462168776:
                                if (strA1q.equals("should_use_optimistic_story_plugins")) {
                                    te4.A0J = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 473320792:
                                if (strA1q.equals("media_composition_json")) {
                                    te4.A0Q = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 491600456:
                                if (strA1q.equals(AbstractC50862Ofx.A00(80))) {
                                    te4.A0M = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1042227688:
                                if (strA1q.equals("screen_bounds")) {
                                    te4.A0B = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1145558980:
                                if (strA1q.equals(AbstractC50862Ofx.A00(121))) {
                                    te4.A0Y = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1234995159:
                                if (strA1q.equals("is_converted_from_photo_to_video")) {
                                    te4.A0V = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1458396395:
                                if (strA1q.equals("format_mode")) {
                                    te4.A0O = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1531059064:
                                if (strA1q.equals("video_resize_results_json")) {
                                    te4.A0T = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1956085828:
                                if (strA1q.equals("persisted_renderers")) {
                                    te4.A0C = AbstractC39481nm.A01(abstractC78133k5, c4mv, MediaAccuracyGLRenderer.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracySupportInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracySupportInfo(te4);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracySupportInfo mediaAccuracySupportInfo = (MediaAccuracySupportInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A09(c4mk, mediaAccuracySupportInfo.A0D, "cannot_get_size_from_meta_data");
            float f = mediaAccuracySupportInfo.A00;
            c4mk.A16("canvas_aspect_ratio");
            c4mk.A0p(f);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracySupportInfo.A06, "canvas_bounds");
            AbstractC39481nm.A0E(c4mk, AbstractC50862Ofx.A00(4), mediaAccuracySupportInfo.A0K);
            AbstractC39481nm.A0E(c4mk, AbstractC50862Ofx.A00(80), mediaAccuracySupportInfo.A0L);
            AbstractC39481nm.A0E(c4mk, "fb_story_card_upload_state", mediaAccuracySupportInfo.A0M);
            AbstractC39481nm.A0E(c4mk, "format_mode", mediaAccuracySupportInfo.A0N);
            AbstractC39481nm.A09(c4mk, mediaAccuracySupportInfo.A0E, "has_flipped_video_dimensions");
            AbstractC39481nm.A0E(c4mk, AbstractC50862Ofx.A00(88), mediaAccuracySupportInfo.A0O);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracySupportInfo.A05, AbstractC50862Ofx.A00(89));
            boolean z = mediaAccuracySupportInfo.A0T;
            c4mk.A16("is_converted_from_photo_to_video");
            c4mk.A1D(z);
            AbstractC39481nm.A09(c4mk, mediaAccuracySupportInfo.A0F, "is_post_capture_video_controller_enabled");
            boolean z2 = mediaAccuracySupportInfo.A0U;
            c4mk.A16("is_started_in_multi_media_flow");
            c4mk.A1D(z2);
            AbstractC39481nm.A09(c4mk, mediaAccuracySupportInfo.A0G, "is_using_fallback_size_in_optimistic_video");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracySupportInfo.A04, AbstractC50862Ofx.A00(94));
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracySupportInfo.A07, "media_center_fit_display_bounds");
            AbstractC39481nm.A0E(c4mk, "media_composition_json", mediaAccuracySupportInfo.A0P);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracySupportInfo.A08, "media_crop_bounds");
            int i = mediaAccuracySupportInfo.A02;
            c4mk.A16("media_item_height_px");
            c4mk.A0q(i);
            int i2 = mediaAccuracySupportInfo.A03;
            c4mk.A16("media_item_width_px");
            c4mk.A0q(i2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracySupportInfo.A00(), AbstractC44809L6o.A00(2));
            AbstractC39481nm.A0E(c4mk, "media_source_product", mediaAccuracySupportInfo.A0Q);
            AbstractC39481nm.A0E(c4mk, "optimistic_media_uri", mediaAccuracySupportInfo.A0R);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "persisted_renderers", mediaAccuracySupportInfo.A0B);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracySupportInfo.A09, "preview_media_bounds");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracySupportInfo.A0A, "screen_bounds");
            boolean z3 = mediaAccuracySupportInfo.A0V;
            c4mk.A16("should_auto_zoom_crop");
            c4mk.A1D(z3);
            AbstractC39481nm.A09(c4mk, mediaAccuracySupportInfo.A0H, "should_crop_to_fit_in_optimistic_video");
            String strA00 = AbstractC50862Ofx.A00(121);
            boolean z4 = mediaAccuracySupportInfo.A0W;
            c4mk.A16(strA00);
            c4mk.A1D(z4);
            AbstractC39481nm.A09(c4mk, mediaAccuracySupportInfo.A0I, "should_use_optimistic_story_plugins");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "stories_photo_overlay_items", mediaAccuracySupportInfo.A0C);
            AbstractC39481nm.A0D(c4mk, mediaAccuracySupportInfo.A0J, "time_elapsed_since_creation_seconds");
            float f2 = mediaAccuracySupportInfo.A01;
            c4mk.A16("video_output_aspect_ratio");
            c4mk.A0p(f2);
            AbstractC39481nm.A0E(c4mk, "video_resize_results_json", mediaAccuracySupportInfo.A0S);
            c4mk.A0j();
        }
    }

    public MediaAccuracySupportInfo(PhT phT, InspirationZoomCropParams inspirationZoomCropParams, PersistableRect persistableRect, PersistableRect persistableRect2, PersistableRect persistableRect3, PersistableRect persistableRect4, PersistableRect persistableRect5, Boolean bool, String str, String str2, String str3, String str4, Set set, float f, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A0D = null;
        this.A00 = f;
        this.A06 = persistableRect;
        this.A0K = null;
        this.A0L = null;
        this.A0M = null;
        this.A0N = str;
        this.A0E = null;
        this.A0O = str2;
        this.A05 = inspirationZoomCropParams;
        this.A0T = z;
        this.A0F = bool;
        this.A0U = z2;
        this.A0G = null;
        this.A04 = null;
        this.A07 = persistableRect2;
        this.A0P = null;
        this.A08 = persistableRect3;
        this.A02 = i;
        this.A03 = i2;
        this.A0X = phT;
        this.A0Q = str3;
        this.A0R = null;
        this.A0B = null;
        this.A09 = persistableRect4;
        this.A0A = persistableRect5;
        this.A0V = z3;
        this.A0H = null;
        this.A0W = z4;
        this.A0I = null;
        this.A0C = null;
        this.A0J = null;
        this.A01 = 0.0f;
        this.A0S = str4;
        this.A0Y = Collections.unmodifiableSet(set);
    }

    public MediaAccuracySupportInfo(TE4 te4) {
        this.A0D = te4.A0E;
        this.A00 = te4.A00;
        this.A06 = te4.A07;
        this.A0K = te4.A0L;
        this.A0L = te4.A0M;
        this.A0M = te4.A0N;
        this.A0N = te4.A0O;
        this.A0E = te4.A0F;
        this.A0O = te4.A0P;
        this.A05 = te4.A06;
        this.A0T = te4.A0V;
        this.A0F = te4.A0G;
        this.A0U = te4.A0W;
        this.A0G = te4.A0H;
        this.A04 = te4.A04;
        this.A07 = te4.A08;
        this.A0P = te4.A0Q;
        this.A08 = te4.A09;
        this.A02 = te4.A02;
        this.A03 = te4.A03;
        this.A0X = te4.A05;
        this.A0Q = te4.A0R;
        this.A0R = te4.A0S;
        this.A0B = te4.A0C;
        this.A09 = te4.A0A;
        this.A0A = te4.A0B;
        this.A0V = te4.A0X;
        this.A0H = te4.A0I;
        this.A0W = te4.A0Y;
        this.A0I = te4.A0J;
        this.A0C = te4.A0D;
        this.A0J = te4.A0K;
        this.A01 = te4.A01;
        this.A0S = te4.A0T;
        this.A0Y = Collections.unmodifiableSet(te4.A0U);
    }

    public PhT A00() {
        if (this.A0Y.contains("mediaSource")) {
            return this.A0X;
        }
        if (A0Z == null) {
            synchronized (this) {
                if (A0Z == null) {
                    A0Z = PhT.A0a;
                }
            }
        }
        return A0Z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracySupportInfo) {
                MediaAccuracySupportInfo mediaAccuracySupportInfo = (MediaAccuracySupportInfo) obj;
                if (!C24750yX.areEqual(this.A0D, mediaAccuracySupportInfo.A0D) || this.A00 != mediaAccuracySupportInfo.A00 || !C24750yX.areEqual(this.A06, mediaAccuracySupportInfo.A06) || !C24750yX.areEqual(this.A0K, mediaAccuracySupportInfo.A0K) || !C24750yX.areEqual(this.A0L, mediaAccuracySupportInfo.A0L) || !C24750yX.areEqual(this.A0M, mediaAccuracySupportInfo.A0M) || !C24750yX.areEqual(this.A0N, mediaAccuracySupportInfo.A0N) || !C24750yX.areEqual(this.A0E, mediaAccuracySupportInfo.A0E) || !C24750yX.areEqual(this.A0O, mediaAccuracySupportInfo.A0O) || !C24750yX.areEqual(this.A05, mediaAccuracySupportInfo.A05) || this.A0T != mediaAccuracySupportInfo.A0T || !C24750yX.areEqual(this.A0F, mediaAccuracySupportInfo.A0F) || this.A0U != mediaAccuracySupportInfo.A0U || !C24750yX.areEqual(this.A0G, mediaAccuracySupportInfo.A0G) || !C24750yX.areEqual(this.A04, mediaAccuracySupportInfo.A04) || !C24750yX.areEqual(this.A07, mediaAccuracySupportInfo.A07) || !C24750yX.areEqual(this.A0P, mediaAccuracySupportInfo.A0P) || !C24750yX.areEqual(this.A08, mediaAccuracySupportInfo.A08) || this.A02 != mediaAccuracySupportInfo.A02 || this.A03 != mediaAccuracySupportInfo.A03 || A00() != mediaAccuracySupportInfo.A00() || !C24750yX.areEqual(this.A0Q, mediaAccuracySupportInfo.A0Q) || !C24750yX.areEqual(this.A0R, mediaAccuracySupportInfo.A0R) || !C24750yX.areEqual(this.A0B, mediaAccuracySupportInfo.A0B) || !C24750yX.areEqual(this.A09, mediaAccuracySupportInfo.A09) || !C24750yX.areEqual(this.A0A, mediaAccuracySupportInfo.A0A) || this.A0V != mediaAccuracySupportInfo.A0V || !C24750yX.areEqual(this.A0H, mediaAccuracySupportInfo.A0H) || this.A0W != mediaAccuracySupportInfo.A0W || !C24750yX.areEqual(this.A0I, mediaAccuracySupportInfo.A0I) || !C24750yX.areEqual(this.A0C, mediaAccuracySupportInfo.A0C) || !C24750yX.areEqual(this.A0J, mediaAccuracySupportInfo.A0J) || this.A01 != mediaAccuracySupportInfo.A01 || !C24750yX.areEqual(this.A0S, mediaAccuracySupportInfo.A0S)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0S, AbstractC36440HSv.A05(C2N6.A04(this.A0J, C2N6.A04(this.A0C, C2N6.A04(this.A0I, C2N6.A02(C2N6.A04(this.A0H, C2N6.A02(C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A0B, C2N6.A04(this.A0R, C2N6.A04(this.A0Q, (((((C2N6.A04(this.A08, C2N6.A04(this.A0P, C2N6.A04(this.A07, C2N6.A04(this.A04, C2N6.A04(this.A0G, C2N6.A02(C2N6.A04(this.A0F, C2N6.A02(C2N6.A04(this.A05, C2N6.A04(this.A0O, C2N6.A04(this.A0E, C2N6.A04(this.A0N, C2N6.A04(this.A0M, C2N6.A04(this.A0L, C2N6.A04(this.A0K, C2N6.A04(this.A06, AbstractC36440HSv.A05(C2N6.A03(this.A0D), this.A00))))))))), this.A0T)), this.A0U)))))) * 31) + this.A02) * 31) + this.A03) * 31) + AbstractC165647oU.A08(A00())))))), this.A0V)), this.A0W)))), this.A01));
    }
}
