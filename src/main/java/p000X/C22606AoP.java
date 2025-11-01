package p000X;

import android.net.Uri;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.VisualCanvas;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.AoP */
/* loaded from: classes6.dex */
public final class C22606AoP {
    public int A00;
    public Uri A01;
    public VisualCanvas A02;
    public PsiToolQueryPlan A03;
    public C40316J9l A04;
    public CZ4 A05;
    public CZ4 A06;
    public CZ5 A07;
    public CQB A08;
    public C26217CYz A09;
    public E70 A0A;
    public CK0 A0B;
    public C40941JYv A0C;
    public D5S A0D;
    public CharSequence A0E;
    public Integer A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public Map A0L;
    public Map A0M;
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
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;

    public C22606AoP() {
        C25867CHn c25867CHn = C25867CHn.A00;
        Integer num = C0RG.A01;
        CK0 ck0 = CK0.A04;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        D5S d5s = new D5S(C25879CHz.A00, C17700kr.A00);
        AbstractC22357AkI.A1R(c25867CHn, 6, num);
        A09(c25867CHn, this, true);
        this.A01 = null;
        this.A0F = num;
        this.A0A = null;
        this.A0T = false;
        this.A0K = null;
        A0B(this, ck0, linkedHashMapA10, linkedHashMapA102);
        this.A07 = null;
        this.A0D = d5s;
        this.A05 = null;
        this.A06 = null;
        this.A09 = null;
        this.A0Y = false;
        this.A0C = null;
        this.A03 = null;
        this.A04 = null;
        A0A(this);
    }

    public static /* synthetic */ C22606AoP A00(VisualCanvas visualCanvas, PsiToolQueryPlan psiToolQueryPlan, C40316J9l c40316J9l, CZ4 cz4, CZ4 cz42, CZ5 cz5, CQB cqb, C26217CYz c26217CYz, E70 e70, C22606AoP c22606AoP, CK0 ck0, C40941JYv c40941JYv, D5S d5s, CharSequence charSequence, Integer num, String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        C40316J9l c40316J9l2 = c40316J9l;
        PsiToolQueryPlan psiToolQueryPlan2 = psiToolQueryPlan;
        CZ4 cz43 = cz42;
        CZ4 cz44 = cz4;
        CZ5 cz52 = cz5;
        boolean z11 = z10;
        boolean z12 = z9;
        C40941JYv c40941JYv2 = c40941JYv;
        boolean z13 = z8;
        C26217CYz c26217CYz2 = c26217CYz;
        D5S d5s2 = d5s;
        boolean z14 = z7;
        boolean z15 = z6;
        int i4 = i;
        String str6 = str5;
        String str7 = str;
        E70 e702 = e70;
        String str8 = str2;
        String str9 = str3;
        String str10 = str4;
        CharSequence charSequence2 = charSequence;
        boolean z16 = z4;
        CQB cqb2 = cqb;
        CK0 ck02 = ck0;
        boolean z17 = z;
        boolean z18 = z2;
        Integer num2 = num;
        boolean z19 = z3;
        boolean z20 = z5;
        if ((i2 & 1) != 0) {
            str7 = c22606AoP.A0H;
        }
        if ((i2 & 2) != 0) {
            str8 = c22606AoP.A0I;
        }
        if ((i2 & 4) != 0) {
            str9 = c22606AoP.A0G;
        }
        if ((i2 & 8) != 0) {
            str10 = c22606AoP.A0J;
        }
        if ((i2 & 16) != 0) {
            charSequence2 = c22606AoP.A0E;
        }
        if ((i2 & 32) != 0) {
            cqb2 = c22606AoP.A08;
        }
        if ((i2 & 64) != 0) {
            z17 = c22606AoP.A0Z;
        }
        if ((i2 & 128) != 0) {
            z18 = c22606AoP.A0U;
        }
        if ((i2 & 256) != 0) {
            z19 = c22606AoP.A0Q;
        }
        boolean z21 = c22606AoP.A0c;
        boolean z22 = c22606AoP.A0b;
        if ((i2 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            z16 = c22606AoP.A0R;
        }
        if ((i2 & 4096) != 0) {
            z20 = c22606AoP.A0O;
        }
        boolean z23 = c22606AoP.A0W;
        Uri uri = c22606AoP.A01;
        if ((i2 & Constants.LOAD_RESULT_PGO) != 0) {
            num2 = c22606AoP.A0F;
        }
        if ((i2 & 65536) != 0) {
            e702 = c22606AoP.A0A;
        }
        boolean z24 = c22606AoP.A0T;
        if ((i2 & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
            str6 = c22606AoP.A0K;
        }
        if ((i2 & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0) {
            i4 = c22606AoP.A00;
        }
        if ((i2 & Constants.LOAD_RESULT_NEED_REOPTIMIZATION) != 0) {
            ck02 = c22606AoP.A0B;
        }
        boolean z25 = c22606AoP.A0V;
        if ((i2 & 4194304) != 0) {
            z15 = c22606AoP.A0X;
        }
        Map map = c22606AoP.A0L;
        Map map2 = c22606AoP.A0M;
        if ((i2 & 33554432) != 0) {
            z14 = c22606AoP.A0N;
        }
        if ((i2 & 67108864) != 0) {
            cz52 = c22606AoP.A07;
        }
        if ((i2 & 134217728) != 0) {
            d5s2 = c22606AoP.A0D;
        }
        if ((i2 & 268435456) != 0) {
            cz44 = c22606AoP.A05;
        }
        if ((i2 & Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION) != 0) {
            cz43 = c22606AoP.A06;
        }
        if ((i2 & Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING) != 0) {
            c26217CYz2 = c22606AoP.A09;
        }
        if ((i2 & Integer.MIN_VALUE) != 0) {
            z13 = c22606AoP.A0Y;
        }
        if ((i3 & 1) != 0) {
            c40941JYv2 = c22606AoP.A0C;
        }
        if ((i3 & 2) != 0) {
            psiToolQueryPlan2 = c22606AoP.A03;
        }
        if ((i3 & 4) != 0) {
            c40316J9l2 = c22606AoP.A04;
        }
        if ((i3 & 8) != 0) {
            z12 = c22606AoP.A0P;
        }
        boolean z26 = (i3 & 16) != 0 ? c22606AoP.A0a : false;
        if ((i3 & 32) != 0) {
            z11 = c22606AoP.A0S;
        }
        if ((i3 & 64) != 0) {
            visualCanvas = c22606AoP.A02;
        }
        AbstractC165617oR.A1X(cqb2, 5, num2);
        C24750yX.A0G(ck02, 20);
        AbstractC22360AkL.A1S(map, map2);
        C24750yX.A0G(d5s2, 27);
        C22606AoP c22606AoP2 = new C22606AoP();
        c22606AoP2.A0H = str7;
        c22606AoP2.A0I = str8;
        c22606AoP2.A0G = str9;
        c22606AoP2.A0J = str10;
        c22606AoP2.A0E = charSequence2;
        c22606AoP2.A08 = cqb2;
        c22606AoP2.A0Z = z17;
        c22606AoP2.A0U = z18;
        c22606AoP2.A0Q = z19;
        c22606AoP2.A0c = z21;
        c22606AoP2.A0b = z22;
        c22606AoP2.A0R = z16;
        c22606AoP2.A0O = z20;
        c22606AoP2.A0W = z23;
        c22606AoP2.A01 = uri;
        c22606AoP2.A0F = num2;
        c22606AoP2.A0A = e702;
        c22606AoP2.A0T = z24;
        c22606AoP2.A0K = str6;
        c22606AoP2.A00 = i4;
        c22606AoP2.A0B = ck02;
        c22606AoP2.A0V = z25;
        c22606AoP2.A0X = z15;
        c22606AoP2.A0L = map;
        c22606AoP2.A0M = map2;
        c22606AoP2.A0N = z14;
        c22606AoP2.A07 = cz52;
        c22606AoP2.A0D = d5s2;
        c22606AoP2.A05 = cz44;
        c22606AoP2.A06 = cz43;
        c22606AoP2.A09 = c26217CYz2;
        c22606AoP2.A0Y = z13;
        c22606AoP2.A0C = c40941JYv2;
        c22606AoP2.A03 = psiToolQueryPlan2;
        c22606AoP2.A04 = c40316J9l2;
        c22606AoP2.A0P = z12;
        c22606AoP2.A0a = z26;
        c22606AoP2.A0S = z11;
        c22606AoP2.A02 = visualCanvas;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c22606AoP2;
    }

    public static void A09(CQB cqb, C22606AoP c22606AoP, boolean z) {
        c22606AoP.A0H = null;
        c22606AoP.A0I = null;
        c22606AoP.A0G = null;
        c22606AoP.A0J = null;
        c22606AoP.A0E = null;
        c22606AoP.A08 = cqb;
        c22606AoP.A0Z = false;
        c22606AoP.A0U = false;
        c22606AoP.A0Q = false;
        c22606AoP.A0c = false;
        c22606AoP.A0b = false;
        c22606AoP.A0R = false;
        c22606AoP.A0O = false;
        c22606AoP.A0W = z;
    }

    public static void A0A(C22606AoP c22606AoP) {
        c22606AoP.A0P = false;
        c22606AoP.A0a = false;
        c22606AoP.A0S = false;
        c22606AoP.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A0B(C22606AoP c22606AoP, CK0 ck0, Map map, Map map2) {
        c22606AoP.A00 = 0;
        c22606AoP.A0B = ck0;
        c22606AoP.A0V = false;
        c22606AoP.A0X = false;
        c22606AoP.A0L = map;
        c22606AoP.A0M = map2;
        c22606AoP.A0N = false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C22606AoP) {
                C22606AoP c22606AoP = (C22606AoP) obj;
                if (!C24750yX.areEqual(this.A0H, c22606AoP.A0H) || !C24750yX.areEqual(this.A0I, c22606AoP.A0I) || !C24750yX.areEqual(this.A0G, c22606AoP.A0G) || !C24750yX.areEqual(this.A0J, c22606AoP.A0J) || !C24750yX.areEqual(this.A0E, c22606AoP.A0E) || !C24750yX.areEqual(this.A08, c22606AoP.A08) || this.A0Z != c22606AoP.A0Z || this.A0U != c22606AoP.A0U || this.A0Q != c22606AoP.A0Q || this.A0c != c22606AoP.A0c || this.A0b != c22606AoP.A0b || this.A0R != c22606AoP.A0R || this.A0O != c22606AoP.A0O || this.A0W != c22606AoP.A0W || !C24750yX.areEqual(this.A01, c22606AoP.A01) || this.A0F != c22606AoP.A0F || !C24750yX.areEqual(this.A0A, c22606AoP.A0A) || this.A0T != c22606AoP.A0T || !C24750yX.areEqual(this.A0K, c22606AoP.A0K) || this.A00 != c22606AoP.A00 || this.A0B != c22606AoP.A0B || this.A0V != c22606AoP.A0V || this.A0X != c22606AoP.A0X || !C24750yX.areEqual(this.A0L, c22606AoP.A0L) || !C24750yX.areEqual(this.A0M, c22606AoP.A0M) || this.A0N != c22606AoP.A0N || !C24750yX.areEqual(this.A07, c22606AoP.A07) || !C24750yX.areEqual(this.A0D, c22606AoP.A0D) || !C24750yX.areEqual(this.A05, c22606AoP.A05) || !C24750yX.areEqual(this.A06, c22606AoP.A06) || !C24750yX.areEqual(this.A09, c22606AoP.A09) || this.A0Y != c22606AoP.A0Y || !C24750yX.areEqual(this.A0C, c22606AoP.A0C) || !C24750yX.areEqual(this.A03, c22606AoP.A03) || !C24750yX.areEqual(this.A04, c22606AoP.A04) || this.A0P != c22606AoP.A0P || this.A0a != c22606AoP.A0a || this.A0S != c22606AoP.A0S || !C24750yX.areEqual(this.A02, c22606AoP.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = (AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A08, ((((((((C18P.A05(this.A0H) * 31) + C18P.A05(this.A0I)) * 31) + C18P.A05(this.A0G)) * 31) + C18P.A05(this.A0J)) * 31) + AnonymousClass001.A00(this.A0E)) * 31), this.A0Z), this.A0U), this.A0Q), this.A0c), this.A0b), this.A0R), this.A0O), this.A0W) + AnonymousClass001.A00(this.A01)) * 31;
        int iIntValue = this.A0F.intValue();
        return AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((((AbstractC56782gY.A01((((((AnonymousClass002.A03(this.A0D, (AbstractC56782gY.A01(AnonymousClass002.A03(this.A0M, AnonymousClass002.A03(this.A0L, AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A0B, (((AbstractC56782gY.A01((AbstractC93754aD.A05(1 != iIntValue ? "SMALL" : "NORMAL", iIntValue, iA01) + AnonymousClass001.A00(this.A0A)) * 31, this.A0T) + C18P.A05(this.A0K)) * 31) + this.A00) * 31), this.A0V), this.A0X))), this.A0N) + AnonymousClass001.A00(this.A07)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A09)) * 31, this.A0Y) + AnonymousClass001.A00(this.A0C)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A04)) * 31, this.A0P), this.A0a), this.A0S) + AbstractC93734aB.A02(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiVoiceSessionUiState(persistedBotSpeakerId=");
        sbA0k.append(this.A0H);
        sbA0k.append(", realtimeBotSpeakerId=");
        sbA0k.append(this.A0I);
        sbA0k.append(", botTranscriptionToRender=");
        sbA0k.append(this.A0G);
        sbA0k.append(", userTranscriptionTextToRender=");
        sbA0k.append(this.A0J);
        sbA0k.append(", statusTextToRender=");
        sbA0k.append((Object) this.A0E);
        sbA0k.append(", voiceSessionStatus=");
        sbA0k.append(this.A08);
        sbA0k.append(", showInstructionText=");
        sbA0k.append(this.A0Z);
        sbA0k.append(", isUserInputMuted=");
        sbA0k.append(this.A0U);
        sbA0k.append(", isBotOutputMuted=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", wasUserInputMuted=");
        sbA0k.append(this.A0c);
        sbA0k.append(", wasBotOutputMuted=");
        sbA0k.append(this.A0b);
        sbA0k.append(", isBottomSheetExpanded=");
        sbA0k.append(this.A0R);
        sbA0k.append(", enableAudioButtons=");
        sbA0k.append(this.A0O);
        sbA0k.append(", isVideoTurnedOff=");
        sbA0k.append(this.A0W);
        sbA0k.append(", backgroundUri=");
        sbA0k.append(this.A01);
        sbA0k.append(", animationViewSize=");
        Integer num = this.A0F;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "SMALL" : "NORMAL" : StrictModeDI.empty);
        sbA0k.append(", multimodalUIState=");
        sbA0k.append(this.A0A);
        sbA0k.append(", isRenderableMultiModelResponse=");
        sbA0k.append(this.A0T);
        sbA0k.append(", voiceTextHint=");
        sbA0k.append(this.A0K);
        sbA0k.append(", voiceTextHintImpressionCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", composerState=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isVideoCallEnabled=");
        sbA0k.append(this.A0V);
        sbA0k.append(", micPermissionAccepted=");
        sbA0k.append(this.A0X);
        sbA0k.append(", ephemeralChatHistory=");
        sbA0k.append(this.A0L);
        sbA0k.append(", shouldHaveLoadedTvMap=");
        sbA0k.append(this.A0M);
        sbA0k.append(", dismissTransparencyNuxBanner=");
        sbA0k.append(this.A0N);
        sbA0k.append(", transparencyData=");
        sbA0k.append(this.A07);
        sbA0k.append(", conversationStartersResult=");
        sbA0k.append(this.A0D);
        sbA0k.append(", ltmDisclosureData=");
        sbA0k.append(this.A05);
        sbA0k.append(", ltmMemoryUpdateData=");
        sbA0k.append(this.A06);
        sbA0k.append(", memoryUIState=");
        sbA0k.append(this.A09);
        sbA0k.append(", scrolledAwayFromRing=");
        sbA0k.append(this.A0Y);
        sbA0k.append(", bizAgentAttachmentResult=");
        sbA0k.append(this.A0C);
        sbA0k.append(", psiQueryPlan=");
        sbA0k.append(this.A03);
        sbA0k.append(", psiVoiceData=");
        sbA0k.append(this.A04);
        sbA0k.append(", hasSentPsiMessages=");
        sbA0k.append(this.A0P);
        sbA0k.append(", skipUserTranscriptionRender=");
        sbA0k.append(this.A0a);
        sbA0k.append(", isFirstFrameRendered=");
        sbA0k.append(this.A0S);
        sbA0k.append(", ugcVisualCanvas=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
