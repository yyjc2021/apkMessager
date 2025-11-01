package com.facebook.quickpromotion.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.collect.RegularImmutableSet;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.enums.EnumEntries;
import p000X.AbstractC12100Xa;
import p000X.AbstractC269016z;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC91914Qt;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C119165jJ;
import p000X.C119185jb;
import p000X.C124755u4;
import p000X.C186178pZ;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C4;
import p000X.C1F6;
import p000X.C24750yX;
import p000X.C27C;
import p000X.C44839L7x;
import p000X.C47P;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C58462jc;
import p000X.EnumC119175jM;
import p000X.EnumC32480FLy;
import p000X.EnumC39391nP;
import p000X.HT4;
import p000X.InterfaceC165287ng;
import p000X.LF7;
import p000X.NQ3;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
@JsonDeserialize(using = QuickPromotionDefinitionDeserializer.class)
/* loaded from: classes4.dex */
public final class QuickPromotionDefinition implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(81);
    public InterfaceC165287ng A00;
    public ImmutableSet A01;

    @JsonIgnore
    public ImmutableList A02;
    public final String A03;
    public final boolean A04;

    @JsonProperty("promotion_id")
    public final String _promotionId;

    @JsonProperty("animated_image")
    public final ImageParameters animatedImageParams;

    @JsonProperty("animations")
    public final ImmutableList<Animation> animations;

    @JsonProperty("boolean_filter_root")
    public final BooleanFilter booleanFilter;

    @JsonProperty("branding_image")
    public final ImageParameters brandingImageParams;

    @JsonProperty("bullet_list")
    public final ImmutableList<BulletListItem> bulletList;

    @JsonProperty("client_side_dry_run")
    public final boolean clientSideDryRun;

    @JsonProperty("client_ttl_seconds")
    public final long clientTtlSeconds;

    @JsonProperty("content")
    public final String content;

    @JsonProperty("custom_renderer_params")
    public final ImmutableMap<String, String> customRenderParams;

    @JsonProperty("custom_renderer_type")
    public final CustomRenderType customRenderType;

    @JsonProperty("dismiss_action")
    public final Action dismissAction;

    @JsonProperty("end_time")
    public final long endTime;

    @JsonProperty("contextual_filters")
    public final List<ContextualFilter> filters;

    @JsonProperty("footer")
    public final String footer;

    @JsonProperty("image")
    public final ImageParameters imageParams;

    @JsonProperty("instance_log_data")
    public final ImmutableMap<String, String> instanceLogData;

    @JsonProperty("is_exposure_holdout")
    public final boolean isExposureHoldout;

    @JsonProperty("log_eligibility_waterfall")
    public final boolean logEligibilityWaterfall;

    @JsonProperty("max_impressions")
    public final int maxImpressions;

    @JsonProperty("primary_action")
    public final Action primaryAction;

    @JsonProperty("priority")
    public final long priority;

    @JsonProperty("secondary_action")
    public final Action secondaryAction;

    @JsonProperty("social_context")
    public final SocialContext socialContext;

    @JsonProperty(TraceFieldType.StartTime)
    public final long startTime;

    @JsonProperty("template")
    public final TemplateType template;

    @JsonProperty("template_parameters")
    public final ImmutableMap<String, String> templateParameters;

    @JsonProperty("creatives")
    public final ImmutableList<Creative> testCreatives;

    @JsonProperty("title")
    public final String title;

    @JsonProperty("triggers")
    public final List<InterstitialTrigger> triggers;

    @JsonProperty("viewer_impressions")
    public final int viewerImpressions;

    @AutoGenJsonDeserializer
    @JsonDeserialize(using = QuickPromotionDefinition_AttributeDeserializer.class)
    public final class Attribute extends Enum {
        public static final Companion A00;
        public static final /* synthetic */ EnumEntries A01;
        public static final /* synthetic */ Attribute[] A02;
        public static final Attribute A03;
        public static final Attribute A04;
        public static final Attribute A05;

        public final class Companion {
            @JsonCreator
            public final Attribute fromString(String str) {
                if (str == null) {
                    return Attribute.A05;
                }
                try {
                    Locale locale = Locale.US;
                    C24750yX.A0D(locale);
                    String upperCase = str.toUpperCase(locale);
                    C24750yX.A0C(upperCase);
                    return Attribute.valueOf(upperCase);
                } catch (IllegalArgumentException unused) {
                    return Attribute.A05;
                }
            }
        }

        static {
            Attribute attribute = new Attribute("IS_UNCANCELABLE", 0);
            A04 = attribute;
            Attribute attribute2 = new Attribute("BYPASS_SURFACE_DELAY", 1);
            A03 = attribute2;
            Attribute attribute3 = new Attribute(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 2);
            A05 = attribute3;
            Attribute[] attributeArr = {attribute, attribute2, attribute3};
            A02 = attributeArr;
            A01 = AbstractC269016z.A00(attributeArr);
            A00 = new Companion();
        }

        public Attribute(String str, int i) {
            super(str, i);
        }

        @JsonCreator
        public static final Attribute fromString(String str) {
            return A00.fromString(str);
        }

        public static Attribute valueOf(String str) {
            return (Attribute) Enum.valueOf(Attribute.class, str);
        }

        public static Attribute[] values() {
            return (Attribute[]) A02.clone();
        }
    }

    public abstract class Companion {
        public static final Action A00(C58462jc c58462jc) {
            if (c58462jc == null) {
                return null;
            }
            Action.Style style = Action.Style.A03;
            HT4 ht4 = (HT4) c58462jc.A0L(110371416, C58462jc.class, 1834883869);
            return new Action(style, ht4 != null ? ht4.A0t(3556653) : null, c58462jc.A0t(116079), c58462jc.getIntValue(102976443), c58462jc.getBooleanValue(856917294));
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0016  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static final FilterClause A01(C119165jJ c119165jJ, List list) {
            FBBooleanType fBBooleanType;
            String strA0v = c119165jJ.A0v(GraphQLStringDefUtil.A00(), "GraphQLQuickPromotionFilterClauseType", -1065629686);
            if (strA0v != null) {
                switch (strA0v.hashCode()) {
                    case -1963485176:
                        if (!strA0v.equals("NOR_TYPE")) {
                            fBBooleanType = FBBooleanType.A06;
                            break;
                        } else {
                            fBBooleanType = FBBooleanType.A04;
                            break;
                        }
                    case -463737834:
                        if (strA0v.equals("OR_TYPE")) {
                            fBBooleanType = FBBooleanType.A05;
                            break;
                        }
                        break;
                    case -138527550:
                        if (strA0v.equals("AND_TYPE")) {
                            fBBooleanType = FBBooleanType.A03;
                            break;
                        }
                        break;
                }
            }
            return new FilterClause(fBBooleanType, A04(c119165jJ.A0c(-854547461, C58462jc.class, 624579355)), list);
        }

        public static final ImageParameters A02(C58462jc c58462jc) {
            if (c58462jc == null) {
                return null;
            }
            return new ImageParameters(c58462jc.A0t(116076), (float) c58462jc.getDoubleValue(109250890), c58462jc.getIntValue(113126854), c58462jc.getIntValue(-1221029593));
        }

        @NeverInline
        public static final QuickPromotionDefinition A03(InterfaceC165287ng interfaceC165287ng) {
            C58462jc c58462jcB28;
            if (interfaceC165287ng == null || (c58462jcB28 = interfaceC165287ng.B28()) == null || c58462jcB28.A0c(598509220, C58462jc.class, -206750890).isEmpty()) {
                return null;
            }
            return new QuickPromotionDefinition(interfaceC165287ng);
        }

        public static final ImmutableList A04(List list) {
            ImmutableList immutableListBuild;
            if (list == null) {
                immutableListBuild = ImmutableList.m410of();
            } else {
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C58462jc c58462jc = (C58462jc) it.next();
                    ContextualFilter.Type typeFromString = ContextualFilter.Type.A00.fromString(c58462jc.A0t(-889919583));
                    boolean booleanValue = c58462jc.getBooleanValue(-1725409696);
                    String strA06 = A06((C58462jc) c58462jc.A0L(111972721, C58462jc.class, 1410044615));
                    if (strA06 == null) {
                        strA06 = "";
                    }
                    builder.add((Object) new ContextualFilter(typeFromString, strA06, A05(c58462jc.A1K(1693954330, 1410044615)), booleanValue));
                }
                immutableListBuild = builder.build();
            }
            C24750yX.A0C(immutableListBuild);
            return immutableListBuild;
        }

        public static final ImmutableMap A05(ImmutableList immutableList) {
            ImmutableMap immutableMapBuild;
            String strA0t;
            if (immutableList == null || immutableList.isEmpty()) {
                immutableMapBuild = RegularImmutableMap.A03;
            } else {
                ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
                C4GG it = immutableList.iterator();
                C24750yX.A0C(it);
                while (it.hasNext()) {
                    C58462jc c58462jc = (C58462jc) it.next();
                    String strA06 = A06(c58462jc);
                    if (strA06 != null && (strA0t = c58462jc.A0t(3373707)) != null) {
                        builder.put(strA0t, strA06);
                    }
                }
                immutableMapBuild = builder.build();
            }
            C24750yX.A0C(immutableMapBuild);
            return immutableMapBuild;
        }

        public static final String A06(C58462jc c58462jc) {
            String str;
            if (c58462jc != null) {
                if (c58462jc.getTypeName() == null) {
                    C18960nH.A0E("QuickPromotionDefinition", "param.getTypeName() returned null.");
                } else {
                    String typeName = c58462jc.getTypeName();
                    if (typeName != null) {
                        switch (typeName.hashCode()) {
                            case -2118635745:
                                str = "QPStringTemplateParameter";
                                break;
                            case -697103137:
                                if (typeName.equals("QPIntTemplateParameter")) {
                                    return String.valueOf(c58462jc.getIntValue(334404897));
                                }
                                break;
                            case -582117333:
                                if (typeName.equals("QPColorTemplateParameter")) {
                                    return c58462jc.A0t(1327091093);
                                }
                                break;
                            case 1271649874:
                                if (typeName.equals("QPFloatTemplateParameter")) {
                                    return String.valueOf(c58462jc.getDoubleValue(-1456152114));
                                }
                                break;
                            case 1279171142:
                                if (typeName.equals("QPBooleanTemplateParameter")) {
                                    return String.valueOf(c58462jc.getBooleanValue(-766126116));
                                }
                                break;
                            case 1883206686:
                                str = "QPStringEnumTemplateParameter";
                                break;
                            default:
                                return null;
                        }
                        if (typeName.equals(str)) {
                            return c58462jc.A0t(425739203);
                        }
                    }
                }
            }
            return null;
        }
    }

    public final class FBBooleanType extends Enum {
        public static final Companion A00;
        public static final /* synthetic */ EnumEntries A01;
        public static final /* synthetic */ FBBooleanType[] A02;
        public static final FBBooleanType A03;
        public static final FBBooleanType A04;
        public static final FBBooleanType A05;
        public static final FBBooleanType A06;
        public final EnumC119175jM sdkType;

        public final class Companion {
            @JsonCreator
            public final FBBooleanType fromString(String str) {
                EnumC119175jM enumC119175jMValueOf;
                try {
                    if (str == null) {
                        enumC119175jMValueOf = EnumC119175jM.A05;
                    } else {
                        Locale locale = Locale.US;
                        C24750yX.A0D(locale);
                        String upperCase = str.toUpperCase(locale);
                        C24750yX.A0C(upperCase);
                        enumC119175jMValueOf = EnumC119175jM.valueOf(upperCase);
                    }
                } catch (IllegalArgumentException unused) {
                    enumC119175jMValueOf = EnumC119175jM.A05;
                }
                int iOrdinal = enumC119175jMValueOf.ordinal();
                if (iOrdinal == 0) {
                    return FBBooleanType.A03;
                }
                if (iOrdinal == 1) {
                    return FBBooleanType.A05;
                }
                if (iOrdinal == 2) {
                    return FBBooleanType.A04;
                }
                if (iOrdinal == 3) {
                    return FBBooleanType.A06;
                }
                throw C18N.A16();
            }
        }

        static {
            FBBooleanType fBBooleanType = new FBBooleanType(EnumC119175jM.A02, "AND", 0);
            A03 = fBBooleanType;
            FBBooleanType fBBooleanType2 = new FBBooleanType(EnumC119175jM.A04, "OR", 1);
            A05 = fBBooleanType2;
            FBBooleanType fBBooleanType3 = new FBBooleanType(EnumC119175jM.A03, "NOR", 2);
            A04 = fBBooleanType3;
            FBBooleanType fBBooleanType4 = new FBBooleanType(EnumC119175jM.A05, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 3);
            A06 = fBBooleanType4;
            FBBooleanType[] fBBooleanTypeArr = {fBBooleanType, fBBooleanType2, fBBooleanType3, fBBooleanType4};
            A02 = fBBooleanTypeArr;
            A01 = AbstractC269016z.A00(fBBooleanTypeArr);
            A00 = new Companion();
        }

        public FBBooleanType(EnumC119175jM enumC119175jM, String str, int i) {
            super(str, i);
            this.sdkType = enumC119175jM;
        }

        @JsonCreator
        public static final FBBooleanType fromString(String str) {
            return A00.fromString(str);
        }

        public static FBBooleanType valueOf(String str) {
            return (FBBooleanType) Enum.valueOf(FBBooleanType.class, str);
        }

        public static FBBooleanType[] values() {
            return (FBBooleanType[]) A02.clone();
        }
    }

    @AutoGenJsonDeserializer
    @JsonDeserialize(using = QuickPromotionDefinition_TemplateTypeDeserializer.class)
    public final class TemplateType extends Enum {
        public static final Companion A00;
        public static final /* synthetic */ EnumEntries A01;
        public static final /* synthetic */ TemplateType[] A02;
        public static final TemplateType A03;
        public static final TemplateType A04;
        public static final TemplateType A05;
        public static final TemplateType A06;
        public static final TemplateType A07;
        public static final TemplateType A08;
        public static final TemplateType A09;
        public static final TemplateType A0A;
        public static final TemplateType A0B;
        public static final TemplateType A0C;
        public static final TemplateType A0D;
        public static final TemplateType A0E;
        public static final TemplateType A0F;
        public static final TemplateType A0G;
        public static final TemplateType A0H;
        public static final TemplateType A0I;
        public static final TemplateType A0J;
        public static final TemplateType A0K;
        public static final TemplateType A0L;
        public static final TemplateType A0M;
        public static final TemplateType A0N;
        public static final TemplateType A0O;
        public static final TemplateType A0P;
        public static final TemplateType A0Q;
        public static final TemplateType A0R;
        public static final TemplateType A0S;
        public static final TemplateType A0T;
        public static final TemplateType A0U;
        public static final TemplateType A0V;
        public static final TemplateType A0W;
        public static final TemplateType A0X;
        public static final TemplateType A0Y;
        public static final TemplateType A0Z;
        public static final TemplateType A0a;
        public static final TemplateType A0b;
        public static final TemplateType A0c;
        public static final TemplateType A0d;
        public static final TemplateType A0e;
        public static final TemplateType A0f;
        public static final TemplateType A0g;
        public static final TemplateType A0h;
        public static final TemplateType A0i;
        public static final TemplateType A0j;
        public static final TemplateType A0k;
        public static final TemplateType A0l;
        public static final TemplateType A0m;
        public static final TemplateType A0n;
        public static final TemplateType A0o;
        public static final TemplateType A0p;
        public static final TemplateType A0q;
        public static final TemplateType A0r;
        public static final TemplateType A0s;
        public static final TemplateType A0t;
        public static final TemplateType A0u;
        public static final TemplateType A0v;
        public static final TemplateType A0w;
        public static final TemplateType A0x;
        public static final TemplateType A0y;

        public final class Companion {
            @JsonCreator
            public final TemplateType fromString(String str) {
                try {
                    if (str == null) {
                        return TemplateType.A0w;
                    }
                    String upperCase = str.toUpperCase(Locale.ROOT);
                    C24750yX.A0C(upperCase);
                    return TemplateType.valueOf(upperCase);
                } catch (IllegalArgumentException unused) {
                    return TemplateType.A0w;
                }
            }
        }

        static {
            TemplateType templateType = new TemplateType("ANDROID_FOOTER", 0);
            A03 = templateType;
            TemplateType templateType2 = new TemplateType("ANDROID_WIDE_FOOTER", 1);
            A0E = templateType2;
            TemplateType templateType3 = new TemplateType("FEED_PYMK", 2);
            A0R = templateType3;
            TemplateType templateType4 = new TemplateType("INTERSTITIAL_1_BUTTON_X", 3);
            A0U = templateType4;
            TemplateType templateType5 = new TemplateType("INTERSTITIAL_2_BUTTON", 4);
            A0V = templateType5;
            TemplateType templateType6 = new TemplateType("ANDROID_MESSAGES_INTERSTITIAL_2_BUTTON", 5);
            A04 = templateType6;
            TemplateType templateType7 = new TemplateType("CARD", 6);
            A0H = templateType7;
            TemplateType templateType8 = new TemplateType("CARD_WITH_HEADER", 7);
            A0I = templateType8;
            TemplateType templateType9 = new TemplateType("FIG_DIALOG", 8);
            A0S = templateType9;
            TemplateType templateType10 = new TemplateType("MESSAGING_IN_BLUE_THREAD_LIST_HEADER_BANNER", 9);
            A0Z = templateType10;
            TemplateType templateType11 = new TemplateType("MESSAGING_IN_BLUE_THREAD_VIEW_HEADER_BANNER", 10);
            A0a = templateType11;
            TemplateType templateType12 = new TemplateType("MESSAGING_IN_BLUE_FULLSCREEN_CENTER_ALIGN_IMAGE_INTERSTITIAL", 11);
            A0X = templateType12;
            TemplateType templateType13 = new TemplateType("MESSAGING_IN_BLUE_FULLSCREEN_INTERSTITIAL", 12);
            A0Y = templateType13;
            TemplateType templateType14 = new TemplateType("MESSENGER_CARD", 13);
            A0d = templateType14;
            TemplateType templateType15 = new TemplateType("MESSENGER_CARD_NO_BADGE", 14);
            A0e = templateType15;
            TemplateType templateType16 = new TemplateType("SEARCH_NULL_STATE_MEGAPHONE", 15);
            A0q = templateType16;
            TemplateType templateType17 = new TemplateType("SEARCH_BAR_TOOLTIP", 16);
            A0p = templateType17;
            TemplateType templateType18 = new TemplateType("FACEBOOK_TOOLTIP", 17);
            A0P = templateType18;
            TemplateType templateType19 = new TemplateType("FACEBOOK_BOTTOM_SHEET_BLOKS", 18);
            A0N = templateType19;
            TemplateType templateType20 = new TemplateType("MESSENGER_NEUE_NUX_INTERSTITIAL", 19);
            A0i = templateType20;
            TemplateType templateType21 = new TemplateType("MESSENGER_CHAT_ENTITY_STANDARD", 20);
            A0f = templateType21;
            TemplateType templateType22 = new TemplateType("MESSENGER_LIGHTSPEED_THREAD_VIEW_HEADER_FEEDBACK_BANNER", 21);
            A0g = templateType22;
            TemplateType templateType23 = new TemplateType("MESSENGER_ANDROID_THREAD_LIST_BANNER_WITHOUT_COLOR_EMPHASIS_TEMPLATE", 22);
            A0b = templateType23;
            TemplateType templateType24 = new TemplateType("ANDROID_MESSENGER_INTERSTITIAL_MDS", 23);
            A06 = templateType24;
            TemplateType templateType25 = new TemplateType("ANDROID_MESSENGER_INTERSTITIAL_BULLET_LIST", 24);
            A05 = templateType25;
            TemplateType templateType26 = new TemplateType("ANDROID_MESSENGER_THREAD_LIST_HEADER_BANNER", 25);
            A08 = templateType26;
            TemplateType templateType27 = new TemplateType("ANDROID_MESSENGER_THREAD_LIST_HEADER_BUTTONLESS_BANNER", 26);
            A09 = templateType27;
            TemplateType templateType28 = new TemplateType("ANDROID_MESSENGER_THREAD_VIEW_HEADER_BANNER", 27);
            A0C = templateType28;
            TemplateType templateType29 = new TemplateType("ANDROID_MESSENGER_THREAD_VIEW_HEADER_BUTTONLESS_BANNER", 28);
            A0D = templateType29;
            TemplateType templateType30 = new TemplateType("ANDROID_MESSENGER_THREAD_VIEW_COMPOSER_BANNER", 29);
            A0A = templateType30;
            TemplateType templateType31 = new TemplateType("ANDROID_MESSENGER_THREAD_VIEW_COMPOSER_BUTTONLESS_BANNER", 30);
            A0B = templateType31;
            TemplateType templateType32 = new TemplateType("ANDROID_MESSENGER_RTC_PEEK_PROMOTION", 31);
            A07 = templateType32;
            TemplateType templateType33 = new TemplateType("MESSAGES_EMBEDDED_INTERSTITIAL", 32);
            A0W = templateType33;
            TemplateType templateType34 = new TemplateType("BRANDED_MEGAPHONE", 33);
            A0G = templateType34;
            TemplateType templateType35 = new TemplateType("SURVEY_MEGAPHONE", 34);
            A0t = templateType35;
            TemplateType templateType36 = new TemplateType("BLAST_MEGAPHONE", 35);
            A0F = templateType36;
            TemplateType templateType37 = new TemplateType("CUSTOM_RENDERED", 36);
            A0L = templateType37;
            TemplateType templateType38 = new TemplateType("PROFILE_TIMELINE", 37);
            A0o = templateType38;
            TemplateType templateType39 = new TemplateType("COMPOSER_TOOLTIP", 38);
            A0K = templateType39;
            TemplateType templateType40 = new TemplateType("TAB_PROMOTION", 39);
            A0u = templateType40;
            TemplateType templateType41 = new TemplateType("TAB_PROMOTION_SINGLE_ENTITY", 40);
            A0v = templateType41;
            TemplateType templateType42 = new TemplateType("STATIC_TAB_PROMOTION", 41);
            A0s = templateType42;
            TemplateType templateType43 = new TemplateType("SIMPLE_TAB_PROMOTION", 42);
            A0r = templateType43;
            TemplateType templateType44 = new TemplateType("EMBEDDED_SURVEY_MEGAPHONE", 43);
            A0M = templateType44;
            TemplateType templateType45 = new TemplateType("WORDMARK", 44);
            A0x = templateType45;
            TemplateType templateType46 = new TemplateType("WORKPLACE_TOOLTIP", 45);
            A0y = templateType46;
            TemplateType templateType47 = new TemplateType("MESSENGER_ME_SETTINGS_BANNER", 46);
            A0h = templateType47;
            TemplateType templateType48 = new TemplateType("MESSENGER_SUB_SETTINGS_BANNER", 47);
            A0j = templateType48;
            TemplateType templateType49 = new TemplateType("COMMUNITY_NATIVE_BOTTOM_SHEET", 48);
            A0J = templateType49;
            TemplateType templateType50 = new TemplateType("MESSENGER_BOTTOM_SHEET_BULLET_LIST_BLOKS", 49);
            A0c = templateType50;
            TemplateType templateType51 = new TemplateType("FACEBOOK_CONTEXTUAL_MESSAGE", 50);
            A0O = templateType51;
            TemplateType templateType52 = new TemplateType("GROUP_MALL_ENTITY_MENU_AUTO_OPEN", 51);
            A0T = templateType52;
            TemplateType templateType53 = new TemplateType("NEW_ACCOUNT_BLOKS_ROOT_ACTION", 52);
            A0k = templateType53;
            TemplateType templateType54 = new TemplateType("PRELOADS_DISCLAIMER", 53);
            A0m = templateType54;
            TemplateType templateType55 = new TemplateType("PRELOADS_UPDATE_OWNERSHIP_TEMPLATE", 54);
            A0n = templateType55;
            TemplateType templateType56 = new TemplateType("NOTIFICATION_PERMISSION_PROMPT", 55);
            A0l = templateType56;
            TemplateType templateType57 = new TemplateType("FB_META_AI_INTERSTITIAL_NATIVE_CUSTOM", 56);
            A0Q = templateType57;
            TemplateType templateType58 = new TemplateType(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 57);
            A0w = templateType58;
            TemplateType[] templateTypeArr = new TemplateType[58];
            System.arraycopy(new TemplateType[]{templateType, templateType2, templateType3, templateType4, templateType5, templateType6, templateType7, templateType8, templateType9, templateType10, templateType11, templateType12, templateType13, templateType14, templateType15, templateType16, templateType17, templateType18, templateType19, templateType20, templateType21, templateType22, templateType23, templateType24, templateType25, templateType26, templateType27}, 0, templateTypeArr, 0, 27);
            System.arraycopy(new TemplateType[]{templateType28, templateType29, templateType30, templateType31, templateType32, templateType33, templateType34, templateType35, templateType36, templateType37, templateType38, templateType39, templateType40, templateType41, templateType42, templateType43, templateType44, templateType45, templateType46, templateType47, templateType48, templateType49, templateType50, templateType51, templateType52, templateType53, templateType54}, 0, templateTypeArr, 27, 27);
            System.arraycopy(new TemplateType[]{templateType55, templateType56, templateType57, templateType58}, 0, templateTypeArr, 54, 4);
            A02 = templateTypeArr;
            A01 = AbstractC269016z.A00(templateTypeArr);
            A00 = new Companion();
        }

        public TemplateType(String str, int i) {
            super(str, i);
        }

        @JsonCreator
        public static final TemplateType fromString(String str) {
            return A00.fromString(str);
        }

        public static TemplateType valueOf(String str) {
            return (TemplateType) Enum.valueOf(TemplateType.class, str);
        }

        public static TemplateType[] values() {
            return (TemplateType[]) A02.clone();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QuickPromotionDefinition(InterfaceC165287ng interfaceC165287ng) {
        ImmutableList immutableListM410of;
        BooleanFilter booleanFilter;
        SocialContext socialContext;
        ImmutableMap<String, String> immutableMapA05;
        ImmutableList immutableListM410of2;
        String strA0n;
        String strA0n2;
        ImmutableList immutableListM410of3 = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of3);
        this.A02 = immutableListM410of3;
        RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
        C24750yX.A0C(regularImmutableSet);
        this.A01 = regularImmutableSet;
        C58462jc c58462jcB28 = interfaceC165287ng.B28();
        if (c58462jcB28 != null) {
            ImmutableList immutableListA0c = c58462jcB28.A0c(598509220, C58462jc.class, -206750890);
            if (!immutableListA0c.isEmpty()) {
                C58462jc c58462jc = (C58462jc) immutableListA0c.get(0);
                this.A00 = interfaceC165287ng;
                String strA0t = c58462jcB28.A0t(1962741303);
                this._promotionId = strA0t == null ? "" : strA0t;
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG it = c58462jcB28.A0Z(1503093179).iterator();
                C24750yX.A0C(it);
                while (it.hasNext()) {
                    InterstitialTrigger interstitialTriggerA00 = InterstitialTrigger.A03.A00((String) it.next());
                    if (interstitialTriggerA00 != null) {
                        builder.add((Object) interstitialTriggerA00);
                    }
                }
                this.triggers = builder.build();
                this.testCreatives = ImmutableList.m410of();
                ImmutableList immutableListA1K = c58462jcB28.A1K(314070383, 1794920587);
                if (immutableListA1K == null || immutableListA1K.isEmpty()) {
                    immutableListM410of = ImmutableList.m410of();
                } else {
                    C1C4 c1c4A0x = AbstractC93734aB.A0x();
                    C4GG c4ggA0e = C18N.A0e(immutableListA1K);
                    while (c4ggA0e.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                        EnumC32480FLy enumC32480FLy = (EnumC32480FLy) ht4A0V.A0h(EnumC32480FLy.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 3357091);
                        if (enumC32480FLy != null) {
                            c1c4A0x.add(new Animation(ht4A0V.A0t(1415533672), enumC32480FLy.name(), ht4A0V.A0t(1315628960), ht4A0V.A0l(), ht4A0V.A0m()));
                        }
                    }
                    immutableListM410of = c1c4A0x.build();
                }
                C24750yX.A0C(immutableListM410of);
                this.animations = immutableListM410of;
                this.filters = Companion.A04(c58462jcB28.A1K(1005332803, 624579355));
                C119165jJ c119165jJ = (C119165jJ) c58462jcB28.A0L(-1955699443, C119165jJ.class, -27003788);
                if (c119165jJ == null) {
                    booleanFilter = null;
                } else {
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    C4GG it2 = c119165jJ.A0c(853680356, C119165jJ.class, 2016208923).iterator();
                    C24750yX.A0C(it2);
                    while (it2.hasNext()) {
                        C119165jJ c119165jJ2 = (C119165jJ) it2.next();
                        ImmutableList.Builder builder3 = ImmutableList.builder();
                        C4GG it3 = c119165jJ2.A0c(853680356, C119165jJ.class, -847320442).iterator();
                        C24750yX.A0C(it3);
                        while (it3.hasNext()) {
                            C119165jJ c119165jJ3 = (C119165jJ) it3.next();
                            ImmutableList.Builder builder4 = ImmutableList.builder();
                            C4GG c4ggA0e2 = C18N.A0e(c119165jJ3.A0c(853680356, C119165jJ.class, -1205893646));
                            while (c4ggA0e2.hasNext()) {
                                C119165jJ c119165jJ4 = (C119165jJ) c4ggA0e2.next();
                                C24750yX.A0F(c119165jJ4);
                                builder4.add((Object) Companion.A01(c119165jJ4, C18N.A0c()));
                            }
                            builder3.add((Object) Companion.A01(c119165jJ3, C1C4.A01(builder4)));
                        }
                        ImmutableList immutableListBuild = builder3.build();
                        C24750yX.A0C(immutableListBuild);
                        builder2.add((Object) Companion.A01(c119165jJ2, immutableListBuild));
                    }
                    ImmutableList immutableListBuild2 = builder2.build();
                    C24750yX.A0C(immutableListBuild2);
                    booleanFilter = new BooleanFilter(Companion.A01(c119165jJ, immutableListBuild2));
                }
                this.booleanFilter = booleanFilter;
                HT4 ht4 = (HT4) c58462jc.A0L(110371416, C58462jc.class, 1834883869);
                this.title = ht4 != null ? ht4.A0t(3556653) : null;
                HT4 ht42 = (HT4) c58462jc.A0L(951530617, C58462jc.class, 1834883869);
                this.content = ht42 != null ? ht42.A0t(3556653) : null;
                this.imageParams = Companion.A02((C58462jc) c58462jc.A0L(-2045801427, C58462jc.class, -721334811));
                this.primaryAction = Companion.A00((C58462jc) c58462jc.A0L(-1862727917, C58462jc.class, 265857151));
                this.secondaryAction = Companion.A00((C58462jc) c58462jc.A0L(-5095583, C58462jc.class, 265857151));
                this.dismissAction = Companion.A00((C58462jc) c58462jc.A0L(-1406027381, C58462jc.class, 265857151));
                ImmutableList immutableListA0c2 = c58462jc.A0c(-195031284, C58462jc.class, -440127646);
                C24750yX.A0C(immutableListA0c2);
                HT4 ht43 = (HT4) c58462jc.A0L(-823445795, C58462jc.class, 1834883869);
                if (ht43 == null && immutableListA0c2.isEmpty()) {
                    socialContext = null;
                } else {
                    ImmutableList.Builder builder5 = ImmutableList.builder();
                    C4GG c4ggA0e3 = C18N.A0e(immutableListA0c2);
                    while (c4ggA0e3.hasNext()) {
                        String strA0m = AbstractC93734aB.A0V(c4ggA0e3).A0m();
                        if (strA0m != null) {
                            builder5.add((Object) strA0m);
                        }
                    }
                    socialContext = new SocialContext(C1C4.A01(builder5), ht43 != null ? ht43.A0k() : null);
                }
                this.socialContext = socialContext;
                HT4 ht44 = (HT4) c58462jc.A0L(-1268861541, C58462jc.class, 1834883869);
                this.footer = ht44 != null ? ht44.A0t(3556653) : null;
                this.brandingImageParams = Companion.A02((C58462jc) c58462jc.A0L(1645244183, C58462jc.class, -721334811));
                this.animatedImageParams = null;
                C58462jc c58462jc2 = (C58462jc) c58462jcB28.A0L(-1321546630, C58462jc.class, 1636812173);
                if (c58462jc2 != null) {
                    this.template = TemplateType.A00.fromString(c58462jc2.A0t(3373707));
                    immutableMapA05 = Companion.A05(c58462jc2.A1K(458736106, 1410044615));
                } else {
                    this.template = TemplateType.A0w;
                    immutableMapA05 = RegularImmutableMap.A03;
                }
                this.templateParameters = immutableMapA05;
                TreeJNI treeJNI = (TreeJNI) interfaceC165287ng;
                this.priority = treeJNI.getIntValue(-1165461084);
                this.maxImpressions = c58462jcB28.getIntValue(1588509999);
                this.viewerImpressions = -1;
                C1F6 c1f6 = new C1F6();
                if (c58462jcB28.getBooleanValue(-1018369246)) {
                    c1f6.A08(Attribute.A04);
                }
                if (c58462jcB28.getBooleanValue(568171610)) {
                    c1f6.A08(Attribute.A03);
                }
                this.A01 = c1f6.build();
                C119185jb c119185jbBJh = interfaceC165287ng.BJh();
                if (c119185jbBJh == null) {
                    throw AnonymousClass001.A0R("Cannot create QuickPromotionDefinition from FbQuickPromotionEdge without valid TimeRange");
                }
                this.startTime = c119185jbBJh.getTimeValue(109757538);
                this.endTime = c119185jbBJh.getTimeValue(100571);
                this.clientTtlSeconds = treeJNI.getIntValue(-1210777416);
                this.instanceLogData = RegularImmutableMap.A03;
                this.A03 = c58462jcB28.A0t(-895082358);
                this.isExposureHoldout = treeJNI.getBooleanValue(-1702889446);
                this.logEligibilityWaterfall = treeJNI.getBooleanValue(-809327579);
                this.customRenderType = CustomRenderType.A00.fromString(c58462jcB28.A0t(1567100136));
                this.customRenderParams = Companion.A05(c58462jcB28.A1K(-1686912076, 1410044615));
                this.A04 = c58462jcB28.getBooleanValue(-2121565300);
                ImmutableList immutableListA1K2 = c58462jc.A1K(-1355819589, 310645045);
                if (immutableListA1K2 == null || immutableListA1K2.isEmpty()) {
                    immutableListM410of2 = ImmutableList.m410of();
                } else {
                    C1C4 c1c4Builder = ImmutableList.builder();
                    C4GG c4ggA0e4 = C18N.A0e(immutableListA1K2);
                    while (c4ggA0e4.hasNext()) {
                        HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0e4);
                        HT4 ht4A0J = C18N.A0J(ht4A0V2, C58462jc.class, 3226745, -721334811);
                        ImageParameters imageParameters = null;
                        ImageParameters imageParameters2 = (ht4A0J == null || (strA0n2 = ht4A0J.A0n()) == null) ? null : new ImageParameters(strA0n2, (float) ht4A0J.getDoubleValue(109250890), ht4A0J.getIntValue(113126854), ht4A0J.getIntValue(-1221029593));
                        HT4 ht4A0J2 = C18N.A0J(ht4A0V2, C58462jc.class, -1852424286, -721334811);
                        if (ht4A0J2 != null && (strA0n = ht4A0J2.A0n()) != null) {
                            imageParameters = new ImageParameters(strA0n, (float) ht4A0J2.getDoubleValue(109250890), ht4A0J2.getIntValue(113126854), ht4A0J2.getIntValue(-1221029593));
                        }
                        c1c4Builder.add(new BulletListItem(imageParameters2, imageParameters, ht4A0V2.A0q(), ht4A0V2.A0i()));
                    }
                    immutableListM410of2 = c1c4Builder.build();
                }
                C24750yX.A0C(immutableListM410of2);
                this.bulletList = immutableListM410of2;
                this.clientSideDryRun = c58462jcB28.getBooleanValue(1949701891);
                return;
            }
        }
        throw AnonymousClass001.A0R("Cannot create QuickPromotionDefinition from FbQuickPromotionEdge if FbQuickPromotionEdge#getNode is null or FbQuickPromotionEdge#getCreatives is empty");
    }

    public final LF7 A00() {
        C58462jc c58462jcB28;
        ImmutableList immutableListA0c;
        HT4 ht4;
        HT4 ht42;
        InterfaceC165287ng interfaceC165287ng = this.A00;
        if (interfaceC165287ng == null || (c58462jcB28 = interfaceC165287ng.B28()) == null || (immutableListA0c = c58462jcB28.A0c(598509220, C58462jc.class, -206750890)) == null || (ht4 = (HT4) AbstractC12100Xa.A0V(immutableListA0c)) == null || (ht42 = (HT4) ht4.A0L(1580117264, C58462jc.class, 1663420787)) == null) {
            return null;
        }
        return (LF7) ht42.A0K(-2040325063, LF7.class, 523235254);
    }

    public final C58462jc A01() {
        C58462jc c58462jcB28;
        InterfaceC165287ng interfaceC165287ng = this.A00;
        if (interfaceC165287ng == null || (c58462jcB28 = interfaceC165287ng.B28()) == null) {
            return null;
        }
        return (C58462jc) c58462jcB28.A0L(25730583, C58462jc.class, 1566206988);
    }

    public final C58462jc A02() {
        C58462jc c58462jcB28;
        InterfaceC165287ng interfaceC165287ng = this.A00;
        if (interfaceC165287ng == null || (c58462jcB28 = interfaceC165287ng.B28()) == null) {
            return null;
        }
        return C18N.A0K(c58462jcB28, 277050589, 69930617);
    }

    public final C58462jc A03() {
        C58462jc c58462jcB28;
        ImmutableList immutableListA0c;
        HT4 ht4;
        InterfaceC165287ng interfaceC165287ng = this.A00;
        if (interfaceC165287ng == null || (c58462jcB28 = interfaceC165287ng.B28()) == null || (immutableListA0c = c58462jcB28.A0c(598509220, C58462jc.class, -206750890)) == null || (ht4 = (HT4) AbstractC12100Xa.A0V(immutableListA0c)) == null) {
            return null;
        }
        return (C58462jc) ht4.A0L(-577008838, C58462jc.class, -988564847);
    }

    public final C124755u4 A04() {
        C58462jc c58462jcB28;
        InterfaceC165287ng interfaceC165287ng = this.A00;
        if (interfaceC165287ng == null || (c58462jcB28 = interfaceC165287ng.B28()) == null) {
            return null;
        }
        return (C124755u4) c58462jcB28.A0L(-801074910, C124755u4.class, 369377121);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NeverInline
    public final Creative A05() {
        E e = A06().get(0);
        C24750yX.A0C(e);
        return (Creative) e;
    }

    public final ImmutableList A06() {
        if (!this.testCreatives.isEmpty()) {
            return this.testCreatives;
        }
        if (this.A02.isEmpty()) {
            String str = this.title;
            String str2 = this.content;
            ImageParameters imageParameters = this.imageParams;
            ImageParameters imageParameters2 = this.animatedImageParams;
            Action action = this.primaryAction;
            Action action2 = this.secondaryAction;
            Action action3 = this.dismissAction;
            SocialContext socialContext = this.socialContext;
            String str3 = this.footer;
            this.A02 = ImmutableList.m411of((Object) new Creative(action, action2, action3, imageParameters, imageParameters2, this.brandingImageParams, socialContext, this.template, this.templateParameters, str, str2, str3));
        }
        return this.A02;
    }

    public final boolean A07() {
        C58462jc c58462jcB28;
        HT4 ht4;
        InterfaceC165287ng interfaceC165287ng = this.A00;
        return C24750yX.areEqual((interfaceC165287ng == null || (c58462jcB28 = interfaceC165287ng.B28()) == null || (ht4 = (HT4) c58462jcB28.A0L(277050589, C58462jc.class, 69930617)) == null) ? null : ht4.A0t(1021171530), "true");
    }

    public final boolean A08() {
        C124755u4 c124755u4A04 = A04();
        if (c124755u4A04 == null) {
            return false;
        }
        ImmutableList immutableListB1Z = c124755u4A04.B1Z();
        C24750yX.A0C(immutableListB1Z);
        return !immutableListB1Z.isEmpty();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @JsonProperty("attributes")
    public final ImmutableList<Attribute> getAttributesList() {
        ImmutableList<Attribute> immutableListAsList = this.A01.asList();
        C24750yX.A0C(immutableListAsList);
        return immutableListAsList;
    }

    @JsonProperty("attributes")
    public final void readAttributes(List<Attribute> list) {
        this.A01 = C27C.A01(list);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this._promotionId);
        parcel.writeList(this.triggers);
        parcel.writeTypedList(this.testCreatives);
        parcel.writeTypedList(this.animations);
        parcel.writeTypedList(this.filters);
        parcel.writeParcelable(this.booleanFilter, i);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeParcelable(this.imageParams, i);
        parcel.writeParcelable(this.animatedImageParams, i);
        parcel.writeParcelable(this.primaryAction, i);
        parcel.writeParcelable(this.secondaryAction, i);
        parcel.writeParcelable(this.dismissAction, i);
        parcel.writeParcelable(this.socialContext, i);
        parcel.writeString(this.footer);
        C18N.A1D(parcel, this.template);
        parcel.writeMap(this.templateParameters);
        parcel.writeLong(this.priority);
        parcel.writeInt(this.maxImpressions);
        parcel.writeInt(this.viewerImpressions);
        parcel.writeList(this.A01.asList());
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeLong(this.clientTtlSeconds);
        parcel.writeMap(this.instanceLogData);
        parcel.writeString(this.A03);
        parcel.writeByte(this.isExposureHoldout ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.logEligibilityWaterfall ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.brandingImageParams, i);
        C18N.A1D(parcel, this.customRenderType);
        parcel.writeMap(this.customRenderParams);
        parcel.writeByte(this.A04 ? (byte) 1 : (byte) 0);
        NQ3.A09(parcel, this.A00);
        parcel.writeTypedList(this.bulletList);
        parcel.writeByte(this.clientSideDryRun ? (byte) 1 : (byte) 0);
    }

    @AutoGenJsonDeserializer
    @AutoGenJsonSerializer
    @JsonDeserialize(using = QuickPromotionDefinition_ActionDeserializer.class)
    public final class Action implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C186178pZ(79);

        @JsonProperty("dismiss_promotion")
        public final boolean dismissPromotion;

        @JsonProperty("limit")
        public final int limit;

        @JsonProperty("style")
        public final Style style;

        @JsonProperty("title")
        public final String title;

        @JsonProperty("url")
        public final String url;

        @AutoGenJsonDeserializer
        @JsonDeserialize(using = QuickPromotionDefinition_Action_StyleDeserializer.class)
        public final class Style extends Enum {
            public static final Companion A00;
            public static final /* synthetic */ EnumEntries A01;
            public static final /* synthetic */ Style[] A02;
            public static final Style A03;
            public static final Style A04;
            public static final Style A05;

            public final class Companion {
                @JsonCreator
                public final Style fromString(String str) {
                    try {
                        return str == null ? Style.A05 : Style.valueOf(AbstractC93754aD.A0t(str));
                    } catch (IllegalArgumentException unused) {
                        return Style.A05;
                    }
                }
            }

            static {
                Style style = new Style("PROMINENT", 0);
                A04 = style;
                Style style2 = new Style("DEFAULT", 1);
                A03 = style2;
                Style style3 = new Style(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 2);
                A05 = style3;
                Style[] styleArr = {style, style2, style3};
                A02 = styleArr;
                A01 = AbstractC269016z.A00(styleArr);
                A00 = new Companion();
            }

            public Style(String str, int i) {
                super(str, i);
            }

            @JsonCreator
            public static final Style fromString(String str) {
                return A00.fromString(str);
            }

            public static Style valueOf(String str) {
                return (Style) Enum.valueOf(Style.class, str);
            }

            public static Style[] values() {
                return (Style[]) A02.clone();
            }
        }

        public Action(Parcel parcel) {
            this.style = Style.A00.fromString(parcel.readString());
            String string = parcel.readString();
            if (string == null) {
                throw AnonymousClass001.A0O();
            }
            this.title = string;
            this.url = parcel.readString();
            this.limit = parcel.readInt();
            this.dismissPromotion = C18P.A1S(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            C18N.A1D(parcel, this.style);
            parcel.writeString(this.title);
            parcel.writeString(this.url);
            parcel.writeInt(this.limit);
            parcel.writeInt(this.dismissPromotion ? 1 : 0);
        }

        public Action(Style style, String str, String str2, int i, boolean z) {
            this.style = style;
            this.title = str == null ? "" : str;
            this.url = str2;
            this.limit = i;
            this.dismissPromotion = z;
        }

        public Action() {
            this.style = Style.A05;
            this.title = "";
            this.url = null;
            this.limit = 0;
            this.dismissPromotion = true;
        }
    }

    @AutoGenJsonDeserializer
    @AutoGenJsonSerializer
    /* loaded from: classes9.dex */
    public final class Animation implements Parcelable {
        public static final Parcelable.Creator CREATOR = C44839L7x.A0H(26);

        @JsonProperty("asset_url")
        public String assetUrl;

        /* renamed from: id */
        @JsonProperty("id")
        public String f3814id;

        @JsonProperty("mode")
        public String mode;

        @JsonProperty("name")
        public String name;

        @JsonProperty("set_slug")
        public String setSlug;

        public Animation(String str, String str2, String str3, String str4, String str5) {
            this.setSlug = str;
            this.assetUrl = str3;
            this.mode = str2;
            this.name = str4;
            this.f3814id = str5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.setSlug);
            parcel.writeString(this.assetUrl);
            parcel.writeString(this.mode);
            parcel.writeString(this.name);
            parcel.writeString(this.f3814id);
        }

        public Animation() {
            this.setSlug = null;
            this.assetUrl = null;
            this.mode = null;
            this.name = null;
            this.f3814id = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
    }

    @JsonDeserialize(using = Deserializer.class)
    @JsonSerialize(using = Serializer.class)
    public final class BooleanFilter implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C186178pZ(80);
        public final FilterClause A00;

        public final class Deserializer extends JsonDeserializer {
            @Override // com.fasterxml.jackson.databind.JsonDeserializer
            public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
                C24750yX.A0G(abstractC78133k5, 0);
                if (abstractC78133k5.A19() == EnumC39391nP.A09) {
                    return null;
                }
                AbstractC91914Qt abstractC91914QtA1k = abstractC78133k5.A1k();
                C24750yX.A0K(abstractC91914QtA1k, "null cannot be cast to non-null type com.facebook.common.json.FbObjectMapper");
                Object objA1G = abstractC91914QtA1k.A09().A05(abstractC78133k5.A24()).A1G(FilterClause.class);
                C24750yX.A0C(objA1G);
                return new BooleanFilter((FilterClause) objA1G);
            }
        }

        public final class Serializer extends JsonSerializer {
            @Override // com.fasterxml.jackson.databind.JsonSerializer
            public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
                BooleanFilter booleanFilter = (BooleanFilter) obj;
                C24750yX.A0G(c4mk, 1);
                if (booleanFilter == null) {
                    c4mk.A0k();
                    return;
                }
                AbstractC91914Qt abstractC91914QtA0S = c4mk.A0S();
                C24750yX.A0K(abstractC91914QtA0S, "null cannot be cast to non-null type com.facebook.common.json.FbObjectMapper");
                c4mk.A1A(((C47P) abstractC91914QtA0S).A0T(booleanFilter.A00));
            }
        }

        public BooleanFilter(Parcel parcel) {
            Parcelable parcelableA07 = C18O.A07(parcel, FilterClause.class);
            if (parcelableA07 == null) {
                throw AnonymousClass001.A0O();
            }
            this.A00 = (FilterClause) parcelableA07;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeParcelable(this.A00, i);
        }

        public BooleanFilter(FilterClause filterClause) {
            C24750yX.A0G(filterClause, 1);
            this.A00 = filterClause;
        }
    }

    @AutoGenJsonDeserializer
    @AutoGenJsonSerializer
    @JsonDeserialize(using = QuickPromotionDefinition_BulletListItemDeserializer.class)
    public final class BulletListItem implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C44839L7x(27);

        @JsonProperty("dark_icon")
        public ImageParameters dark_icon;

        @JsonProperty("icon")
        public ImageParameters icon;

        @JsonProperty("subtitle")
        public String subtitle;

        @JsonProperty("title")
        public String title;

        public BulletListItem(ImageParameters imageParameters, ImageParameters imageParameters2, String str, String str2) {
            this.title = str;
            this.subtitle = str2;
            this.icon = imageParameters;
            this.dark_icon = imageParameters2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.title);
            parcel.writeString(this.subtitle);
            parcel.writeParcelable(this.icon, i);
            parcel.writeParcelable(this.dark_icon, i);
        }

        public BulletListItem() {
            this.title = null;
            this.subtitle = null;
            this.icon = null;
            this.dark_icon = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
    }

    @AutoGenJsonDeserializer
    @AutoGenJsonSerializer
    @JsonDeserialize(using = QuickPromotionDefinition_ContextualFilterDeserializer.class)
    public final class ContextualFilter implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C186178pZ(82);

        @JsonProperty("passes_if_not_client_supported")
        public final boolean _passIfNotSupported;

        @JsonProperty("value")
        public final String _value;

        @JsonProperty("extra_data")
        public final Map<String, String> extraData;

        @JsonProperty("type")
        public final Type type;

        @AutoGenJsonDeserializer
        @JsonDeserialize(using = QuickPromotionDefinition_ContextualFilter_TypeDeserializer.class)
        public final class Type extends Enum {
            public static final Companion A00;
            public static final /* synthetic */ EnumEntries A01;
            public static final /* synthetic */ Type[] A02;
            public static final Type A03;
            public static final Type A04;
            public static final Type A05;
            public static final Type A06;
            public static final Type A07;
            public static final Type A08;
            public static final Type A09;
            public static final Type A0A;
            public static final Type A0B;
            public static final Type A0C;
            public static final Type A0D;
            public static final Type A0E;
            public static final Type A0F;
            public static final Type A0G;
            public static final Type A0H;
            public static final Type A0I;
            public static final Type A0J;
            public static final Type A0K;
            public static final Type A0L;
            public static final Type A0M;
            public static final Type A0N;
            public static final Type A0O;
            public static final Type A0P;
            public static final Type A0Q;
            public static final Type A0R;
            public static final Type A0S;
            public static final Type A0T;
            public static final Type A0U;
            public static final Type A0V;
            public static final Type A0W;
            public static final Type A0X;
            public static final Type A0Y;
            public static final Type A0Z;
            public static final Type A0a;
            public static final Type A0b;
            public static final Type A0c;
            public static final Type A0d;
            public static final Type A0e;
            public static final Type A0f;
            public static final Type A0g;
            public static final Type A0h;
            public static final Type A0i;
            public static final Type A0j;
            public static final Type A0k;
            public static final Type A0l;
            public static final Type A0m;
            public static final Type A0n;
            public static final Type A0o;
            public static final Type A0p;
            public static final Type A0q;
            public static final Type A0r;
            public static final Type A0s;
            public static final Type A0t;
            public static final Type A0u;
            public static final Type A0v;
            public static final Type A0w;
            public static final Type A0x;
            public static final Type A0y;
            public static final Type A0z;
            public static final Type A10;
            public static final Type A11;
            public static final Type A12;
            public static final Type A13;
            public static final Type A14;
            public static final Type A15;
            public static final Type A16;
            public static final Type A17;
            public static final Type A18;
            public static final Type A19;
            public static final Type A1A;
            public static final Type A1B;
            public static final Type A1C;
            public static final Type A1D;
            public static final Type A1E;
            public static final Type A1F;
            public static final Type A1G;
            public static final Type A1H;
            public static final Type A1I;
            public static final Type A1J;
            public static final Type A1K;
            public static final Type A1L;
            public static final Type A1M;
            public static final Type A1N;
            public static final Type A1O;
            public static final Type A1P;
            public static final Type A1Q;
            public static final Type A1R;
            public static final Type A1S;
            public static final Type A1T;
            public static final Type A1U;
            public static final Type A1V;
            public static final Type A1W;
            public static final Type A1X;
            public static final Type A1Y;
            public static final Type A1Z;
            public static final Type A1a;
            public static final Type A1b;
            public static final Type A1c;
            public static final Type A1d;
            public static final Type A1e;
            public static final Type A1f;
            public static final Type A1g;
            public static final Type A1h;
            public static final Type A1i;
            public static final Type A1j;
            public static final Type A1k;
            public static final Type A1l;
            public static final Type A1m;
            public static final Type A1n;
            public static final Type A1o;
            public static final Type A1p;
            public static final Type A1q;
            public static final Type A1r;
            public static final Type A1s;
            public static final Type A1t;
            public static final Type A1u;
            public static final Type A1v;
            public static final Type A1w;
            public static final Type A1x;
            public static final Type A1y;
            public static final Type A1z;
            public static final Type A20;
            public static final Type A21;
            public static final Type A22;
            public static final Type A23;
            public static final Type A24;
            public static final Type A25;
            public static final Type A26;
            public static final Type A27;
            public static final Type A28;
            public static final Type A29;
            public static final Type A2A;
            public static final Type A2B;
            public static final Type A2C;
            public static final Type A2D;
            public static final Type A2E;
            public static final Type A2F;
            public static final Type A2G;
            public static final Type A2H;
            public static final Type A2I;
            public static final Type A2J;
            public static final Type A2K;
            public static final Type A2L;
            public static final Type A2M;
            public static final Type A2N;
            public static final Type A2O;
            public static final Type A2P;
            public static final Type A2Q;
            public static final Type A2R;
            public static final Type A2S;
            public static final Type A2T;
            public static final Type A2U;
            public static final Type A2V;
            public static final Type A2W;
            public static final Type A2X;
            public static final Type A2Y;
            public static final Type A2Z;
            public static final Type A2a;
            public static final Type A2b;
            public static final Type A2c;
            public static final Type A2d;
            public static final Type A2e;
            public static final Type A2f;
            public static final Type A2g;
            public static final Type A2h;
            public static final Type A2i;
            public static final Type A2j;
            public static final Type A2k;
            public static final Type A2l;
            public static final Type A2m;
            public static final Type A2n;
            public static final Type A2o;
            public static final Type A2p;
            public static final Type A2q;
            public static final Type A2r;
            public static final Type A2s;
            public static final Type A2t;
            public static final Type A2u;
            public static final Type A2v;
            public static final Type A2w;
            public static final Type A2x;
            public static final Type A2y;
            public static final Type A2z;
            public static final Type A30;
            public static final Type A31;
            public static final Type A32;
            public static final Type A33;
            public static final Type A34;
            public static final Type A35;
            public static final Type A36;
            public static final Type A37;
            public static final Type A38;
            public static final Type A39;
            public static final Type A3A;
            public static final Type A3B;
            public static final Type A3C;
            public static final Type A3D;
            public static final Type A3E;
            public static final Type A3F;
            public static final Type A3G;
            public static final Type A3H;
            public static final Type A3I;
            public static final Type A3J;
            public static final Type A3K;
            public static final Type A3L;
            public static final Type A3M;
            public static final Type A3N;
            public static final Type A3O;
            public static final Type A3P;
            public static final Type A3Q;
            public static final Type A3R;
            public static final Type A3S;
            public static final Type A3T;
            public static final Type A3U;
            public static final Type A3V;
            public static final Type A3W;
            public static final Type A3X;
            public static final Type A3Y;
            public static final Type A3Z;
            public static final Type A3a;
            public static final Type A3b;
            public static final Type A3c;
            public static final Type A3d;
            public static final Type A3e;
            public static final Type A3f;
            public static final Type A3g;
            public static final Type A3h;
            public static final Type A3i;
            public static final Type A3j;
            public static final Type A3k;
            public static final Type A3l;
            public static final Type A3m;
            public static final Type A3n;
            public static final Type A3o;
            public static final Type A3p;
            public static final Type A3q;

            public final class Companion {
                @JsonCreator
                public final Type fromString(String str) {
                    try {
                        if (str == null) {
                            return Type.A3i;
                        }
                        String upperCase = str.toUpperCase(Locale.ROOT);
                        C24750yX.A0C(upperCase);
                        return Type.valueOf(upperCase);
                    } catch (IllegalArgumentException unused) {
                        return Type.A3i;
                    }
                }
            }

            static {
                Type type = new Type("ANIMATIONS_DOWNLOADED", 0);
                A0G = type;
                Type type2 = new Type("WIFI_CONNECTED", 1);
                A3p = type2;
                Type type3 = new Type("NETWORK_CONNECTIVITY", 2);
                A2z = type3;
                Type type4 = new Type("MOBILE_NETWORK_AVAILABLE", 3);
                A2x = type4;
                Type type5 = new Type("ANDROID_PERMISSIONS_ANY_DISABLED", 4);
                A0F = type5;
                Type type6 = new Type("AVAILABLE_APP_STORAGE_KB", 5);
                A0P = type6;
                Type type7 = new Type("MAX_AVAILABLE_APP_STORAGE_KB", 6);
                A1e = type7;
                Type type8 = new Type("FACEBOOK_MESSENGER_INSTALLED", 7);
                A0p = type8;
                Type type9 = new Type("FB_RMS_HAS_CAMERA_ROLL_PERMISSION", 8);
                A11 = type9;
                Type type10 = new Type("TIME_OF_DAY_BEFORE", 9);
                A3g = type10;
                Type type11 = new Type("TIME_OF_DAY_AFTER", 10);
                A3f = type11;
                Type type12 = new Type("APP_MIN_VERSION", 11);
                A0N = type12;
                Type type13 = new Type("APP_MAX_VERSION", 12);
                A0L = type13;
                Type type14 = new Type("SECONDS_SINCE_LAST_IMPRESSION", 13);
                A3V = type14;
                Type type15 = new Type("GOOGLE_PLAY_AVAILABLE", 14);
                A15 = type15;
                Type type16 = new Type("PREINSTALLED_APP", 15);
                A3H = type16;
                Type type17 = new Type("SECONDS_SINCE_FOREGROUND", 16);
                A3T = type17;
                Type type18 = new Type("GOOGLE_ACCOUNT_AVAILABLE", 17);
                A14 = type18;
                Type type19 = new Type("AGGREGATE_CAP", 18);
                A06 = type19;
                Type type20 = new Type("PREFETCH_ALL_ASSETS", 19);
                A3F = type20;
                Type type21 = new Type("SECONDS_SINCE_MESSAGE_RECEIVED", 20);
                A3W = type21;
                Type type22 = new Type("SECONDS_SINCE_MESSAGE_SENT", 21);
                A3X = type22;
                Type type23 = new Type("APP_INSTALLED", 22);
                A0I = type23;
                Type type24 = new Type("APP_NOT_INSTALLED", 23);
                A0O = type24;
                Type type25 = new Type("APP_MAX_DAYS_INSTALLED", 24);
                A0K = type25;
                Type type26 = new Type("METERED_CONNECTION", 25);
                A2h = type26;
                Type type27 = new Type("SECONDS_SINCE_METERED_CONNECTION_CHANGED_LT", 26);
                A3Y = type27;
                Type type28 = new Type("MIN_MANUAL_NEWSFEED_REFRESHES", 27);
                A2u = type28;
                Type type29 = new Type("REMAINING_BATTERY_LEVEL", 28);
                A3P = type29;
                Type type30 = new Type("OTHER_PROMOTION_EVENT", 29);
                A39 = type30;
                Type type31 = new Type("CI_CONT_SYNC_CONSENT", 30);
                A0b = type31;
                Type type32 = new Type("CI_CONT_SYNC_EVER_CONSENT", 31);
                A0c = type32;
                Type type33 = new Type("CI_CONSENT", 32);
                A0a = type33;
                Type type34 = new Type("CONTACTS_UPLOAD_ENABLED", 33);
                A0f = type34;
                Type type35 = new Type("PYMK_CONTACT_IMPORTER", 34);
                A3O = type35;
                Type type36 = new Type("CONTACT_IMPORTER_SKIPPED", 35);
                A0g = type36;
                Type type37 = new Type("MESSENGER_CHANNEL_LAST_MESSAGE_WAS_N_DAYS_AGO", 36);
                A1q = type37;
                Type type38 = new Type("MESSENGER_CHANNEL_HAS_N_MESSAGES", 37);
                A1p = type38;
                Type type39 = new Type("MESSENGER_CHANNEL_CREATED_IN_LAST_N_DAYS", 38);
                A1o = type39;
                Type type40 = new Type("CCU_SYSTEM_PERMISSION", 39);
                A0Z = type40;
                Type type41 = new Type("LOW_CONFIDENCE_PHONE_NUMBER_CLIENT", 40);
                A1c = type41;
                Type type42 = new Type("LOW_CONFIDENCE_PHONE_NUMBER_MRC_CLIENT", 41);
                A1d = type42;
                Type type43 = new Type("PNU_SMART_TARGETING_CLIENT", 42);
                A3E = type43;
                Type type44 = new Type("SIGNALS_SMART_TARGETING_CLIENT_QP", 43);
                A3c = type44;
                Type type45 = new Type("CLOCK_SKEW", 44);
                A0d = type45;
                Type type46 = new Type("DIRECT_INSTALL_ENABLED", 45);
                A0n = type46;
                Type type47 = new Type("DIALTONE_ACTIVE", 46);
                A0k = type47;
                Type type48 = new Type("WALLFEED_ACTIVATION", 47);
                A3n = type48;
                Type type49 = new Type("DIALTONE_AVAILABLE", 48);
                A0l = type49;
                Type type50 = new Type("UNREAD_MESSAGES", 49);
                A3j = type50;
                Type type51 = new Type("NEW_VERSION_TO_INSTALL", 50);
                A30 = type51;
                Type type52 = new Type("OTHER_PROFILE_RTC_PRESENCE", 51);
                A38 = type52;
                Type type53 = new Type("OTHER_PROFILE_COMMUNICATION_COEFFICIENT", 52);
                A36 = type53;
                Type type54 = new Type("OMNISTORE_KEY_JUST_WRITTEN", 53);
                A35 = type54;
                Type type55 = new Type("OTHER_PROFILE_IS_BIRTHDAY", 54);
                A37 = type55;
                Type type56 = new Type("MESSAGES_SENT_ONE_AFTER_THE_OTHER", 55);
                A1i = type56;
                Type type57 = new Type("SECONDS_SINCE_LAST_DISMISSAL", 56);
                A3U = type57;
                Type type58 = new Type("CANNOT_VIEW_CONTEXT_PROFILE_VIDEO", 57);
                A0R = type58;
                Type type59 = new Type("CANNOT_CREATE_PROFILE_VIDEO", 58);
                A0Q = type59;
                Type type60 = new Type("LOCALE", 59);
                A1T = type60;
                Type type61 = new Type("IS_MISSING_PROFILE_PICTURE", 60);
                A1L = type61;
                Type type62 = new Type("INSTANT_GAME_NOTIFY_ENABLED", 61);
                A1C = type62;
                Type type63 = new Type("LOCATION_SERVICES_ALWAYS", 62);
                A1Z = type63;
                Type type64 = new Type("APP_MIN_LAST_UPDATED", 63);
                A0M = type64;
                Type type65 = new Type("ZERO_BALANCE_TOGGLE", 64);
                A3q = type65;
                Type type66 = new Type("THREAD_TYPE", 65);
                A3e = type66;
                Type type67 = new Type("APP_INSTALLED_BY_GOOGLE_PLAY", 66);
                A0J = type67;
                Type type68 = new Type("MESSENGER_ONLY_HAS_NO_PASSWORD", 67);
                A2B = type68;
                Type type69 = new Type("VIDEO_SOUND_ON_IN_NEWS_FEED_SETTINGS", 68);
                A3m = type69;
                Type type70 = new Type("DIALTONE_SWITCH_MEGAPHONE_CLIENT", 69);
                A0m = type70;
                Type type71 = new Type("CAN_SHOW_INSTAGRAM_CONTACT_IMPORTER", 70);
                A0T = type71;
                Type type72 = new Type("MOMENTS_HAS_CONTACT_PERMISSION", 71);
                A2y = type72;
                Type type73 = new Type("WECHAT_INSTALLED", 72);
                A3o = type73;
                Type type74 = new Type("VIDEO_HOME_OPENED_THIS_SESSION", 73);
                A3l = type74;
                Type type75 = new Type("LOCATION_HISTORY", 74);
                A1Y = type75;
                Type type76 = new Type("LOCATION_SERVICES_DEPRIORITIZED", 75);
                A1a = type76;
                Type type77 = new Type("LOCAL_DEVICE_TIME_AND_DATE_BEFORE", 76);
                A1V = type77;
                Type type78 = new Type("LOCAL_DEVICE_TIME_AND_DATE_AFTER", 77);
                A1U = type78;
                Type type79 = new Type("LOCAL_MESSAGES_EXPIRATION_SHOULD_UPSELL_EB", 78);
                A1W = type79;
                Type type80 = new Type("PHOTOS_PERMISSION_GRANTED", 79);
                A3D = type80;
                Type type81 = new Type("PASSWORD_SAVED", 80);
                A3C = type81;
                Type type82 = new Type("GMAIL_ACQUISITION_PROMOTION", 81);
                A12 = type82;
                Type type83 = new Type("GMAIL_CONFIRMATION_STATUS", 82);
                A13 = type83;
                Type type84 = new Type("FB_BIZ_DEFINITION_MID_CONFIDENCE_FLOW", 83);
                A0u = type84;
                Type type85 = new Type("FB_BIZ_DEFINITION_MID_CONFIDENCE_LIGHTWEIGHT", 84);
                A0v = type85;
                Type type86 = new Type("IS_OTHER_IN_SOCIAL_CONTEXT", 85);
                A1M = type86;
                Type type87 = new Type("CAN_VIEWER_ONLY_ACTIVATED_KID_ACCOUNT_CONNECT_TO_OTHER_USER_ONLY_KID_ACCOUNT", 86);
                A0U = type87;
                Type type88 = new Type("IS_CANONICAL_THREAD_WITH_MK_ACCOUNT", 87);
                A1F = type88;
                Type type89 = new Type("CAP_DISMISSALS_PER_MESSENGER_THREAD", 88);
                A0V = type89;
                Type type90 = new Type("CAP_IMPRESSIONS_PER_MESSENGER_THREAD", 89);
                A0W = type90;
                Type type91 = new Type("CAP_PRIMARY_ACTION_PER_MESSENGER_THREAD", 90);
                A0X = type91;
                Type type92 = new Type("CAP_SECONDARY_ACTION_PER_MESSENGER_THREAD", 91);
                A0Y = type92;
                Type type93 = new Type("JIO_PHONE", 92);
                A1Q = type93;
                Type type94 = new Type("MESSENGER_USER_HAS_TOGGLED_DARK_MODE_SWITCH", 93);
                A2c = type94;
                Type type95 = new Type("PUSH_ENABLED", 94);
                A3N = type95;
                Type type96 = new Type("MIN_UNSEEN_MESSENGER_THREADS", 95);
                A2w = type96;
                Type type97 = new Type("CLOSE_CONNECTION", 96);
                A0e = type97;
                Type type98 = new Type("MESSENGER_COMMUNICATION_SCORE", 97);
                A1x = type98;
                Type type99 = new Type("MESSENGER_HAS_JOINED_HIDDEN_ARMADILLO_GROUP", 98);
                A26 = type99;
                Type type100 = new Type("MESSENGER_THREAD_TYPE", 99);
                A2U = type100;
                Type type101 = new Type("MESSENGER_MAX_GROUP_THREAD_PARTICIPANTS_SIZE", 100);
                A28 = type101;
                Type type102 = new Type("MESSENGER_THREAD_WITH_EMPLOYEE", 101);
                A2X = type102;
                Type type103 = new Type("MESSENGER_THREAD_WITH_SELF", 102);
                A2Y = type103;
                Type type104 = new Type("IS_INTEROP_THREAD", 103);
                A1K = type104;
                Type type105 = new Type("IS_COMMUNITY_MESSAGING_ENBALED", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                A1G = type105;
                Type type106 = new Type("IS_VIEWER_ELIGIBLE_FOR_CREATE_COMMUNITY_CHANNEL_BANNER", 105);
                A1O = type106;
                Type type107 = new Type("MESSENGER_THREAD_IS_COMMUNITY_CHAT", 106);
                A2M = type107;
                Type type108 = new Type("MESSENGER_THREAD_IS_PUBLIC_CHAT", 107);
                A2R = type108;
                Type type109 = new Type("MESSENGER_THREAD_IS_ADMOD_CHAT", MinidumpReader.MODULE_FULL_SIZE);
                A2K = type109;
                Type type110 = new Type("HAS_USER_SEEN_MIB_INBOX", 109);
                A1B = type110;
                Type type111 = new Type("CAN_OTHER_USER_BE_INVITED_TO_MESSENGER_KIDS_IN_THREAD", 110);
                A0S = type111;
                Type type112 = new Type("MCOM_CAN_SELLER_IN_THREAD_GIVE_SELLER_SEEDED_INCENTIVES", 111);
                A1f = type112;
                Type type113 = new Type("MCOM_DOES_BUYER_HAVE_UNPAID_PAYMENT_REQUEST_IN_THREAD", 112);
                A1g = type113;
                Type type114 = new Type("MCOM_IS_SELLER_IN_THREAD_ONBOARDED", 113);
                A1h = type114;
                Type type115 = new Type("IS_USER_IN_MIB_SEGMENT_A", 114);
                A1N = type115;
                Type type116 = new Type("MIN_UNREAD_MESSENGER_THREAD_WITH_MK_PARENT", 115);
                A2v = type116;
                Type type117 = new Type("DAYS_SINCE_INBOUND_MK_INVITE_FROM_OTHER_MESSENGER_USER", 116);
                A0h = type117;
                Type type118 = new Type("INTL_RLX_LANGUAGE_PROMOTION_SWITCH", 117);
                A1D = type118;
                Type type119 = new Type("INTL_RLX_PER_DEVICE_SUGGESTED_SWITCH", 118);
                A1E = type119;
                Type type120 = new Type("HAS_TAB_ON_CLIENT", 119);
                A1A = type120;
                Type type121 = new Type("HAS_OS_NOTIFICATION_SETTINGS_ENABLED_ON_CLIENT", HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                A18 = type121;
                Type type122 = new Type("ANDROID_MESSENGER_HOSTED_IN_CHAT_HEADS", 121);
                A0B = type122;
                Type type123 = new Type("ANDROID_MESSENGER_CHAT_HEADS_ENABLED", 122);
                A0A = type123;
                Type type124 = new Type("ANDROID_MESSENGER_CHAT_HEADS_BYPASS_DND", 123);
                A09 = type124;
                Type type125 = new Type("ANDROID_MESSENGER_THREAD_IS_BIC_ELIGIBLE", 124);
                A0D = type125;
                Type type126 = new Type("ANDROID_MESSENGER_BUBBLES_ENABLED", AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
                A08 = type126;
                Type type127 = new Type("ANDROID_MESSENGER_THREAD_CAPABILITY", 126);
                A0C = type127;
                Type type128 = new Type("MESSENGER_SURFACE_OPENED_WITH_TRIGGER", StringTreeSet.OFFSET_BASE_ENCODING);
                A2G = type128;
                Type type129 = new Type("ANDROID_MESSENGER_APP_LOCK_ELIGIBLE", 128);
                A07 = type129;
                Type type130 = new Type("DO_NOT_DISTURB_MODE", 129);
                A0o = type130;
                Type type131 = new Type("ACTIVE_STATUS_SETTING", 130);
                A04 = type131;
                Type type132 = new Type("IS_VIEWER_THE_POST_AUTHOR", 131);
                A1P = type132;
                Type type133 = new Type("LOCAL_PHONE_ACQUISITION", 132);
                A1X = type133;
                Type type134 = new Type("MESSENGER_THREAD_HAS_RESTRICTED_FEATURES", 133);
                A2J = type134;
                Type type135 = new Type("MESSENGER_THREAD_CONTAINS_E2EE_ONLY_CONTACT", 134);
                A2H = type135;
                Type type136 = new Type("MESSENGER_OPENED_THREAD_FROM_NOTIFICATION_TYPE", 135);
                A2D = type136;
                Type type137 = new Type("MESSENGER_OPENED_THREAD_FROM_NOTIFICATION_TYPE_ANDROID", 136);
                A2E = type137;
                Type type138 = new Type("MESSENGER_CHECK_BOOLEAN_LOCAL_USER_SETTING", 137);
                A1r = type138;
                Type type139 = new Type("GROUP_USER_CAN_TAG_RULES", 138);
                A17 = type139;
                Type type140 = new Type("MESSENGER_DEPRECATING_SMS_READ_ONLY_MODE", 139);
                A1y = type140;
                Type type141 = new Type("MESSENGER_MULTI_ACCOUNT_SMS_SETTING_UPDATE", 140);
                A2A = type141;
                Type type142 = new Type("PASSPOINT_CONFIGURATION_SUPPORTED", 141);
                A3B = type142;
                Type type143 = new Type("MESSENGER_MIN_GROUP_THREAD_PARTICIPANTS_SIZE", 142);
                A29 = type143;
                Type type144 = new Type("MESSENGER_THREAD_VIEWER_IS_PARTICIPANT", 143);
                A2V = type144;
                Type type145 = new Type("MESSENGER_THREAD_IS_IGNORED", 144);
                A2P = type145;
                Type type146 = new Type("MESSENGER_TIME_SINCE_INSTALLED", 145);
                A2a = type146;
                Type type147 = new Type("MESSENGER_ENCRYPTED_BACKUP_DEVICE_ONBOARDED", 146);
                A20 = type147;
                Type type148 = new Type("MESSENGER_ENCRYPTED_BACKUP_HAS_BACKUP", 147);
                A21 = type148;
                Type type149 = new Type("MESSENGER_ENCRYPTED_BACKUP_LOW_SPACE_WARNING", 148);
                A22 = type149;
                Type type150 = new Type("PREFILL_PHONE_ACQUISITION", 149);
                A3G = type150;
                Type type151 = new Type("MESSENGER_TIME_MIN_SINCE_ENCRYPTED_BACKUP_NUX_FINISHED", MapboxConstants.ANIMATION_DURATION_SHORT);
                A2Z = type151;
                Type type152 = new Type("ANDROID_MESSENGER_THREAD_PRIVATE_REPLY_TIPS_ELIGIBLE", 151);
                A0E = type152;
                Type type153 = new Type("ADVANCED_SAFE_BROWSING_SETTING_ENABLED", 152);
                A05 = type153;
                Type type154 = new Type("MESSENGER_ON_DEVICE_NUDITY_CONTROL_ON_BY_DEFAULT", 153);
                A2C = type154;
                Type type155 = new Type("SAME_PROFILE_IN_FB_APP", 154);
                A3R = type155;
                Type type156 = new Type("MIB_BOTH_FB_MSGR_INSTALLED_CHECK", 155);
                A2i = type156;
                Type type157 = new Type("MIB_THREAD_VIEW_ENTRY_POINT", 156);
                A2t = type157;
                Type type158 = new Type("MIB_HAS_OPTED_IN_ENCRYPTED_BACKUP", 157);
                A2n = type158;
                Type type159 = new Type("MIB_HAS_OPTED_OUT_ENCRYPTED_BACKUP", 158);
                A2o = type159;
                Type type160 = new Type("MIB_HAS_SHOWN_EB_ONBOARDING", 159);
                A2p = type160;
                Type type161 = new Type("MIB_NOT_ENTRY_POINT", 160);
                A2r = type161;
                Type type162 = new Type("MIB_SAME_PROFILE_IN_MESSENGER_APP", 161);
                A2s = type162;
                Type type163 = new Type("MIB_CHECK_FRIENDSHIP_STATUS_WITH_ONE_TO_ONE_THREAD_PARTICIPANT", 162);
                A2k = type163;
                Type type164 = new Type("MIB_CHECK_IF_USER_HAS_EXCHANGED_MESSAGES", 163);
                A2l = type164;
                Type type165 = new Type("MIB_CHECK_THREAD_TYPE", 164);
                A2m = type165;
                Type type166 = new Type("MIB_CAN_FRIEND_REQUEST_ONE_ON_ONE_THREAD_PARTICIPANT", 165);
                A2j = type166;
                Type type167 = new Type("MIB_MESSAGING_CONNECTIONS_FRIENDING_QP", 166);
                A2q = type167;
                Type type168 = new Type("MESSENGER_LWI_AD_CREATION", 167);
                A27 = type168;
                Type type169 = new Type("MESSENGER_BUSINESS_SMCTA_BOOST_POST_UPSELL_TARGET_THREAD", 168);
                A1n = type169;
                Type type170 = new Type("MESSENGER_THREAD_IS_BUMPED", 169);
                A2L = type170;
                Type type171 = new Type("MESSENGER_THREAD_CONTAINS_MESSENGER_BLOCKED_CONTACT", 170);
                A2I = type171;
                Type type172 = new Type("MESSENGER_GROUP_THREAD_IS_VIEWER_ADMIN", 171);
                A24 = type172;
                Type type173 = new Type("MESSENGER_GROUP_THREAD_IS_VIEWER_GROUP_CREATOR", 172);
                A25 = type173;
                Type type174 = new Type("MESSENGER_THREAD_VIEWER_IS_THE_UGC_AI_CREATOR", 173);
                A2W = type174;
                Type type175 = new Type("MESSENGER_UGC_AI_THREAD_BOT_IS_ELIGIBLE_FOR_PROFILE_CREATION", 174);
                A2b = type175;
                Type type176 = new Type("MESSENGER_ARMADILLO_GROUP_THREAD_GROUP_MEMBER_ADD_MODE", 175);
                A1m = type176;
                Type type177 = new Type("MESSENGER_ANDROID_RESTRICTED_MODE_ENABLED", 176);
                A1k = type177;
                Type type178 = new Type("MESSENGER_ANDROID_IS_IGNORING_BATTERY_OPTIMIZATIONS", 177);
                A1j = type178;
                Type type179 = new Type("MESSENGER_ANDROID_WAS_CRASHED", 178);
                A1l = type179;
                Type type180 = new Type("MESSENGER_CHECK_NOTIFICATION_PERMISSION", 179);
                A1v = type180;
                Type type181 = new Type("MESSENGER_CHECK_NOTIFICATION_CHANNEL_MUTED", 180);
                A1u = type181;
                Type type182 = new Type("MESSENGER_CHECK_CHAT_HEAD_FEATURE_ENABLED", 181);
                A1s = type182;
                Type type183 = new Type("MESSENGER_CHECK_OVERLAY_PERMISSION", 182);
                A1w = type183;
                Type type184 = new Type("MESSENGER_DMA_INTEROP_NEW_THIRD_PARTY_INTEGRATOR", 183);
                A1z = type184;
                Type type185 = new Type("MESSENGER_USER_HAS_UNREAD_SORT_ON", 184);
                A2d = type185;
                Type type186 = new Type("USER_ACCOUNT_NUX_NOT_COMPLETED", 185);
                A3k = type186;
                Type type187 = new Type("PRELOADS_DISCLAIMER", 186);
                A3I = type187;
                Type type188 = new Type("PRELOADS_DISCLAIMER_MESSENGER", 187);
                A3J = type188;
                Type type189 = new Type("PRELOADS_UPDATE_OVER_CELLULAR", 188);
                A3K = type189;
                Type type190 = new Type("PRELOADS_UPDATE_OWNERSHIP", 189);
                A3L = type190;
                Type type191 = new Type("MESSENGER_THREAD_IS_ELIGIBLE_FOR_ROLL_CALL_CREATION", 190);
                A2O = type191;
                Type type192 = new Type("MESSENGER_THREAD_IS_ELIGIBLE_FOR_AI_SUMMONING", 191);
                A2N = type192;
                Type type193 = new Type("MESSENGER_USER_IS_ELIGIBLE_FOR_CHANNELS_POLLS_UPSELL", 192);
                A2e = type193;
                Type type194 = new Type("MESSENGER_USER_IS_ELIGIBLE_FOR_PIN_CHANNEL_IN_PERSONAL_INBOX", 193);
                A2f = type194;
                Type type195 = new Type("NXX_LOCATION_SERVICE_CLIENT", 194);
                A34 = type195;
                Type type196 = new Type("NXX_HEADERS_PREFILL_AVAILABLE_FILTER", 195);
                A33 = type196;
                Type type197 = new Type("DELAY_IMPRESSIONS_PER_MESSENGER_THREAD_BY_TIME", 196);
                A0i = type197;
                Type type198 = new Type("SGF_DELAY_IMPRESSIONS_PER_MESSENGER_THREAD_BY_TIME", 197);
                A3Z = type198;
                Type type199 = new Type("GROUP_CHAT_UPGRADE_ELIGIBLE", 198);
                A16 = type199;
                Type type200 = new Type("MESSENGER_THREAD_IS_PAUSED", 199);
                A2Q = type200;
                Type type201 = new Type("MESSENGER_THREAD_IS_UPGRADED_COMMUNITY_JOINED", 200);
                A2S = type201;
                Type type202 = new Type("MESSENGER_THREAD_IS_UPGRADED_COMMUNITY_OWNER", 201);
                A2T = type202;
                Type type203 = new Type("FBM_E2EE_LOCAL_MEDIA_MIN_STORAGE_USAGE", 202);
                A0s = type203;
                Type type204 = new Type("IS_FB_OS_PUSH_NOTIFICATION_DISABLED", 203);
                A1I = type204;
                Type type205 = new Type("FB_IS_IN_NOTIFICATIONS_TAB", 204);
                A0x = type205;
                Type type206 = new Type("FB4A_A13_PUSH_NOTIFICATION", 205);
                A0q = type206;
                Type type207 = new Type("IS_FB_WIDGET_NOT_INSTALLED", 206);
                A1J = type207;
                Type type208 = new Type("ACCOUNT_RECOVERY_SUCCESS", 207);
                A03 = type208;
                Type type209 = new Type("SAVE_PASSWORD_INTERSTITIAL", 208);
                A3S = type209;
                Type type210 = new Type("FB_LINK_SHARING_IMPRESSION_FILTER", 209);
                A0y = type210;
                Type type211 = new Type("MESSENGER_CHECK_FRIENDSHIP_STATUS_WITH_ONE_TO_ONE_THREAD_PARTICIPANT", 210);
                A1t = type211;
                Type type212 = new Type("MESSENGER_FRIENDING_CONTENT_INTERPOLATION_AVAILABLE", 211);
                A23 = type212;
                Type type213 = new Type("MESSENGER_VIEWER_MESSAGE_COUNT_GREATER_OR_EQUAL", 212);
                A2g = type213;
                Type type214 = new Type("MESSENGER_RECIPIENT_MESSAGE_COUNT_GREATER_OR_EQUAL", 213);
                A2F = type214;
                Type type215 = new Type("PROFILE_PICTURE_UPLOAD", 214);
                A3M = type215;
                Type type216 = new Type("NOTIFICATION_TURN_ON_RESNUX", 215);
                A31 = type216;
                Type type217 = new Type("FB_NUX_TRIGGER_FILTER", 216);
                A0z = type217;
                Type type218 = new Type("FB_ACTIVE_STATUS_SETTING_ENABLED", 217);
                A0t = type218;
                Type type219 = new Type("IS_FB4A_LOCATION_SERVICE_DENIED", 218);
                A1H = type219;
                Type type220 = new Type("FB4A_LOCATION_IS_NOT_GRANTED_OR_NEVER_ASK_AGAIN", 219);
                A0r = type220;
                Type type221 = new Type("LOGIN_MIS_AUTH_MEASUREMENT", 220);
                A1b = type221;
                Type type222 = new Type("NUX_WIZARD_COMPLETED", 221);
                A32 = type222;
                Type type223 = new Type("RESNXX_XOUT", 222);
                A3Q = type223;
                Type type224 = new Type("HAS_SEEN_PROMOTION_ON_CURRENT_APP_INSTALL", 223);
                A19 = type224;
                Type type225 = new Type("SHOW_AUTO_CONF_CONSENT_LOGGED_IN", 224);
                A3a = type225;
                Type type226 = new Type("SHOW_ONLY_ON_FEED", 225);
                A3b = type226;
                Type type227 = new Type("SUPPRESS_FROM_PUSH", 226);
                A3d = type227;
                Type type228 = new Type("TOP_MOST_NAV_MODULE", 227);
                A3h = type228;
                Type type229 = new Type("APP_ENTRY_TAP_POINT", 228);
                A0H = type229;
                Type type230 = new Type("FB_IS_ELIGIBLE_TO_INSTALL_MESSENGER_WITH_PRELOADS", 229);
                A0w = type230;
                Type type231 = new Type("DEVICE_BASED_PACING_COUNT", 230);
                A0j = type231;
                Type type232 = new Type("PASSKEY_UPSELL_CLIENT", 231);
                A3A = type232;
                Type type233 = new Type("KEY_TIME_INTERVAL_ELAPSED", 232);
                A1S = type233;
                Type type234 = new Type("JOBS_USER_POST_CONTAINS_JOB_DETAILS", 233);
                A1R = type234;
                Type type235 = new Type("FB_POST_ATTACHMENT_STYLE", 234);
                A10 = type235;
                Type type236 = new Type(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 235);
                A3i = type236;
                Type[] typeArr = new Type[236];
                System.arraycopy(new Type[]{type, type2, type3, type4, type5, type6, type7, type8, type9, type10, type11, type12, type13, type14, type15, type16, type17, type18, type19, type20, type21, type22, type23, type24, type25, type26, type27}, 0, typeArr, 0, 27);
                System.arraycopy(new Type[]{type28, type29, type30, type31, type32, type33, type34, type35, type36, type37, type38, type39, type40, type41, type42, type43, type44, type45, type46, type47, type48, type49, type50, type51, type52, type53, type54}, 0, typeArr, 27, 27);
                System.arraycopy(new Type[]{type55, type56, type57, type58, type59, type60, type61, type62, type63, type64, type65, type66, type67, type68, type69, type70, type71, type72, type73, type74, type75, type76, type77, type78, type79, type80, type81}, 0, typeArr, 54, 27);
                System.arraycopy(new Type[]{type82, type83, type84, type85, type86, type87, type88, type89, type90, type91, type92, type93, type94, type95, type96, type97, type98, type99, type100, type101, type102, type103, type104, type105, type106, type107, type108}, 0, typeArr, 81, 27);
                System.arraycopy(new Type[]{type109, type110, type111, type112, type113, type114, type115, type116, type117, type118, type119, type120, type121, type122, type123, type124, type125, type126, type127, type128, type129, type130, type131, type132, type133, type134, type135}, 0, typeArr, MinidumpReader.MODULE_FULL_SIZE, 27);
                System.arraycopy(new Type[]{type136, type137, type138, type139, type140, type141, type142, type143, type144, type145, type146, type147, type148, type149, type150, type151, type152, type153, type154, type155, type156, type157, type158, type159, type160, type161, type162}, 0, typeArr, 135, 27);
                System.arraycopy(new Type[]{type163, type164, type165, type166, type167, type168, type169, type170, type171, type172, type173, type174, type175, type176, type177, type178, type179, type180, type181, type182, type183, type184, type185, type186, type187, type188, type189}, 0, typeArr, 162, 27);
                System.arraycopy(new Type[]{type190, type191, type192, type193, type194, type195, type196, type197, type198, type199, type200, type201, type202, type203, type204, type205, type206, type207, type208, type209, type210, type211, type212, type213, type214, type215, type216}, 0, typeArr, 189, 27);
                System.arraycopy(new Type[]{type217, type218, type219, type220, type221, type222, type223, type224, type225, type226, type227, type228, type229, type230, type231, type232, type233, type234, type235, type236}, 0, typeArr, 216, 20);
                A02 = typeArr;
                A01 = AbstractC269016z.A00(typeArr);
                A00 = new Companion();
            }

            public Type(String str, int i) {
                super(str, i);
            }

            @JsonCreator
            public static final Type fromString(String str) {
                return A00.fromString(str);
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public static Type[] values() {
                return (Type[]) A02.clone();
            }
        }

        public ContextualFilter(Parcel parcel) {
            String string = parcel.readString();
            if (string == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            this.type = Type.valueOf(string);
            this._passIfNotSupported = AbstractC93754aD.A1T(parcel.readByte(), 1);
            String string2 = parcel.readString();
            if (string2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            this._value = string2;
            HashMap mapA0w = AnonymousClass001.A0w();
            parcel.readMap(mapA0w, Map.class.getClassLoader());
            this.extraData = ImmutableMap.copyOf((Map) mapA0w);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            C18N.A1D(parcel, this.type);
            parcel.writeByte(this._passIfNotSupported ? (byte) 1 : (byte) 0);
            parcel.writeString(this._value);
            parcel.writeMap(this.extraData);
        }

        public ContextualFilter(Type type, String str, Map map, boolean z) {
            C24750yX.A0G(type, 1);
            this.type = type;
            this._passIfNotSupported = z;
            this._value = str;
            this.extraData = ImmutableMap.copyOf(map);
        }

        public ContextualFilter() {
            this.type = Type.A3i;
            this._passIfNotSupported = false;
            this._value = "";
            this.extraData = C05A.A0E();
        }
    }

    @AutoGenJsonDeserializer
    @AutoGenJsonSerializer
    @JsonDeserialize(using = QuickPromotionDefinition_CreativeDeserializer.class)
    public final class Creative implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C186178pZ(83);

        @JsonProperty("animated_image")
        public final ImageParameters animatedImageParams;

        @JsonProperty("branding_image")
        public final ImageParameters brandingImageParams;

        @JsonProperty("bullet_list")
        public final ImmutableList<BulletListItem> bulletList;

        @JsonProperty("content")
        public final String content;

        @JsonProperty("dismiss_action")
        public final Action dismissAction;

        @JsonProperty("footer")
        public final String footer;

        @JsonProperty("image")
        public final ImageParameters imageParams;

        @JsonProperty("primary_action")
        public final Action primaryAction;

        @JsonProperty("secondary_action")
        public final Action secondaryAction;

        @JsonProperty("social_context")
        public final SocialContext socialContext;

        @JsonProperty("template")
        public final TemplateType template;

        @JsonProperty("template_parameters")
        public final ImmutableMap<String, String> templateParameters;

        @JsonProperty("title")
        public final String title;

        public Creative(Parcel parcel) {
            this.title = parcel.readString();
            this.content = parcel.readString();
            this.imageParams = (ImageParameters) C18O.A07(parcel, ImageParameters.class);
            this.animatedImageParams = (ImageParameters) C18O.A07(parcel, ImageParameters.class);
            this.primaryAction = (Action) C18O.A07(parcel, Action.class);
            this.secondaryAction = (Action) C18O.A07(parcel, Action.class);
            this.dismissAction = (Action) C18O.A07(parcel, Action.class);
            this.socialContext = (SocialContext) C18O.A07(parcel, SocialContext.class);
            this.footer = parcel.readString();
            this.template = TemplateType.A00.fromString(parcel.readString());
            this.templateParameters = ImmutableMap.copyOf((Map) parcel.readHashMap(null));
            this.brandingImageParams = (ImageParameters) C18O.A07(parcel, ImageParameters.class);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            parcel.readTypedList(arrayListA0t, BulletListItem.CREATOR);
            this.bulletList = ImmutableList.copyOf((Collection) arrayListA0t);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.title);
            parcel.writeString(this.content);
            parcel.writeParcelable(this.imageParams, i);
            parcel.writeParcelable(this.animatedImageParams, i);
            parcel.writeParcelable(this.primaryAction, i);
            parcel.writeParcelable(this.secondaryAction, i);
            parcel.writeParcelable(this.dismissAction, i);
            parcel.writeParcelable(this.socialContext, i);
            parcel.writeString(this.footer);
            TemplateType templateType = this.template;
            if (templateType == null) {
                templateType = TemplateType.A0w;
            }
            C18N.A1D(parcel, templateType);
            parcel.writeMap(this.templateParameters);
            parcel.writeParcelable(this.brandingImageParams, i);
            parcel.writeList(this.bulletList);
        }

        public Creative(Action action, Action action2, Action action3, ImageParameters imageParameters, ImageParameters imageParameters2, ImageParameters imageParameters3, SocialContext socialContext, TemplateType templateType, ImmutableMap immutableMap, String str, String str2, String str3) {
            C24750yX.A0G(immutableMap, 11);
            this.title = str;
            this.content = str2;
            this.imageParams = imageParameters;
            this.animatedImageParams = imageParameters2;
            this.primaryAction = action;
            this.secondaryAction = action2;
            this.dismissAction = action3;
            this.socialContext = socialContext;
            this.footer = str3;
            this.template = templateType == null ? TemplateType.A0w : templateType;
            this.templateParameters = immutableMap;
            this.brandingImageParams = imageParameters3;
            ImmutableList<BulletListItem> immutableListM410of = ImmutableList.m410of();
            C24750yX.A0C(immutableListM410of);
            this.bulletList = immutableListM410of;
        }

        public Creative() {
            this.title = null;
            this.content = null;
            this.imageParams = null;
            this.animatedImageParams = null;
            this.primaryAction = null;
            this.secondaryAction = null;
            this.dismissAction = null;
            this.socialContext = null;
            this.footer = null;
            this.template = TemplateType.A0w;
            this.templateParameters = RegularImmutableMap.A03;
            this.brandingImageParams = null;
            this.bulletList = ImmutableList.m410of();
        }
    }

    @AutoGenJsonDeserializer
    @AutoGenJsonSerializer
    @JsonDeserialize(using = QuickPromotionDefinition_FilterClauseDeserializer.class)
    public final class FilterClause implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C186178pZ(84);

        @JsonProperty("clauses")
        public final ImmutableList<FilterClause> clauses;

        @JsonProperty("filters")
        public final ImmutableList<ContextualFilter> filters;

        @JsonProperty("type")
        public final FBBooleanType type;

        public FilterClause(Parcel parcel) {
            this.type = FBBooleanType.A00.fromString(parcel.readString());
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            parcel.readTypedList(arrayListA0t, ContextualFilter.CREATOR);
            this.filters = ImmutableList.copyOf((Collection) arrayListA0t);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            parcel.readTypedList(arrayListA0t2, CREATOR);
            this.clauses = ImmutableList.copyOf((Collection) arrayListA0t2);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            C18N.A1D(parcel, this.type);
            parcel.writeTypedList(this.filters);
            parcel.writeTypedList(this.clauses);
        }

        public FilterClause(FBBooleanType fBBooleanType, List list, List list2) {
            this.type = fBBooleanType;
            this.filters = ImmutableList.copyOf((Collection) list);
            this.clauses = ImmutableList.copyOf((Collection) list2);
        }

        public FilterClause() {
            this.type = FBBooleanType.A06;
            this.filters = ImmutableList.m410of();
            this.clauses = ImmutableList.m410of();
        }
    }

    @AutoGenJsonDeserializer
    @AutoGenJsonSerializer
    @JsonDeserialize(using = QuickPromotionDefinition_ImageParametersDeserializer.class)
    public final class ImageParameters implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C186178pZ(85);

        @JsonProperty(Property.ICON_TEXT_FIT_HEIGHT)
        public final int height;

        @JsonProperty("name")
        public final String name;

        @JsonProperty("scale")
        public final float scale;

        @JsonProperty(TraceFieldType.Uri)
        public final String uri;

        @JsonProperty(Property.ICON_TEXT_FIT_WIDTH)
        public final int width;

        public ImageParameters(Parcel parcel) {
            this.uri = parcel.readString();
            this.width = parcel.readInt();
            this.height = parcel.readInt();
            this.scale = parcel.readFloat();
            this.name = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.uri);
            parcel.writeInt(this.width);
            parcel.writeInt(this.height);
            parcel.writeFloat(this.scale);
            parcel.writeString(this.name);
        }

        public ImageParameters(String str, float f, int i, int i2) {
            this.uri = str;
            this.width = i;
            this.height = i2;
            this.scale = f;
            this.name = null;
        }

        public ImageParameters() {
            this.uri = null;
            this.width = 0;
            this.height = 0;
            this.scale = 0.0f;
            this.name = null;
        }
    }

    @AutoGenJsonDeserializer
    @AutoGenJsonSerializer
    @JsonDeserialize(using = QuickPromotionDefinition_SocialContextDeserializer.class)
    /* loaded from: classes7.dex */
    public final class SocialContext implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C44839L7x(28);

        @JsonProperty("friend_ids")
        public ImmutableList<String> friendIds;

        @JsonProperty("text")
        public String text;

        public SocialContext(ImmutableList immutableList, String str) {
            this.text = str == null ? "" : str;
            this.friendIds = immutableList;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.text);
            parcel.writeStringList(this.friendIds);
        }

        public SocialContext() {
            this.text = "";
            this.friendIds = ImmutableList.m410of();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
    }

    public QuickPromotionDefinition(Parcel parcel) {
        ImmutableMap<String, String> immutableMapCopyOf;
        ImmutableMap<String, String> immutableMapCopyOf2;
        ImmutableMap<String, String> immutableMapCopyOf3;
        this.A02 = C18N.A0c();
        RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
        C24750yX.A0C(regularImmutableSet);
        this.A01 = regularImmutableSet;
        String string = parcel.readString();
        if (string != null) {
            this._promotionId = string;
            ArrayList arrayListA0p = C18O.A0p(parcel, InterstitialTrigger.class);
            C24750yX.A0K(arrayListA0p, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.interstitial.triggers.InterstitialTrigger>");
            this.triggers = ImmutableList.copyOf((Collection) arrayListA0p);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            parcel.readTypedList(arrayListA0t, Creative.CREATOR);
            this.testCreatives = ImmutableList.copyOf((Collection) arrayListA0t);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            parcel.readTypedList(arrayListA0t2, Animation.CREATOR);
            this.animations = ImmutableList.copyOf((Collection) arrayListA0t2);
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            parcel.readTypedList(arrayListA0t3, ContextualFilter.CREATOR);
            this.filters = ImmutableList.copyOf((Collection) arrayListA0t3);
            this.booleanFilter = (BooleanFilter) C18O.A07(parcel, BooleanFilter.class);
            this.title = parcel.readString();
            this.content = parcel.readString();
            this.imageParams = (ImageParameters) C18O.A07(parcel, ImageParameters.class);
            this.animatedImageParams = (ImageParameters) C18O.A07(parcel, ImageParameters.class);
            this.primaryAction = (Action) C18O.A07(parcel, Action.class);
            this.secondaryAction = (Action) C18O.A07(parcel, Action.class);
            this.dismissAction = (Action) C18O.A07(parcel, Action.class);
            this.socialContext = (SocialContext) C18O.A07(parcel, SocialContext.class);
            this.footer = parcel.readString();
            this.template = TemplateType.A00.fromString(parcel.readString());
            HashMap hashMap = parcel.readHashMap(null);
            if (hashMap == null) {
                immutableMapCopyOf = RegularImmutableMap.A03;
            } else {
                immutableMapCopyOf = ImmutableMap.copyOf((Map) hashMap);
            }
            this.templateParameters = immutableMapCopyOf;
            this.priority = parcel.readLong();
            this.maxImpressions = parcel.readInt();
            this.viewerImpressions = parcel.readInt();
            ArrayList arrayListA0p2 = C18O.A0p(parcel, Attribute.class);
            C24750yX.A0K(arrayListA0p2, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.quickpromotion.model.QuickPromotionDefinition.Attribute>");
            this.A01 = C27C.A01(arrayListA0p2);
            this.startTime = parcel.readLong();
            this.endTime = parcel.readLong();
            this.clientTtlSeconds = parcel.readLong();
            HashMap hashMap2 = parcel.readHashMap(null);
            if (hashMap2 == null) {
                immutableMapCopyOf2 = RegularImmutableMap.A03;
            } else {
                immutableMapCopyOf2 = ImmutableMap.copyOf((Map) hashMap2);
            }
            this.instanceLogData = immutableMapCopyOf2;
            this.A03 = parcel.readString();
            this.isExposureHoldout = AnonymousClass001.A1P(parcel.readByte(), 1);
            this.logEligibilityWaterfall = AnonymousClass001.A1P(parcel.readByte(), 1);
            this.brandingImageParams = (ImageParameters) C18O.A07(parcel, ImageParameters.class);
            this.customRenderType = CustomRenderType.A00.fromString(parcel.readString());
            HashMap hashMap3 = parcel.readHashMap(null);
            if (hashMap3 == null) {
                immutableMapCopyOf3 = RegularImmutableMap.A03;
            } else {
                immutableMapCopyOf3 = ImmutableMap.copyOf((Map) hashMap3);
            }
            this.customRenderParams = immutableMapCopyOf3;
            this.A04 = AnonymousClass001.A1P(parcel.readByte(), 1);
            this.A00 = (InterfaceC165287ng) NQ3.A01(parcel);
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            parcel.readTypedList(arrayListA0t4, BulletListItem.CREATOR);
            this.bulletList = ImmutableList.copyOf((Collection) arrayListA0t4);
            this.clientSideDryRun = parcel.readByte() == 1;
            return;
        }
        throw AnonymousClass001.A0O();
    }

    public QuickPromotionDefinition() {
        this.A02 = C18N.A0c();
        RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
        C24750yX.A0C(regularImmutableSet);
        this.A01 = regularImmutableSet;
        this._promotionId = "";
        this.triggers = ImmutableList.m410of();
        this.testCreatives = ImmutableList.m410of();
        this.filters = ImmutableList.m410of();
        this.animations = ImmutableList.m410of();
        this.booleanFilter = null;
        this.title = null;
        this.content = null;
        this.imageParams = null;
        this.animatedImageParams = null;
        this.primaryAction = null;
        this.secondaryAction = null;
        this.dismissAction = null;
        this.socialContext = null;
        this.footer = null;
        this.template = TemplateType.A0w;
        ImmutableMap<String, String> immutableMap = RegularImmutableMap.A03;
        this.templateParameters = immutableMap;
        this.priority = 0L;
        this.maxImpressions = 0;
        this.viewerImpressions = -1;
        this.startTime = 0L;
        this.endTime = 0L;
        this.clientTtlSeconds = 0L;
        this.instanceLogData = immutableMap;
        this.A03 = null;
        this.isExposureHoldout = false;
        this.logEligibilityWaterfall = false;
        this.brandingImageParams = null;
        this.customRenderType = CustomRenderType.A0i;
        this.customRenderParams = immutableMap;
        this.A04 = false;
        this.bulletList = ImmutableList.m410of();
        this.clientSideDryRun = false;
    }
}
