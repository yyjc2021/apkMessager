package com.facebook.ipc.inspiration.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53574QOs;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import p000X.Pe9;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class EditorConfig implements Parcelable {
    public static volatile Pe9 A0Z;
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(57);
    public int A00;
    public Pe9 A01;
    public String A02;
    public String A03;
    public Set A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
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
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:129:0x0018 A[Catch: Exception -> 0x0249, TryCatch #0 {Exception -> 0x0249, blocks: (B:125:0x0005, B:127:0x000d, B:128:0x0015, B:129:0x0018, B:133:0x0025, B:135:0x002d, B:136:0x0034, B:138:0x003c, B:139:0x0043, B:141:0x004b, B:142:0x0052, B:144:0x005a, B:145:0x0061, B:147:0x0069, B:148:0x0070, B:150:0x0078, B:151:0x007f, B:153:0x0087, B:154:0x008e, B:156:0x0096, B:157:0x009e, B:159:0x00a6, B:160:0x00ae, B:162:0x00b6, B:163:0x00be, B:165:0x00c6, B:166:0x00ce, B:168:0x00d6, B:169:0x00de, B:171:0x00e6, B:172:0x00ee, B:174:0x00f6, B:175:0x00fe, B:177:0x0106, B:178:0x010e, B:180:0x0116, B:181:0x011e, B:183:0x0126, B:184:0x012e, B:186:0x0136, B:187:0x0143, B:189:0x014b, B:190:0x0153, B:192:0x015b, B:193:0x0163, B:195:0x016b, B:196:0x0173, B:198:0x017b, B:199:0x0183, B:201:0x018b, B:202:0x0193, B:204:0x019b, B:205:0x01a3, B:207:0x01ab, B:208:0x01b3, B:210:0x01bb, B:211:0x01c3, B:213:0x01cb, B:214:0x01d3, B:216:0x01db, B:217:0x01e3, B:219:0x01eb, B:220:0x01f3, B:222:0x01fb, B:223:0x0203, B:225:0x020b, B:226:0x0213, B:228:0x021b, B:229:0x0223, B:231:0x022b, B:232:0x0233, B:234:0x023b, B:130:0x001b), top: B:240:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53574QOs c53574QOs = new C53574QOs();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1997751690:
                                if (!strA0q.equals("is_add_photo_sticker_button_enabled")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c53574QOs.A09 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1951148928:
                                if (strA0q.equals("is_name_sticker_enabled")) {
                                    c53574QOs.A0J = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1927255585:
                                if (strA0q.equals("is_music_picker_enabled")) {
                                    c53574QOs.A0H = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1844502936:
                                if (strA0q.equals("is_dynamic_toolbar_enabled")) {
                                    c53574QOs.A0D = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1795799370:
                                if (strA0q.equals("is_sound_tool_button_enabled")) {
                                    c53574QOs.A0O = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1655934363:
                                if (strA0q.equals("share_button_label_text")) {
                                    c53574QOs.A03 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1576470064:
                                if (strA0q.equals("is_doodle_enabled")) {
                                    c53574QOs.A0C = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1533247231:
                                if (strA0q.equals("is_vertical_toolbar_label_fade_enabled")) {
                                    c53574QOs.A0T = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1465196113:
                                if (strA0q.equals("is_fundraising_sticker_enabled")) {
                                    c53574QOs.A0F = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1378158070:
                                if (strA0q.equals("is_giphy_sticker_enabled")) {
                                    c53574QOs.A0G = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1228328664:
                                if (strA0q.equals("allows_people_tagging_mode")) {
                                    c53574QOs.A06 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1196100506:
                                if (strA0q.equals("should_cta_use_swipe_up_link")) {
                                    c53574QOs.A0Y = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -973971408:
                                if (strA0q.equals("is_visual_trimmer_enabled")) {
                                    c53574QOs.A0V = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -659335519:
                                if (strA0q.equals("is_timed_element_enabled")) {
                                    c53574QOs.A0R = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -590080183:
                                if (strA0q.equals("allows_box_crop_mode")) {
                                    c53574QOs.A05 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -462455510:
                                if (strA0q.equals("is_sticker_enabled")) {
                                    c53574QOs.A0P = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -428426454:
                                if (strA0q.equals("enable_custom_reshare_suggestions")) {
                                    c53574QOs.A08 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -97605419:
                                if (strA0q.equals("music_disable_reason")) {
                                    c53574QOs.A00((Pe9) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pe9.class));
                                    break;
                                }
                                break;
                            case 24020166:
                                if (strA0q.equals("background_placeholder_color")) {
                                    c53574QOs.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 489726986:
                                if (strA0q.equals("is_product_sticker_enabled_for_page")) {
                                    c53574QOs.A0L = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 510736563:
                                if (strA0q.equals("is_save_button_enabled_for_camera_captures")) {
                                    c53574QOs.A0N = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 736446598:
                                if (strA0q.equals("is_boomerang_button_enabled")) {
                                    c53574QOs.A0B = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 849538109:
                                if (strA0q.equals("is_background_selector_enabled")) {
                                    c53574QOs.A0A = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 851869507:
                                if (strA0q.equals("is_voice_over_tool_enabled")) {
                                    c53574QOs.A0W = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 854404928:
                                if (strA0q.equals("is_suggestion_sticker_tray_enabled")) {
                                    c53574QOs.A0Q = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1159327017:
                                if (strA0q.equals("is_vertical_toolbar_enabled")) {
                                    c53574QOs.A0S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1349370457:
                                if (strA0q.equals("customized_background_uri")) {
                                    c53574QOs.A02 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1368387461:
                                if (strA0q.equals("is_mute_button_enabled")) {
                                    c53574QOs.A0I = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1407912062:
                                if (strA0q.equals("is_editable_stickers_enabled")) {
                                    c53574QOs.A0E = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1627008786:
                                if (strA0q.equals("allows_product_tagging_mode")) {
                                    c53574QOs.A07 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1769753505:
                                if (strA0q.equals("is_save_button_enabled")) {
                                    c53574QOs.A0M = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1806697202:
                                if (strA0q.equals("is_precapture_music_download_disabled")) {
                                    c53574QOs.A0K = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2019848617:
                                if (strA0q.equals("is_zoom_crop_enabled")) {
                                    c53574QOs.A0X = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2059180146:
                                if (strA0q.equals("is_video_trimming_enabled")) {
                                    c53574QOs.A0U = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, EditorConfig.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new EditorConfig(c53574QOs);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            EditorConfig editorConfig = (EditorConfig) obj;
            c4mk.A0m();
            boolean z = editorConfig.A05;
            c4mk.A16("allows_box_crop_mode");
            c4mk.A1D(z);
            boolean z2 = editorConfig.A06;
            c4mk.A16("allows_people_tagging_mode");
            c4mk.A1D(z2);
            boolean z3 = editorConfig.A07;
            c4mk.A16("allows_product_tagging_mode");
            c4mk.A1D(z3);
            int i = editorConfig.A00;
            c4mk.A16("background_placeholder_color");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "customized_background_uri", editorConfig.A02);
            boolean z4 = editorConfig.A08;
            c4mk.A16("enable_custom_reshare_suggestions");
            c4mk.A1D(z4);
            boolean z5 = editorConfig.A09;
            c4mk.A16("is_add_photo_sticker_button_enabled");
            c4mk.A1D(z5);
            boolean z6 = editorConfig.A0A;
            c4mk.A16("is_background_selector_enabled");
            c4mk.A1D(z6);
            boolean z7 = editorConfig.A0B;
            c4mk.A16("is_boomerang_button_enabled");
            c4mk.A1D(z7);
            boolean z8 = editorConfig.A0C;
            c4mk.A16("is_doodle_enabled");
            c4mk.A1D(z8);
            boolean z9 = editorConfig.A0D;
            c4mk.A16("is_dynamic_toolbar_enabled");
            c4mk.A1D(z9);
            boolean z10 = editorConfig.A0E;
            c4mk.A16("is_editable_stickers_enabled");
            c4mk.A1D(z10);
            boolean z11 = editorConfig.A0F;
            c4mk.A16("is_fundraising_sticker_enabled");
            c4mk.A1D(z11);
            boolean z12 = editorConfig.A0G;
            c4mk.A16("is_giphy_sticker_enabled");
            c4mk.A1D(z12);
            boolean z13 = editorConfig.A0H;
            c4mk.A16("is_music_picker_enabled");
            c4mk.A1D(z13);
            boolean z14 = editorConfig.A0I;
            c4mk.A16("is_mute_button_enabled");
            c4mk.A1D(z14);
            boolean z15 = editorConfig.A0J;
            c4mk.A16("is_name_sticker_enabled");
            c4mk.A1D(z15);
            boolean z16 = editorConfig.A0K;
            c4mk.A16("is_precapture_music_download_disabled");
            c4mk.A1D(z16);
            boolean z17 = editorConfig.A0L;
            c4mk.A16("is_product_sticker_enabled_for_page");
            c4mk.A1D(z17);
            boolean z18 = editorConfig.A0M;
            c4mk.A16("is_save_button_enabled");
            c4mk.A1D(z18);
            boolean z19 = editorConfig.A0N;
            c4mk.A16("is_save_button_enabled_for_camera_captures");
            c4mk.A1D(z19);
            boolean z20 = editorConfig.A0O;
            c4mk.A16("is_sound_tool_button_enabled");
            c4mk.A1D(z20);
            boolean z21 = editorConfig.A0P;
            c4mk.A16("is_sticker_enabled");
            c4mk.A1D(z21);
            boolean z22 = editorConfig.A0Q;
            c4mk.A16("is_suggestion_sticker_tray_enabled");
            c4mk.A1D(z22);
            boolean z23 = editorConfig.A0R;
            c4mk.A16("is_timed_element_enabled");
            c4mk.A1D(z23);
            boolean z24 = editorConfig.A0S;
            c4mk.A16("is_vertical_toolbar_enabled");
            c4mk.A1D(z24);
            boolean z25 = editorConfig.A0T;
            c4mk.A16("is_vertical_toolbar_label_fade_enabled");
            c4mk.A1D(z25);
            boolean z26 = editorConfig.A0U;
            c4mk.A16("is_video_trimming_enabled");
            c4mk.A1D(z26);
            boolean z27 = editorConfig.A0V;
            c4mk.A16("is_visual_trimmer_enabled");
            c4mk.A1D(z27);
            boolean z28 = editorConfig.A0W;
            c4mk.A16("is_voice_over_tool_enabled");
            c4mk.A1D(z28);
            boolean z29 = editorConfig.A0X;
            c4mk.A16("is_zoom_crop_enabled");
            c4mk.A1D(z29);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, editorConfig.A00(), "music_disable_reason");
            AbstractC39481nm.A0E(c4mk, "share_button_label_text", editorConfig.A03);
            AbstractC50866Og1.A1I(c4mk, "should_cta_use_swipe_up_link", editorConfig.A0Y);
        }
    }

    public EditorConfig(C53574QOs c53574QOs) {
        this.A05 = c53574QOs.A05;
        this.A06 = c53574QOs.A06;
        this.A07 = c53574QOs.A07;
        this.A00 = c53574QOs.A00;
        this.A02 = c53574QOs.A02;
        this.A08 = c53574QOs.A08;
        this.A09 = c53574QOs.A09;
        this.A0A = c53574QOs.A0A;
        this.A0B = c53574QOs.A0B;
        this.A0C = c53574QOs.A0C;
        this.A0D = c53574QOs.A0D;
        this.A0E = c53574QOs.A0E;
        this.A0F = c53574QOs.A0F;
        this.A0G = c53574QOs.A0G;
        this.A0H = c53574QOs.A0H;
        this.A0I = c53574QOs.A0I;
        this.A0J = c53574QOs.A0J;
        this.A0K = c53574QOs.A0K;
        this.A0L = c53574QOs.A0L;
        this.A0M = c53574QOs.A0M;
        this.A0N = c53574QOs.A0N;
        this.A0O = c53574QOs.A0O;
        this.A0P = c53574QOs.A0P;
        this.A0Q = c53574QOs.A0Q;
        this.A0R = c53574QOs.A0R;
        this.A0S = c53574QOs.A0S;
        this.A0T = c53574QOs.A0T;
        this.A0U = c53574QOs.A0U;
        this.A0V = c53574QOs.A0V;
        this.A0W = c53574QOs.A0W;
        this.A0X = c53574QOs.A0X;
        this.A01 = c53574QOs.A01;
        this.A03 = c53574QOs.A03;
        this.A0Y = c53574QOs.A0Y;
        this.A04 = Collections.unmodifiableSet(c53574QOs.A04);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Pe9 A00() {
        if (this.A04.contains("musicDisableReason")) {
            return this.A01;
        }
        if (A0Z == null) {
            synchronized (this) {
                if (A0Z == null) {
                    A0Z = Pe9.A02;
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
            if (obj instanceof EditorConfig) {
                EditorConfig editorConfig = (EditorConfig) obj;
                if (this.A05 != editorConfig.A05 || this.A06 != editorConfig.A06 || this.A07 != editorConfig.A07 || this.A00 != editorConfig.A00 || !C24750yX.areEqual(this.A02, editorConfig.A02) || this.A08 != editorConfig.A08 || this.A09 != editorConfig.A09 || this.A0A != editorConfig.A0A || this.A0B != editorConfig.A0B || this.A0C != editorConfig.A0C || this.A0D != editorConfig.A0D || this.A0E != editorConfig.A0E || this.A0F != editorConfig.A0F || this.A0G != editorConfig.A0G || this.A0H != editorConfig.A0H || this.A0I != editorConfig.A0I || this.A0J != editorConfig.A0J || this.A0K != editorConfig.A0K || this.A0L != editorConfig.A0L || this.A0M != editorConfig.A0M || this.A0N != editorConfig.A0N || this.A0O != editorConfig.A0O || this.A0P != editorConfig.A0P || this.A0Q != editorConfig.A0Q || this.A0R != editorConfig.A0R || this.A0S != editorConfig.A0S || this.A0T != editorConfig.A0T || this.A0U != editorConfig.A0U || this.A0V != editorConfig.A0V || this.A0W != editorConfig.A0W || this.A0X != editorConfig.A0X || A00() != editorConfig.A00() || !C24750yX.areEqual(this.A03, editorConfig.A03) || this.A0Y != editorConfig.A0Y) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A03, (C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A02, (C2N6.A02(C2N6.A02(C2N6.A05(this.A05), this.A06), this.A07) * 31) + this.A00), this.A08), this.A09), this.A0A), this.A0B), this.A0C), this.A0D), this.A0E), this.A0F), this.A0G), this.A0H), this.A0I), this.A0J), this.A0K), this.A0L), this.A0M), this.A0N), this.A0O), this.A0P), this.A0Q), this.A0R), this.A0S), this.A0T), this.A0U), this.A0V), this.A0W), this.A0X) * 31) + AbstractC165647oU.A08(A00())), this.A0Y);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EditorConfig{allowsBoxCropMode=");
        sbA0k.append(this.A05);
        sbA0k.append(", allowsPeopleTaggingMode=");
        sbA0k.append(this.A06);
        sbA0k.append(", allowsProductTaggingMode=");
        sbA0k.append(this.A07);
        sbA0k.append(", backgroundPlaceholderColor=");
        sbA0k.append(this.A00);
        sbA0k.append(", customizedBackgroundUri=");
        sbA0k.append(this.A02);
        sbA0k.append(", enableCustomReshareSuggestions=");
        sbA0k.append(this.A08);
        sbA0k.append(", isAddPhotoStickerButtonEnabled=");
        sbA0k.append(this.A09);
        sbA0k.append(", isBackgroundSelectorEnabled=");
        sbA0k.append(this.A0A);
        sbA0k.append(", isBoomerangButtonEnabled=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isDoodleEnabled=");
        sbA0k.append(this.A0C);
        sbA0k.append(", isDynamicToolbarEnabled=");
        sbA0k.append(this.A0D);
        sbA0k.append(", isEditableStickersEnabled=");
        sbA0k.append(this.A0E);
        sbA0k.append(", isFundraisingStickerEnabled=");
        sbA0k.append(this.A0F);
        sbA0k.append(", isGiphyStickerEnabled=");
        sbA0k.append(this.A0G);
        sbA0k.append(", isMusicPickerEnabled=");
        sbA0k.append(this.A0H);
        sbA0k.append(", isMuteButtonEnabled=");
        sbA0k.append(this.A0I);
        sbA0k.append(", isNameStickerEnabled=");
        sbA0k.append(this.A0J);
        sbA0k.append(", isPrecaptureMusicDownloadDisabled=");
        sbA0k.append(this.A0K);
        sbA0k.append(", isProductStickerEnabledForPage=");
        sbA0k.append(this.A0L);
        sbA0k.append(", isSaveButtonEnabled=");
        sbA0k.append(this.A0M);
        sbA0k.append(", isSaveButtonEnabledForCameraCaptures=");
        sbA0k.append(this.A0N);
        sbA0k.append(", isSoundToolButtonEnabled=");
        sbA0k.append(this.A0O);
        sbA0k.append(", isStickerEnabled=");
        sbA0k.append(this.A0P);
        sbA0k.append(", isSuggestionStickerTrayEnabled=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", isTimedElementEnabled=");
        sbA0k.append(this.A0R);
        sbA0k.append(", isVerticalToolbarEnabled=");
        sbA0k.append(this.A0S);
        sbA0k.append(", isVerticalToolbarLabelFadeEnabled=");
        sbA0k.append(this.A0T);
        sbA0k.append(", isVideoTrimmingEnabled=");
        sbA0k.append(this.A0U);
        sbA0k.append(", isVisualTrimmerEnabled=");
        sbA0k.append(this.A0V);
        sbA0k.append(", isVoiceOverToolEnabled=");
        sbA0k.append(this.A0W);
        sbA0k.append(", isZoomCropEnabled=");
        sbA0k.append(this.A0X);
        sbA0k.append(", musicDisableReason=");
        sbA0k.append(A00());
        sbA0k.append(", shareButtonLabelText=");
        sbA0k.append(this.A03);
        sbA0k.append(", shouldCtaUseSwipeUpLink=");
        return AbstractC165647oU.A0c(sbA0k, this.A0Y);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A02);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeInt(this.A0R ? 1 : 0);
        parcel.writeInt(this.A0S ? 1 : 0);
        parcel.writeInt(this.A0T ? 1 : 0);
        parcel.writeInt(this.A0U ? 1 : 0);
        parcel.writeInt(this.A0V ? 1 : 0);
        parcel.writeInt(this.A0W ? 1 : 0);
        parcel.writeInt(this.A0X ? 1 : 0);
        C18P.A0x(parcel, this.A01);
        C18P.A10(parcel, this.A03);
        parcel.writeInt(this.A0Y ? 1 : 0);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
