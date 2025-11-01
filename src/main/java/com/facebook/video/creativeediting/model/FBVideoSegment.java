package com.facebook.video.creativeediting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.InspirationVideoCropParams;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.instagram.common.clips.model.VoiceEnhanceParams;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93764aE;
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
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class FBVideoSegment implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(87);
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public long A08;
    public FBLayoutTransform A09;
    public FBLayoutTransform A0A;
    public FBMask A0B;
    public FBSubjectEffectData A0C;
    public ImmutableList A0D;
    public ImmutableList A0E;
    public ImmutableList A0F;
    public ImmutableList A0G;
    public ImmutableList A0H;
    public VoiceEnhanceParams A0I;
    public Boolean A0J;
    public Float A0K;
    public Integer A0L;
    public Integer A0M;
    public Integer A0N;
    public Integer A0O;
    public Integer A0P;
    public Integer A0Q;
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
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0064 A[Catch: Exception -> 0x02f6, TryCatch #0 {Exception -> 0x02f6, blocks: (B:3:0x004d, B:5:0x0057, B:6:0x0061, B:7:0x0064, B:11:0x0071, B:13:0x007a, B:14:0x007f, B:16:0x0087, B:17:0x008c, B:19:0x0095, B:20:0x009a, B:22:0x00a2, B:23:0x00a7, B:25:0x00af, B:26:0x00b4, B:28:0x00bd, B:29:0x00c2, B:31:0x00ca, B:32:0x00d1, B:34:0x00d9, B:35:0x00de, B:37:0x00e7, B:38:0x00ed, B:40:0x00f5, B:41:0x00fb, B:43:0x0103, B:44:0x0109, B:46:0x0111, B:47:0x011b, B:49:0x0124, B:50:0x012a, B:52:0x0133, B:53:0x0139, B:55:0x0142, B:56:0x014a, B:58:0x0153, B:59:0x0159, B:61:0x0161, B:62:0x0169, B:64:0x0172, B:65:0x0178, B:67:0x0181, B:68:0x0187, B:70:0x0190, B:71:0x0196, B:73:0x019e, B:74:0x01a8, B:76:0x01b0, B:77:0x01b6, B:79:0x01bf, B:80:0x01c5, B:82:0x01cd, B:83:0x01d7, B:85:0x01e0, B:86:0x01ea, B:88:0x01f2, B:89:0x01f8, B:91:0x0200, B:92:0x0206, B:94:0x020e, B:95:0x0214, B:97:0x021c, B:98:0x0222, B:100:0x022a, B:101:0x0230, B:103:0x0239, B:104:0x023f, B:106:0x0248, B:107:0x024e, B:109:0x0256, B:110:0x025c, B:112:0x0264, B:113:0x026f, B:115:0x0278, B:116:0x0286, B:118:0x028e, B:119:0x0294, B:121:0x029c, B:122:0x02a2, B:124:0x02aa, B:125:0x02b0, B:127:0x02b8, B:128:0x02c2, B:130:0x02ca, B:131:0x02d0, B:133:0x02d8, B:134:0x02de, B:136:0x02e6, B:8:0x0067), top: B:142:0x004d }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            Integer numA0l = null;
            ImmutableList immutableListA01 = null;
            FBLayoutTransform fBLayoutTransform = null;
            long jA16 = 0;
            int iA1y = 0;
            boolean zA1S = false;
            Boolean boolA0h = null;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            FBLayoutTransform fBLayoutTransform2 = null;
            FBMask fBMask = null;
            String strA042 = null;
            ImmutableList immutableListA012 = null;
            ImmutableList immutableListA013 = null;
            int iA1y2 = 0;
            float fA1e = 0.0f;
            Integer numA0l2 = null;
            Integer numA0l3 = null;
            int iA1y3 = 0;
            FBSubjectEffectData fBSubjectEffectData = null;
            String strA043 = null;
            ImmutableList immutableListA014 = null;
            Integer numA0l4 = null;
            String strA044 = null;
            Integer numA0l5 = null;
            String strA045 = null;
            int iA1y4 = 0;
            int iA1y5 = 0;
            String strA046 = null;
            Integer numA0l6 = null;
            String strA047 = null;
            String strA048 = null;
            VoiceEnhanceParams voiceEnhanceParams = null;
            String strA049 = null;
            Float fA0k = null;
            int iA1y6 = 0;
            int iA1y7 = -1;
            String strA0410 = "";
            boolean zA1S5 = true;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1937839566:
                                if (!strA0q.equals("mask_keyframes")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, FBMaskKeyframe.class);
                                    break;
                                }
                            case -1880036080:
                                if (strA0q.equals("subject_effect_mask_file_path")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1807581323:
                                if (strA0q.equals("mask_file_path")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1623092475:
                                if (strA0q.equals("subject_effect_data")) {
                                    fBSubjectEffectData = (FBSubjectEffectData) AbstractC39481nm.A03(abstractC78133k5, c4mv, FBSubjectEffectData.class);
                                    break;
                                }
                                break;
                            case -1499874987:
                                if (strA0q.equals("is_reels_overlay")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1451088956:
                                if (strA0q.equals("is_overlapping_transition_segment")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1399009967:
                                if (strA0q.equals("is_auto_enhance_applied")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1367159727:
                                if (strA0q.equals("video_crop_params")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoCropParams.class);
                                    C2N6.A07(immutableListM410of, "videoCropParams");
                                    break;
                                }
                                break;
                            case -1316408056:
                                if (strA0q.equals("file_path")) {
                                    strA0410 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA0410, "filePath");
                                    break;
                                }
                                break;
                            case -1221029593:
                                if (strA0q.equals(Property.ICON_TEXT_FIT_HEIGHT)) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1104119464:
                                if (strA0q.equals("video_effect_filter_id")) {
                                    numA0l6 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1061235957:
                                if (strA0q.equals("transition_in_id")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -958105457:
                                if (strA0q.equals("reels_overlay_end_time_in_main_video_ms")) {
                                    numA0l2 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -947936213:
                                if (strA0q.equals("is_remote_url")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -853798513:
                                if (strA0q.equals("date_taken_ms")) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case -779491207:
                                if (strA0q.equals("recording_speed")) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -753448353:
                                if (strA0q.equals("is_hidden")) {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -309315868:
                                if (strA0q.equals("voice_enhance_params")) {
                                    voiceEnhanceParams = (VoiceEnhanceParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, VoiceEnhanceParams.class);
                                    break;
                                }
                                break;
                            case -281924483:
                                if (strA0q.equals("crop_transform")) {
                                    fBLayoutTransform = (FBLayoutTransform) AbstractC39481nm.A03(abstractC78133k5, c4mv, FBLayoutTransform.class);
                                    break;
                                }
                                break;
                            case -53303088:
                                if (strA0q.equals("transition_out_duration_in_ms")) {
                                    numA0l5 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -40300674:
                                if (strA0q.equals("rotation")) {
                                    iA1y3 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 3344108:
                                if (strA0q.equals("mask")) {
                                    fBMask = (FBMask) AbstractC39481nm.A03(abstractC78133k5, c4mv, FBMask.class);
                                    break;
                                }
                                break;
                            case 3601339:
                                if (strA0q.equals("uuid")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 98412165:
                                if (strA0q.equals("transition_in_duration_in_ms")) {
                                    numA0l4 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 113126854:
                                if (strA0q.equals(Property.ICON_TEXT_FIT_WIDTH)) {
                                    iA1y6 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 263995537:
                                if (strA0q.equals("opacity_keyframes")) {
                                    immutableListA013 = AbstractC39481nm.A01(abstractC78133k5, c4mv, FBOpacityKeyframe.class);
                                    break;
                                }
                                break;
                            case 415480896:
                                if (strA0q.equals("trimmed_start_time_in_ms")) {
                                    iA1y5 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 561426098:
                                if (strA0q.equals("transform_keyframes")) {
                                    immutableListA014 = AbstractC39481nm.A01(abstractC78133k5, c4mv, FBTransformKeyframe.class);
                                    break;
                                }
                                break;
                            case 900695996:
                                if (strA0q.equals("voice_effect_id")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1013017447:
                                if (strA0q.equals("trimmed_end_time_in_ms")) {
                                    iA1y4 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1143075991:
                                if (strA0q.equals("layout_transform")) {
                                    fBLayoutTransform2 = (FBLayoutTransform) AbstractC39481nm.A03(abstractC78133k5, c4mv, FBLayoutTransform.class);
                                    break;
                                }
                                break;
                            case 1154224509:
                                if (strA0q.equals("has_audio_track")) {
                                    zA1S5 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1276970518:
                                if (strA0q.equals("reels_overlay_start_time_in_main_video_ms")) {
                                    numA0l3 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1398828936:
                                if (strA0q.equals("video_overlay_mask_file_path")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1461006531:
                                if (strA0q.equals("original_duration_in_ms")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1513709782:
                                if (strA0q.equals("crop_keyframes")) {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, FBCropKeyframe.class);
                                    break;
                                }
                                break;
                            case 1640279510:
                                if (strA0q.equals("transition_out_id")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1692523878:
                                if (strA0q.equals("color_filter_id")) {
                                    numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1860737858:
                                if (strA0q.equals("auto_enhance_strength")) {
                                    iA1y7 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1926703174:
                                if (strA0q.equals("voice_noise_reduction_level")) {
                                    fA0k = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 2020361568:
                                if (strA0q.equals("audio_effect_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2068222154:
                                if (strA0q.equals("voice_noise_reduction_file_path")) {
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, FBVideoSegment.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new FBVideoSegment(fBLayoutTransform, fBLayoutTransform2, fBMask, fBSubjectEffectData, immutableListA01, immutableListA012, immutableListA013, immutableListA014, immutableListM410of, voiceEnhanceParams, boolA0h, fA0k, numA0l, numA0l2, numA0l3, numA0l4, numA0l5, numA0l6, strA04, strA0410, strA042, strA043, strA044, strA045, strA046, strA047, strA048, strA049, fA1e, iA1y7, iA1y, iA1y2, iA1y3, iA1y4, iA1y5, iA1y6, jA16, zA1S5, zA1S, zA1S2, zA1S3, zA1S4);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            FBVideoSegment fBVideoSegment = (FBVideoSegment) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "audio_effect_id", fBVideoSegment.A0R);
            int i = fBVideoSegment.A01;
            c4mk.A16("auto_enhance_strength");
            c4mk.A0q(i);
            AbstractC39481nm.A0C(c4mk, fBVideoSegment.A0L, "color_filter_id");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "crop_keyframes", fBVideoSegment.A0D);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fBVideoSegment.A09, "crop_transform");
            long j = fBVideoSegment.A08;
            c4mk.A16("date_taken_ms");
            c4mk.A0u(j);
            AbstractC39481nm.A0E(c4mk, "file_path", fBVideoSegment.A0S);
            boolean z = fBVideoSegment.A0b;
            c4mk.A16("has_audio_track");
            c4mk.A1D(z);
            int i2 = fBVideoSegment.A02;
            c4mk.A16(Property.ICON_TEXT_FIT_HEIGHT);
            c4mk.A0q(i2);
            boolean z2 = fBVideoSegment.A0c;
            c4mk.A16("is_auto_enhance_applied");
            c4mk.A1D(z2);
            AbstractC39481nm.A09(c4mk, fBVideoSegment.A0J, "is_hidden");
            boolean z3 = fBVideoSegment.A0d;
            c4mk.A16("is_overlapping_transition_segment");
            c4mk.A1D(z3);
            boolean z4 = fBVideoSegment.A0e;
            c4mk.A16("is_reels_overlay");
            c4mk.A1D(z4);
            boolean z5 = fBVideoSegment.A0f;
            c4mk.A16("is_remote_url");
            c4mk.A1D(z5);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fBVideoSegment.A0A, "layout_transform");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fBVideoSegment.A0B, "mask");
            AbstractC39481nm.A0E(c4mk, "mask_file_path", fBVideoSegment.A0T);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "mask_keyframes", fBVideoSegment.A0E);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "opacity_keyframes", fBVideoSegment.A0F);
            int i3 = fBVideoSegment.A03;
            c4mk.A16("original_duration_in_ms");
            c4mk.A0q(i3);
            float f = fBVideoSegment.A00;
            c4mk.A16("recording_speed");
            c4mk.A0p(f);
            AbstractC39481nm.A0C(c4mk, fBVideoSegment.A0M, "reels_overlay_end_time_in_main_video_ms");
            AbstractC39481nm.A0C(c4mk, fBVideoSegment.A0N, "reels_overlay_start_time_in_main_video_ms");
            int i4 = fBVideoSegment.A04;
            c4mk.A16("rotation");
            c4mk.A0q(i4);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fBVideoSegment.A0C, "subject_effect_data");
            AbstractC39481nm.A0E(c4mk, "subject_effect_mask_file_path", fBVideoSegment.A0U);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "transform_keyframes", fBVideoSegment.A0G);
            AbstractC39481nm.A0C(c4mk, fBVideoSegment.A0O, "transition_in_duration_in_ms");
            AbstractC39481nm.A0E(c4mk, "transition_in_id", fBVideoSegment.A0V);
            AbstractC39481nm.A0C(c4mk, fBVideoSegment.A0P, "transition_out_duration_in_ms");
            AbstractC39481nm.A0E(c4mk, "transition_out_id", fBVideoSegment.A0W);
            int i5 = fBVideoSegment.A05;
            c4mk.A16("trimmed_end_time_in_ms");
            c4mk.A0q(i5);
            int i6 = fBVideoSegment.A06;
            c4mk.A16("trimmed_start_time_in_ms");
            c4mk.A0q(i6);
            AbstractC39481nm.A0E(c4mk, "uuid", fBVideoSegment.A0X);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "video_crop_params", fBVideoSegment.A0H);
            AbstractC39481nm.A0C(c4mk, fBVideoSegment.A0Q, "video_effect_filter_id");
            AbstractC39481nm.A0E(c4mk, "video_overlay_mask_file_path", fBVideoSegment.A0Y);
            AbstractC39481nm.A0E(c4mk, "voice_effect_id", fBVideoSegment.A0Z);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, fBVideoSegment.A0I, "voice_enhance_params");
            AbstractC39481nm.A0E(c4mk, "voice_noise_reduction_file_path", fBVideoSegment.A0a);
            AbstractC39481nm.A0B(c4mk, fBVideoSegment.A0K, "voice_noise_reduction_level");
            ECK.A1W(c4mk, Property.ICON_TEXT_FIT_WIDTH, fBVideoSegment.A07);
        }
    }

    public FBVideoSegment(FBLayoutTransform fBLayoutTransform, FBLayoutTransform fBLayoutTransform2, FBMask fBMask, FBSubjectEffectData fBSubjectEffectData, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4, ImmutableList immutableList5, VoiceEnhanceParams voiceEnhanceParams, Boolean bool, Float f, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, float f2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A0R = str;
        this.A01 = i;
        this.A0L = num;
        this.A0D = immutableList;
        this.A09 = fBLayoutTransform;
        this.A08 = j;
        C2N6.A07(str2, "filePath");
        this.A0S = str2;
        this.A0b = z;
        this.A02 = i2;
        this.A0c = z2;
        this.A0J = bool;
        this.A0d = z3;
        this.A0e = z4;
        this.A0f = z5;
        this.A0A = fBLayoutTransform2;
        this.A0B = fBMask;
        this.A0T = str3;
        this.A0E = immutableList2;
        this.A0F = immutableList3;
        this.A03 = i3;
        this.A00 = f2;
        this.A0M = num2;
        this.A0N = num3;
        this.A04 = i4;
        this.A0C = fBSubjectEffectData;
        this.A0U = str4;
        this.A0G = immutableList4;
        this.A0O = num4;
        this.A0V = str5;
        this.A0P = num5;
        this.A0W = str6;
        this.A05 = i5;
        this.A06 = i6;
        this.A0X = str7;
        C2N6.A07(immutableList5, "videoCropParams");
        this.A0H = immutableList5;
        this.A0Q = num6;
        this.A0Y = str8;
        this.A0Z = str9;
        this.A0I = voiceEnhanceParams;
        this.A0a = str10;
        this.A0K = f;
        this.A07 = i7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FBVideoSegment) {
                FBVideoSegment fBVideoSegment = (FBVideoSegment) obj;
                if (!C24750yX.areEqual(this.A0R, fBVideoSegment.A0R) || this.A01 != fBVideoSegment.A01 || !C24750yX.areEqual(this.A0L, fBVideoSegment.A0L) || !C24750yX.areEqual(this.A0D, fBVideoSegment.A0D) || !C24750yX.areEqual(this.A09, fBVideoSegment.A09) || this.A08 != fBVideoSegment.A08 || !C24750yX.areEqual(this.A0S, fBVideoSegment.A0S) || this.A0b != fBVideoSegment.A0b || this.A02 != fBVideoSegment.A02 || this.A0c != fBVideoSegment.A0c || !C24750yX.areEqual(this.A0J, fBVideoSegment.A0J) || this.A0d != fBVideoSegment.A0d || this.A0e != fBVideoSegment.A0e || this.A0f != fBVideoSegment.A0f || !C24750yX.areEqual(this.A0A, fBVideoSegment.A0A) || !C24750yX.areEqual(this.A0B, fBVideoSegment.A0B) || !C24750yX.areEqual(this.A0T, fBVideoSegment.A0T) || !C24750yX.areEqual(this.A0E, fBVideoSegment.A0E) || !C24750yX.areEqual(this.A0F, fBVideoSegment.A0F) || this.A03 != fBVideoSegment.A03 || this.A00 != fBVideoSegment.A00 || !C24750yX.areEqual(this.A0M, fBVideoSegment.A0M) || !C24750yX.areEqual(this.A0N, fBVideoSegment.A0N) || this.A04 != fBVideoSegment.A04 || !C24750yX.areEqual(this.A0C, fBVideoSegment.A0C) || !C24750yX.areEqual(this.A0U, fBVideoSegment.A0U) || !C24750yX.areEqual(this.A0G, fBVideoSegment.A0G) || !C24750yX.areEqual(this.A0O, fBVideoSegment.A0O) || !C24750yX.areEqual(this.A0V, fBVideoSegment.A0V) || !C24750yX.areEqual(this.A0P, fBVideoSegment.A0P) || !C24750yX.areEqual(this.A0W, fBVideoSegment.A0W) || this.A05 != fBVideoSegment.A05 || this.A06 != fBVideoSegment.A06 || !C24750yX.areEqual(this.A0X, fBVideoSegment.A0X) || !C24750yX.areEqual(this.A0H, fBVideoSegment.A0H) || !C24750yX.areEqual(this.A0Q, fBVideoSegment.A0Q) || !C24750yX.areEqual(this.A0Y, fBVideoSegment.A0Y) || !C24750yX.areEqual(this.A0Z, fBVideoSegment.A0Z) || !C24750yX.areEqual(this.A0I, fBVideoSegment.A0I) || !C24750yX.areEqual(this.A0a, fBVideoSegment.A0a) || !C24750yX.areEqual(this.A0K, fBVideoSegment.A0K) || this.A07 != fBVideoSegment.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A0K, C2N6.A04(this.A0a, C2N6.A04(this.A0I, C2N6.A04(this.A0Z, C2N6.A04(this.A0Y, C2N6.A04(this.A0Q, C2N6.A04(this.A0H, C2N6.A04(this.A0X, (((C2N6.A04(this.A0W, C2N6.A04(this.A0P, C2N6.A04(this.A0V, C2N6.A04(this.A0O, C2N6.A04(this.A0G, C2N6.A04(this.A0U, C2N6.A04(this.A0C, (C2N6.A04(this.A0N, C2N6.A04(this.A0M, AbstractC36440HSv.A05((C2N6.A04(this.A0F, C2N6.A04(this.A0E, C2N6.A04(this.A0T, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0J, C2N6.A02((C2N6.A02(C2N6.A04(this.A0S, C2N6.A01(C2N6.A04(this.A09, C2N6.A04(this.A0D, C2N6.A04(this.A0L, (C2N6.A03(this.A0R) * 31) + this.A01))), this.A08)), this.A0b) * 31) + this.A02, this.A0c)), this.A0d), this.A0e), this.A0f)))))) * 31) + this.A03, this.A00))) * 31) + this.A04))))))) * 31) + this.A05) * 31) + this.A06)))))))) * 31) + this.A07;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A0R);
        parcel.writeInt(this.A01);
        C18P.A0y(parcel, this.A0L);
        ImmutableList immutableList = this.A0D;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((FBCropKeyframe) c4ggA16.next(), i);
            }
        }
        C18P.A0w(parcel, this.A09, i);
        parcel.writeLong(this.A08);
        parcel.writeString(this.A0S);
        parcel.writeInt(this.A0b ? 1 : 0);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A0c ? 1 : 0);
        AbstractC93764aE.A0o(parcel, this.A0J);
        parcel.writeInt(this.A0d ? 1 : 0);
        parcel.writeInt(this.A0e ? 1 : 0);
        parcel.writeInt(this.A0f ? 1 : 0);
        C18P.A0w(parcel, this.A0A, i);
        C18P.A0w(parcel, this.A0B, i);
        C18P.A10(parcel, this.A0T);
        ImmutableList immutableList2 = this.A0E;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                parcel.writeParcelable((FBMaskKeyframe) c4ggA162.next(), i);
            }
        }
        ImmutableList immutableList3 = this.A0F;
        if (immutableList3 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA163 = ECK.A16(parcel, immutableList3);
            while (c4ggA163.hasNext()) {
                parcel.writeParcelable((FBOpacityKeyframe) c4ggA163.next(), i);
            }
        }
        parcel.writeInt(this.A03);
        parcel.writeFloat(this.A00);
        C18P.A0y(parcel, this.A0M);
        C18P.A0y(parcel, this.A0N);
        parcel.writeInt(this.A04);
        C18P.A0w(parcel, this.A0C, i);
        C18P.A10(parcel, this.A0U);
        ImmutableList immutableList4 = this.A0G;
        if (immutableList4 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA164 = ECK.A16(parcel, immutableList4);
            while (c4ggA164.hasNext()) {
                parcel.writeParcelable((FBTransformKeyframe) c4ggA164.next(), i);
            }
        }
        C18P.A0y(parcel, this.A0O);
        C18P.A10(parcel, this.A0V);
        C18P.A0y(parcel, this.A0P);
        C18P.A10(parcel, this.A0W);
        parcel.writeInt(this.A05);
        parcel.writeInt(this.A06);
        C18P.A10(parcel, this.A0X);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A0H);
        while (c4ggA0a.hasNext()) {
            ((InspirationVideoCropParams) c4ggA0a.next()).writeToParcel(parcel, i);
        }
        C18P.A0y(parcel, this.A0Q);
        C18P.A10(parcel, this.A0Y);
        C18P.A10(parcel, this.A0Z);
        C18P.A0w(parcel, this.A0I, i);
        C18P.A10(parcel, this.A0a);
        AbstractC50866Og1.A13(parcel, this.A0K);
        parcel.writeInt(this.A07);
    }
}
