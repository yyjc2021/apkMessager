package com.facebook.ipc.composer.model.richtext;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.fonts.InspirationFont;
import com.facebook.messenger.plugins.msysopenmessagingattachmentdeletionplugin.MsysOpenMessagingAttachmentDeletionPluginPostmailbox;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22351AkC;
import p000X.AbstractC36434HSp;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC56223RyW;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C30744EbH;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECE;
import p000X.ECH;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.NQ3;
import p000X.Pdp;
import p000X.Pe7;
import p000X.Pf6;
import p000X.SY2;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerRichTextStyle implements Parcelable {
    public static volatile Pf6 A0W;
    public static volatile Pe7 A0X;
    public static volatile Pdp A0Y;
    public static volatile String A0Z;
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(52);
    public double A00;
    public double A01;
    public SY2 A02;
    public Pf6 A03;
    public InspirationFont A04;
    public Pe7 A05;
    public Pdp A06;
    public OverlayAnimationStyle A07;
    public ImmutableList A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public String A0S;
    public Set A0T;
    public boolean A0U;
    public boolean A0V;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0050 A[Catch: Exception -> 0x0290, TryCatch #0 {Exception -> 0x0290, blocks: (B:3:0x0039, B:5:0x0043, B:6:0x004d, B:7:0x0050, B:11:0x005d, B:13:0x0065, B:14:0x006a, B:16:0x0072, B:17:0x007c, B:19:0x0084, B:20:0x008e, B:22:0x0096, B:23:0x00a5, B:25:0x00ad, B:26:0x00b2, B:28:0x00ba, B:29:0x00c3, B:31:0x00cb, B:32:0x00d7, B:34:0x00df, B:35:0x00e5, B:37:0x00ed, B:38:0x00f3, B:40:0x00fb, B:41:0x0101, B:43:0x010a, B:44:0x0110, B:46:0x0118, B:47:0x011e, B:49:0x0127, B:77:0x01c7, B:50:0x0132, B:52:0x013a, B:53:0x0140, B:55:0x0148, B:56:0x014e, B:58:0x0157, B:59:0x0165, B:61:0x016d, B:62:0x0173, B:64:0x017c, B:65:0x0186, B:67:0x018e, B:68:0x0194, B:70:0x019c, B:71:0x01a5, B:73:0x01ad, B:74:0x01b7, B:76:0x01bf, B:78:0x01cc, B:80:0x01d4, B:81:0x01df, B:83:0x01e7, B:84:0x01f2, B:86:0x01fa, B:87:0x0200, B:89:0x0208, B:90:0x0212, B:92:0x021e, B:93:0x0226, B:95:0x022e, B:96:0x0234, B:98:0x023c, B:99:0x0242, B:101:0x024a, B:102:0x0250, B:104:0x0259, B:8:0x0053), top: B:110:0x0039 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            String str2;
            String strA04 = null;
            String strA042 = null;
            ImmutableList immutableListA01 = null;
            double dA12 = 0.0d;
            Pdp pdp = null;
            SY2 sy2 = null;
            InspirationFont inspirationFont = null;
            boolean zA1S = false;
            String strA043 = null;
            String strA044 = null;
            OverlayAnimationStyle overlayAnimationStyle = null;
            String strA045 = null;
            String strA046 = null;
            String strA047 = null;
            String strA048 = null;
            double dA122 = 0.0d;
            boolean zA1S2 = false;
            String strA049 = null;
            Pe7 pe7 = null;
            Pf6 pf6 = null;
            String strA0410 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA0411 = "#FFFFFFFF";
            String strA0412 = "";
            String strA0413 = "";
            String strA0414 = "";
            String strA0z = "#FF000000";
            String strA0415 = "";
            String strA0z2 = "default";
            String strA0416 = "";
            String strA0417 = "";
            String strA0418 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2117277325:
                                if (!strA0q.equals("text_align")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    pe7 = (Pe7) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pe7.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(pe7, "textAlign", hashSetA0x);
                                    break;
                                }
                            case -1774711020:
                                if (strA0q.equals("portrait_keyframes_animation_id")) {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1716261559:
                                if (strA0q.equals("ranking_score")) {
                                    dA122 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case -1640236297:
                                if (strA0q.equals("should_add_text_shadow_and_stroke")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1510456032:
                                if (strA0q.equals(ECE.A00(61))) {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, C30744EbH.class);
                                    break;
                                }
                                break;
                            case -1390617967:
                                if (strA0q.equals("icon_name")) {
                                    sy2 = (SY2) AbstractC39481nm.A03(abstractC78133k5, c4mv, SY2.class);
                                    break;
                                }
                                break;
                            case -1200797690:
                                if (strA0q.equals("is_a_i_generated")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1145048242:
                                if (strA0q.equals("custom_thumbnail_url")) {
                                    strA0415 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA0415, "customThumbnailUrl");
                                    break;
                                }
                                break;
                            case -921784709:
                                if (strA0q.equals("preset_id")) {
                                    strA0416 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA0416, "presetId");
                                    break;
                                }
                                break;
                            case -877259807:
                                if (strA0q.equals("background_gradient_direction")) {
                                    strA0413 = AbstractC39481nm.A04(abstractC78133k5);
                                    str = "backgroundGradientDirection";
                                    str2 = strA0413;
                                    C2N6.A07(str2, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -299113657:
                                if (strA0q.equals("overlay_animation_style")) {
                                    overlayAnimationStyle = (OverlayAnimationStyle) AbstractC39481nm.A03(abstractC78133k5, c4mv, OverlayAnimationStyle.class);
                                    break;
                                }
                                break;
                            case -168253766:
                                if (strA0q.equals("background_image_url")) {
                                    strA0414 = AbstractC39481nm.A04(abstractC78133k5);
                                    str = "backgroundImageUrl";
                                    str2 = strA0414;
                                    C2N6.A07(str2, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 3373707:
                                if (strA0q.equals("name")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "name");
                                    break;
                                }
                                break;
                            case 8688281:
                                if (strA0q.equals("tracking_string")) {
                                    strA0418 = AbstractC39481nm.A04(abstractC78133k5);
                                    str = "trackingString";
                                    str2 = strA0418;
                                    C2N6.A07(str2, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 94842723:
                                if (strA0q.equals("color")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "color");
                                    break;
                                }
                                break;
                            case 110327241:
                                if (strA0q.equals("theme")) {
                                    pf6 = (Pf6) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pf6.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(pf6, "theme", hashSetA0x);
                                    break;
                                }
                                break;
                            case 752641086:
                                if (strA0q.equals(MsysOpenMessagingAttachmentDeletionPluginPostmailbox.PLAYABLE_URL)) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 818545299:
                                if (strA0q.equals("portrait_keyframes_animation_uri")) {
                                    strA048 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 862817528:
                                if (strA0q.equals("thumbnail_image_url")) {
                                    strA0417 = AbstractC39481nm.A04(abstractC78133k5);
                                    str = "thumbnailImageUrl";
                                    str2 = strA0417;
                                    C2N6.A07(str2, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 971957470:
                                if (strA0q.equals("portrait_background_image_url")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1151387487:
                                if (strA0q.equals(TraceFieldType.VideoId)) {
                                    strA0410 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1311007823:
                                if (strA0q.equals("fixed_aspect_ratio")) {
                                    dA12 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case 1567482475:
                                if (strA0q.equals("background_description")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1681957687:
                                if (strA0q.equals("keyframes_animation_uri")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1725212620:
                                if (strA0q.equals("style_category")) {
                                    strA049 = AbstractC39481nm.A04(abstractC78133k5);
                                    hashSetA0x = AbstractC44815L6u.A0p(strA049, "styleCategory", hashSetA0x);
                                    break;
                                }
                                break;
                            case 1911135364:
                                if (strA0q.equals("inspiration_font")) {
                                    inspirationFont = (InspirationFont) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationFont.class);
                                    break;
                                }
                                break;
                            case 1993918960:
                                if (strA0q.equals("keyframes_animation_id")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2024311912:
                                if (strA0q.equals("font_weight")) {
                                    pdp = (Pdp) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pdp.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(pdp, "fontWeight", hashSetA0x);
                                    break;
                                }
                                break;
                            case 2036780306:
                                if (strA0q.equals("background_color")) {
                                    strA0411 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA0411, "backgroundColor");
                                    break;
                                }
                                break;
                            case 2045164741:
                                if (strA0q.equals("background_gradient_color")) {
                                    strA0412 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA0412, "backgroundGradientColor");
                                    break;
                                }
                                break;
                            case 2122282369:
                                if (strA0q.equals("avatar_story_text_format_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerRichTextStyle.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ComposerRichTextStyle(sy2, pf6, inspirationFont, pe7, pdp, overlayAnimationStyle, immutableListA01, strA04, strA0411, strA042, strA0412, strA0413, strA0414, strA0z, strA0415, strA043, strA044, strA0z2, strA045, strA046, strA047, strA048, strA0416, strA049, strA0417, strA0418, strA0410, hashSetA0x, dA12, dA122, zA1S, zA1S2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerRichTextStyle composerRichTextStyle = (ComposerRichTextStyle) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "avatar_story_text_format_id", composerRichTextStyle.A09);
            AbstractC39481nm.A0E(c4mk, "background_color", composerRichTextStyle.A0A);
            AbstractC39481nm.A0E(c4mk, "background_description", composerRichTextStyle.A0B);
            AbstractC39481nm.A0E(c4mk, "background_gradient_color", composerRichTextStyle.A0C);
            AbstractC39481nm.A0E(c4mk, "background_gradient_direction", composerRichTextStyle.A0D);
            AbstractC39481nm.A0E(c4mk, "background_image_url", composerRichTextStyle.A0E);
            AbstractC39481nm.A0E(c4mk, "color", composerRichTextStyle.A0F);
            AbstractC39481nm.A0E(c4mk, "custom_thumbnail_url", composerRichTextStyle.A0G);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, ECE.A00(61), composerRichTextStyle.A08);
            double d = composerRichTextStyle.A00;
            c4mk.A16("fixed_aspect_ratio");
            c4mk.A0o(d);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerRichTextStyle.A02(), "font_weight");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerRichTextStyle.A02, "icon_name");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerRichTextStyle.A04, "inspiration_font");
            boolean z = composerRichTextStyle.A0U;
            c4mk.A16("is_a_i_generated");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "keyframes_animation_id", composerRichTextStyle.A0H);
            AbstractC39481nm.A0E(c4mk, "keyframes_animation_uri", composerRichTextStyle.A0I);
            AbstractC39481nm.A0E(c4mk, "name", composerRichTextStyle.A0J);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerRichTextStyle.A07, "overlay_animation_style");
            AbstractC39481nm.A0E(c4mk, MsysOpenMessagingAttachmentDeletionPluginPostmailbox.PLAYABLE_URL, composerRichTextStyle.A0K);
            AbstractC39481nm.A0E(c4mk, "portrait_background_image_url", composerRichTextStyle.A0L);
            AbstractC39481nm.A0E(c4mk, "portrait_keyframes_animation_id", composerRichTextStyle.A0M);
            AbstractC39481nm.A0E(c4mk, "portrait_keyframes_animation_uri", composerRichTextStyle.A0N);
            AbstractC39481nm.A0E(c4mk, "preset_id", composerRichTextStyle.A0O);
            double d2 = composerRichTextStyle.A01;
            c4mk.A16("ranking_score");
            c4mk.A0o(d2);
            boolean z2 = composerRichTextStyle.A0V;
            c4mk.A16("should_add_text_shadow_and_stroke");
            c4mk.A1D(z2);
            AbstractC39481nm.A0E(c4mk, "style_category", composerRichTextStyle.A03());
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerRichTextStyle.A01(), "text_align");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerRichTextStyle.A00(), "theme");
            AbstractC39481nm.A0E(c4mk, "thumbnail_image_url", composerRichTextStyle.A0Q);
            AbstractC39481nm.A0E(c4mk, "tracking_string", composerRichTextStyle.A0R);
            AbstractC39481nm.A0E(c4mk, TraceFieldType.VideoId, composerRichTextStyle.A0S);
            c4mk.A0j();
        }
    }

    public ComposerRichTextStyle(SY2 sy2, Pf6 pf6, InspirationFont inspirationFont, Pe7 pe7, Pdp pdp, OverlayAnimationStyle overlayAnimationStyle, ImmutableList immutableList, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, Set set, double d, double d2, boolean z, boolean z2) {
        this.A09 = str;
        C2N6.A07(str2, "backgroundColor");
        this.A0A = str2;
        this.A0B = str3;
        C2N6.A07(str4, "backgroundGradientColor");
        this.A0C = str4;
        C2N6.A07(str5, "backgroundGradientDirection");
        this.A0D = str5;
        C2N6.A07(str6, "backgroundImageUrl");
        this.A0E = str6;
        C2N6.A07(str7, "color");
        this.A0F = str7;
        C2N6.A07(str8, "customThumbnailUrl");
        this.A0G = str8;
        this.A08 = immutableList;
        this.A00 = d;
        this.A06 = pdp;
        this.A02 = sy2;
        this.A04 = inspirationFont;
        this.A0U = z;
        this.A0H = str9;
        this.A0I = str10;
        C2N6.A07(str11, "name");
        this.A0J = str11;
        this.A07 = overlayAnimationStyle;
        this.A0K = str12;
        this.A0L = str13;
        this.A0M = str14;
        this.A0N = str15;
        C2N6.A07(str16, "presetId");
        this.A0O = str16;
        this.A01 = d2;
        this.A0V = z2;
        this.A0P = str17;
        this.A05 = pe7;
        this.A03 = pf6;
        C2N6.A07(str18, "thumbnailImageUrl");
        this.A0Q = str18;
        C2N6.A07(str19, "trackingString");
        this.A0R = str19;
        this.A0S = str20;
        this.A0T = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Pf6 A00() {
        if (this.A0T.contains("theme")) {
            return this.A03;
        }
        if (A0W == null) {
            synchronized (this) {
                if (A0W == null) {
                    A0W = Pf6.A03;
                }
            }
        }
        return A0W;
    }

    public Pe7 A01() {
        if (this.A0T.contains("textAlign")) {
            return this.A05;
        }
        if (A0X == null) {
            synchronized (this) {
                if (A0X == null) {
                    A0X = Pe7.A04;
                }
            }
        }
        return A0X;
    }

    public Pdp A02() {
        if (this.A0T.contains("fontWeight")) {
            return this.A06;
        }
        if (A0Y == null) {
            synchronized (this) {
                if (A0Y == null) {
                    A0Y = Pdp.A03;
                }
            }
        }
        return A0Y;
    }

    public String A03() {
        if (this.A0T.contains("styleCategory")) {
            return this.A0P;
        }
        if (A0Z == null) {
            synchronized (this) {
                if (A0Z == null) {
                    A0Z = "UNDEFINED";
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
            if (obj instanceof ComposerRichTextStyle) {
                ComposerRichTextStyle composerRichTextStyle = (ComposerRichTextStyle) obj;
                if (!C24750yX.areEqual(this.A09, composerRichTextStyle.A09) || !C24750yX.areEqual(this.A0A, composerRichTextStyle.A0A) || !C24750yX.areEqual(this.A0B, composerRichTextStyle.A0B) || !C24750yX.areEqual(this.A0C, composerRichTextStyle.A0C) || !C24750yX.areEqual(this.A0D, composerRichTextStyle.A0D) || !C24750yX.areEqual(this.A0E, composerRichTextStyle.A0E) || !C24750yX.areEqual(this.A0F, composerRichTextStyle.A0F) || !C24750yX.areEqual(this.A0G, composerRichTextStyle.A0G) || !C24750yX.areEqual(this.A08, composerRichTextStyle.A08) || this.A00 != composerRichTextStyle.A00 || A02() != composerRichTextStyle.A02() || this.A02 != composerRichTextStyle.A02 || !C24750yX.areEqual(this.A04, composerRichTextStyle.A04) || this.A0U != composerRichTextStyle.A0U || !C24750yX.areEqual(this.A0H, composerRichTextStyle.A0H) || !C24750yX.areEqual(this.A0I, composerRichTextStyle.A0I) || !C24750yX.areEqual(this.A0J, composerRichTextStyle.A0J) || !C24750yX.areEqual(this.A07, composerRichTextStyle.A07) || !C24750yX.areEqual(this.A0K, composerRichTextStyle.A0K) || !C24750yX.areEqual(this.A0L, composerRichTextStyle.A0L) || !C24750yX.areEqual(this.A0M, composerRichTextStyle.A0M) || !C24750yX.areEqual(this.A0N, composerRichTextStyle.A0N) || !C24750yX.areEqual(this.A0O, composerRichTextStyle.A0O) || this.A01 != composerRichTextStyle.A01 || this.A0V != composerRichTextStyle.A0V || !C24750yX.areEqual(A03(), composerRichTextStyle.A03()) || A01() != composerRichTextStyle.A01() || A00() != composerRichTextStyle.A00() || !C24750yX.areEqual(this.A0Q, composerRichTextStyle.A0Q) || !C24750yX.areEqual(this.A0R, composerRichTextStyle.A0R) || !C24750yX.areEqual(this.A0S, composerRichTextStyle.A0S)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0S, C2N6.A04(this.A0R, C2N6.A04(this.A0Q, (((C2N6.A04(A03(), C2N6.A02(C2N6.A00(this.A01, C2N6.A04(this.A0O, C2N6.A04(this.A0N, C2N6.A04(this.A0M, C2N6.A04(this.A0L, C2N6.A04(this.A0K, C2N6.A04(this.A07, C2N6.A04(this.A0J, C2N6.A04(this.A0I, C2N6.A04(this.A0H, C2N6.A02(C2N6.A04(this.A04, (((C2N6.A00(this.A00, C2N6.A04(this.A08, C2N6.A04(this.A0G, C2N6.A04(this.A0F, C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A03(this.A09)))))))))) * 31) + AbstractC165647oU.A08(A02())) * 31) + AbstractC165647oU.A08(this.A02)), this.A0U))))))))))), this.A0V)) * 31) + AbstractC165647oU.A08(A01())) * 31) + ECJ.A01(A00()))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ComposerRichTextStyle{avatarStoryTextFormatId=");
        sbA0k.append(this.A09);
        sbA0k.append(", backgroundColor=");
        sbA0k.append(this.A0A);
        sbA0k.append(", backgroundDescription=");
        sbA0k.append(this.A0B);
        sbA0k.append(", backgroundGradientColor=");
        sbA0k.append(this.A0C);
        sbA0k.append(", backgroundGradientDirection=");
        sbA0k.append(this.A0D);
        sbA0k.append(AbstractC22351AkC.A00(88));
        sbA0k.append(this.A0E);
        sbA0k.append(AbstractC36434HSp.A00(62));
        sbA0k.append(this.A0F);
        sbA0k.append(", customThumbnailUrl=");
        sbA0k.append(this.A0G);
        sbA0k.append(", delightRanges=");
        sbA0k.append(this.A08);
        sbA0k.append(", fixedAspectRatio=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC56223RyW.A00(49));
        sbA0k.append(A02());
        sbA0k.append(AbstractC22351AkC.A00(19));
        sbA0k.append(this.A02);
        sbA0k.append(", inspirationFont=");
        sbA0k.append(this.A04);
        sbA0k.append(", isAIGenerated=");
        sbA0k.append(this.A0U);
        sbA0k.append(", keyframesAnimationId=");
        sbA0k.append(this.A0H);
        sbA0k.append(", keyframesAnimationUri=");
        sbA0k.append(this.A0I);
        sbA0k.append(", name=");
        sbA0k.append(this.A0J);
        sbA0k.append(", overlayAnimationStyle=");
        sbA0k.append(this.A07);
        sbA0k.append(", playableUrl=");
        sbA0k.append(this.A0K);
        sbA0k.append(", portraitBackgroundImageUrl=");
        sbA0k.append(this.A0L);
        sbA0k.append(", portraitKeyframesAnimationId=");
        sbA0k.append(this.A0M);
        sbA0k.append(", portraitKeyframesAnimationUri=");
        sbA0k.append(this.A0N);
        sbA0k.append(", presetId=");
        sbA0k.append(this.A0O);
        sbA0k.append(C18M.A00(650));
        sbA0k.append(this.A01);
        sbA0k.append(", shouldAddTextShadowAndStroke=");
        sbA0k.append(this.A0V);
        sbA0k.append(", styleCategory=");
        sbA0k.append(A03());
        sbA0k.append(", textAlign=");
        sbA0k.append(A01());
        sbA0k.append(", theme=");
        sbA0k.append(A00());
        sbA0k.append(", thumbnailImageUrl=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", trackingString=");
        sbA0k.append(this.A0R);
        sbA0k.append(", videoId=");
        return AbstractC165647oU.A0b(this.A0S, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A09);
        parcel.writeString(this.A0A);
        C18P.A10(parcel, this.A0B);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0G);
        ImmutableList immutableList = this.A08;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A0A(parcel, immutableList);
        }
        parcel.writeDouble(this.A00);
        C18P.A0x(parcel, this.A06);
        C18P.A0x(parcel, this.A02);
        InspirationFont inspirationFont = this.A04;
        if (inspirationFont == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationFont.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0U ? 1 : 0);
        C18P.A10(parcel, this.A0H);
        C18P.A10(parcel, this.A0I);
        parcel.writeString(this.A0J);
        C18P.A0w(parcel, this.A07, i);
        C18P.A10(parcel, this.A0K);
        C18P.A10(parcel, this.A0L);
        C18P.A10(parcel, this.A0M);
        C18P.A10(parcel, this.A0N);
        parcel.writeString(this.A0O);
        parcel.writeDouble(this.A01);
        parcel.writeInt(this.A0V ? 1 : 0);
        C18P.A10(parcel, this.A0P);
        C18P.A0x(parcel, this.A05);
        C18P.A0x(parcel, this.A03);
        parcel.writeString(this.A0Q);
        parcel.writeString(this.A0R);
        C18P.A10(parcel, this.A0S);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0T);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
