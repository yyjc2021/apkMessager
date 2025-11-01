package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.inspiration.model.attribution.InspirationEffectAttribution;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.videocodec.effects.model.MsqrdGLConfig;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165647oU;
import p000X.AbstractC36434HSp;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C23861BOo;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.ECF;
import p000X.ECJ;
import p000X.EnumC32473FLp;
import p000X.EnumC39391nP;
import p000X.PgH;
import p000X.PgT;
import p000X.PhE;
import p000X.QXb;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationEffect implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(62);
    public double A00;
    public PgH A01;
    public EnumC32473FLp A02;
    public PgT A03;
    public InspirationEffectManifest A04;
    public InspirationEffectAttribution A05;
    public MediaData A06;
    public C23861BOo A07;
    public MsqrdGLConfig A08;
    public ImmutableList A09;
    public ImmutableList A0A;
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
        /* JADX WARN: Removed duplicated region for block: B:132:0x0018 A[Catch: Exception -> 0x02a2, TryCatch #0 {Exception -> 0x02a2, blocks: (B:128:0x0005, B:130:0x000d, B:131:0x0015, B:132:0x0018, B:136:0x0025, B:138:0x002d, B:139:0x0034, B:141:0x003d, B:142:0x0044, B:144:0x004c, B:145:0x0053, B:147:0x005b, B:148:0x0062, B:150:0x006a, B:151:0x0076, B:153:0x007e, B:154:0x0085, B:156:0x008e, B:157:0x009e, B:159:0x00a6, B:160:0x00b3, B:162:0x00bb, B:163:0x00c3, B:165:0x00cb, B:166:0x00d7, B:168:0x00df, B:169:0x00eb, B:171:0x00f3, B:172:0x00fb, B:174:0x0103, B:175:0x010b, B:177:0x0117, B:178:0x011f, B:180:0x0127, B:181:0x012f, B:183:0x0137, B:184:0x0143, B:186:0x014b, B:187:0x0153, B:189:0x015c, B:190:0x016a, B:192:0x0172, B:193:0x017e, B:195:0x0186, B:196:0x0191, B:198:0x0199, B:199:0x01a1, B:201:0x01a9, B:202:0x01b5, B:204:0x01bd, B:205:0x01c5, B:207:0x01cd, B:208:0x01d5, B:210:0x01de, B:211:0x01e6, B:213:0x01ee, B:214:0x01fa, B:216:0x0202, B:217:0x020a, B:219:0x0212, B:220:0x021a, B:222:0x0222, B:223:0x022a, B:225:0x0232, B:226:0x023f, B:228:0x024b, B:229:0x0258, B:231:0x0260, B:232:0x0268, B:234:0x0270, B:235:0x0278, B:237:0x0280, B:238:0x028c, B:240:0x0294, B:133:0x001b), top: B:246:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QXb qXb = new QXb();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2097535680:
                                if (!strA0q.equals("selected_media")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    qXb.A06 = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    break;
                                }
                            case -2049852112:
                                if (strA0q.equals("gradient_direction")) {
                                    qXb.A02 = (EnumC32473FLp) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC32473FLp.class);
                                    break;
                                }
                                break;
                            case -1804853186:
                                if (strA0q.equals("is_media_effect_saved_for_inspiration")) {
                                    qXb.A0V = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1716261559:
                                if (strA0q.equals("ranking_score")) {
                                    qXb.A00 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case -1476702881:
                                if (strA0q.equals(AbstractC93724aA.A00(153))) {
                                    ImmutableList immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    qXb.A09 = immutableListA0X;
                                    C2N6.A07(immutableListA0X, "gradientColors");
                                    break;
                                }
                                break;
                            case -1468661111:
                                if (strA0q.equals("effect_id")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    qXb.A0F = strA04;
                                    C2N6.A07(strA04, "effectId");
                                    break;
                                }
                                break;
                            case -1462788130:
                                if (strA0q.equals("preview_video_thumbnail_uri")) {
                                    qXb.A0I = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1337586391:
                                if (strA0q.equals("raas_request_id")) {
                                    qXb.A0K = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1179762421:
                                if (strA0q.equals("is_new")) {
                                    qXb.A0W = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1094048476:
                                if (strA0q.equals("prefetch_decision")) {
                                    qXb.A01 = (PgH) AbstractC39481nm.A03(abstractC78133k5, c4mv, PgH.class);
                                    break;
                                }
                                break;
                            case -1026561853:
                                if (strA0q.equals("uses_flm_capability")) {
                                    qXb.A0Y = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -950827963:
                                if (strA0q.equals("is_effect_containing_text")) {
                                    qXb.A0S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -885627026:
                                if (strA0q.equals("is_first_party_effect")) {
                                    qXb.A0T = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -702490339:
                                if (strA0q.equals("effect_manifest")) {
                                    qXb.A04 = (InspirationEffectManifest) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationEffectManifest.class);
                                    break;
                                }
                                break;
                            case -7481350:
                                if (strA0q.equals("selected_media_source")) {
                                    qXb.A0L = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3355:
                                if (strA0q.equals("id")) {
                                    String strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    qXb.A0H = strA042;
                                    C2N6.A07(strA042, "id");
                                    break;
                                }
                                break;
                            case 3344108:
                                if (strA0q.equals("mask")) {
                                    qXb.A08 = (MsqrdGLConfig) AbstractC39481nm.A03(abstractC78133k5, c4mv, MsqrdGLConfig.class);
                                    break;
                                }
                                break;
                            case 8688281:
                                if (strA0q.equals("tracking_string")) {
                                    String strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    qXb.A0O = strA043;
                                    C2N6.A07(strA043, "trackingString");
                                    break;
                                }
                                break;
                            case 74209027:
                                if (strA0q.equals("should_prefetch")) {
                                    qXb.A0X = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 97692013:
                                if (strA0q.equals("frame")) {
                                    qXb.A07 = (C23861BOo) AbstractC39481nm.A03(abstractC78133k5, c4mv, C23861BOo.class);
                                    break;
                                }
                                break;
                            case 115008749:
                                if (strA0q.equals("attribution_text")) {
                                    qXb.A0C = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 166185265:
                                if (strA0q.equals(AbstractC36434HSp.A00(MinidumpReader.MODULE_FULL_SIZE))) {
                                    qXb.A0Q = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 256772561:
                                if (strA0q.equals("is_logging_disabled")) {
                                    qXb.A0U = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 734955324:
                                if (strA0q.equals("is_effect_age_restricted_from_viewer")) {
                                    qXb.A0R = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 837971229:
                                if (strA0q.equals("save_source")) {
                                    qXb.A03 = (PgT) AbstractC39481nm.A03(abstractC78133k5, c4mv, PgT.class);
                                    break;
                                }
                                break;
                            case 964941521:
                                if (strA0q.equals("effect_attribution")) {
                                    qXb.A05 = (InspirationEffectAttribution) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationEffectAttribution.class);
                                    break;
                                }
                                break;
                            case 980852639:
                                if (strA0q.equals("has_audio_effect")) {
                                    qXb.A0P = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1447904541:
                                if (strA0q.equals("effect_type_label")) {
                                    String strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    qXb.A0G = strA044;
                                    C2N6.A07(strA044, "effectTypeLabel");
                                    break;
                                }
                                break;
                            case 1585575718:
                                if (strA0q.equals("supported_capture_modes")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, PhE.class);
                                    qXb.A0A = immutableListA01;
                                    C2N6.A07(immutableListA01, "supportedCaptureModes");
                                    break;
                                }
                                break;
                            case 1615086568:
                                if (strA0q.equals("display_name")) {
                                    qXb.A0E = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1634479413:
                                if (strA0q.equals("prompt_type")) {
                                    String strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    qXb.A0J = strA045;
                                    C2N6.A07(strA045, "promptType");
                                    break;
                                }
                                break;
                            case 1637245943:
                                if (strA0q.equals("square_thumbnail_uri")) {
                                    qXb.A0M = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1746464963:
                                if (strA0q.equals("accessibility_label")) {
                                    qXb.A0B = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1825632153:
                                if (strA0q.equals("thumbnail_uri")) {
                                    qXb.A0N = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1929643993:
                                if (strA0q.equals("attribution_thumbnail_uri")) {
                                    qXb.A0D = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationEffect.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationEffect(qXb);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationEffect inspirationEffect = (InspirationEffect) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "accessibility_label", inspirationEffect.A0B);
            AbstractC39481nm.A0E(c4mk, "attribution_text", inspirationEffect.A0C);
            AbstractC39481nm.A0E(c4mk, "attribution_thumbnail_uri", inspirationEffect.A0D);
            AbstractC39481nm.A0E(c4mk, "display_name", inspirationEffect.A0E);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffect.A05, "effect_attribution");
            AbstractC39481nm.A0E(c4mk, "effect_id", inspirationEffect.A0F);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffect.A04, "effect_manifest");
            AbstractC39481nm.A0E(c4mk, "effect_type_label", inspirationEffect.A0G);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffect.A07, "frame");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, AbstractC93724aA.A00(153), inspirationEffect.A09);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffect.A02, "gradient_direction");
            boolean z = inspirationEffect.A0P;
            c4mk.A16("has_audio_effect");
            c4mk.A1D(z);
            String strA00 = AbstractC36434HSp.A00(MinidumpReader.MODULE_FULL_SIZE);
            boolean z2 = inspirationEffect.A0Q;
            c4mk.A16(strA00);
            c4mk.A1D(z2);
            AbstractC39481nm.A0E(c4mk, "id", inspirationEffect.A0H);
            boolean z3 = inspirationEffect.A0R;
            c4mk.A16("is_effect_age_restricted_from_viewer");
            c4mk.A1D(z3);
            boolean z4 = inspirationEffect.A0S;
            c4mk.A16("is_effect_containing_text");
            c4mk.A1D(z4);
            boolean z5 = inspirationEffect.A0T;
            c4mk.A16("is_first_party_effect");
            c4mk.A1D(z5);
            boolean z6 = inspirationEffect.A0U;
            c4mk.A16("is_logging_disabled");
            c4mk.A1D(z6);
            boolean z7 = inspirationEffect.A0V;
            c4mk.A16("is_media_effect_saved_for_inspiration");
            c4mk.A1D(z7);
            boolean z8 = inspirationEffect.A0W;
            c4mk.A16("is_new");
            c4mk.A1D(z8);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffect.A08, "mask");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffect.A01, "prefetch_decision");
            AbstractC39481nm.A0E(c4mk, "preview_video_thumbnail_uri", inspirationEffect.A0I);
            AbstractC39481nm.A0E(c4mk, "prompt_type", inspirationEffect.A0J);
            AbstractC39481nm.A0E(c4mk, "raas_request_id", inspirationEffect.A0K);
            double d = inspirationEffect.A00;
            c4mk.A16("ranking_score");
            c4mk.A0o(d);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffect.A03, "save_source");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffect.A06, "selected_media");
            AbstractC39481nm.A0E(c4mk, "selected_media_source", inspirationEffect.A0L);
            boolean z9 = inspirationEffect.A0X;
            c4mk.A16("should_prefetch");
            c4mk.A1D(z9);
            AbstractC39481nm.A0E(c4mk, "square_thumbnail_uri", inspirationEffect.A0M);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "supported_capture_modes", inspirationEffect.A0A);
            AbstractC39481nm.A0E(c4mk, "thumbnail_uri", inspirationEffect.A0N);
            AbstractC39481nm.A0E(c4mk, "tracking_string", inspirationEffect.A0O);
            AbstractC50866Og1.A1I(c4mk, "uses_flm_capability", inspirationEffect.A0Y);
        }
    }

    public InspirationEffect(QXb qXb) {
        this.A0B = qXb.A0B;
        this.A0C = qXb.A0C;
        this.A0D = qXb.A0D;
        this.A0E = qXb.A0E;
        this.A05 = qXb.A05;
        String str = qXb.A0F;
        C2N6.A07(str, "effectId");
        this.A0F = str;
        this.A04 = qXb.A04;
        String str2 = qXb.A0G;
        C2N6.A07(str2, "effectTypeLabel");
        this.A0G = str2;
        this.A07 = qXb.A07;
        ImmutableList immutableList = qXb.A09;
        C2N6.A07(immutableList, "gradientColors");
        this.A09 = immutableList;
        this.A02 = qXb.A02;
        this.A0P = qXb.A0P;
        this.A0Q = qXb.A0Q;
        String str3 = qXb.A0H;
        ECF.A1W(str3);
        this.A0H = str3;
        this.A0R = qXb.A0R;
        this.A0S = qXb.A0S;
        this.A0T = qXb.A0T;
        this.A0U = qXb.A0U;
        this.A0V = qXb.A0V;
        this.A0W = qXb.A0W;
        this.A08 = qXb.A08;
        this.A01 = qXb.A01;
        this.A0I = qXb.A0I;
        String str4 = qXb.A0J;
        C2N6.A07(str4, "promptType");
        this.A0J = str4;
        this.A0K = qXb.A0K;
        this.A00 = qXb.A00;
        this.A03 = qXb.A03;
        this.A06 = qXb.A06;
        this.A0L = qXb.A0L;
        this.A0X = qXb.A0X;
        this.A0M = qXb.A0M;
        ImmutableList immutableList2 = qXb.A0A;
        C2N6.A07(immutableList2, "supportedCaptureModes");
        this.A0A = immutableList2;
        this.A0N = qXb.A0N;
        String str5 = qXb.A0O;
        C2N6.A07(str5, "trackingString");
        this.A0O = str5;
        this.A0Y = qXb.A0Y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationEffect) {
                InspirationEffect inspirationEffect = (InspirationEffect) obj;
                if (!C24750yX.areEqual(this.A0B, inspirationEffect.A0B) || !C24750yX.areEqual(this.A0C, inspirationEffect.A0C) || !C24750yX.areEqual(this.A0D, inspirationEffect.A0D) || !C24750yX.areEqual(this.A0E, inspirationEffect.A0E) || !C24750yX.areEqual(this.A05, inspirationEffect.A05) || !C24750yX.areEqual(this.A0F, inspirationEffect.A0F) || !C24750yX.areEqual(this.A04, inspirationEffect.A04) || !C24750yX.areEqual(this.A0G, inspirationEffect.A0G) || !C24750yX.areEqual(this.A07, inspirationEffect.A07) || !C24750yX.areEqual(this.A09, inspirationEffect.A09) || this.A02 != inspirationEffect.A02 || this.A0P != inspirationEffect.A0P || this.A0Q != inspirationEffect.A0Q || !C24750yX.areEqual(this.A0H, inspirationEffect.A0H) || this.A0R != inspirationEffect.A0R || this.A0S != inspirationEffect.A0S || this.A0T != inspirationEffect.A0T || this.A0U != inspirationEffect.A0U || this.A0V != inspirationEffect.A0V || this.A0W != inspirationEffect.A0W || !C24750yX.areEqual(this.A08, inspirationEffect.A08) || this.A01 != inspirationEffect.A01 || !C24750yX.areEqual(this.A0I, inspirationEffect.A0I) || !C24750yX.areEqual(this.A0J, inspirationEffect.A0J) || !C24750yX.areEqual(this.A0K, inspirationEffect.A0K) || this.A00 != inspirationEffect.A00 || this.A03 != inspirationEffect.A03 || !C24750yX.areEqual(this.A06, inspirationEffect.A06) || !C24750yX.areEqual(this.A0L, inspirationEffect.A0L) || this.A0X != inspirationEffect.A0X || !C24750yX.areEqual(this.A0M, inspirationEffect.A0M) || !C24750yX.areEqual(this.A0A, inspirationEffect.A0A) || !C24750yX.areEqual(this.A0N, inspirationEffect.A0N) || !C24750yX.areEqual(this.A0O, inspirationEffect.A0O) || this.A0Y != inspirationEffect.A0Y) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A0O, C2N6.A04(this.A0N, C2N6.A04(this.A0A, C2N6.A04(this.A0M, C2N6.A02(C2N6.A04(this.A0L, C2N6.A04(this.A06, (C2N6.A00(this.A00, C2N6.A04(this.A0K, C2N6.A04(this.A0J, C2N6.A04(this.A0I, (C2N6.A04(this.A08, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0H, C2N6.A02(C2N6.A02((C2N6.A04(this.A09, C2N6.A04(this.A07, C2N6.A04(this.A0G, C2N6.A04(this.A04, C2N6.A04(this.A0F, C2N6.A04(this.A05, C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A03(this.A0B)))))))))) * 31) + AbstractC165647oU.A08(this.A02), this.A0P), this.A0Q)), this.A0R), this.A0S), this.A0T), this.A0U), this.A0V), this.A0W)) * 31) + AbstractC165647oU.A08(this.A01))))) * 31) + ECJ.A01(this.A03))), this.A0X))))), this.A0Y);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A0B);
        C18P.A10(parcel, this.A0C);
        C18P.A10(parcel, this.A0D);
        C18P.A10(parcel, this.A0E);
        InspirationEffectAttribution inspirationEffectAttribution = this.A05;
        if (inspirationEffectAttribution == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationEffectAttribution.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A0F);
        C18P.A0w(parcel, this.A04, i);
        parcel.writeString(this.A0G);
        AbstractC44815L6u.A0x(parcel, this.A07);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A09);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        C18P.A0x(parcel, this.A02);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeString(this.A0H);
        parcel.writeInt(this.A0R ? 1 : 0);
        parcel.writeInt(this.A0S ? 1 : 0);
        parcel.writeInt(this.A0T ? 1 : 0);
        parcel.writeInt(this.A0U ? 1 : 0);
        parcel.writeInt(this.A0V ? 1 : 0);
        parcel.writeInt(this.A0W ? 1 : 0);
        MsqrdGLConfig msqrdGLConfig = this.A08;
        if (msqrdGLConfig == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            msqrdGLConfig.writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A01);
        C18P.A10(parcel, this.A0I);
        parcel.writeString(this.A0J);
        C18P.A10(parcel, this.A0K);
        parcel.writeDouble(this.A00);
        C18P.A0x(parcel, this.A03);
        AbstractC50866Og1.A0z(parcel, this.A06, i);
        C18P.A10(parcel, this.A0L);
        parcel.writeInt(this.A0X ? 1 : 0);
        C18P.A10(parcel, this.A0M);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A0A);
        while (c4ggA0a2.hasNext()) {
            AbstractC93734aB.A1J(parcel, (PhE) c4ggA0a2.next());
        }
        C18P.A10(parcel, this.A0N);
        parcel.writeString(this.A0O);
        parcel.writeInt(this.A0Y ? 1 : 0);
    }

    public InspirationEffect(PgH pgH, EnumC32473FLp enumC32473FLp, C23861BOo c23861BOo, MsqrdGLConfig msqrdGLConfig, ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, double d, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.A0B = str;
        this.A0C = str2;
        this.A0D = str3;
        this.A0E = str4;
        this.A05 = null;
        C2N6.A07(str5, "effectId");
        this.A0F = str5;
        this.A04 = null;
        C2N6.A07(str6, "effectTypeLabel");
        this.A0G = str6;
        this.A07 = c23861BOo;
        C2N6.A07(immutableList, "gradientColors");
        this.A09 = immutableList;
        this.A02 = enumC32473FLp;
        this.A0P = z;
        this.A0Q = z2;
        this.A0H = str7;
        this.A0R = false;
        this.A0S = z3;
        this.A0T = z4;
        this.A0U = z5;
        this.A0V = z6;
        this.A0W = z7;
        this.A08 = msqrdGLConfig;
        this.A01 = pgH;
        this.A0I = str8;
        C2N6.A07(str9, "promptType");
        this.A0J = str9;
        this.A0K = null;
        this.A00 = d;
        this.A03 = null;
        this.A06 = null;
        this.A0L = "camera_roll";
        this.A0X = z8;
        this.A0M = str10;
        C2N6.A07(immutableList2, "supportedCaptureModes");
        this.A0A = immutableList2;
        this.A0N = str11;
        C2N6.A07(str12, "trackingString");
        this.A0O = str12;
        this.A0Y = z9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
