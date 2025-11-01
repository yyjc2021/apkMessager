package com.facebook.ipc.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.magicmontage.model.InspirationMagicMontageData;
import com.facebook.inspiration.model.InspirationAIBackdropData;
import com.facebook.inspiration.model.InspirationAIExpanderData;
import com.facebook.inspiration.model.InspirationAiImagineData;
import com.facebook.inspiration.model.InspirationEffectWithSource;
import com.facebook.inspiration.model.InspirationTTSParams;
import com.facebook.inspiration.model.InspirationVideoEditingData;
import com.facebook.inspiration.model.InspirationVideoSegment;
import com.facebook.inspiration.model.movableoverlay.InspirationDoodleParams;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayParamsHolder;
import com.facebook.inspiration.model.movableoverlay.InspirationPollInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationTextState;
import com.facebook.inspiration.model.pagescta.InspirationPagesCtaParams;
import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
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
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC53819Qgi;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C38151ky;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53715QYw;
import p000X.C53925Qj2;
import p000X.C54143QqF;
import p000X.ECJ;
import p000X.ECK;
import p000X.ECL;
import p000X.EnumC39391nP;
import p000X.InterfaceC56090Rvf;
import p000X.Pe2;
import p000X.PeB;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationEditingData implements Parcelable, InterfaceC56090Rvf {
    public static volatile Pe2 A0f;
    public static volatile InspirationEffectWithSource A0g;
    public static volatile InspirationDoodleParams A0h;
    public static volatile InspirationTextState A0i;
    public static volatile PeB A0j;
    public static volatile PersistableRect A0k;
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(79);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public InspirationMagicMontageData A05;
    public InspirationAIBackdropData A06;
    public InspirationAIExpanderData A07;
    public InspirationAiImagineData A08;
    public Pe2 A09;
    public InspirationEffectWithSource A0A;
    public InspirationEffectWithSource A0B;
    public InspirationEffectWithSource A0C;
    public InspirationVideoEditingData A0D;
    public InspirationDoodleParams A0E;
    public InspirationPollInfo A0F;
    public InspirationTextState A0G;
    public InspirationPagesCtaParams A0H;
    public InspirationBackupEditingData A0I;
    public InspirationBackupEditingData A0J;
    public InspirationBackupEditingData A0K;
    public InspirationProcessedMediaData A0L;
    public InspirationProcessedMediaData A0M;
    public InspirationZoomCropParams A0N;
    public PeB A0O;
    public MediaData A0P;
    public PersistableRect A0Q;
    public ImmutableList A0R;
    public ImmutableList A0S;
    public ImmutableList A0T;
    public ImmutableList A0U;
    public ImmutableMap A0V;
    public String A0W;
    public String A0X;
    public String A0Y;
    public String A0Z;
    public String A0a;
    public Set A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:148:0x0018 A[Catch: Exception -> 0x0318, TryCatch #0 {Exception -> 0x0318, blocks: (B:144:0x0005, B:146:0x000d, B:147:0x0015, B:148:0x0018, B:152:0x0025, B:154:0x002d, B:155:0x0039, B:157:0x0041, B:158:0x0048, B:160:0x0050, B:161:0x0057, B:163:0x005f, B:164:0x0067, B:166:0x006f, B:167:0x0076, B:169:0x007e, B:170:0x0089, B:172:0x0091, B:245:0x0271, B:173:0x00a2, B:175:0x00aa, B:176:0x00b5, B:178:0x00bd, B:179:0x00c9, B:181:0x00d1, B:182:0x00d9, B:184:0x00e1, B:185:0x00f0, B:187:0x00f8, B:188:0x0104, B:190:0x010c, B:191:0x011d, B:193:0x0125, B:194:0x0131, B:196:0x0139, B:197:0x0143, B:199:0x014b, B:200:0x0153, B:202:0x015b, B:203:0x0167, B:205:0x016f, B:206:0x017b, B:208:0x0183, B:209:0x018b, B:211:0x0193, B:212:0x019b, B:214:0x01a3, B:215:0x01af, B:217:0x01b7, B:218:0x01c7, B:220:0x01cf, B:221:0x01de, B:223:0x01e6, B:224:0x01ee, B:226:0x01f6, B:227:0x0202, B:229:0x020a, B:230:0x0212, B:232:0x021a, B:233:0x0226, B:235:0x022e, B:236:0x0236, B:238:0x023e, B:239:0x024a, B:241:0x0252, B:242:0x025a, B:244:0x0262, B:246:0x0276, B:248:0x027e, B:249:0x0286, B:251:0x028e, B:252:0x0296, B:254:0x029e, B:255:0x02aa, B:257:0x02b2, B:258:0x02be, B:260:0x02c6, B:261:0x02ce, B:263:0x02d6, B:264:0x02de, B:266:0x02e6, B:267:0x02ee, B:269:0x02f6, B:270:0x0302, B:272:0x030a, B:149:0x001b), top: B:278:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            C53925Qj2 c53925Qj2 = new C53925Qj2();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1916156406:
                                if (!strA0q.equals("is_from_text_canvas")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c53925Qj2.A0c = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1905946971:
                                if (strA0q.equals("inspiration_pages_cta_params")) {
                                    c53925Qj2.A0H = (InspirationPagesCtaParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationPagesCtaParams.class);
                                    break;
                                }
                                break;
                            case -1576916315:
                                if (strA0q.equals("photo_uri_generated_from_text_canvas")) {
                                    c53925Qj2.A0Z = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1544486294:
                                if (strA0q.equals("post_capture_snapshot_height")) {
                                    c53925Qj2.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1507283358:
                                if (strA0q.equals("is_preset_stickers_added")) {
                                    c53925Qj2.A0e = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1308366631:
                                if (strA0q.equals("inspiration_a_i_expander_data")) {
                                    c53925Qj2.A07 = (InspirationAIExpanderData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationAIExpanderData.class);
                                    break;
                                }
                                break;
                            case -1273278130:
                                if (strA0q.equals("backup_editing_data")) {
                                    c53925Qj2.A0I = (InspirationBackupEditingData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationBackupEditingData.class);
                                    break;
                                }
                                break;
                            case -1123190129:
                                if (strA0q.equals("expected_height_for_media_generated_from_photo")) {
                                    c53925Qj2.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1123147783:
                                if (strA0q.equals("applied_postcapture_inspiration_model")) {
                                    c53925Qj2.A0A = AbstractC50866Og1.A0M(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1122219305:
                                if (strA0q.equals("inspiration_doodle_params")) {
                                    InspirationDoodleParams inspirationDoodleParams = (InspirationDoodleParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationDoodleParams.class);
                                    c53925Qj2.A0E = inspirationDoodleParams;
                                    str = "inspirationDoodleParams";
                                    C2N6.A07(inspirationDoodleParams, "inspirationDoodleParams");
                                    C53925Qj2.A00(c53925Qj2, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -1023412186:
                                if (strA0q.equals("is_overlay_adjusted_relative_to_media")) {
                                    c53925Qj2.A0d = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -979579367:
                                if (strA0q.equals("inspiration_poll_info")) {
                                    c53925Qj2.A0F = (InspirationPollInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationPollInfo.class);
                                    break;
                                }
                                break;
                            case -930302381:
                                if (strA0q.equals("original_media_data")) {
                                    c53925Qj2.A0P = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -764561750:
                                if (strA0q.equals("inspiration_video_editing_data")) {
                                    c53925Qj2.A0D = (InspirationVideoEditingData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationVideoEditingData.class);
                                    break;
                                }
                                break;
                            case -759957634:
                                if (strA0q.equals("expected_width_for_media_generated_from_photo")) {
                                    c53925Qj2.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -727314150:
                                if (strA0q.equals("selected_effect_copy_for_undo")) {
                                    InspirationEffectWithSource inspirationEffectWithSourceA0M = AbstractC50866Og1.A0M(abstractC78133k5, c4mv);
                                    c53925Qj2.A0C = inspirationEffectWithSourceA0M;
                                    str = "selectedEffectCopyForUndo";
                                    C2N6.A07(inspirationEffectWithSourceA0M, "selectedEffectCopyForUndo");
                                    C53925Qj2.A00(c53925Qj2, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -661613907:
                                if (strA0q.equals("rotation_degree")) {
                                    c53925Qj2.A04 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -373816423:
                                if (strA0q.equals("applied_precapture_inspiration_models")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationEffectWithSource.class);
                                    c53925Qj2.A0R = immutableListA01;
                                    C2N6.A07(immutableListA01, "appliedPrecaptureInspirationModels");
                                    break;
                                }
                                break;
                            case -194715590:
                                if (strA0q.equals("inspiration_t_t_s_params_map")) {
                                    c53925Qj2.A0V = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), InspirationTTSParams.class);
                                    break;
                                }
                                break;
                            case -187466155:
                                if (strA0q.equals("inspiration_ai_imagine_data")) {
                                    c53925Qj2.A08 = (InspirationAiImagineData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationAiImagineData.class);
                                    break;
                                }
                                break;
                            case -12058598:
                                if (strA0q.equals("applied_precapture_inspiration_model")) {
                                    c53925Qj2.A0B = AbstractC50866Og1.A0M(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 100237406:
                                if (strA0q.equals("inspiration_zoom_crop_params")) {
                                    c53925Qj2.A0N = AbstractC50866Og1.A0R(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 188938100:
                                if (strA0q.equals("last_inspiration_processed_media_data")) {
                                    c53925Qj2.A0M = (InspirationProcessedMediaData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationProcessedMediaData.class);
                                    break;
                                }
                                break;
                            case 228748068:
                                if (strA0q.equals("magic_montage_data")) {
                                    c53925Qj2.A05 = (InspirationMagicMontageData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationMagicMontageData.class);
                                    break;
                                }
                                break;
                            case 241240099:
                                if (strA0q.equals("post_capture_snapshot_width")) {
                                    c53925Qj2.A03 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 241285889:
                                if (strA0q.equals("backup_video_segments")) {
                                    c53925Qj2.A0S = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoSegment.class);
                                    break;
                                }
                                break;
                            case 464493291:
                                if (strA0q.equals("inspiration_processed_media_data")) {
                                    c53925Qj2.A0L = (InspirationProcessedMediaData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationProcessedMediaData.class);
                                    break;
                                }
                                break;
                            case 467072343:
                                if (strA0q.equals("media_type_generated_from_photo")) {
                                    PeB peB = (PeB) AbstractC39481nm.A03(abstractC78133k5, c4mv, PeB.class);
                                    c53925Qj2.A0O = peB;
                                    str = "mediaTypeGeneratedFromPhoto";
                                    C2N6.A07(peB, "mediaTypeGeneratedFromPhoto");
                                    C53925Qj2.A00(c53925Qj2, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 488328237:
                                if (strA0q.equals("current_tool_backup_editing_data")) {
                                    c53925Qj2.A0J = (InspirationBackupEditingData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationBackupEditingData.class);
                                    break;
                                }
                                break;
                            case 494707432:
                                if (strA0q.equals("inspiration_add_yours_template_overlay_params")) {
                                    ImmutableList immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationOverlayParamsHolder.class);
                                    c53925Qj2.A0T = immutableListA012;
                                    C2N6.A07(immutableListA012, "inspirationAddYoursTemplateOverlayParams");
                                    break;
                                }
                                break;
                            case 543453426:
                                if (strA0q.equals("applied_swipeable_effect_model_id")) {
                                    c53925Qj2.A0W = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 570363562:
                                if (strA0q.equals("inspiration_a_i_backdrop_data")) {
                                    c53925Qj2.A06 = (InspirationAIBackdropData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationAIBackdropData.class);
                                    break;
                                }
                                break;
                            case 1100085051:
                                if (strA0q.equals("inspiration_movable_overlay_params")) {
                                    c53925Qj2.A03(AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationOverlayParamsHolder.class));
                                    break;
                                }
                                break;
                            case 1293767154:
                                if (strA0q.equals("crop_mode")) {
                                    Pe2 pe2 = (Pe2) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pe2.class);
                                    c53925Qj2.A09 = pe2;
                                    str = "cropMode";
                                    C2N6.A07(pe2, "cropMode");
                                    C53925Qj2.A00(c53925Qj2, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 1497604875:
                                if (strA0q.equals("last_processed_editing_data")) {
                                    c53925Qj2.A0K = (InspirationBackupEditingData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationBackupEditingData.class);
                                    break;
                                }
                                break;
                            case 1678936827:
                                if (strA0q.equals("media_uri_generated_from_photo")) {
                                    c53925Qj2.A0Y = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1810301335:
                                if (strA0q.equals("media_crop_box")) {
                                    c53925Qj2.A02(AbstractC50866Og1.A0X(abstractC78133k5, c4mv));
                                    break;
                                }
                                break;
                            case 1962095602:
                                if (strA0q.equals("edited_image_uri")) {
                                    c53925Qj2.A0X = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2025983924:
                                if (strA0q.equals("processed_media_type_id")) {
                                    c53925Qj2.A0a = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2059791220:
                                if (strA0q.equals("inspiration_text_state")) {
                                    c53925Qj2.A01((InspirationTextState) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationTextState.class));
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationEditingData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationEditingData(c53925Qj2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationEditingData inspirationEditingData = (InspirationEditingData) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.A0A, "applied_postcapture_inspiration_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.A0B, "applied_precapture_inspiration_model");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "applied_precapture_inspiration_models", inspirationEditingData.A0R);
            AbstractC39481nm.A0E(c4mk, "applied_swipeable_effect_model_id", inspirationEditingData.A0W);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.A0I, "backup_editing_data");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "backup_video_segments", inspirationEditingData.A0S);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.Ah2(), "crop_mode");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.A0J, "current_tool_backup_editing_data");
            AbstractC39481nm.A0E(c4mk, "edited_image_uri", inspirationEditingData.A0X);
            int i = inspirationEditingData.A00;
            c4mk.A16("expected_height_for_media_generated_from_photo");
            c4mk.A0q(i);
            int i2 = inspirationEditingData.A01;
            c4mk.A16("expected_width_for_media_generated_from_photo");
            c4mk.A0q(i2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.A06, "inspiration_a_i_backdrop_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.A07, "inspiration_a_i_expander_data");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "inspiration_add_yours_template_overlay_params", inspirationEditingData.A0T);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.A08, "inspiration_ai_imagine_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.AtU(), "inspiration_doodle_params");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "inspiration_movable_overlay_params", inspirationEditingData.A0U);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.A0H, "inspiration_pages_cta_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.A0F, "inspiration_poll_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.A0L, "inspiration_processed_media_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.A0V, "inspiration_t_t_s_params_map");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.Atg(), "inspiration_text_state");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.A0D, "inspiration_video_editing_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.A0N, "inspiration_zoom_crop_params");
            boolean z = inspirationEditingData.A0c;
            c4mk.A16("is_from_text_canvas");
            c4mk.A1D(z);
            boolean z2 = inspirationEditingData.A0d;
            c4mk.A16("is_overlay_adjusted_relative_to_media");
            c4mk.A1D(z2);
            boolean z3 = inspirationEditingData.A0e;
            c4mk.A16("is_preset_stickers_added");
            c4mk.A1D(z3);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.A0M, "last_inspiration_processed_media_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.A0K, "last_processed_editing_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.A05, "magic_montage_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.AyP(), "media_crop_box");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.Ayi(), "media_type_generated_from_photo");
            AbstractC39481nm.A0E(c4mk, "media_uri_generated_from_photo", inspirationEditingData.A0Y);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.A0P, "original_media_data");
            AbstractC39481nm.A0E(c4mk, "photo_uri_generated_from_text_canvas", inspirationEditingData.A0Z);
            int i3 = inspirationEditingData.A02;
            c4mk.A16("post_capture_snapshot_height");
            c4mk.A0q(i3);
            int i4 = inspirationEditingData.A03;
            c4mk.A16("post_capture_snapshot_width");
            c4mk.A0q(i4);
            AbstractC39481nm.A0E(c4mk, "processed_media_type_id", inspirationEditingData.A0a);
            int i5 = inspirationEditingData.A04;
            c4mk.A16("rotation_degree");
            c4mk.A0q(i5);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEditingData.BCl(), "selected_effect_copy_for_undo");
            c4mk.A0j();
        }
    }

    public InspirationEditingData(C53925Qj2 c53925Qj2) {
        this.A0A = c53925Qj2.A0A;
        this.A0B = c53925Qj2.A0B;
        ImmutableList immutableList = c53925Qj2.A0R;
        C2N6.A07(immutableList, "appliedPrecaptureInspirationModels");
        this.A0R = immutableList;
        this.A0W = c53925Qj2.A0W;
        this.A0I = c53925Qj2.A0I;
        this.A0S = c53925Qj2.A0S;
        this.A09 = c53925Qj2.A09;
        this.A0J = c53925Qj2.A0J;
        this.A0X = c53925Qj2.A0X;
        this.A00 = c53925Qj2.A00;
        this.A01 = c53925Qj2.A01;
        this.A06 = c53925Qj2.A06;
        this.A07 = c53925Qj2.A07;
        ImmutableList immutableList2 = c53925Qj2.A0T;
        C2N6.A07(immutableList2, "inspirationAddYoursTemplateOverlayParams");
        this.A0T = immutableList2;
        this.A08 = c53925Qj2.A08;
        this.A0E = c53925Qj2.A0E;
        ImmutableList immutableList3 = c53925Qj2.A0U;
        C2N6.A07(immutableList3, "inspirationMovableOverlayParams");
        this.A0U = immutableList3;
        this.A0H = c53925Qj2.A0H;
        this.A0F = c53925Qj2.A0F;
        this.A0L = c53925Qj2.A0L;
        this.A0V = c53925Qj2.A0V;
        this.A0G = c53925Qj2.A0G;
        this.A0D = c53925Qj2.A0D;
        this.A0N = c53925Qj2.A0N;
        this.A0c = c53925Qj2.A0c;
        this.A0d = c53925Qj2.A0d;
        this.A0e = c53925Qj2.A0e;
        this.A0M = c53925Qj2.A0M;
        this.A0K = c53925Qj2.A0K;
        this.A05 = c53925Qj2.A05;
        this.A0Q = c53925Qj2.A0Q;
        this.A0O = c53925Qj2.A0O;
        this.A0Y = c53925Qj2.A0Y;
        this.A0P = c53925Qj2.A0P;
        this.A0Z = c53925Qj2.A0Z;
        this.A02 = c53925Qj2.A02;
        this.A03 = c53925Qj2.A03;
        this.A0a = c53925Qj2.A0a;
        this.A04 = c53925Qj2.A04;
        this.A0C = c53925Qj2.A0C;
        this.A0b = Collections.unmodifiableSet(c53925Qj2.A0b);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C53925Qj2 A00(InterfaceC56090Rvf interfaceC56090Rvf) {
        return interfaceC56090Rvf != null ? new C53925Qj2(interfaceC56090Rvf) : new C53925Qj2();
    }

    @Override // p000X.InterfaceC56090Rvf
    public Pe2 Ah2() {
        if (this.A0b.contains("cropMode")) {
            return this.A09;
        }
        if (A0f == null) {
            synchronized (this) {
                if (A0f == null) {
                    A0f = Pe2.A04;
                }
            }
        }
        return A0f;
    }

    @Override // p000X.InterfaceC56090Rvf
    public InspirationDoodleParams AtU() {
        if (this.A0b.contains("inspirationDoodleParams")) {
            return this.A0E;
        }
        if (A0h == null) {
            synchronized (this) {
                if (A0h == null) {
                    A0h = new InspirationDoodleParams(null, null, null, "", AnonymousClass001.A0x());
                }
            }
        }
        return A0h;
    }

    @Override // p000X.InterfaceC56090Rvf
    public InspirationTextState Atg() {
        if (this.A0b.contains("inspirationTextState")) {
            return this.A0G;
        }
        if (A0i == null) {
            synchronized (this) {
                if (A0i == null) {
                    A0i = new InspirationTextState(new C53715QYw());
                }
            }
        }
        return A0i;
    }

    @Override // p000X.InterfaceC56090Rvf
    public PersistableRect AyP() {
        if (this.A0b.contains("mediaCropBox")) {
            return this.A0Q;
        }
        if (A0k == null) {
            synchronized (this) {
                if (A0k == null) {
                    A0k = new PersistableRect(1.0f, 0.0f, 1.0f, 0.0f);
                }
            }
        }
        return A0k;
    }

    @Override // p000X.InterfaceC56090Rvf
    public PeB Ayi() {
        if (this.A0b.contains("mediaTypeGeneratedFromPhoto")) {
            return this.A0O;
        }
        if (A0j == null) {
            synchronized (this) {
                if (A0j == null) {
                    A0j = PeB.A04;
                }
            }
        }
        return A0j;
    }

    @Override // p000X.InterfaceC56090Rvf
    public InspirationEffectWithSource BCl() {
        if (this.A0b.contains("selectedEffectCopyForUndo")) {
            return this.A0C;
        }
        if (A0g == null) {
            synchronized (this) {
                if (A0g == null) {
                    A0g = AbstractC53819Qgi.A00;
                }
            }
        }
        return A0g;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationEditingData) {
                InspirationEditingData inspirationEditingData = (InspirationEditingData) obj;
                if (!C24750yX.areEqual(this.A0A, inspirationEditingData.A0A) || !C24750yX.areEqual(this.A0B, inspirationEditingData.A0B) || !C24750yX.areEqual(this.A0R, inspirationEditingData.A0R) || !C24750yX.areEqual(this.A0W, inspirationEditingData.A0W) || !C24750yX.areEqual(this.A0I, inspirationEditingData.A0I) || !C24750yX.areEqual(this.A0S, inspirationEditingData.A0S) || Ah2() != inspirationEditingData.Ah2() || !C24750yX.areEqual(this.A0J, inspirationEditingData.A0J) || !C24750yX.areEqual(this.A0X, inspirationEditingData.A0X) || this.A00 != inspirationEditingData.A00 || this.A01 != inspirationEditingData.A01 || !C24750yX.areEqual(this.A06, inspirationEditingData.A06) || !C24750yX.areEqual(this.A07, inspirationEditingData.A07) || !C24750yX.areEqual(this.A0T, inspirationEditingData.A0T) || !C24750yX.areEqual(this.A08, inspirationEditingData.A08) || !C24750yX.areEqual(AtU(), inspirationEditingData.AtU()) || !C24750yX.areEqual(this.A0U, inspirationEditingData.A0U) || !C24750yX.areEqual(this.A0H, inspirationEditingData.A0H) || !C24750yX.areEqual(this.A0F, inspirationEditingData.A0F) || !C24750yX.areEqual(this.A0L, inspirationEditingData.A0L) || !C24750yX.areEqual(this.A0V, inspirationEditingData.A0V) || !C24750yX.areEqual(Atg(), inspirationEditingData.Atg()) || !C24750yX.areEqual(this.A0D, inspirationEditingData.A0D) || !C24750yX.areEqual(this.A0N, inspirationEditingData.A0N) || this.A0c != inspirationEditingData.A0c || this.A0d != inspirationEditingData.A0d || this.A0e != inspirationEditingData.A0e || !C24750yX.areEqual(this.A0M, inspirationEditingData.A0M) || !C24750yX.areEqual(this.A0K, inspirationEditingData.A0K) || !C24750yX.areEqual(this.A05, inspirationEditingData.A05) || !C24750yX.areEqual(AyP(), inspirationEditingData.AyP()) || Ayi() != inspirationEditingData.Ayi() || !C24750yX.areEqual(this.A0Y, inspirationEditingData.A0Y) || !C24750yX.areEqual(this.A0P, inspirationEditingData.A0P) || !C24750yX.areEqual(this.A0Z, inspirationEditingData.A0Z) || this.A02 != inspirationEditingData.A02 || this.A03 != inspirationEditingData.A03 || !C24750yX.areEqual(this.A0a, inspirationEditingData.A0a) || this.A04 != inspirationEditingData.A04 || !C24750yX.areEqual(BCl(), inspirationEditingData.BCl())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(BCl(), (C2N6.A04(this.A0a, (((C2N6.A04(this.A0Z, C2N6.A04(this.A0P, C2N6.A04(this.A0Y, (C2N6.A04(AyP(), C2N6.A04(this.A05, C2N6.A04(this.A0K, C2N6.A04(this.A0M, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0N, C2N6.A04(this.A0D, C2N6.A04(Atg(), C2N6.A04(this.A0V, C2N6.A04(this.A0L, C2N6.A04(this.A0F, C2N6.A04(this.A0H, C2N6.A04(this.A0U, C2N6.A04(AtU(), C2N6.A04(this.A08, C2N6.A04(this.A0T, C2N6.A04(this.A07, C2N6.A04(this.A06, (((C2N6.A04(this.A0X, C2N6.A04(this.A0J, (C2N6.A04(this.A0S, C2N6.A04(this.A0I, C2N6.A04(this.A0W, C2N6.A04(this.A0R, C2N6.A04(this.A0B, C2N6.A03(this.A0A)))))) * 31) + AbstractC165647oU.A08(Ah2()))) * 31) + this.A00) * 31) + this.A01))))))))))))), this.A0c), this.A0d), this.A0e))))) * 31) + ECJ.A01(Ayi())))) * 31) + this.A02) * 31) + this.A03) * 31) + this.A04);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        InspirationEffectWithSource inspirationEffectWithSource = this.A0A;
        if (inspirationEffectWithSource == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationEffectWithSource.writeToParcel(parcel, i);
        }
        InspirationEffectWithSource inspirationEffectWithSource2 = this.A0B;
        if (inspirationEffectWithSource2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationEffectWithSource2.writeToParcel(parcel, i);
        }
        C4GG c4ggA0a = C18P.A0a(parcel, this.A0R);
        while (c4ggA0a.hasNext()) {
            ((InspirationEffectWithSource) c4ggA0a.next()).writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0W);
        C18P.A0w(parcel, this.A0I, i);
        ImmutableList immutableList = this.A0S;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                ((InspirationVideoSegment) c4ggA16.next()).writeToParcel(parcel, i);
            }
        }
        C18P.A0x(parcel, this.A09);
        C18P.A0w(parcel, this.A0J, i);
        C18P.A10(parcel, this.A0X);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        InspirationAIBackdropData inspirationAIBackdropData = this.A06;
        if (inspirationAIBackdropData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationAIBackdropData.writeToParcel(parcel, i);
        }
        InspirationAIExpanderData inspirationAIExpanderData = this.A07;
        if (inspirationAIExpanderData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationAIExpanderData.writeToParcel(parcel, i);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A0T);
        while (c4ggA0a2.hasNext()) {
            AbstractC50866Og1.A19(parcel, c4ggA0a2, i);
        }
        InspirationAiImagineData inspirationAiImagineData = this.A08;
        if (inspirationAiImagineData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationAiImagineData.writeToParcel(parcel, i);
        }
        InspirationDoodleParams inspirationDoodleParams = this.A0E;
        if (inspirationDoodleParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationDoodleParams.writeToParcel(parcel, i);
        }
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A0U);
        while (c4ggA0a3.hasNext()) {
            AbstractC50866Og1.A19(parcel, c4ggA0a3, i);
        }
        InspirationPagesCtaParams inspirationPagesCtaParams = this.A0H;
        if (inspirationPagesCtaParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationPagesCtaParams.writeToParcel(parcel, i);
        }
        InspirationPollInfo inspirationPollInfo = this.A0F;
        if (inspirationPollInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationPollInfo.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A0L, i);
        ImmutableMap immutableMap = this.A0V;
        if (immutableMap == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y = ECJ.A0Y(parcel, immutableMap);
            while (c4ggA0Y.hasNext()) {
                ((InspirationTTSParams) ECL.A0B(parcel, c4ggA0Y)).writeToParcel(parcel, i);
            }
        }
        InspirationTextState inspirationTextState = this.A0G;
        if (inspirationTextState == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationTextState.writeToParcel(parcel, i);
        }
        InspirationVideoEditingData inspirationVideoEditingData = this.A0D;
        if (inspirationVideoEditingData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationVideoEditingData.writeToParcel(parcel, i);
        }
        AbstractC50866Og1.A0y(parcel, this.A0N, i);
        parcel.writeInt(this.A0c ? 1 : 0);
        parcel.writeInt(this.A0d ? 1 : 0);
        parcel.writeInt(this.A0e ? 1 : 0);
        C18P.A0w(parcel, this.A0M, i);
        C18P.A0w(parcel, this.A0K, i);
        InspirationMagicMontageData inspirationMagicMontageData = this.A05;
        if (inspirationMagicMontageData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationMagicMontageData.writeToParcel(parcel, i);
        }
        AbstractC50866Og1.A12(parcel, this.A0Q, i);
        C18P.A0x(parcel, this.A0O);
        C18P.A10(parcel, this.A0Y);
        AbstractC50866Og1.A0z(parcel, this.A0P, i);
        C18P.A10(parcel, this.A0Z);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        C18P.A10(parcel, this.A0a);
        parcel.writeInt(this.A04);
        InspirationEffectWithSource inspirationEffectWithSource3 = this.A0C;
        if (inspirationEffectWithSource3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationEffectWithSource3.writeToParcel(parcel, i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0b);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
