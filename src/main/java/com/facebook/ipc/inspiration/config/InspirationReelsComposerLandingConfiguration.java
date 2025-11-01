package com.facebook.ipc.inspiration.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.photos.simplepicker.controller.data.model.Folder;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationReelsComposerLandingConfiguration implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(68);
    public Folder A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;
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

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x002d A[Catch: Exception -> 0x017c, TryCatch #0 {Exception -> 0x017c, blocks: (B:3:0x0018, B:5:0x0022, B:6:0x002a, B:7:0x002d, B:11:0x003a, B:13:0x0042, B:14:0x0047, B:16:0x004f, B:17:0x0054, B:19:0x005c, B:20:0x0061, B:22:0x0069, B:23:0x006e, B:25:0x0076, B:26:0x007b, B:28:0x0083, B:29:0x0088, B:31:0x0090, B:32:0x0095, B:34:0x009d, B:35:0x00a2, B:37:0x00aa, B:38:0x00af, B:40:0x00b7, B:41:0x00bd, B:43:0x00c5, B:44:0x00cb, B:46:0x00d3, B:47:0x00d9, B:49:0x00e1, B:50:0x00e7, B:52:0x00ef, B:53:0x00fd, B:55:0x0105, B:56:0x010b, B:58:0x0113, B:59:0x0119, B:61:0x0121, B:62:0x0127, B:64:0x012f, B:65:0x0135, B:67:0x013d, B:8:0x0030), top: B:73:0x0018 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Folder folder = null;
            String strA04 = null;
            String strA042 = null;
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            boolean zA1S5 = false;
            boolean zA1S6 = false;
            boolean zA1S7 = false;
            boolean zA1S8 = false;
            boolean zA1S9 = false;
            boolean zA1S10 = false;
            boolean zA1S11 = false;
            boolean zA1S12 = false;
            boolean zA1S13 = false;
            boolean zA1S14 = false;
            boolean zA1S15 = false;
            boolean zA1S16 = false;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1774801780:
                                if (!strA0q.equals("should_show_posted_videos_shortcut_card")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S12 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1765153793:
                                if (strA0q.equals("initial_music_asset_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1401559726:
                                if (strA0q.equals("should_show_drafts_shortcut_card")) {
                                    zA1S6 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1325134270:
                                if (strA0q.equals("open_tips_fragment")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1090484220:
                                if (strA0q.equals("music_snack_bar_text")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -880222035:
                                if (strA0q.equals("should_show_templates_shortcut_card")) {
                                    zA1S16 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -523388645:
                                if (strA0q.equals("should_show_show_camera_shortcut_card")) {
                                    zA1S15 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -470630624:
                                if (strA0q.equals("should_show_shortcut_cards")) {
                                    zA1S14 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -295927019:
                                if (strA0q.equals("should_show_auto_created_reel_shortcut_card")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -81559101:
                                if (strA0q.equals("should_show_camera_in_header")) {
                                    zA1S5 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -32149392:
                                if (strA0q.equals("should_show_music_funnel_shortcut_card")) {
                                    zA1S10 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 718527084:
                                if (strA0q.equals("open_draft_gallery_only")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1195789055:
                                if (strA0q.equals("should_show_fan_recognition_shortcut_card")) {
                                    zA1S8 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1218170313:
                                if (strA0q.equals("initial_folder")) {
                                    folder = (Folder) AbstractC39481nm.A03(abstractC78133k5, c4mv, Folder.class);
                                    break;
                                }
                                break;
                            case 1536951906:
                                if (strA0q.equals("should_show_navigation_header")) {
                                    zA1S11 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1894828231:
                                if (strA0q.equals("should_show_r_m_r_shortcut_card")) {
                                    zA1S13 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2056386696:
                                if (strA0q.equals("should_show_green_screen_shortcut_card")) {
                                    zA1S9 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2090341741:
                                if (strA0q.equals("should_disable_setting")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2128981302:
                                if (strA0q.equals("should_show_effects_shortcut_card")) {
                                    zA1S7 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationReelsComposerLandingConfiguration.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationReelsComposerLandingConfiguration inspirationReelsComposerLandingConfiguration = new InspirationReelsComposerLandingConfiguration();
            inspirationReelsComposerLandingConfiguration.A00 = folder;
            inspirationReelsComposerLandingConfiguration.A01 = strA04;
            inspirationReelsComposerLandingConfiguration.A02 = strA042;
            inspirationReelsComposerLandingConfiguration.A03 = zA1S;
            inspirationReelsComposerLandingConfiguration.A04 = zA1S2;
            inspirationReelsComposerLandingConfiguration.A05 = zA1S3;
            inspirationReelsComposerLandingConfiguration.A06 = zA1S4;
            inspirationReelsComposerLandingConfiguration.A07 = zA1S5;
            inspirationReelsComposerLandingConfiguration.A08 = zA1S6;
            inspirationReelsComposerLandingConfiguration.A09 = zA1S7;
            inspirationReelsComposerLandingConfiguration.A0A = zA1S8;
            inspirationReelsComposerLandingConfiguration.A0B = zA1S9;
            inspirationReelsComposerLandingConfiguration.A0C = zA1S10;
            inspirationReelsComposerLandingConfiguration.A0D = zA1S11;
            inspirationReelsComposerLandingConfiguration.A0E = zA1S12;
            inspirationReelsComposerLandingConfiguration.A0F = zA1S13;
            inspirationReelsComposerLandingConfiguration.A0G = zA1S14;
            inspirationReelsComposerLandingConfiguration.A0H = zA1S15;
            inspirationReelsComposerLandingConfiguration.A0I = zA1S16;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationReelsComposerLandingConfiguration;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationReelsComposerLandingConfiguration inspirationReelsComposerLandingConfiguration = (InspirationReelsComposerLandingConfiguration) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationReelsComposerLandingConfiguration.A00, "initial_folder");
            AbstractC39481nm.A0E(c4mk, "initial_music_asset_id", inspirationReelsComposerLandingConfiguration.A01);
            AbstractC39481nm.A0E(c4mk, "music_snack_bar_text", inspirationReelsComposerLandingConfiguration.A02);
            boolean z = inspirationReelsComposerLandingConfiguration.A03;
            c4mk.A16("open_draft_gallery_only");
            c4mk.A1D(z);
            boolean z2 = inspirationReelsComposerLandingConfiguration.A04;
            c4mk.A16("open_tips_fragment");
            c4mk.A1D(z2);
            boolean z3 = inspirationReelsComposerLandingConfiguration.A05;
            c4mk.A16("should_disable_setting");
            c4mk.A1D(z3);
            boolean z4 = inspirationReelsComposerLandingConfiguration.A06;
            c4mk.A16("should_show_auto_created_reel_shortcut_card");
            c4mk.A1D(z4);
            boolean z5 = inspirationReelsComposerLandingConfiguration.A07;
            c4mk.A16("should_show_camera_in_header");
            c4mk.A1D(z5);
            boolean z6 = inspirationReelsComposerLandingConfiguration.A08;
            c4mk.A16("should_show_drafts_shortcut_card");
            c4mk.A1D(z6);
            boolean z7 = inspirationReelsComposerLandingConfiguration.A09;
            c4mk.A16("should_show_effects_shortcut_card");
            c4mk.A1D(z7);
            boolean z8 = inspirationReelsComposerLandingConfiguration.A0A;
            c4mk.A16("should_show_fan_recognition_shortcut_card");
            c4mk.A1D(z8);
            boolean z9 = inspirationReelsComposerLandingConfiguration.A0B;
            c4mk.A16("should_show_green_screen_shortcut_card");
            c4mk.A1D(z9);
            boolean z10 = inspirationReelsComposerLandingConfiguration.A0C;
            c4mk.A16("should_show_music_funnel_shortcut_card");
            c4mk.A1D(z10);
            boolean z11 = inspirationReelsComposerLandingConfiguration.A0D;
            c4mk.A16("should_show_navigation_header");
            c4mk.A1D(z11);
            boolean z12 = inspirationReelsComposerLandingConfiguration.A0E;
            c4mk.A16("should_show_posted_videos_shortcut_card");
            c4mk.A1D(z12);
            boolean z13 = inspirationReelsComposerLandingConfiguration.A0F;
            c4mk.A16("should_show_r_m_r_shortcut_card");
            c4mk.A1D(z13);
            boolean z14 = inspirationReelsComposerLandingConfiguration.A0G;
            c4mk.A16("should_show_shortcut_cards");
            c4mk.A1D(z14);
            boolean z15 = inspirationReelsComposerLandingConfiguration.A0H;
            c4mk.A16("should_show_show_camera_shortcut_card");
            c4mk.A1D(z15);
            AbstractC50866Og1.A1I(c4mk, "should_show_templates_shortcut_card", inspirationReelsComposerLandingConfiguration.A0I);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationReelsComposerLandingConfiguration) {
                InspirationReelsComposerLandingConfiguration inspirationReelsComposerLandingConfiguration = (InspirationReelsComposerLandingConfiguration) obj;
                if (!C24750yX.areEqual(this.A00, inspirationReelsComposerLandingConfiguration.A00) || !C24750yX.areEqual(this.A01, inspirationReelsComposerLandingConfiguration.A01) || !C24750yX.areEqual(this.A02, inspirationReelsComposerLandingConfiguration.A02) || this.A03 != inspirationReelsComposerLandingConfiguration.A03 || this.A04 != inspirationReelsComposerLandingConfiguration.A04 || this.A05 != inspirationReelsComposerLandingConfiguration.A05 || this.A06 != inspirationReelsComposerLandingConfiguration.A06 || this.A07 != inspirationReelsComposerLandingConfiguration.A07 || this.A08 != inspirationReelsComposerLandingConfiguration.A08 || this.A09 != inspirationReelsComposerLandingConfiguration.A09 || this.A0A != inspirationReelsComposerLandingConfiguration.A0A || this.A0B != inspirationReelsComposerLandingConfiguration.A0B || this.A0C != inspirationReelsComposerLandingConfiguration.A0C || this.A0D != inspirationReelsComposerLandingConfiguration.A0D || this.A0E != inspirationReelsComposerLandingConfiguration.A0E || this.A0F != inspirationReelsComposerLandingConfiguration.A0F || this.A0G != inspirationReelsComposerLandingConfiguration.A0G || this.A0H != inspirationReelsComposerLandingConfiguration.A0H || this.A0I != inspirationReelsComposerLandingConfiguration.A0I) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))), this.A03), this.A04), this.A05), this.A06), this.A07), this.A08), this.A09), this.A0A), this.A0B), this.A0C), this.A0D), this.A0E), this.A0F), this.A0G), this.A0H), this.A0I);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InspirationReelsComposerLandingConfiguration{initialFolder=");
        sbA0k.append(this.A00);
        sbA0k.append(", initialMusicAssetId=");
        sbA0k.append(this.A01);
        sbA0k.append(", musicSnackBarText=");
        sbA0k.append(this.A02);
        sbA0k.append(", openDraftGalleryOnly=");
        sbA0k.append(this.A03);
        sbA0k.append(", openTipsFragment=");
        sbA0k.append(this.A04);
        sbA0k.append(", shouldDisableSetting=");
        sbA0k.append(this.A05);
        sbA0k.append(", shouldShowAutoCreatedReelShortcutCard=");
        sbA0k.append(this.A06);
        sbA0k.append(", shouldShowCameraInHeader=");
        sbA0k.append(this.A07);
        sbA0k.append(", shouldShowDraftsShortcutCard=");
        sbA0k.append(this.A08);
        sbA0k.append(", shouldShowEffectsShortcutCard=");
        sbA0k.append(this.A09);
        sbA0k.append(", shouldShowFanRecognitionShortcutCard=");
        sbA0k.append(this.A0A);
        sbA0k.append(", shouldShowGreenScreenShortcutCard=");
        sbA0k.append(this.A0B);
        sbA0k.append(", shouldShowMusicFunnelShortcutCard=");
        sbA0k.append(this.A0C);
        sbA0k.append(", shouldShowNavigationHeader=");
        sbA0k.append(this.A0D);
        sbA0k.append(", shouldShowPostedVideosShortcutCard=");
        sbA0k.append(this.A0E);
        sbA0k.append(", shouldShowRMRShortcutCard=");
        sbA0k.append(this.A0F);
        sbA0k.append(", shouldShowShortcutCards=");
        sbA0k.append(this.A0G);
        sbA0k.append(", shouldShowShowCameraShortcutCard=");
        sbA0k.append(this.A0H);
        sbA0k.append(", shouldShowTemplatesShortcutCard=");
        return AbstractC165647oU.A0c(sbA0k, this.A0I);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Folder folder = this.A00;
        if (folder == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            folder.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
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
    }
}
