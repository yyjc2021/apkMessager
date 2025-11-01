package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.secure.strictmodedi.StrictModeDI;
import redex.C$StoreFenceHelper;

/* renamed from: X.JuE */
/* loaded from: classes8.dex */
public final class C42034JuE {
    public float A00;
    public float A01;
    public int A02;
    public long A03;
    public C40343JAm A04;
    public C40343JAm A05;
    public J9T A06;
    public CharSequence A07;
    public CharSequence A08;
    public CharSequence A09;
    public Float A0A;
    public Integer A0B;
    public Long A0C;
    public Long A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public InterfaceC60216UDy A0J;
    public InterfaceC60216UDy A0K;
    public InterfaceC60216UDy A0L;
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
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;

    public static /* synthetic */ C42034JuE A00(C40343JAm c40343JAm, C40343JAm c40343JAm2, J9T j9t, C42034JuE c42034JuE, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Float f, Integer num, Long l, Long l2, String str, String str2, String str3, String str4, InterfaceC60216UDy interfaceC60216UDy, InterfaceC60216UDy interfaceC60216UDy2, InterfaceC60216UDy interfaceC60216UDy3, float f2, float f3, int i, int i2, int i3, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        C40343JAm c40343JAm3 = c40343JAm2;
        Float f4 = f;
        CharSequence charSequence4 = charSequence3;
        CharSequence charSequence5 = charSequence2;
        Integer num2 = num;
        CharSequence charSequence6 = charSequence;
        C40343JAm c40343JAm4 = c40343JAm;
        J9T j9t2 = j9t;
        boolean z17 = z16;
        long j2 = j;
        InterfaceC60216UDy interfaceC60216UDy4 = interfaceC60216UDy;
        boolean z18 = z9;
        boolean z19 = z3;
        int i4 = i;
        InterfaceC60216UDy interfaceC60216UDy5 = interfaceC60216UDy2;
        Long l3 = l;
        boolean z20 = z14;
        boolean z21 = z5;
        boolean z22 = z2;
        float f5 = f2;
        boolean z23 = z10;
        boolean z24 = z13;
        boolean z25 = z;
        String str5 = str2;
        String str6 = str;
        boolean z26 = z6;
        String str7 = str3;
        float f6 = f3;
        boolean z27 = z11;
        Long l4 = l2;
        boolean z28 = z15;
        boolean z29 = z7;
        boolean z30 = z8;
        boolean z31 = z4;
        boolean z32 = z12;
        InterfaceC60216UDy interfaceC60216UDy6 = interfaceC60216UDy3;
        String str8 = str4;
        if ((i2 & 1) != 0) {
            str6 = c42034JuE.A0H;
        }
        if ((i2 & 2) != 0) {
            str5 = c42034JuE.A0I;
        }
        if ((i2 & 4) != 0) {
            z25 = c42034JuE.A0S;
        }
        if ((i2 & 8) != 0) {
            j2 = c42034JuE.A03;
        }
        if ((i2 & 16) != 0) {
            f5 = c42034JuE.A01;
        }
        if ((i2 & 32) != 0) {
            z22 = c42034JuE.A0f;
        }
        if ((i2 & 64) != 0) {
            f6 = c42034JuE.A00;
        }
        if ((i2 & 128) != 0) {
            interfaceC60216UDy4 = c42034JuE.A0J;
        }
        if ((i2 & 256) != 0) {
            i4 = c42034JuE.A02;
        }
        boolean z33 = (i2 & 512) != 0 ? c42034JuE.A0d : false;
        if ((i2 & 1024) != 0) {
            z19 = c42034JuE.A0e;
        }
        String str9 = c42034JuE.A0G;
        if ((i2 & 4096) != 0) {
            interfaceC60216UDy5 = c42034JuE.A0L;
        }
        if ((i2 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
            j9t2 = c42034JuE.A06;
        }
        if ((i2 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
            interfaceC60216UDy6 = c42034JuE.A0K;
        }
        if ((i2 & Constants.LOAD_RESULT_PGO) != 0) {
            c40343JAm4 = c42034JuE.A04;
        }
        if ((i2 & 65536) != 0) {
            z31 = c42034JuE.A0O;
        }
        if ((i2 & 131072) != 0) {
            z21 = c42034JuE.A0Q;
        }
        if ((i2 & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
            charSequence6 = c42034JuE.A07;
        }
        if ((i2 & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0) {
            num2 = c42034JuE.A0B;
        }
        if ((i2 & Constants.LOAD_RESULT_NEED_REOPTIMIZATION) != 0) {
            z26 = c42034JuE.A0M;
        }
        if ((i2 & 2097152) != 0) {
            charSequence5 = c42034JuE.A09;
        }
        if ((i2 & 4194304) != 0) {
            charSequence4 = c42034JuE.A08;
        }
        if ((i2 & DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE) != 0) {
            str7 = c42034JuE.A0E;
        }
        boolean z34 = (i2 & EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING) != 0 ? c42034JuE.A0g : false;
        if ((i2 & 33554432) != 0) {
            f4 = c42034JuE.A0A;
        }
        if ((i2 & 67108864) != 0) {
            l3 = c42034JuE.A0C;
        }
        if ((i2 & 134217728) != 0) {
            l4 = c42034JuE.A0D;
        }
        if ((i2 & 268435456) != 0) {
            z29 = c42034JuE.A0c;
        }
        boolean z35 = c42034JuE.A0V;
        if ((i2 & Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING) != 0) {
            z30 = c42034JuE.A0N;
        }
        if ((i2 & Integer.MIN_VALUE) != 0) {
            z18 = c42034JuE.A0U;
        }
        if ((i3 & 1) != 0) {
            z23 = c42034JuE.A0R;
        }
        if ((i3 & 2) != 0) {
            z27 = c42034JuE.A0P;
        }
        if ((i3 & 4) != 0) {
            z32 = c42034JuE.A0b;
        }
        if ((i3 & 8) != 0) {
            z24 = c42034JuE.A0Y;
        }
        if ((i3 & 16) != 0) {
            z20 = c42034JuE.A0X;
        }
        if ((i3 & 32) != 0) {
            z28 = c42034JuE.A0Z;
        }
        boolean z36 = (i3 & 64) != 0 ? c42034JuE.A0W : false;
        if ((i3 & 128) != 0) {
            str8 = c42034JuE.A0F;
        }
        boolean z37 = c42034JuE.A0T;
        if ((i3 & 512) != 0) {
            c40343JAm3 = c42034JuE.A05;
        }
        if ((i3 & 1024) != 0) {
            z17 = c42034JuE.A0a;
        }
        AbstractC165617oR.A1W(interfaceC60216UDy4, 7, interfaceC60216UDy5);
        C24750yX.A0G(interfaceC60216UDy6, 14);
        C24750yX.A0G(charSequence6, 18);
        C24750yX.A0G(num2, 19);
        AbstractC22357AkI.A1S(charSequence5, 21, charSequence4);
        C24750yX.A0G(str7, 23);
        C42034JuE c42034JuE2 = new C42034JuE();
        c42034JuE2.A0H = str6;
        c42034JuE2.A0I = str5;
        c42034JuE2.A0S = z25;
        c42034JuE2.A03 = j2;
        c42034JuE2.A01 = f5;
        c42034JuE2.A0f = z22;
        c42034JuE2.A00 = f6;
        c42034JuE2.A0J = interfaceC60216UDy4;
        c42034JuE2.A02 = i4;
        c42034JuE2.A0d = z33;
        c42034JuE2.A0e = z19;
        c42034JuE2.A0G = str9;
        c42034JuE2.A0L = interfaceC60216UDy5;
        c42034JuE2.A06 = j9t2;
        c42034JuE2.A0K = interfaceC60216UDy6;
        c42034JuE2.A04 = c40343JAm4;
        c42034JuE2.A0O = z31;
        c42034JuE2.A0Q = z21;
        c42034JuE2.A07 = charSequence6;
        c42034JuE2.A0B = num2;
        c42034JuE2.A0M = z26;
        c42034JuE2.A09 = charSequence5;
        c42034JuE2.A08 = charSequence4;
        c42034JuE2.A0E = str7;
        c42034JuE2.A0g = z34;
        c42034JuE2.A0A = f4;
        c42034JuE2.A0C = l3;
        c42034JuE2.A0D = l4;
        c42034JuE2.A0c = z29;
        c42034JuE2.A0V = z35;
        c42034JuE2.A0N = z30;
        c42034JuE2.A0U = z18;
        c42034JuE2.A0R = z23;
        c42034JuE2.A0P = z27;
        c42034JuE2.A0b = z32;
        c42034JuE2.A0Y = z24;
        c42034JuE2.A0X = z20;
        c42034JuE2.A0Z = z28;
        c42034JuE2.A0W = z36;
        c42034JuE2.A0F = str8;
        c42034JuE2.A0T = z37;
        c42034JuE2.A05 = c40343JAm3;
        c42034JuE2.A0a = z17;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c42034JuE2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42034JuE) {
                C42034JuE c42034JuE = (C42034JuE) obj;
                if (!C24750yX.areEqual(this.A0H, c42034JuE.A0H) || !C24750yX.areEqual(this.A0I, c42034JuE.A0I) || this.A0S != c42034JuE.A0S || this.A03 != c42034JuE.A03 || Float.compare(this.A01, c42034JuE.A01) != 0 || this.A0f != c42034JuE.A0f || Float.compare(this.A00, c42034JuE.A00) != 0 || !C24750yX.areEqual(this.A0J, c42034JuE.A0J) || this.A02 != c42034JuE.A02 || this.A0d != c42034JuE.A0d || this.A0e != c42034JuE.A0e || !C24750yX.areEqual(this.A0G, c42034JuE.A0G) || !C24750yX.areEqual(this.A0L, c42034JuE.A0L) || !C24750yX.areEqual(this.A06, c42034JuE.A06) || !C24750yX.areEqual(this.A0K, c42034JuE.A0K) || !C24750yX.areEqual(this.A04, c42034JuE.A04) || this.A0O != c42034JuE.A0O || this.A0Q != c42034JuE.A0Q || !C24750yX.areEqual(this.A07, c42034JuE.A07) || this.A0B != c42034JuE.A0B || this.A0M != c42034JuE.A0M || !C24750yX.areEqual(this.A09, c42034JuE.A09) || !C24750yX.areEqual(this.A08, c42034JuE.A08) || !C24750yX.areEqual(this.A0E, c42034JuE.A0E) || this.A0g != c42034JuE.A0g || !C24750yX.areEqual(this.A0A, c42034JuE.A0A) || !C24750yX.areEqual(this.A0C, c42034JuE.A0C) || !C24750yX.areEqual(this.A0D, c42034JuE.A0D) || this.A0c != c42034JuE.A0c || this.A0V != c42034JuE.A0V || this.A0N != c42034JuE.A0N || this.A0U != c42034JuE.A0U || this.A0R != c42034JuE.A0R || this.A0P != c42034JuE.A0P || this.A0b != c42034JuE.A0b || this.A0Y != c42034JuE.A0Y || this.A0X != c42034JuE.A0X || this.A0Z != c42034JuE.A0Z || this.A0W != c42034JuE.A0W || !C24750yX.areEqual(this.A0F, c42034JuE.A0F) || this.A0T != c42034JuE.A0T || !C24750yX.areEqual(this.A05, c42034JuE.A05) || this.A0a != c42034JuE.A0a) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.A07, AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass002.A03(this.A0K, (AnonymousClass002.A03(this.A0L, (AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass002.A03(this.A0J, C18N.A01(AbstractC56782gY.A01(C18N.A01(AbstractC22364AkP.A00(this.A03, AbstractC56782gY.A01(((C18P.A05(this.A0H) * 31) + C18P.A05(this.A0I)) * 31, this.A0S)), this.A01), this.A0f), this.A00)) + this.A02) * 31, this.A0d), this.A0e) + C18P.A05(this.A0G)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A04)) * 31, this.A0O), this.A0Q));
        Integer num = this.A0B;
        return AbstractC93734aB.A00((AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((((AbstractC56782gY.A01(AnonymousClass001.A04(this.A0E, AnonymousClass002.A03(this.A08, AnonymousClass002.A03(this.A09, AbstractC56782gY.A01(AbstractC36440HSv.A0A(num, JHE.A00(num), iA03), this.A0M)))), this.A0g) + AnonymousClass001.A00(this.A0A)) * 31) + AnonymousClass001.A00(this.A0C)) * 31) + AnonymousClass001.A00(this.A0D)) * 31, this.A0c), this.A0V), this.A0N), this.A0U), this.A0R), this.A0P), this.A0b), this.A0Y), this.A0X), this.A0Z), this.A0W) + C18P.A05(this.A0F)) * 31, this.A0T) + AbstractC93734aB.A02(this.A05)) * 31, this.A0a);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UiState(videoId=");
        sbA0k.append(this.A0H);
        sbA0k.append(", videoUrl=");
        sbA0k.append(this.A0I);
        sbA0k.append(", isVideoPlaying=");
        sbA0k.append(this.A0S);
        sbA0k.append(", videoSeekPositionMs=");
        sbA0k.append(this.A03);
        sbA0k.append(", trimmerPlayheadPositionPercent=");
        sbA0k.append(this.A01);
        sbA0k.append(", showTrimScreen=");
        sbA0k.append(this.A0f);
        sbA0k.append(", numFramesInMaxTrimSelection=");
        sbA0k.append(this.A00);
        sbA0k.append(", filmstripFrames=");
        sbA0k.append(this.A0J);
        sbA0k.append(", selectedTrimDurationSecs=");
        sbA0k.append(this.A02);
        sbA0k.append(", showOpenPromptingTile=");
        sbA0k.append(this.A0d);
        sbA0k.append(", showTextInput=");
        sbA0k.append(this.A0e);
        sbA0k.append(", prefilledPrompt=");
        sbA0k.append(this.A0G);
        sbA0k.append(", sections=");
        sbA0k.append(this.A0L);
        sbA0k.append(", selectedSection=");
        sbA0k.append(this.A06);
        sbA0k.append(", promptPieces=");
        sbA0k.append(this.A0K);
        sbA0k.append(", initiallyCenteredPromptPiece=");
        sbA0k.append(this.A04);
        sbA0k.append(", isInteractionDisabled=");
        sbA0k.append(this.A0O);
        sbA0k.append(", isTextInputSubmitDisabled=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", bottomSheetButtonText=");
        sbA0k.append((Object) this.A07);
        sbA0k.append(", bottomSheetButtonAction=");
        Integer num = this.A0B;
        sbA0k.append(num != null ? JHE.A00(num) : StrictModeDI.empty);
        sbA0k.append(", bottomSheetButtonEnabled=");
        sbA0k.append(this.A0M);
        sbA0k.append(", bottomSheetTitle=");
        sbA0k.append((Object) this.A09);
        sbA0k.append(", bottomSheetSubtitle=");
        sbA0k.append((Object) this.A08);
        sbA0k.append(", bottomSheetUpsellType=");
        sbA0k.append(this.A0E);
        sbA0k.append(", showUpgradeBottomSheet=");
        sbA0k.append(this.A0g);
        sbA0k.append(", videoAspectRatio=");
        sbA0k.append(this.A0A);
        sbA0k.append(", estimatedCompletionTime=");
        sbA0k.append(this.A0C);
        sbA0k.append(", generationCreateStartTime=");
        sbA0k.append(this.A0D);
        sbA0k.append(", shouldShowVideoIcons=");
        sbA0k.append(this.A0c);
        sbA0k.append(", shouldShowActionButton=");
        sbA0k.append(this.A0V);
        sbA0k.append(", isActionButtonEnabled=");
        sbA0k.append(this.A0N);
        sbA0k.append(", shouldMuteAudio=");
        sbA0k.append(this.A0U);
        sbA0k.append(", isUndoButtonEnabled=");
        sbA0k.append(this.A0R);
        sbA0k.append(", isRedoButtonEnabled=");
        sbA0k.append(this.A0P);
        sbA0k.append(", shouldShowUndoButton=");
        sbA0k.append(this.A0b);
        sbA0k.append(", shouldShowRedoButton=");
        sbA0k.append(this.A0Y);
        sbA0k.append(", shouldShowFeedbackButtons=");
        sbA0k.append(this.A0X);
        sbA0k.append(", shouldShowRegenerateButton=");
        sbA0k.append(this.A0Z);
        sbA0k.append(", shouldShowAudioButton=");
        sbA0k.append(this.A0W);
        sbA0k.append(", imageUrl=");
        sbA0k.append(this.A0F);
        sbA0k.append(", shouldDisablePromptPieces=");
        sbA0k.append(this.A0T);
        sbA0k.append(", selectedPromptPiece=");
        sbA0k.append(this.A05);
        sbA0k.append(", shouldShowSelectedPromptBorder=");
        return AbstractC36440HSv.A0i(sbA0k, this.A0a);
    }
}
