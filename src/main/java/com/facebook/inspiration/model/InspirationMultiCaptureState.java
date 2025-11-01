package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.capture.multicapture.remix.model.InspirationRemixData;
import com.facebook.inspiration.capture.multicapture.remix.model.InspirationRemixableVideoAssetMetaData;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.photos.creativeediting.model.MusicTrackParams;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51155Ol7;
import p000X.C53989QkU;
import p000X.C54144QqG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.EnumC52171Peb;
import p000X.InterfaceC09250Jq;
import p000X.InterfaceC56078RvS;
import p000X.QZ3;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationMultiCaptureState implements Parcelable, InterfaceC56078RvS {
    public static volatile InspirationRemixData A0Z;
    public static volatile EnumC52171Peb A0a;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(73);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public InspirationRemixData A07;
    public ClipZoomCropParamsBackup A08;
    public EnumC52171Peb A09;
    public InspirationFbShortsGallerySelectedMediasModel A0A;
    public InspirationVideoSegment A0B;
    public InspirationVideoTemplate A0C;
    public SoundSyncState A0D;
    public MediaData A0E;
    public MusicTrackParams A0F;
    public ImmutableList A0G;
    public ImmutableList A0H;
    public ImmutableList A0I;
    public ImmutableList A0J;
    public String A0K;
    public Set A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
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

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x027d, TryCatch #0 {Exception -> 0x027d, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x002d, B:14:0x0034, B:16:0x003c, B:17:0x0043, B:19:0x004b, B:20:0x0052, B:22:0x005a, B:23:0x0061, B:25:0x0069, B:26:0x0072, B:28:0x007a, B:29:0x0081, B:31:0x008a, B:32:0x0093, B:34:0x009b, B:35:0x00a3, B:37:0x00ab, B:38:0x00b7, B:40:0x00bf, B:41:0x00c7, B:43:0x00cf, B:44:0x00dc, B:46:0x00e4, B:47:0x00f3, B:49:0x00fb, B:50:0x0103, B:52:0x010b, B:53:0x0113, B:55:0x011b, B:56:0x0123, B:58:0x012b, B:59:0x0133, B:61:0x013c, B:62:0x0147, B:64:0x014f, B:65:0x015b, B:67:0x0163, B:69:0x017a, B:70:0x0187, B:72:0x018f, B:73:0x0197, B:75:0x019f, B:76:0x01a7, B:78:0x01af, B:79:0x01b7, B:81:0x01bf, B:82:0x01c7, B:84:0x01cf, B:85:0x01d7, B:87:0x01df, B:88:0x01e7, B:90:0x01ef, B:91:0x01fb, B:93:0x0203, B:94:0x020b, B:96:0x0213, B:97:0x021b, B:99:0x0223, B:100:0x022f, B:102:0x0237, B:103:0x023f, B:105:0x0247, B:106:0x0253, B:108:0x025b, B:109:0x0267, B:111:0x026f, B:8:0x001b), top: B:117:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53989QkU c53989QkU = new C53989QkU();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1990368372:
                                if (!strA0q.equals("has_skipped_multi_capture")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c53989QkU.A0O = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1923097158:
                                if (strA0q.equals("currently_selected_medias")) {
                                    c53989QkU.A0A = (InspirationFbShortsGallerySelectedMediasModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationFbShortsGallerySelectedMediasModel.class);
                                    break;
                                }
                                break;
                            case -1872646799:
                                if (strA0q.equals("adjust_clip_video_segment_backup")) {
                                    c53989QkU.A0B = (InspirationVideoSegment) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationVideoSegment.class);
                                    break;
                                }
                                break;
                            case -1723575774:
                                if (strA0q.equals("selected_segment_index")) {
                                    c53989QkU.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1655090391:
                                if (strA0q.equals("clip_zoom_crop_params_backup")) {
                                    c53989QkU.A08 = (ClipZoomCropParamsBackup) AbstractC39481nm.A03(abstractC78133k5, c4mv, ClipZoomCropParamsBackup.class);
                                    break;
                                }
                                break;
                            case -1631209489:
                                if (strA0q.equals("is_sound_sync_requested")) {
                                    c53989QkU.A0W = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1615862324:
                                if (strA0q.equals("is_auto_created_reel")) {
                                    c53989QkU.A0P = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1282408363:
                                if (strA0q.equals("currently_applied_template")) {
                                    c53989QkU.A0C = (InspirationVideoTemplate) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationVideoTemplate.class);
                                    break;
                                }
                                break;
                            case -1244597748:
                                if (strA0q.equals("is_feed_multimedia_mashup")) {
                                    c53989QkU.A0Q = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1093666044:
                                if (strA0q.equals("preview_transition_effect")) {
                                    c53989QkU.A0K = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -923338906:
                                if (strA0q.equals("is_music_first_sound_sync_flow_enabled")) {
                                    c53989QkU.A0R = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -875417983:
                                if (strA0q.equals("should_skip_saving_to_history")) {
                                    c53989QkU.A0Y = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -812945308:
                                if (strA0q.equals("selected_template_clip_index")) {
                                    c53989QkU.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -797268541:
                                if (strA0q.equals("is_reshoot_result_needed_processing")) {
                                    c53989QkU.A0U = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -747652909:
                                if (strA0q.equals("auto_add_music_pill_state")) {
                                    EnumC52171Peb enumC52171Peb = (EnumC52171Peb) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52171Peb.class);
                                    c53989QkU.A09 = enumC52171Peb;
                                    C2N6.A07(enumC52171Peb, "autoAddMusicPillState");
                                    if (!c53989QkU.A0L.contains("autoAddMusicPillState")) {
                                        HashSet hashSetA0y = C18N.A0y(c53989QkU.A0L);
                                        c53989QkU.A0L = hashSetA0y;
                                        hashSetA0y.add("autoAddMusicPillState");
                                        break;
                                    }
                                }
                                break;
                            case -715243747:
                                if (strA0q.equals("sound_sync_state")) {
                                    c53989QkU.A0D = (SoundSyncState) AbstractC39481nm.A03(abstractC78133k5, c4mv, SoundSyncState.class);
                                    break;
                                }
                                break;
                            case -540786972:
                                if (strA0q.equals("video_segments")) {
                                    c53989QkU.A03(AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoSegment.class));
                                    break;
                                }
                                break;
                            case -386858314:
                                if (strA0q.equals("is_not_reopen_camera_roll")) {
                                    c53989QkU.A0S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -135424825:
                                if (strA0q.equals("stitched_video_segments_hashcode")) {
                                    c53989QkU.A06 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -82502722:
                                if (strA0q.equals("sound_sync_operation_status")) {
                                    c53989QkU.A04 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -21356666:
                                if (strA0q.equals("did_sound_sync_bottom_tray_show")) {
                                    c53989QkU.A0M = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 23286762:
                                if (strA0q.equals("iglu_effects")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoTemplateVideoIGLUEffect.class);
                                    c53989QkU.A0H = immutableListA01;
                                    C2N6.A07(immutableListA01, "igluEffects");
                                    break;
                                }
                                break;
                            case 120702688:
                                if (strA0q.equals("remix_data")) {
                                    c53989QkU.A02((InspirationRemixData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationRemixData.class));
                                    break;
                                }
                                break;
                            case 165728925:
                                if (strA0q.equals("is_processing_smart_crop")) {
                                    c53989QkU.A0T = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 399361922:
                                if (strA0q.equals("current_sound_sync_music_track_params")) {
                                    c53989QkU.A0F = (MusicTrackParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, MusicTrackParams.class);
                                    break;
                                }
                                break;
                            case 742686860:
                                if (strA0q.equals("stitched_video")) {
                                    c53989QkU.A0E = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1037810346:
                                if (strA0q.equals("template_suggestions")) {
                                    c53989QkU.A0I = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoTemplate.class);
                                    break;
                                }
                                break;
                            case 1246985061:
                                if (strA0q.equals("has_applied_template_at_least_once")) {
                                    c53989QkU.A0N = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1369174045:
                                if (strA0q.equals("additional_remixable_video_asset_meta_data")) {
                                    c53989QkU.A0G = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationRemixableVideoAssetMetaData.class);
                                    break;
                                }
                                break;
                            case 1486108624:
                                if (strA0q.equals("is_virtual_video_player_enabled")) {
                                    c53989QkU.A0X = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2046793702:
                                if (strA0q.equals("selected_transitions_picker_index")) {
                                    c53989QkU.A03 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 2101646343:
                                if (strA0q.equals("gallery_type")) {
                                    c53989QkU.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 2102568106:
                                if (strA0q.equals("is_sound_sync_opt_in_selected")) {
                                    c53989QkU.A0V = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationMultiCaptureState.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationMultiCaptureState(c53989QkU);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationMultiCaptureState inspirationMultiCaptureState = (InspirationMultiCaptureState) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "additional_remixable_video_asset_meta_data", inspirationMultiCaptureState.A0G);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationMultiCaptureState.A0B, "adjust_clip_video_segment_backup");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationMultiCaptureState.AaL(), "auto_add_music_pill_state");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationMultiCaptureState.A08, "clip_zoom_crop_params_backup");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationMultiCaptureState.A0F, "current_sound_sync_music_track_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationMultiCaptureState.A0C, "currently_applied_template");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationMultiCaptureState.A0A, "currently_selected_medias");
            boolean z = inspirationMultiCaptureState.A0M;
            c4mk.A16("did_sound_sync_bottom_tray_show");
            c4mk.A1D(z);
            int i = inspirationMultiCaptureState.A00;
            c4mk.A16("gallery_type");
            c4mk.A0q(i);
            boolean z2 = inspirationMultiCaptureState.A0N;
            c4mk.A16("has_applied_template_at_least_once");
            c4mk.A1D(z2);
            boolean z3 = inspirationMultiCaptureState.A0O;
            c4mk.A16("has_skipped_multi_capture");
            c4mk.A1D(z3);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "iglu_effects", inspirationMultiCaptureState.A0H);
            boolean z4 = inspirationMultiCaptureState.A0P;
            c4mk.A16("is_auto_created_reel");
            c4mk.A1D(z4);
            boolean z5 = inspirationMultiCaptureState.A0Q;
            c4mk.A16("is_feed_multimedia_mashup");
            c4mk.A1D(z5);
            boolean z6 = inspirationMultiCaptureState.A0R;
            c4mk.A16("is_music_first_sound_sync_flow_enabled");
            c4mk.A1D(z6);
            boolean z7 = inspirationMultiCaptureState.A0S;
            c4mk.A16("is_not_reopen_camera_roll");
            c4mk.A1D(z7);
            boolean z8 = inspirationMultiCaptureState.A0T;
            c4mk.A16("is_processing_smart_crop");
            c4mk.A1D(z8);
            boolean z9 = inspirationMultiCaptureState.A0U;
            c4mk.A16("is_reshoot_result_needed_processing");
            c4mk.A1D(z9);
            boolean z10 = inspirationMultiCaptureState.A0V;
            c4mk.A16("is_sound_sync_opt_in_selected");
            c4mk.A1D(z10);
            boolean z11 = inspirationMultiCaptureState.A0W;
            c4mk.A16("is_sound_sync_requested");
            c4mk.A1D(z11);
            boolean z12 = inspirationMultiCaptureState.A0X;
            c4mk.A16("is_virtual_video_player_enabled");
            c4mk.A1D(z12);
            AbstractC39481nm.A0E(c4mk, "preview_transition_effect", inspirationMultiCaptureState.A0K);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationMultiCaptureState.B9S(), "remix_data");
            int i2 = inspirationMultiCaptureState.A01;
            c4mk.A16("selected_segment_index");
            c4mk.A0q(i2);
            int i3 = inspirationMultiCaptureState.A02;
            c4mk.A16("selected_template_clip_index");
            c4mk.A0q(i3);
            int i4 = inspirationMultiCaptureState.A03;
            c4mk.A16("selected_transitions_picker_index");
            c4mk.A0q(i4);
            boolean z13 = inspirationMultiCaptureState.A0Y;
            c4mk.A16("should_skip_saving_to_history");
            c4mk.A1D(z13);
            int i5 = inspirationMultiCaptureState.A04;
            c4mk.A16("sound_sync_operation_status");
            c4mk.A0q(i5);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationMultiCaptureState.A0D, "sound_sync_state");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationMultiCaptureState.A0E, "stitched_video");
            int i6 = inspirationMultiCaptureState.A06;
            c4mk.A16("stitched_video_segments_hashcode");
            c4mk.A0q(i6);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "template_suggestions", inspirationMultiCaptureState.A0I);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "video_segments", inspirationMultiCaptureState.A0J);
            c4mk.A0j();
        }
    }

    public InspirationMultiCaptureState(C53989QkU c53989QkU) {
        InterfaceC09250Jq interfaceC09250JqA02;
        this.A0G = c53989QkU.A0G;
        this.A0B = c53989QkU.A0B;
        this.A09 = c53989QkU.A09;
        this.A08 = c53989QkU.A08;
        this.A0F = c53989QkU.A0F;
        this.A0C = c53989QkU.A0C;
        this.A0A = c53989QkU.A0A;
        this.A0M = c53989QkU.A0M;
        this.A00 = c53989QkU.A00;
        this.A0N = c53989QkU.A0N;
        this.A0O = c53989QkU.A0O;
        ImmutableList immutableList = c53989QkU.A0H;
        C2N6.A07(immutableList, "igluEffects");
        this.A0H = immutableList;
        this.A0P = c53989QkU.A0P;
        this.A0Q = c53989QkU.A0Q;
        this.A0R = c53989QkU.A0R;
        this.A0S = c53989QkU.A0S;
        this.A0T = c53989QkU.A0T;
        this.A0U = c53989QkU.A0U;
        this.A0V = c53989QkU.A0V;
        this.A0W = c53989QkU.A0W;
        this.A0X = c53989QkU.A0X;
        this.A0K = c53989QkU.A0K;
        this.A07 = c53989QkU.A07;
        this.A01 = c53989QkU.A01;
        this.A02 = c53989QkU.A02;
        this.A03 = c53989QkU.A03;
        this.A0Y = c53989QkU.A0Y;
        this.A04 = c53989QkU.A04;
        this.A0D = c53989QkU.A0D;
        this.A0E = c53989QkU.A0E;
        this.A05 = c53989QkU.A05;
        this.A06 = c53989QkU.A06;
        this.A0I = c53989QkU.A0I;
        ImmutableList immutableList2 = c53989QkU.A0J;
        C2N6.A07(immutableList2, "videoSegments");
        this.A0J = immutableList2;
        this.A0L = Collections.unmodifiableSet(c53989QkU.A0L);
        C273418w c273418wA0b = AbstractC93734aB.A0b();
        int i = this.A01;
        if (i != -1) {
            ImmutableList immutableList3 = this.A0J;
            C24750yX.A0C(immutableList3);
            if (AbstractC12100Xa.A0a(immutableList3, i) == null && C18N.A1X(AbstractC93744aC.A0L(c273418wA0b), 36311002180356115L) && (interfaceC09250JqA02 = ((C51155Ol7) C272118f.A01(99493)).A02("invalid_selected_video_segment", "InspirationMultiCaptureState", AbstractC10760Rg.A0C(i, immutableList3.size(), "InspirationMultiCaptureState: invalid selected element! selectedSegmentIndex = ", ", videoSegmentsSize = "))) != null) {
                interfaceC09250JqA02.report();
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC56078RvS
    public EnumC52171Peb AaL() {
        if (this.A0L.contains("autoAddMusicPillState")) {
            return this.A09;
        }
        if (A0a == null) {
            synchronized (this) {
                if (A0a == null) {
                    A0a = EnumC52171Peb.A05;
                }
            }
        }
        return A0a;
    }

    @Override // p000X.InterfaceC56078RvS
    public InspirationRemixData B9S() {
        if (this.A0L.contains("remixData")) {
            return this.A07;
        }
        if (A0Z == null) {
            synchronized (this) {
                if (A0Z == null) {
                    A0Z = new InspirationRemixData(new QZ3());
                }
            }
        }
        return A0Z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationMultiCaptureState) {
                InspirationMultiCaptureState inspirationMultiCaptureState = (InspirationMultiCaptureState) obj;
                if (!C24750yX.areEqual(this.A0G, inspirationMultiCaptureState.A0G) || !C24750yX.areEqual(this.A0B, inspirationMultiCaptureState.A0B) || AaL() != inspirationMultiCaptureState.AaL() || !C24750yX.areEqual(this.A08, inspirationMultiCaptureState.A08) || !C24750yX.areEqual(this.A0F, inspirationMultiCaptureState.A0F) || !C24750yX.areEqual(this.A0C, inspirationMultiCaptureState.A0C) || !C24750yX.areEqual(this.A0A, inspirationMultiCaptureState.A0A) || this.A0M != inspirationMultiCaptureState.A0M || this.A00 != inspirationMultiCaptureState.A00 || this.A0N != inspirationMultiCaptureState.A0N || this.A0O != inspirationMultiCaptureState.A0O || !C24750yX.areEqual(this.A0H, inspirationMultiCaptureState.A0H) || this.A0P != inspirationMultiCaptureState.A0P || this.A0Q != inspirationMultiCaptureState.A0Q || this.A0R != inspirationMultiCaptureState.A0R || this.A0S != inspirationMultiCaptureState.A0S || this.A0T != inspirationMultiCaptureState.A0T || this.A0U != inspirationMultiCaptureState.A0U || this.A0V != inspirationMultiCaptureState.A0V || this.A0W != inspirationMultiCaptureState.A0W || this.A0X != inspirationMultiCaptureState.A0X || !C24750yX.areEqual(this.A0K, inspirationMultiCaptureState.A0K) || !C24750yX.areEqual(B9S(), inspirationMultiCaptureState.B9S()) || this.A01 != inspirationMultiCaptureState.A01 || this.A02 != inspirationMultiCaptureState.A02 || this.A03 != inspirationMultiCaptureState.A03 || this.A0Y != inspirationMultiCaptureState.A0Y || this.A04 != inspirationMultiCaptureState.A04 || !C24750yX.areEqual(this.A0D, inspirationMultiCaptureState.A0D) || !C24750yX.areEqual(this.A0E, inspirationMultiCaptureState.A0E) || this.A05 != inspirationMultiCaptureState.A05 || this.A06 != inspirationMultiCaptureState.A06 || !C24750yX.areEqual(this.A0I, inspirationMultiCaptureState.A0I) || !C24750yX.areEqual(this.A0J, inspirationMultiCaptureState.A0J)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0J, C2N6.A04(this.A0I, (((C2N6.A04(this.A0E, C2N6.A04(this.A0D, (C2N6.A02((((((C2N6.A04(B9S(), C2N6.A04(this.A0K, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0H, C2N6.A02(C2N6.A02((C2N6.A02(C2N6.A04(this.A0A, C2N6.A04(this.A0C, C2N6.A04(this.A0F, C2N6.A04(this.A08, (C2N6.A04(this.A0B, C2N6.A03(this.A0G)) * 31) + AbstractC165647oU.A08(AaL()))))), this.A0M) * 31) + this.A00, this.A0N), this.A0O)), this.A0P), this.A0Q), this.A0R), this.A0S), this.A0T), this.A0U), this.A0V), this.A0W), this.A0X))) * 31) + this.A01) * 31) + this.A02) * 31) + this.A03, this.A0Y) * 31) + this.A04)) * 31) + this.A05) * 31) + this.A06));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A0G;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                ((InspirationRemixableVideoAssetMetaData) c4ggA16.next()).writeToParcel(parcel, i);
            }
        }
        C18P.A0w(parcel, this.A0B, i);
        C18P.A0x(parcel, this.A09);
        C18P.A0w(parcel, this.A08, i);
        AbstractC50866Og1.A10(parcel, this.A0F, i);
        C18P.A0w(parcel, this.A0C, i);
        C18P.A0w(parcel, this.A0A, i);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeInt(this.A0O ? 1 : 0);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A0H);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((InspirationVideoTemplateVideoIGLUEffect) c4ggA0a.next(), i);
        }
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeInt(this.A0R ? 1 : 0);
        parcel.writeInt(this.A0S ? 1 : 0);
        parcel.writeInt(this.A0T ? 1 : 0);
        parcel.writeInt(this.A0U ? 1 : 0);
        parcel.writeInt(this.A0V ? 1 : 0);
        parcel.writeInt(this.A0W ? 1 : 0);
        parcel.writeInt(this.A0X ? 1 : 0);
        C18P.A10(parcel, this.A0K);
        InspirationRemixData inspirationRemixData = this.A07;
        if (inspirationRemixData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationRemixData.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A0Y ? 1 : 0);
        parcel.writeInt(this.A04);
        C18P.A0w(parcel, this.A0D, i);
        AbstractC50866Og1.A0z(parcel, this.A0E, i);
        parcel.writeInt(this.A05);
        parcel.writeInt(this.A06);
        ImmutableList immutableList2 = this.A0I;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                parcel.writeParcelable((InspirationVideoTemplate) c4ggA162.next(), i);
            }
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A0J);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((InspirationVideoSegment) c4ggA0a2.next(), i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0L);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
