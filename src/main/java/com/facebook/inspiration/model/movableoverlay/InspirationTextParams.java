package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.inspiration.model.fonts.InspirationFont;
import com.facebook.inspiration.model.movableoverlay.timedelements.InspirationTimedElementParams;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC57470So1;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53547QNm;
import p000X.C53940QjN;
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import p000X.InterfaceC56026RuX;
import p000X.Pij;
import p000X.QYl;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationTextParams implements InterfaceC56026RuX, Parcelable {
    public static volatile Pij A0n;
    public static volatile InspirationFont A0o;
    public static volatile InspirationGraphQLTextWithEntities A0p;
    public static volatile InspirationTextStyle A0q;
    public static volatile SnapbackStrategy A0r;
    public static volatile PersistableRect A0s;
    public static volatile PersistableRect A0t;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(80);
    public double A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public float A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public long A0H;
    public Pij A0I;
    public InspirationFont A0J;
    public InspirationAIGeneratedTextInputParams A0K;
    public InspirationGraphQLTextWithEntities A0L;
    public InspirationTextStyle A0M;
    public SnapbackStrategy A0N;
    public InspirationTimedElementParams A0O;
    public PersistableRect A0P;
    public PersistableRect A0Q;
    public ImmutableList A0R;
    public ImmutableList A0S;
    public Float A0T;
    public Float A0U;
    public Float A0V;
    public Float A0W;
    public Integer A0X;
    public Integer A0Y;
    public String A0Z;
    public String A0a;
    public String A0b;
    public String A0c;
    public String A0d;
    public String A0e;
    public Set A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x037c, TryCatch #0 {Exception -> 0x037c, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x002e, B:14:0x003d, B:16:0x0045, B:17:0x004c, B:19:0x0054, B:20:0x005c, B:22:0x0064, B:23:0x006b, B:25:0x0073, B:26:0x007f, B:28:0x0087, B:86:0x01eb, B:29:0x0098, B:31:0x00a0, B:32:0x00a8, B:34:0x00b0, B:35:0x00bd, B:37:0x00c5, B:38:0x00cd, B:40:0x00d5, B:41:0x00dd, B:43:0x00e6, B:44:0x00ee, B:46:0x00f7, B:47:0x00ff, B:49:0x0107, B:50:0x0114, B:52:0x011c, B:53:0x0124, B:55:0x012c, B:56:0x0134, B:58:0x013c, B:59:0x0144, B:61:0x014d, B:62:0x0155, B:64:0x015e, B:65:0x016a, B:67:0x0173, B:68:0x017e, B:70:0x0186, B:71:0x0193, B:73:0x019b, B:74:0x01a3, B:76:0x01ab, B:77:0x01b8, B:79:0x01c0, B:80:0x01c8, B:82:0x01d0, B:83:0x01d8, B:85:0x01e0, B:87:0x01f0, B:89:0x01f8, B:90:0x0200, B:92:0x0209, B:93:0x0217, B:95:0x021f, B:96:0x0227, B:98:0x022f, B:99:0x0237, B:101:0x023f, B:102:0x0247, B:104:0x024f, B:105:0x0257, B:107:0x025f, B:108:0x0267, B:110:0x0270, B:111:0x0278, B:113:0x0280, B:114:0x028c, B:116:0x0294, B:117:0x029c, B:119:0x02a4, B:120:0x02ac, B:122:0x02b4, B:123:0x02bc, B:125:0x02c4, B:126:0x02cc, B:128:0x02d5, B:129:0x02dd, B:131:0x02e5, B:132:0x02ed, B:134:0x02f5, B:135:0x02fd, B:137:0x0305, B:138:0x030d, B:140:0x0316, B:141:0x031e, B:143:0x0326, B:144:0x032e, B:146:0x0337, B:147:0x0344, B:149:0x034c, B:150:0x0354, B:152:0x035c, B:153:0x0364, B:155:0x036d, B:8:0x001b), top: B:161:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            C53940QjN c53940QjN = new C53940QjN();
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
                                    c53940QjN.A06(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                            case -2106465089:
                                if (strA0q.equals("selected_color")) {
                                    c53940QjN.A0C = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -2100961746:
                                if (strA0q.equals("selected_index")) {
                                    c53940QjN.A0D = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -2100400097:
                                if (strA0q.equals("text_style")) {
                                    c53940QjN.A04((InspirationTextStyle) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationTextStyle.class));
                                    break;
                                }
                                break;
                            case -2077449494:
                                if (strA0q.equals("effect_from_i_g")) {
                                    c53940QjN.A0Z = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -2067408082:
                                if (strA0q.equals("time_created_ns")) {
                                    c53940QjN.A0H = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case -1817616898:
                                if (strA0q.equals("center_x_from_template")) {
                                    c53940QjN.A0V = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1817104942:
                                if (strA0q.equals("left_percentage")) {
                                    c53940QjN.A02 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -1467933091:
                                if (strA0q.equals("number_of_creative_elements_present_before_smart_placement")) {
                                    c53940QjN.A0Y = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1416323733:
                                if (strA0q.equals("text_color_used")) {
                                    c53940QjN.A0F = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1261118192:
                                if (strA0q.equals("should_allow_moving")) {
                                    c53940QjN.A0j = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1246710908:
                                if (strA0q.equals("shadow_color")) {
                                    c53940QjN.A0E = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1221029593:
                                if (strA0q.equals(Property.ICON_TEXT_FIT_HEIGHT)) {
                                    c53940QjN.A0B = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1166667645:
                                if (strA0q.equals("should_allow_removing")) {
                                    c53940QjN.A0k = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1153157338:
                                if (strA0q.equals("ai_generated_text_input_params")) {
                                    c53940QjN.A0K = (InspirationAIGeneratedTextInputParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationAIGeneratedTextInputParams.class);
                                    break;
                                }
                                break;
                            case -1037596717:
                                if (strA0q.equals("text_size")) {
                                    c53940QjN.A08 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -1020290114:
                                if (strA0q.equals("shadow_d_x")) {
                                    c53940QjN.A04 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -1020290113:
                                if (strA0q.equals("shadow_d_y")) {
                                    c53940QjN.A05 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -989755924:
                                if (strA0q.equals("font_from_i_g")) {
                                    c53940QjN.A0a = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -865185719:
                                if (strA0q.equals("center_relative_y_from_smart_placement")) {
                                    c53940QjN.A0U = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -694150208:
                                if (strA0q.equals("should_allow_rotation")) {
                                    c53940QjN.A0l = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -538310583:
                                if (strA0q.equals("unique_id")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53940QjN.A0e = strA04;
                                    C2N6.A07(strA04, "uniqueId");
                                    break;
                                }
                                break;
                            case -469297384:
                                if (strA0q.equals("font_color_override")) {
                                    c53940QjN.A0X = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -409557505:
                                if (strA0q.equals("initial_rect")) {
                                    PersistableRect persistableRectA0X = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                                    c53940QjN.A0P = persistableRectA0X;
                                    str = "initialRect";
                                    C2N6.A07(persistableRectA0X, "initialRect");
                                    C53940QjN.A00(c53940QjN, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -361805646:
                                if (strA0q.equals("height_percentage")) {
                                    c53940QjN.A01 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -310065089:
                                if (strA0q.equals("center_y_from_template")) {
                                    c53940QjN.A0W = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -289875203:
                                if (strA0q.equals("inspiration_text_with_entities")) {
                                    c53940QjN.A03((InspirationGraphQLTextWithEntities) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationGraphQLTextWithEntities.class));
                                    break;
                                }
                                break;
                            case -40300674:
                                if (strA0q.equals("rotation")) {
                                    c53940QjN.A03 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 3148879:
                                if (strA0q.equals("font")) {
                                    c53940QjN.A02((InspirationFont) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationFont.class));
                                    break;
                                }
                                break;
                            case 3598471:
                                if (strA0q.equals("uris")) {
                                    ImmutableList immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    c53940QjN.A0S = immutableListA0X;
                                    C2N6.A07(immutableListA0X, "uris");
                                    break;
                                }
                                break;
                            case 58881585:
                                if (strA0q.equals("timed_element_params")) {
                                    c53940QjN.A0O = (InspirationTimedElementParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationTimedElementParams.class);
                                    break;
                                }
                                break;
                            case 113126854:
                                if (strA0q.equals(Property.ICON_TEXT_FIT_WIDTH)) {
                                    c53940QjN.A0G = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 199385941:
                                if (strA0q.equals("is_text_from_initial_text_for_text_tool")) {
                                    c53940QjN.A0i = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 227237637:
                                if (strA0q.equals("should_allow_scaling")) {
                                    c53940QjN.A0m = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 422931601:
                                if (strA0q.equals("shadow_radius")) {
                                    c53940QjN.A06 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 658202158:
                                if (strA0q.equals("selection_source")) {
                                    c53940QjN.A01((Pij) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pij.class));
                                    break;
                                }
                                break;
                            case 720621508:
                                if (strA0q.equals("top_percentage")) {
                                    c53940QjN.A09 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 770040499:
                                if (strA0q.equals("width_percentage")) {
                                    c53940QjN.A0A = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1096128703:
                                if (strA0q.equals("size_multiplier")) {
                                    c53940QjN.A07 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1172870570:
                                if (strA0q.equals("center_relative_x_from_smart_placement")) {
                                    c53940QjN.A0T = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1397085115:
                                if (strA0q.equals("previous_text_align")) {
                                    String strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53940QjN.A0b = strA042;
                                    C2N6.A07(strA042, "previousTextAlign");
                                    break;
                                }
                                break;
                            case 1571987955:
                                if (strA0q.equals("is_auto_added_from_tool")) {
                                    c53940QjN.A0g = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1572334657:
                                if (strA0q.equals("snapback_strategy")) {
                                    SnapbackStrategy snapbackStrategy = (SnapbackStrategy) AbstractC39481nm.A03(abstractC78133k5, c4mv, SnapbackStrategy.class);
                                    c53940QjN.A0N = snapbackStrategy;
                                    str = "snapbackStrategy";
                                    C2N6.A07(snapbackStrategy, "snapbackStrategy");
                                    C53940QjN.A00(c53940QjN, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 1661853540:
                                if (strA0q.equals("session_id")) {
                                    String strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53940QjN.A0c = strA043;
                                    C2N6.A07(strA043, "sessionId");
                                    break;
                                }
                                break;
                            case 1797686785:
                                if (strA0q.equals("is_from_ay_template")) {
                                    c53940QjN.A0h = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1939796319:
                                if (strA0q.equals("media_rect")) {
                                    c53940QjN.A05(AbstractC50866Og1.A0X(abstractC78133k5, c4mv));
                                    break;
                                }
                                break;
                            case 1993065956:
                                if (strA0q.equals("scale_factor")) {
                                    c53940QjN.A00 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case 2052329115:
                                if (strA0q.equals("text_mentions")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationTextMention.class);
                                    c53940QjN.A0R = immutableListA01;
                                    C2N6.A07(immutableListA01, "textMentions");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationTextParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationTextParams(c53940QjN);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationTextParams inspirationTextParams = (InspirationTextParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTextParams.A0K, "ai_generated_text_input_params");
            AbstractC39481nm.A0B(c4mk, inspirationTextParams.A0T, "center_relative_x_from_smart_placement");
            AbstractC39481nm.A0B(c4mk, inspirationTextParams.A0U, "center_relative_y_from_smart_placement");
            AbstractC39481nm.A0B(c4mk, inspirationTextParams.A0V, "center_x_from_template");
            AbstractC39481nm.A0B(c4mk, inspirationTextParams.A0W, "center_y_from_template");
            AbstractC39481nm.A0E(c4mk, "effect_from_i_g", inspirationTextParams.A0Z);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTextParams.A01(), "font");
            AbstractC39481nm.A0C(c4mk, inspirationTextParams.A0X, "font_color_override");
            AbstractC39481nm.A0E(c4mk, "font_from_i_g", inspirationTextParams.A0a);
            int i = inspirationTextParams.A0B;
            c4mk.A16(Property.ICON_TEXT_FIT_HEIGHT);
            c4mk.A0q(i);
            float f = inspirationTextParams.A01;
            c4mk.A16("height_percentage");
            c4mk.A0p(f);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTextParams.A04(), "initial_rect");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTextParams.A02(), "inspiration_text_with_entities");
            boolean z = inspirationTextParams.A0g;
            c4mk.A16("is_auto_added_from_tool");
            c4mk.A1D(z);
            boolean z2 = inspirationTextParams.A0h;
            c4mk.A16("is_from_ay_template");
            c4mk.A1D(z2);
            boolean z3 = inspirationTextParams.A0i;
            c4mk.A16("is_text_from_initial_text_for_text_tool");
            c4mk.A1D(z3);
            float f2 = inspirationTextParams.A02;
            c4mk.A16("left_percentage");
            c4mk.A0p(f2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTextParams.Ayc(), "media_rect");
            AbstractC39481nm.A0C(c4mk, inspirationTextParams.A0Y, "number_of_creative_elements_present_before_smart_placement");
            AbstractC39481nm.A0E(c4mk, "previous_text_align", inspirationTextParams.A0b);
            float f3 = inspirationTextParams.A03;
            c4mk.A16("rotation");
            c4mk.A0p(f3);
            double d = inspirationTextParams.A00;
            c4mk.A16("scale_factor");
            c4mk.A0o(d);
            int i2 = inspirationTextParams.A0C;
            c4mk.A16("selected_color");
            c4mk.A0q(i2);
            int i3 = inspirationTextParams.A0D;
            c4mk.A16("selected_index");
            c4mk.A0q(i3);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTextParams.A00(), "selection_source");
            AbstractC39481nm.A0E(c4mk, "session_id", inspirationTextParams.A0c);
            int i4 = inspirationTextParams.A0E;
            c4mk.A16("shadow_color");
            c4mk.A0q(i4);
            float f4 = inspirationTextParams.A04;
            c4mk.A16("shadow_d_x");
            c4mk.A0p(f4);
            float f5 = inspirationTextParams.A05;
            c4mk.A16("shadow_d_y");
            c4mk.A0p(f5);
            float f6 = inspirationTextParams.A06;
            c4mk.A16("shadow_radius");
            c4mk.A0p(f6);
            boolean z4 = inspirationTextParams.A0j;
            c4mk.A16("should_allow_moving");
            c4mk.A1D(z4);
            boolean z5 = inspirationTextParams.A0k;
            c4mk.A16("should_allow_removing");
            c4mk.A1D(z5);
            boolean z6 = inspirationTextParams.A0l;
            c4mk.A16("should_allow_rotation");
            c4mk.A1D(z6);
            boolean z7 = inspirationTextParams.A0m;
            c4mk.A16("should_allow_scaling");
            c4mk.A1D(z7);
            float f7 = inspirationTextParams.A07;
            c4mk.A16("size_multiplier");
            c4mk.A0p(f7);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTextParams.BEU(), "snapback_strategy");
            AbstractC39481nm.A0E(c4mk, "text_align", inspirationTextParams.A0d);
            int i5 = inspirationTextParams.A0F;
            c4mk.A16("text_color_used");
            c4mk.A0q(i5);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "text_mentions", inspirationTextParams.A0R);
            float f8 = inspirationTextParams.A08;
            c4mk.A16("text_size");
            c4mk.A0p(f8);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTextParams.A03(), "text_style");
            long j = inspirationTextParams.A0H;
            c4mk.A16("time_created_ns");
            c4mk.A0u(j);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTextParams.A0O, "timed_element_params");
            float f9 = inspirationTextParams.A09;
            c4mk.A16("top_percentage");
            c4mk.A0p(f9);
            AbstractC39481nm.A0E(c4mk, "unique_id", inspirationTextParams.A0e);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "uris", inspirationTextParams.A0S);
            int i6 = inspirationTextParams.A0G;
            c4mk.A16(Property.ICON_TEXT_FIT_WIDTH);
            c4mk.A0q(i6);
            AbstractC44814L6t.A1M(c4mk, "width_percentage", inspirationTextParams.A0A);
        }
    }

    public InspirationTextParams(C53940QjN c53940QjN) {
        this.A0K = c53940QjN.A0K;
        this.A0T = c53940QjN.A0T;
        this.A0U = c53940QjN.A0U;
        this.A0V = c53940QjN.A0V;
        this.A0W = c53940QjN.A0W;
        this.A0Z = c53940QjN.A0Z;
        this.A0J = c53940QjN.A0J;
        this.A0X = c53940QjN.A0X;
        this.A0a = c53940QjN.A0a;
        this.A0B = c53940QjN.A0B;
        this.A01 = c53940QjN.A01;
        this.A0P = c53940QjN.A0P;
        this.A0L = c53940QjN.A0L;
        this.A0g = c53940QjN.A0g;
        this.A0h = c53940QjN.A0h;
        this.A0i = c53940QjN.A0i;
        this.A02 = c53940QjN.A02;
        this.A0Q = c53940QjN.A0Q;
        this.A0Y = c53940QjN.A0Y;
        String str = c53940QjN.A0b;
        C2N6.A07(str, "previousTextAlign");
        this.A0b = str;
        this.A03 = c53940QjN.A03;
        this.A00 = c53940QjN.A00;
        this.A0C = c53940QjN.A0C;
        this.A0D = c53940QjN.A0D;
        this.A0I = c53940QjN.A0I;
        String str2 = c53940QjN.A0c;
        C2N6.A07(str2, "sessionId");
        this.A0c = str2;
        this.A0E = c53940QjN.A0E;
        this.A04 = c53940QjN.A04;
        this.A05 = c53940QjN.A05;
        this.A06 = c53940QjN.A06;
        this.A0j = c53940QjN.A0j;
        this.A0k = c53940QjN.A0k;
        this.A0l = c53940QjN.A0l;
        this.A0m = c53940QjN.A0m;
        this.A07 = c53940QjN.A07;
        this.A0N = c53940QjN.A0N;
        String str3 = c53940QjN.A0d;
        C2N6.A07(str3, "textAlign");
        this.A0d = str3;
        this.A0F = c53940QjN.A0F;
        ImmutableList immutableList = c53940QjN.A0R;
        C2N6.A07(immutableList, "textMentions");
        this.A0R = immutableList;
        this.A08 = c53940QjN.A08;
        this.A0M = c53940QjN.A0M;
        this.A0H = c53940QjN.A0H;
        this.A0O = c53940QjN.A0O;
        this.A09 = c53940QjN.A09;
        String str4 = c53940QjN.A0e;
        C2N6.A07(str4, "uniqueId");
        this.A0e = str4;
        ImmutableList immutableList2 = c53940QjN.A0S;
        C2N6.A07(immutableList2, "uris");
        this.A0S = immutableList2;
        this.A0G = c53940QjN.A0G;
        this.A0A = c53940QjN.A0A;
        this.A0f = Collections.unmodifiableSet(c53940QjN.A0f);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Pij A00() {
        if (this.A0f.contains("selectionSource")) {
            return this.A0I;
        }
        if (A0n == null) {
            synchronized (this) {
                if (A0n == null) {
                    A0n = Pij.UNKNOWN;
                }
            }
        }
        return A0n;
    }

    public InspirationFont A01() {
        if (this.A0f.contains("font")) {
            return this.A0J;
        }
        if (A0o == null) {
            synchronized (this) {
                if (A0o == null) {
                    A0o = C53547QNm.A03;
                }
            }
        }
        return A0o;
    }

    public InspirationGraphQLTextWithEntities A02() {
        if (this.A0f.contains("inspirationTextWithEntities")) {
            return this.A0L;
        }
        if (A0p == null) {
            synchronized (this) {
                if (A0p == null) {
                    GraphQLTextWithEntities graphQLTextWithEntitiesA00 = AbstractC57470So1.A00("");
                    C24750yX.A0G(graphQLTextWithEntitiesA00, 1);
                    InspirationGraphQLTextWithEntities inspirationGraphQLTextWithEntities = new InspirationGraphQLTextWithEntities();
                    inspirationGraphQLTextWithEntities.textWithEntities = graphQLTextWithEntitiesA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A0p = inspirationGraphQLTextWithEntities;
                }
            }
        }
        return A0p;
    }

    public InspirationTextStyle A03() {
        if (this.A0f.contains("textStyle")) {
            return this.A0M;
        }
        if (A0q == null) {
            synchronized (this) {
                if (A0q == null) {
                    A0q = new InspirationTextStyle(new QYl());
                }
            }
        }
        return A0q;
    }

    public PersistableRect A04() {
        if (this.A0f.contains("initialRect")) {
            return this.A0P;
        }
        if (A0s == null) {
            synchronized (this) {
                if (A0s == null) {
                    A0s = AbstractC50866Og1.A0W();
                }
            }
        }
        return A0s;
    }

    @Override // p000X.InterfaceC56026RuX
    public float ArR() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56026RuX
    public float Avy() {
        return this.A02;
    }

    @Override // p000X.InterfaceC56026RuX
    public PersistableRect Ayc() {
        if (this.A0f.contains("mediaRect")) {
            return this.A0Q;
        }
        if (A0t == null) {
            synchronized (this) {
                if (A0t == null) {
                    A0t = AbstractC50866Og1.A0W();
                }
            }
        }
        return A0t;
    }

    @Override // p000X.InterfaceC56026RuX
    public float BBG() {
        return this.A03;
    }

    @Override // p000X.InterfaceC56026RuX
    public double BBk() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56026RuX
    public int BCo() {
        return this.A0D;
    }

    @Override // p000X.InterfaceC56026RuX
    public String BDO() {
        return this.A0c;
    }

    @Override // p000X.InterfaceC56026RuX
    public boolean BDj() {
        return this.A0j;
    }

    @Override // p000X.InterfaceC56026RuX
    public boolean BDk() {
        return this.A0k;
    }

    @Override // p000X.InterfaceC56026RuX
    public boolean BDl() {
        return this.A0l;
    }

    @Override // p000X.InterfaceC56026RuX
    public boolean BDm() {
        return this.A0m;
    }

    @Override // p000X.InterfaceC56026RuX
    public SnapbackStrategy BEU() {
        if (this.A0f.contains("snapbackStrategy")) {
            return this.A0N;
        }
        if (A0r == null) {
            synchronized (this) {
                if (A0r == null) {
                    A0r = new SnapbackStrategy(null, null, null, null, null, AnonymousClass001.A0x());
                }
            }
        }
        return A0r;
    }

    @Override // p000X.InterfaceC56026RuX
    public InspirationTimedElementParams BJl() {
        return this.A0O;
    }

    @Override // p000X.InterfaceC56026RuX
    public float BKK() {
        return this.A09;
    }

    @Override // p000X.InterfaceC56026RuX
    public String BLr() {
        return this.A0e;
    }

    @Override // p000X.InterfaceC56026RuX
    public /* bridge */ /* synthetic */ ImmutableList BMG() {
        return this.A0S;
    }

    @Override // p000X.InterfaceC56026RuX
    public float BOj() {
        return this.A0A;
    }

    @Override // p000X.InterfaceC56026RuX
    public boolean BXr() {
        return this.A0h;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationTextParams) {
                InspirationTextParams inspirationTextParams = (InspirationTextParams) obj;
                if (!C24750yX.areEqual(this.A0K, inspirationTextParams.A0K) || !C24750yX.areEqual(this.A0T, inspirationTextParams.A0T) || !C24750yX.areEqual(this.A0U, inspirationTextParams.A0U) || !C24750yX.areEqual(this.A0V, inspirationTextParams.A0V) || !C24750yX.areEqual(this.A0W, inspirationTextParams.A0W) || !C24750yX.areEqual(this.A0Z, inspirationTextParams.A0Z) || !C24750yX.areEqual(A01(), inspirationTextParams.A01()) || !C24750yX.areEqual(this.A0X, inspirationTextParams.A0X) || !C24750yX.areEqual(this.A0a, inspirationTextParams.A0a) || this.A0B != inspirationTextParams.A0B || this.A01 != inspirationTextParams.A01 || !C24750yX.areEqual(A04(), inspirationTextParams.A04()) || !C24750yX.areEqual(A02(), inspirationTextParams.A02()) || this.A0g != inspirationTextParams.A0g || this.A0h != inspirationTextParams.A0h || this.A0i != inspirationTextParams.A0i || this.A02 != inspirationTextParams.A02 || !C24750yX.areEqual(Ayc(), inspirationTextParams.Ayc()) || !C24750yX.areEqual(this.A0Y, inspirationTextParams.A0Y) || !C24750yX.areEqual(this.A0b, inspirationTextParams.A0b) || this.A03 != inspirationTextParams.A03 || this.A00 != inspirationTextParams.A00 || this.A0C != inspirationTextParams.A0C || this.A0D != inspirationTextParams.A0D || A00() != inspirationTextParams.A00() || !C24750yX.areEqual(this.A0c, inspirationTextParams.A0c) || this.A0E != inspirationTextParams.A0E || this.A04 != inspirationTextParams.A04 || this.A05 != inspirationTextParams.A05 || this.A06 != inspirationTextParams.A06 || this.A0j != inspirationTextParams.A0j || this.A0k != inspirationTextParams.A0k || this.A0l != inspirationTextParams.A0l || this.A0m != inspirationTextParams.A0m || this.A07 != inspirationTextParams.A07 || !C24750yX.areEqual(BEU(), inspirationTextParams.BEU()) || !C24750yX.areEqual(this.A0d, inspirationTextParams.A0d) || this.A0F != inspirationTextParams.A0F || !C24750yX.areEqual(this.A0R, inspirationTextParams.A0R) || this.A08 != inspirationTextParams.A08 || !C24750yX.areEqual(A03(), inspirationTextParams.A03()) || this.A0H != inspirationTextParams.A0H || !C24750yX.areEqual(this.A0O, inspirationTextParams.A0O) || this.A09 != inspirationTextParams.A09 || !C24750yX.areEqual(this.A0e, inspirationTextParams.A0e) || !C24750yX.areEqual(this.A0S, inspirationTextParams.A0S) || this.A0G != inspirationTextParams.A0G || this.A0A != inspirationTextParams.A0A) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC56026RuX
    public int getHeight() {
        return this.A0B;
    }

    @Override // p000X.InterfaceC56026RuX
    public int getWidth() {
        return this.A0G;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05((C2N6.A04(this.A0S, C2N6.A04(this.A0e, AbstractC36440HSv.A05(C2N6.A04(this.A0O, C2N6.A01(C2N6.A04(A03(), AbstractC36440HSv.A05(C2N6.A04(this.A0R, (C2N6.A04(this.A0d, C2N6.A04(BEU(), AbstractC36440HSv.A05(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05((C2N6.A04(this.A0c, (((((C2N6.A00(this.A00, AbstractC36440HSv.A05(C2N6.A04(this.A0b, C2N6.A04(this.A0Y, C2N6.A04(Ayc(), AbstractC36440HSv.A05(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(A02(), C2N6.A04(A04(), AbstractC36440HSv.A05((C2N6.A04(this.A0a, C2N6.A04(this.A0X, C2N6.A04(A01(), C2N6.A04(this.A0Z, C2N6.A04(this.A0W, C2N6.A04(this.A0V, C2N6.A04(this.A0U, C2N6.A04(this.A0T, C2N6.A03(this.A0K))))))))) * 31) + this.A0B, this.A01))), this.A0g), this.A0h), this.A0i), this.A02)))), this.A03)) * 31) + this.A0C) * 31) + this.A0D) * 31) + AbstractC165647oU.A08(A00())) * 31) + this.A0E, this.A04), this.A05), this.A06), this.A0j), this.A0k), this.A0l), this.A0m), this.A07))) * 31) + this.A0F), this.A08)), this.A0H)), this.A09))) * 31) + this.A0G, this.A0A);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A0K, i);
        AbstractC50866Og1.A13(parcel, this.A0T);
        AbstractC50866Og1.A13(parcel, this.A0U);
        AbstractC50866Og1.A13(parcel, this.A0V);
        AbstractC50866Og1.A13(parcel, this.A0W);
        C18P.A10(parcel, this.A0Z);
        InspirationFont inspirationFont = this.A0J;
        if (inspirationFont == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationFont.writeToParcel(parcel, i);
        }
        C18P.A0y(parcel, this.A0X);
        C18P.A10(parcel, this.A0a);
        parcel.writeInt(this.A0B);
        parcel.writeFloat(this.A01);
        AbstractC50866Og1.A12(parcel, this.A0P, i);
        InspirationGraphQLTextWithEntities inspirationGraphQLTextWithEntities = this.A0L;
        if (inspirationGraphQLTextWithEntities == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationGraphQLTextWithEntities.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0g ? 1 : 0);
        parcel.writeInt(this.A0h ? 1 : 0);
        parcel.writeInt(this.A0i ? 1 : 0);
        parcel.writeFloat(this.A02);
        AbstractC50866Og1.A12(parcel, this.A0Q, i);
        C18P.A0y(parcel, this.A0Y);
        parcel.writeString(this.A0b);
        parcel.writeFloat(this.A03);
        parcel.writeDouble(this.A00);
        parcel.writeInt(this.A0C);
        parcel.writeInt(this.A0D);
        C18P.A0x(parcel, this.A0I);
        parcel.writeString(this.A0c);
        parcel.writeInt(this.A0E);
        parcel.writeFloat(this.A04);
        parcel.writeFloat(this.A05);
        parcel.writeFloat(this.A06);
        parcel.writeInt(this.A0j ? 1 : 0);
        parcel.writeInt(this.A0k ? 1 : 0);
        parcel.writeInt(this.A0l ? 1 : 0);
        parcel.writeInt(this.A0m ? 1 : 0);
        parcel.writeFloat(this.A07);
        C18P.A0w(parcel, this.A0N, i);
        parcel.writeString(this.A0d);
        parcel.writeInt(this.A0F);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A0R);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((InspirationTextMention) c4ggA0a.next(), i);
        }
        parcel.writeFloat(this.A08);
        C18P.A0w(parcel, this.A0M, i);
        parcel.writeLong(this.A0H);
        InspirationTimedElementParams inspirationTimedElementParams = this.A0O;
        if (inspirationTimedElementParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationTimedElementParams.writeToParcel(parcel, i);
        }
        parcel.writeFloat(this.A09);
        parcel.writeString(this.A0e);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A0S);
        while (c4ggA0a2.hasNext()) {
            C18O.A0z(parcel, c4ggA0a2);
        }
        parcel.writeInt(this.A0G);
        parcel.writeFloat(this.A0A);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0f);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
