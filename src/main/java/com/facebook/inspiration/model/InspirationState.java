package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.crossposting.contentcompatibility.model.CrossPostingMetadata;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayParamsHolder;
import com.facebook.inspiration.model.movableoverlay.timedelements.InspirationTimedElementParams;
import com.facebook.ipc.composer.model.ComposerTaggedUser;
import com.facebook.photos.creativeediting.model.MusicTrackParams;
import com.facebook.photos.creativeediting.model.VideoTrimParams;
import com.facebook.photos.creativeediting.model.audio.AudioTrackParams;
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
import p000X.C2N6;
import p000X.C38151ky;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54001QlO;
import p000X.C54144QqG;
import p000X.ECJ;
import p000X.ECL;
import p000X.EnumC39391nP;
import p000X.EnumC52160Pdn;
import p000X.EnumC52189Peu;
import p000X.InterfaceC56089Rve;
import p000X.Pdj;
import p000X.PfA;
import p000X.PhY;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationState implements Parcelable, InterfaceC56089Rve {
    public static volatile PhY A15;
    public static volatile EnumC52189Peu A16;
    public static volatile PfA A17;
    public static volatile InspirationTTSVoiceType A18;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(79);
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public CrossPostingMetadata A07;
    public PhY A08;
    public Pdj A09;
    public EnumC52189Peu A0A;
    public PfA A0B;
    public InspirationTTSVoiceType A0C;
    public InspirationTimelineEditorBackupData A0D;
    public InspirationVideoEditingData A0E;
    public EnumC52160Pdn A0F;
    public VideoTrimParams A0G;
    public AudioTrackParams A0H;
    public ImmutableList A0I;
    public ImmutableList A0J;
    public ImmutableList A0K;
    public ImmutableList A0L;
    public ImmutableMap A0M;
    public ImmutableMap A0N;
    public ImmutableMap A0O;
    public Boolean A0P;
    public Integer A0Q;
    public Integer A0R;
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
    public Set A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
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
    public boolean A0u;
    public boolean A0v;
    public boolean A0w;
    public boolean A0x;
    public boolean A0y;
    public boolean A0z;
    public boolean A10;
    public boolean A11;
    public boolean A12;
    public boolean A13;
    public boolean A14;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x046b, TryCatch #0 {Exception -> 0x046b, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x002d, B:14:0x0034, B:16:0x003d, B:17:0x0044, B:19:0x004c, B:20:0x0053, B:22:0x005b, B:23:0x0062, B:25:0x006a, B:26:0x0076, B:28:0x007e, B:29:0x0085, B:31:0x008d, B:32:0x0094, B:34:0x009c, B:35:0x00a4, B:37:0x00ac, B:38:0x00b4, B:40:0x00bc, B:41:0x00c4, B:43:0x00cd, B:44:0x00d5, B:46:0x00dd, B:47:0x00e5, B:49:0x00ed, B:50:0x00f5, B:52:0x00fd, B:53:0x0105, B:55:0x010d, B:56:0x011d, B:58:0x0125, B:59:0x0130, B:61:0x0138, B:62:0x0144, B:64:0x014c, B:65:0x0154, B:67:0x015c, B:68:0x0164, B:70:0x016c, B:71:0x0174, B:73:0x017c, B:74:0x0184, B:76:0x018c, B:77:0x0194, B:79:0x019c, B:80:0x01a4, B:82:0x01ac, B:83:0x01bc, B:85:0x01c4, B:86:0x01d3, B:88:0x01db, B:89:0x01e3, B:91:0x01eb, B:92:0x01f3, B:94:0x01fb, B:95:0x0203, B:97:0x020c, B:98:0x0214, B:100:0x021d, B:101:0x0228, B:103:0x0230, B:104:0x0238, B:106:0x0240, B:107:0x0249, B:109:0x0252, B:110:0x025e, B:112:0x0266, B:113:0x026e, B:115:0x0276, B:116:0x0286, B:118:0x028e, B:119:0x029a, B:121:0x02a3, B:122:0x02af, B:124:0x02b7, B:125:0x02bf, B:127:0x02c8, B:128:0x02d0, B:130:0x02d8, B:131:0x02e0, B:133:0x02e8, B:134:0x02f0, B:136:0x02f9, B:137:0x0306, B:139:0x030e, B:140:0x031d, B:142:0x0325, B:143:0x032d, B:145:0x0335, B:146:0x033d, B:148:0x0345, B:149:0x034d, B:151:0x0355, B:152:0x035d, B:154:0x0366, B:155:0x0372, B:157:0x037b, B:158:0x0383, B:160:0x038b, B:161:0x0393, B:163:0x039b, B:164:0x03a3, B:166:0x03ab, B:167:0x03b3, B:169:0x03bc, B:170:0x03c8, B:172:0x03d1, B:173:0x03d9, B:175:0x03e1, B:176:0x03e9, B:178:0x03f1, B:179:0x03f9, B:181:0x0401, B:182:0x0409, B:184:0x0411, B:185:0x041d, B:187:0x0426, B:188:0x0433, B:190:0x043c, B:191:0x0444, B:193:0x044c, B:194:0x0454, B:196:0x045d, B:8:0x001b), top: B:202:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C54001QlO c54001QlO = new C54001QlO();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2123270763:
                                if (!strA0q.equals("text_for_t_t_s")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c54001QlO.A0Z = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -2104371604:
                                if (strA0q.equals("is_in_post_capture")) {
                                    c54001QlO.A0p = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -2055210552:
                                if (strA0q.equals("text_transcript_preview_locale")) {
                                    c54001QlO.A0a = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -2017799364:
                                if (strA0q.equals("video_length_state")) {
                                    c54001QlO.A05((PfA) AbstractC39481nm.A03(abstractC78133k5, c4mv, PfA.class));
                                    break;
                                }
                                break;
                            case -1994212030:
                                if (strA0q.equals("backup_video_trim_params")) {
                                    c54001QlO.A0G = (VideoTrimParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, VideoTrimParams.class);
                                    break;
                                }
                                break;
                            case -1929607242:
                                if (strA0q.equals("camera_orientation")) {
                                    c54001QlO.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1924879907:
                                if (strA0q.equals("is_accessibility_focus_set_on_dismiss_button")) {
                                    c54001QlO.A0g = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1820106403:
                                if (strA0q.equals("is_in_text_canvas_mode")) {
                                    c54001QlO.A0q = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1764749233:
                                if (strA0q.equals("swapped_photo_overlay_params_unique_id")) {
                                    c54001QlO.A0W = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1745903373:
                                if (strA0q.equals("timeline_editor_backup_data")) {
                                    c54001QlO.A0D = (InspirationTimelineEditorBackupData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationTimelineEditorBackupData.class);
                                    break;
                                }
                                break;
                            case -1622168355:
                                if (strA0q.equals("initial_collage_sticker_width")) {
                                    c54001QlO.A0R = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1489674585:
                                if (strA0q.equals("has_initial_inspirations_applied")) {
                                    c54001QlO.A0e = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1421417376:
                                if (strA0q.equals("is_green_screen_effect_store_update_toggle")) {
                                    c54001QlO.A0n = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1390516411:
                                if (strA0q.equals("tts_state")) {
                                    c54001QlO.A06 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1312640257:
                                if (strA0q.equals("xposting_data")) {
                                    c54001QlO.A07 = (CrossPostingMetadata) AbstractC39481nm.A03(abstractC78133k5, c4mv, CrossPostingMetadata.class);
                                    break;
                                }
                                break;
                            case -1250718077:
                                if (strA0q.equals("location_permission_result")) {
                                    c54001QlO.A0P = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1100485620:
                                if (strA0q.equals("is_post_capture_view_ready")) {
                                    c54001QlO.A0u = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1052397958:
                                if (strA0q.equals("is_auto_trim_n_tooltip_dismissed")) {
                                    c54001QlO.A0j = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1042765837:
                                if (strA0q.equals("should_restore_ai_imagine_session")) {
                                    c54001QlO.A13 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1040933921:
                                if (strA0q.equals("music_suggestion_list")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, MusicTrackParams.class);
                                    c54001QlO.A0K = immutableListA01;
                                    C2N6.A07(immutableListA01, "musicSuggestionList");
                                    break;
                                }
                                break;
                            case -952155149:
                                if (strA0q.equals("tts_voice_type")) {
                                    c54001QlO.A06((InspirationTTSVoiceType) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationTTSVoiceType.class));
                                    break;
                                }
                                break;
                            case -840013532:
                                if (strA0q.equals("has_trashed_auto_add_music")) {
                                    c54001QlO.A0f = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -564444760:
                                if (strA0q.equals("edited_timed_element_unique_id")) {
                                    c54001QlO.A0T = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -477934096:
                                if (strA0q.equals("unique_id_of_text_element_before_timed_elements_editor")) {
                                    c54001QlO.A0b = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -459344456:
                                if (strA0q.equals("is_trim_editing_in_progress")) {
                                    c54001QlO.A10 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -422206697:
                                if (strA0q.equals("text_audio_m_v_a_mode")) {
                                    c54001QlO.A0F = (EnumC52160Pdn) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52160Pdn.class);
                                    break;
                                }
                                break;
                            case -238626046:
                                if (strA0q.equals("backup_t_t_s_audio_track_params")) {
                                    c54001QlO.A0H = (AudioTrackParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, AudioTrackParams.class);
                                    break;
                                }
                                break;
                            case -194715590:
                                if (strA0q.equals("inspiration_t_t_s_params_map")) {
                                    c54001QlO.A0N = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), InspirationTTSParams.class);
                                    break;
                                }
                                break;
                            case -136804592:
                                if (strA0q.equals("selected_inspiration_media_state_index")) {
                                    c54001QlO.A04 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -100023780:
                                if (strA0q.equals("video_editing_backup_data")) {
                                    c54001QlO.A0E = (InspirationVideoEditingData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationVideoEditingData.class);
                                    break;
                                }
                                break;
                            case -67016079:
                                if (strA0q.equals("music_editing_entry")) {
                                    c54001QlO.A0A(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case -16138008:
                                if (strA0q.equals("photo_preview_scale_factor")) {
                                    c54001QlO.A00 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1599455:
                                if (strA0q.equals("tagged_people_backup")) {
                                    c54001QlO.A08(AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposerTaggedUser.class));
                                    break;
                                }
                                break;
                            case 141647571:
                                if (strA0q.equals("text_audio_m_v_a_locale_pending_uri")) {
                                    c54001QlO.A0X = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 299081475:
                                if (strA0q.equals("is_post_capture_media_render_requested")) {
                                    c54001QlO.A0t = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 386550869:
                                if (strA0q.equals("is_product_tagging_suggestion_enabled")) {
                                    c54001QlO.A0v = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 443882800:
                                if (strA0q.equals("is_suggestions_tray_closed")) {
                                    c54001QlO.A0y = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 447949923:
                                if (strA0q.equals("camera_add_yours_template_overlay_params")) {
                                    ImmutableList immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationOverlayParamsHolder.class);
                                    c54001QlO.A0I = immutableListA012;
                                    C2N6.A07(immutableListA012, "cameraAddYoursTemplateOverlayParams");
                                    break;
                                }
                                break;
                            case 470669243:
                                if (strA0q.equals("inspiration_timed_element_params_backup")) {
                                    c54001QlO.A0O = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), InspirationTimedElementParams.class);
                                    break;
                                }
                                break;
                            case 576508331:
                                if (strA0q.equals("is_tall_screen_enabled")) {
                                    c54001QlO.A0z = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 638752578:
                                if (strA0q.equals("is_magic_montage_light_weight_processing")) {
                                    c54001QlO.A0s = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 701178935:
                                if (strA0q.equals("is_crop_box_modified")) {
                                    c54001QlO.A0l = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 819393776:
                                if (strA0q.equals("initial_collage_sticker_height")) {
                                    c54001QlO.A0Q = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 858740418:
                                if (strA0q.equals("is_current_effect_supporting_landscape")) {
                                    c54001QlO.A0m = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1033445490:
                                if (strA0q.equals("should_restore_ai_imagine_me_session")) {
                                    c54001QlO.A12 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1049001196:
                                if (strA0q.equals("capture_in_progress_source")) {
                                    c54001QlO.A09 = (Pdj) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pdj.class);
                                    break;
                                }
                                break;
                            case 1051888800:
                                if (strA0q.equals("camera_movable_overlay_params")) {
                                    c54001QlO.A07(AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationOverlayParamsHolder.class));
                                    break;
                                }
                                break;
                            case 1100244375:
                                if (strA0q.equals("backup_inspiration_t_t_s_params_map")) {
                                    c54001QlO.A0M = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), InspirationTTSParams.class);
                                    break;
                                }
                                break;
                            case 1138506662:
                                if (strA0q.equals("is_inline_effects_tray_enabled")) {
                                    c54001QlO.A0r = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1420751830:
                                if (strA0q.equals("is_in_nux_mode")) {
                                    c54001QlO.A0o = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1493479261:
                                if (strA0q.equals("audio_description_preview_locale")) {
                                    c54001QlO.A0S = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1566608644:
                                if (strA0q.equals("unique_id_of_text_element_for_t_t_s")) {
                                    c54001QlO.A0c = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1668340800:
                                if (strA0q.equals("should_disable_sticker_tray_animation")) {
                                    c54001QlO.A11 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1732107419:
                                if (strA0q.equals("camera_roll_entry_point")) {
                                    c54001QlO.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1767299140:
                                if (strA0q.equals("should_update_backup_t_t_s_track_params_and_map")) {
                                    c54001QlO.A14 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1826454843:
                                if (strA0q.equals("is_aspect_ratio_box_crop_active")) {
                                    c54001QlO.A0i = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1840324660:
                                if (strA0q.equals("is_caption_turned_on")) {
                                    c54001QlO.A0k = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2018325365:
                                if (strA0q.equals("music_source")) {
                                    c54001QlO.A04((EnumC52189Peu) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52189Peu.class));
                                    break;
                                }
                                break;
                            case 2043866051:
                                if (strA0q.equals("suggestion_tray_bundle_index")) {
                                    c54001QlO.A05 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 2088150449:
                                if (strA0q.equals("music_suggestion_index")) {
                                    c54001QlO.A03 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 2108509008:
                                if (strA0q.equals("text_audio_m_v_a_uri_pending_upload")) {
                                    c54001QlO.A0Y = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2121984633:
                                if (strA0q.equals("is_appended_sticker_params")) {
                                    c54001QlO.A0h = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationState.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationState(c54001QlO);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationState inspirationState = (InspirationState) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "audio_description_preview_locale", inspirationState.A0S);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationState.A0M, "backup_inspiration_t_t_s_params_map");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationState.A0H, "backup_t_t_s_audio_track_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationState.A0G, "backup_video_trim_params");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "camera_add_yours_template_overlay_params", inspirationState.A0I);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "camera_movable_overlay_params", inspirationState.A0J);
            int i = inspirationState.A01;
            c4mk.A16("camera_orientation");
            c4mk.A0q(i);
            int i2 = inspirationState.A02;
            c4mk.A16("camera_roll_entry_point");
            c4mk.A0q(i2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationState.A09, "capture_in_progress_source");
            AbstractC39481nm.A0E(c4mk, "edited_timed_element_unique_id", inspirationState.A0T);
            boolean z = inspirationState.A0e;
            c4mk.A16("has_initial_inspirations_applied");
            c4mk.A1D(z);
            boolean z2 = inspirationState.A0f;
            c4mk.A16("has_trashed_auto_add_music");
            c4mk.A1D(z2);
            AbstractC39481nm.A0C(c4mk, inspirationState.A0Q, "initial_collage_sticker_height");
            AbstractC39481nm.A0C(c4mk, inspirationState.A0R, "initial_collage_sticker_width");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationState.A0N, "inspiration_t_t_s_params_map");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationState.A0O, "inspiration_timed_element_params_backup");
            boolean z3 = inspirationState.A0g;
            c4mk.A16("is_accessibility_focus_set_on_dismiss_button");
            c4mk.A1D(z3);
            boolean z4 = inspirationState.A0h;
            c4mk.A16("is_appended_sticker_params");
            c4mk.A1D(z4);
            boolean z5 = inspirationState.A0i;
            c4mk.A16("is_aspect_ratio_box_crop_active");
            c4mk.A1D(z5);
            boolean z6 = inspirationState.A0j;
            c4mk.A16("is_auto_trim_n_tooltip_dismissed");
            c4mk.A1D(z6);
            boolean z7 = inspirationState.A0k;
            c4mk.A16("is_caption_turned_on");
            c4mk.A1D(z7);
            boolean z8 = inspirationState.A0l;
            c4mk.A16("is_crop_box_modified");
            c4mk.A1D(z8);
            boolean z9 = inspirationState.A0m;
            c4mk.A16("is_current_effect_supporting_landscape");
            c4mk.A1D(z9);
            boolean z10 = inspirationState.A0n;
            c4mk.A16("is_green_screen_effect_store_update_toggle");
            c4mk.A1D(z10);
            boolean z11 = inspirationState.A0o;
            c4mk.A16("is_in_nux_mode");
            c4mk.A1D(z11);
            boolean z12 = inspirationState.A0p;
            c4mk.A16("is_in_post_capture");
            c4mk.A1D(z12);
            boolean z13 = inspirationState.A0q;
            c4mk.A16("is_in_text_canvas_mode");
            c4mk.A1D(z13);
            boolean z14 = inspirationState.A0r;
            c4mk.A16("is_inline_effects_tray_enabled");
            c4mk.A1D(z14);
            boolean z15 = inspirationState.A0s;
            c4mk.A16("is_magic_montage_light_weight_processing");
            c4mk.A1D(z15);
            boolean z16 = inspirationState.A0t;
            c4mk.A16("is_post_capture_media_render_requested");
            c4mk.A1D(z16);
            boolean z17 = inspirationState.A0u;
            c4mk.A16("is_post_capture_view_ready");
            c4mk.A1D(z17);
            boolean z18 = inspirationState.A0v;
            c4mk.A16("is_product_tagging_suggestion_enabled");
            c4mk.A1D(z18);
            boolean z19 = inspirationState.A0y;
            c4mk.A16("is_suggestions_tray_closed");
            c4mk.A1D(z19);
            boolean z20 = inspirationState.A0z;
            c4mk.A16("is_tall_screen_enabled");
            c4mk.A1D(z20);
            boolean z21 = inspirationState.A10;
            c4mk.A16("is_trim_editing_in_progress");
            c4mk.A1D(z21);
            AbstractC39481nm.A09(c4mk, inspirationState.A0P, "location_permission_result");
            AbstractC39481nm.A0E(c4mk, "music_editing_entry", inspirationState.A0V);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationState.B1K(), "music_source");
            int i3 = inspirationState.A03;
            c4mk.A16("music_suggestion_index");
            c4mk.A0q(i3);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "music_suggestion_list", inspirationState.A0K);
            float f = inspirationState.A00;
            c4mk.A16("photo_preview_scale_factor");
            c4mk.A0p(f);
            int i4 = inspirationState.A04;
            c4mk.A16("selected_inspiration_media_state_index");
            c4mk.A0q(i4);
            boolean z22 = inspirationState.A11;
            c4mk.A16("should_disable_sticker_tray_animation");
            c4mk.A1D(z22);
            boolean z23 = inspirationState.A12;
            c4mk.A16("should_restore_ai_imagine_me_session");
            c4mk.A1D(z23);
            boolean z24 = inspirationState.A13;
            c4mk.A16("should_restore_ai_imagine_session");
            c4mk.A1D(z24);
            boolean z25 = inspirationState.A14;
            c4mk.A16("should_update_backup_t_t_s_track_params_and_map");
            c4mk.A1D(z25);
            int i5 = inspirationState.A05;
            c4mk.A16("suggestion_tray_bundle_index");
            c4mk.A0q(i5);
            AbstractC39481nm.A0E(c4mk, "swapped_photo_overlay_params_unique_id", inspirationState.A0W);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "tagged_people_backup", inspirationState.A0L);
            AbstractC39481nm.A0E(c4mk, "text_audio_m_v_a_locale_pending_uri", inspirationState.A0X);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationState.A0F, "text_audio_m_v_a_mode");
            AbstractC39481nm.A0E(c4mk, "text_audio_m_v_a_uri_pending_upload", inspirationState.A0Y);
            AbstractC39481nm.A0E(c4mk, "text_for_t_t_s", inspirationState.A0Z);
            AbstractC39481nm.A0E(c4mk, "text_transcript_preview_locale", inspirationState.A0a);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationState.A0D, "timeline_editor_backup_data");
            int i6 = inspirationState.A06;
            c4mk.A16("tts_state");
            c4mk.A0q(i6);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationState.BLK(), "tts_voice_type");
            AbstractC39481nm.A0E(c4mk, "unique_id_of_text_element_before_timed_elements_editor", inspirationState.A0b);
            AbstractC39481nm.A0E(c4mk, "unique_id_of_text_element_for_t_t_s", inspirationState.A0c);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationState.A0E, "video_editing_backup_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationState.BNL(), "video_length_state");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationState.A07, "xposting_data");
            c4mk.A0j();
        }
    }

    public InspirationState(C54001QlO c54001QlO) {
        this.A0S = c54001QlO.A0S;
        this.A0M = c54001QlO.A0M;
        this.A0H = c54001QlO.A0H;
        this.A0G = c54001QlO.A0G;
        ImmutableList immutableList = c54001QlO.A0I;
        C2N6.A07(immutableList, "cameraAddYoursTemplateOverlayParams");
        this.A0I = immutableList;
        ImmutableList immutableList2 = c54001QlO.A0J;
        C2N6.A07(immutableList2, "cameraMovableOverlayParams");
        this.A0J = immutableList2;
        this.A01 = c54001QlO.A01;
        this.A02 = c54001QlO.A02;
        this.A09 = c54001QlO.A09;
        this.A0T = c54001QlO.A0T;
        String str = c54001QlO.A0U;
        C2N6.A07(str, "formatChangeReason");
        this.A0U = str;
        this.A08 = c54001QlO.A08;
        this.A0e = c54001QlO.A0e;
        this.A0f = c54001QlO.A0f;
        this.A0Q = c54001QlO.A0Q;
        this.A0R = c54001QlO.A0R;
        this.A0N = c54001QlO.A0N;
        this.A0O = c54001QlO.A0O;
        this.A0g = c54001QlO.A0g;
        this.A0h = c54001QlO.A0h;
        this.A0i = c54001QlO.A0i;
        this.A0j = c54001QlO.A0j;
        this.A0k = c54001QlO.A0k;
        this.A0l = c54001QlO.A0l;
        this.A0m = c54001QlO.A0m;
        this.A0n = c54001QlO.A0n;
        this.A0o = c54001QlO.A0o;
        this.A0p = c54001QlO.A0p;
        this.A0q = c54001QlO.A0q;
        this.A0r = c54001QlO.A0r;
        this.A0s = c54001QlO.A0s;
        this.A0t = c54001QlO.A0t;
        this.A0u = c54001QlO.A0u;
        this.A0v = c54001QlO.A0v;
        this.A0w = c54001QlO.A0w;
        this.A0x = c54001QlO.A0x;
        this.A0y = c54001QlO.A0y;
        this.A0z = c54001QlO.A0z;
        this.A10 = c54001QlO.A10;
        this.A0P = c54001QlO.A0P;
        String str2 = c54001QlO.A0V;
        C2N6.A07(str2, "musicEditingEntry");
        this.A0V = str2;
        this.A0A = c54001QlO.A0A;
        this.A03 = c54001QlO.A03;
        ImmutableList immutableList3 = c54001QlO.A0K;
        C2N6.A07(immutableList3, "musicSuggestionList");
        this.A0K = immutableList3;
        this.A00 = c54001QlO.A00;
        this.A04 = c54001QlO.A04;
        this.A11 = c54001QlO.A11;
        this.A12 = c54001QlO.A12;
        this.A13 = c54001QlO.A13;
        this.A14 = c54001QlO.A14;
        this.A05 = c54001QlO.A05;
        this.A0W = c54001QlO.A0W;
        ImmutableList immutableList4 = c54001QlO.A0L;
        C2N6.A07(immutableList4, "taggedPeopleBackup");
        this.A0L = immutableList4;
        this.A0X = c54001QlO.A0X;
        this.A0F = c54001QlO.A0F;
        this.A0Y = c54001QlO.A0Y;
        this.A0Z = c54001QlO.A0Z;
        this.A0a = c54001QlO.A0a;
        this.A0D = c54001QlO.A0D;
        this.A06 = c54001QlO.A06;
        this.A0C = c54001QlO.A0C;
        this.A0b = c54001QlO.A0b;
        this.A0c = c54001QlO.A0c;
        this.A0E = c54001QlO.A0E;
        this.A0B = c54001QlO.A0B;
        this.A07 = c54001QlO.A07;
        this.A0d = Collections.unmodifiableSet(c54001QlO.A0d);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC56089Rve
    public PhY ApY() {
        if (this.A0d.contains("formatMode")) {
            return this.A08;
        }
        if (A15 == null) {
            synchronized (this) {
                if (A15 == null) {
                    A15 = PhY.A0e;
                }
            }
        }
        return A15;
    }

    @Override // p000X.InterfaceC56089Rve
    public EnumC52189Peu B1K() {
        if (this.A0d.contains("musicSource")) {
            return this.A0A;
        }
        if (A16 == null) {
            synchronized (this) {
                if (A16 == null) {
                    A16 = EnumC52189Peu.A06;
                }
            }
        }
        return A16;
    }

    @Override // p000X.InterfaceC56089Rve
    public InspirationTTSVoiceType BLK() {
        if (this.A0d.contains("ttsVoiceType")) {
            return this.A0C;
        }
        if (A18 == null) {
            synchronized (this) {
                if (A18 == null) {
                    A18 = InterfaceC56089Rve.A01;
                }
            }
        }
        return A18;
    }

    @Override // p000X.InterfaceC56089Rve
    public PfA BNL() {
        if (this.A0d.contains("videoLengthState")) {
            return this.A0B;
        }
        if (A17 == null) {
            synchronized (this) {
                if (A17 == null) {
                    A17 = PfA.A02;
                }
            }
        }
        return A17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationState) {
                InspirationState inspirationState = (InspirationState) obj;
                if (!C24750yX.areEqual(this.A0S, inspirationState.A0S) || !C24750yX.areEqual(this.A0M, inspirationState.A0M) || !C24750yX.areEqual(this.A0H, inspirationState.A0H) || !C24750yX.areEqual(this.A0G, inspirationState.A0G) || !C24750yX.areEqual(this.A0I, inspirationState.A0I) || !C24750yX.areEqual(this.A0J, inspirationState.A0J) || this.A01 != inspirationState.A01 || this.A02 != inspirationState.A02 || this.A09 != inspirationState.A09 || !C24750yX.areEqual(this.A0T, inspirationState.A0T) || !C24750yX.areEqual(this.A0U, inspirationState.A0U) || ApY() != inspirationState.ApY() || this.A0e != inspirationState.A0e || this.A0f != inspirationState.A0f || !C24750yX.areEqual(this.A0Q, inspirationState.A0Q) || !C24750yX.areEqual(this.A0R, inspirationState.A0R) || !C24750yX.areEqual(this.A0N, inspirationState.A0N) || !C24750yX.areEqual(this.A0O, inspirationState.A0O) || this.A0g != inspirationState.A0g || this.A0h != inspirationState.A0h || this.A0i != inspirationState.A0i || this.A0j != inspirationState.A0j || this.A0k != inspirationState.A0k || this.A0l != inspirationState.A0l || this.A0m != inspirationState.A0m || this.A0n != inspirationState.A0n || this.A0o != inspirationState.A0o || this.A0p != inspirationState.A0p || this.A0q != inspirationState.A0q || this.A0r != inspirationState.A0r || this.A0s != inspirationState.A0s || this.A0t != inspirationState.A0t || this.A0u != inspirationState.A0u || this.A0v != inspirationState.A0v || this.A0w != inspirationState.A0w || this.A0x != inspirationState.A0x || this.A0y != inspirationState.A0y || this.A0z != inspirationState.A0z || this.A10 != inspirationState.A10 || !C24750yX.areEqual(this.A0P, inspirationState.A0P) || !C24750yX.areEqual(this.A0V, inspirationState.A0V) || B1K() != inspirationState.B1K() || this.A03 != inspirationState.A03 || !C24750yX.areEqual(this.A0K, inspirationState.A0K) || this.A00 != inspirationState.A00 || this.A04 != inspirationState.A04 || this.A11 != inspirationState.A11 || this.A12 != inspirationState.A12 || this.A13 != inspirationState.A13 || this.A14 != inspirationState.A14 || this.A05 != inspirationState.A05 || !C24750yX.areEqual(this.A0W, inspirationState.A0W) || !C24750yX.areEqual(this.A0L, inspirationState.A0L) || !C24750yX.areEqual(this.A0X, inspirationState.A0X) || this.A0F != inspirationState.A0F || !C24750yX.areEqual(this.A0Y, inspirationState.A0Y) || !C24750yX.areEqual(this.A0Z, inspirationState.A0Z) || !C24750yX.areEqual(this.A0a, inspirationState.A0a) || !C24750yX.areEqual(this.A0D, inspirationState.A0D) || this.A06 != inspirationState.A06 || !C24750yX.areEqual(BLK(), inspirationState.BLK()) || !C24750yX.areEqual(this.A0b, inspirationState.A0b) || !C24750yX.areEqual(this.A0c, inspirationState.A0c) || !C24750yX.areEqual(this.A0E, inspirationState.A0E) || BNL() != inspirationState.BNL() || !C24750yX.areEqual(this.A07, inspirationState.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, (C2N6.A04(this.A0E, C2N6.A04(this.A0c, C2N6.A04(this.A0b, C2N6.A04(BLK(), (C2N6.A04(this.A0D, C2N6.A04(this.A0a, C2N6.A04(this.A0Z, C2N6.A04(this.A0Y, (C2N6.A04(this.A0X, C2N6.A04(this.A0L, C2N6.A04(this.A0W, (C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((AbstractC36440HSv.A05(C2N6.A04(this.A0K, (((C2N6.A04(this.A0V, C2N6.A04(this.A0P, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0O, C2N6.A04(this.A0N, C2N6.A04(this.A0R, C2N6.A04(this.A0Q, C2N6.A02(C2N6.A02((C2N6.A04(this.A0U, C2N6.A04(this.A0T, (((((C2N6.A04(this.A0J, C2N6.A04(this.A0I, C2N6.A04(this.A0G, C2N6.A04(this.A0H, C2N6.A04(this.A0M, C2N6.A03(this.A0S)))))) * 31) + this.A01) * 31) + this.A02) * 31) + AbstractC165647oU.A08(this.A09))) * 31) + AbstractC165647oU.A08(ApY()), this.A0e), this.A0f))))), this.A0g), this.A0h), this.A0i), this.A0j), this.A0k), this.A0l), this.A0m), this.A0n), this.A0o), this.A0p), this.A0q), this.A0r), this.A0s), this.A0t), this.A0u), this.A0v), this.A0w), this.A0x), this.A0y), this.A0z), this.A10))) * 31) + AbstractC165647oU.A08(B1K())) * 31) + this.A03), this.A00) * 31) + this.A04, this.A11), this.A12), this.A13), this.A14) * 31) + this.A05))) * 31) + AbstractC165647oU.A08(this.A0F))))) * 31) + this.A06)))) * 31) + ECJ.A01(BNL()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A0S);
        ImmutableMap immutableMap = this.A0M;
        if (immutableMap == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y = ECJ.A0Y(parcel, immutableMap);
            while (c4ggA0Y.hasNext()) {
                parcel.writeParcelable((Parcelable) ECL.A0B(parcel, c4ggA0Y), i);
            }
        }
        AudioTrackParams audioTrackParams = this.A0H;
        if (audioTrackParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            audioTrackParams.writeToParcel(parcel, i);
        }
        AbstractC50866Og1.A11(parcel, this.A0G, i);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A0I);
        while (c4ggA0a.hasNext()) {
            AbstractC50866Og1.A19(parcel, c4ggA0a, i);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A0J);
        while (c4ggA0a2.hasNext()) {
            AbstractC50866Og1.A19(parcel, c4ggA0a2, i);
        }
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        C18P.A0x(parcel, this.A09);
        C18P.A10(parcel, this.A0T);
        parcel.writeString(this.A0U);
        C18P.A0x(parcel, this.A08);
        parcel.writeInt(this.A0e ? 1 : 0);
        parcel.writeInt(this.A0f ? 1 : 0);
        C18P.A0y(parcel, this.A0Q);
        C18P.A0y(parcel, this.A0R);
        ImmutableMap immutableMap2 = this.A0N;
        if (immutableMap2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y2 = ECJ.A0Y(parcel, immutableMap2);
            while (c4ggA0Y2.hasNext()) {
                parcel.writeParcelable((Parcelable) ECL.A0B(parcel, c4ggA0Y2), i);
            }
        }
        ImmutableMap immutableMap3 = this.A0O;
        if (immutableMap3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y3 = ECJ.A0Y(parcel, immutableMap3);
            while (c4ggA0Y3.hasNext()) {
                ((InspirationTimedElementParams) ECL.A0B(parcel, c4ggA0Y3)).writeToParcel(parcel, i);
            }
        }
        parcel.writeInt(this.A0g ? 1 : 0);
        parcel.writeInt(this.A0h ? 1 : 0);
        parcel.writeInt(this.A0i ? 1 : 0);
        parcel.writeInt(this.A0j ? 1 : 0);
        parcel.writeInt(this.A0k ? 1 : 0);
        parcel.writeInt(this.A0l ? 1 : 0);
        parcel.writeInt(this.A0m ? 1 : 0);
        parcel.writeInt(this.A0n ? 1 : 0);
        parcel.writeInt(this.A0o ? 1 : 0);
        parcel.writeInt(this.A0p ? 1 : 0);
        parcel.writeInt(this.A0q ? 1 : 0);
        parcel.writeInt(this.A0r ? 1 : 0);
        parcel.writeInt(this.A0s ? 1 : 0);
        parcel.writeInt(this.A0t ? 1 : 0);
        parcel.writeInt(this.A0u ? 1 : 0);
        parcel.writeInt(this.A0v ? 1 : 0);
        parcel.writeInt(this.A0w ? 1 : 0);
        parcel.writeInt(this.A0x ? 1 : 0);
        parcel.writeInt(this.A0y ? 1 : 0);
        parcel.writeInt(this.A0z ? 1 : 0);
        parcel.writeInt(this.A10 ? 1 : 0);
        AbstractC93764aE.A0o(parcel, this.A0P);
        parcel.writeString(this.A0V);
        C18P.A0x(parcel, this.A0A);
        parcel.writeInt(this.A03);
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A0K);
        while (c4ggA0a3.hasNext()) {
            ((MusicTrackParams) c4ggA0a3.next()).writeToParcel(parcel, i);
        }
        parcel.writeFloat(this.A00);
        parcel.writeInt(this.A04);
        parcel.writeInt(this.A11 ? 1 : 0);
        parcel.writeInt(this.A12 ? 1 : 0);
        parcel.writeInt(this.A13 ? 1 : 0);
        parcel.writeInt(this.A14 ? 1 : 0);
        parcel.writeInt(this.A05);
        C18P.A10(parcel, this.A0W);
        C4GG c4ggA0a4 = C18P.A0a(parcel, this.A0L);
        while (c4ggA0a4.hasNext()) {
            ((ComposerTaggedUser) c4ggA0a4.next()).writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0X);
        C18P.A0x(parcel, this.A0F);
        C18P.A10(parcel, this.A0Y);
        C18P.A10(parcel, this.A0Z);
        C18P.A10(parcel, this.A0a);
        C18P.A0w(parcel, this.A0D, i);
        parcel.writeInt(this.A06);
        C18P.A0w(parcel, this.A0C, i);
        C18P.A10(parcel, this.A0b);
        C18P.A10(parcel, this.A0c);
        C18P.A0w(parcel, this.A0E, i);
        C18P.A0x(parcel, this.A0B);
        CrossPostingMetadata crossPostingMetadata = this.A07;
        if (crossPostingMetadata == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            crossPostingMetadata.writeToParcel(parcel, i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0d);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
