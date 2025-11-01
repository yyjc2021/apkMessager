package p000X;

import android.R;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.compose.p002ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S8H extends C11780Vs {
    public final /* synthetic */ AndroidComposeViewAccessibilityDelegateCompat A00;

    public S8H(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat) {
        this.A00 = androidComposeViewAccessibilityDelegateCompat;
    }

    @Override // p000X.C11780Vs
    public AccessibilityNodeInfoCompat A00(int i) {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.A00;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA09 = AndroidComposeViewAccessibilityDelegateCompat.A09(androidComposeViewAccessibilityDelegateCompat, i);
        if (androidComposeViewAccessibilityDelegateCompat.A0Z) {
            if (i == androidComposeViewAccessibilityDelegateCompat.A01) {
                androidComposeViewAccessibilityDelegateCompat.A0O = accessibilityNodeInfoCompatA09;
            }
            if (i == androidComposeViewAccessibilityDelegateCompat.A02) {
                androidComposeViewAccessibilityDelegateCompat.A0P = accessibilityNodeInfoCompatA09;
            }
        }
        return accessibilityNodeInfoCompatA09;
    }

    @Override // p000X.C11780Vs
    public AccessibilityNodeInfoCompat A01(int i) {
        int i2;
        if (i == 1) {
            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.A00;
            AbstractC57332SlW abstractC57332SlW = AndroidComposeViewAccessibilityDelegateCompat.A0a;
            i2 = androidComposeViewAccessibilityDelegateCompat.A02;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
        } else {
            if (i != 2) {
                throw AbstractC10760Rg.A03("Unknown focus type: ", i);
            }
            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat2 = this.A00;
            AbstractC57332SlW abstractC57332SlW2 = AndroidComposeViewAccessibilityDelegateCompat.A0a;
            i2 = androidComposeViewAccessibilityDelegateCompat2.A01;
        }
        return A00(i2);
    }

    @Override // p000X.C11780Vs
    public void A02(Bundle bundle, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, String str, int i) {
        AndroidComposeViewAccessibilityDelegateCompat.A0C(bundle, this.A00, accessibilityNodeInfoCompat, str, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x0117, code lost:
    
        if (r1 != null) goto L782;
     */
    /* JADX WARN: Code restructure failed: missing block: B:748:0x05af, code lost:
    
        if (r7 != false) goto L744;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:479:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0151 A[PHI: r2 r18
      0x0151: PHI (r2v41 boolean) = (r2v16 boolean), (r2v42 boolean) binds: [B:484:0x014f, B:480:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x0151: PHI (r18v5 boolean) = (r18v0 boolean), (r18v6 boolean) binds: [B:484:0x014f, B:480:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:487:0x015a A[PHI: r2 r17 r18
      0x015a: PHI (r2v40 boolean) = (r2v16 boolean), (r2v41 boolean) binds: [B:484:0x014f, B:486:0x0158] A[DONT_GENERATE, DONT_INLINE]
      0x015a: PHI (r17v4 boolean) = (r17v0 boolean), (r17v5 boolean) binds: [B:484:0x014f, B:486:0x0158] A[DONT_GENERATE, DONT_INLINE]
      0x015a: PHI (r18v4 boolean) = (r18v0 boolean), (r18v5 boolean) binds: [B:484:0x014f, B:486:0x0158] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0162 A[PHI: r2 r16 r17 r18
      0x0162: PHI (r2v17 boolean) = (r2v40 boolean), (r2v41 boolean) binds: [B:488:0x0160, B:486:0x0158] A[DONT_GENERATE, DONT_INLINE]
      0x0162: PHI (r16v0 boolean) = (r16v3 boolean), (r16v4 boolean) binds: [B:488:0x0160, B:486:0x0158] A[DONT_GENERATE, DONT_INLINE]
      0x0162: PHI (r17v1 boolean) = (r17v4 boolean), (r17v5 boolean) binds: [B:488:0x0160, B:486:0x0158] A[DONT_GENERATE, DONT_INLINE]
      0x0162: PHI (r18v1 boolean) = (r18v4 boolean), (r18v5 boolean) binds: [B:488:0x0160, B:486:0x0158] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:491:0x0169 A[PHI: r2 r15 r16 r17 r18
      0x0169: PHI (r2v39 boolean) = (r2v17 boolean), (r2v40 boolean) binds: [B:490:0x0167, B:488:0x0160] A[DONT_GENERATE, DONT_INLINE]
      0x0169: PHI (r15v2 boolean) = (r15v0 boolean), (r15v3 boolean) binds: [B:490:0x0167, B:488:0x0160] A[DONT_GENERATE, DONT_INLINE]
      0x0169: PHI (r16v2 boolean) = (r16v0 boolean), (r16v3 boolean) binds: [B:490:0x0167, B:488:0x0160] A[DONT_GENERATE, DONT_INLINE]
      0x0169: PHI (r17v3 boolean) = (r17v1 boolean), (r17v4 boolean) binds: [B:490:0x0167, B:488:0x0160] A[DONT_GENERATE, DONT_INLINE]
      0x0169: PHI (r18v3 boolean) = (r18v1 boolean), (r18v4 boolean) binds: [B:490:0x0167, B:488:0x0160] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x01c1 A[PHI: r13
      0x01c1: PHI (r13v2 boolean) = (r13v1 boolean), (r13v1 boolean), (r13v1 boolean), (r13v3 boolean) binds: [B:507:0x0192, B:508:0x0194, B:505:0x0180, B:502:0x017b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:523:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:733:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:750:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:758:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:765:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:802:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:803:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C11780Vs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03(int i, int i2, Bundle bundle) {
        C58572TUr c58572TUr;
        boolean z;
        int i3;
        int length;
        String strA0B;
        String str;
        S88 s88;
        int iA01;
        int[] iArrAVC;
        int iA02;
        int i4;
        int i5;
        AbstractC58729Tbg abstractC58729Tbg;
        BreakIterator breakIterator;
        TNS tnsA00;
        C59567Tsa c59567Tsa;
        TS6 ts6;
        Boolean bool;
        Object objInvoke;
        Function0 function0;
        int i6;
        TGV tgvA00;
        TNO tno;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        C58444TGd c58444TGd;
        InterfaceC60153UAx interfaceC60153UAxB4U;
        TNO tno2;
        ArrayList arrayListA0t;
        TGV tgvA002;
        Number number;
        TGV tgvA003;
        Function1 function1;
        Function0 function02;
        TGV tgvA004;
        Function1 function12;
        Function1 function13;
        List list;
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.A00;
        C57129Sey c57129Sey = (C57129Sey) AndroidComposeViewAccessibilityDelegateCompat.A07(androidComposeViewAccessibilityDelegateCompat).A02(i);
        if (c57129Sey != null && (c58572TUr = c57129Sey.A00) != null && (!C24750yX.areEqual(AbstractC58467THl.A01(c58572TUr.A05, T9h.A0I), true) || AbstractC11730Vl.A00(androidComposeViewAccessibilityDelegateCompat.A07))) {
            if (i2 == 64) {
                AccessibilityManager accessibilityManager = androidComposeViewAccessibilityDelegateCompat.A07;
                if (accessibilityManager.isEnabled()) {
                    z = accessibilityManager.isTouchExplorationEnabled();
                }
                if (!z || (i3 = androidComposeViewAccessibilityDelegateCompat.A01) == i) {
                    return false;
                }
                if (i3 != Integer.MIN_VALUE) {
                    AndroidComposeViewAccessibilityDelegateCompat.A0I(androidComposeViewAccessibilityDelegateCompat, null, null, i3, 65536);
                }
                androidComposeViewAccessibilityDelegateCompat.A01 = i;
                androidComposeViewAccessibilityDelegateCompat.A0J.invalidate();
                AndroidComposeViewAccessibilityDelegateCompat.A0I(androidComposeViewAccessibilityDelegateCompat, null, null, i, Constants.LOAD_RESULT_PGO);
                return true;
            }
            if (i2 == 128) {
                if (androidComposeViewAccessibilityDelegateCompat.A01 != i) {
                    return false;
                }
                androidComposeViewAccessibilityDelegateCompat.A01 = Integer.MIN_VALUE;
                androidComposeViewAccessibilityDelegateCompat.A0O = null;
                androidComposeViewAccessibilityDelegateCompat.A0J.invalidate();
                AndroidComposeViewAccessibilityDelegateCompat.A0I(androidComposeViewAccessibilityDelegateCompat, null, null, i, 65536);
                return true;
            }
            if (i2 != 256 && i2 != 512) {
                if (i2 == 16384) {
                    c59567Tsa = c58572TUr.A05;
                    ts6 = AbstractC58316T9g.A02;
                } else if (i2 == 131072) {
                    int i7 = -1;
                    if (bundle != null) {
                        i6 = bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT", -1);
                        i7 = bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT", -1);
                    } else {
                        i6 = -1;
                    }
                    zA0M = AndroidComposeViewAccessibilityDelegateCompat.A0M(androidComposeViewAccessibilityDelegateCompat, c58572TUr, i6, i7, false);
                    if (zA0M) {
                        AndroidComposeViewAccessibilityDelegateCompat.A0I(androidComposeViewAccessibilityDelegateCompat, null, null, AndroidComposeViewAccessibilityDelegateCompat.A00(androidComposeViewAccessibilityDelegateCompat, c58572TUr.A02), 0);
                        return zA0M;
                    }
                } else if (TSW.A02(c58572TUr)) {
                    if (i2 == 1) {
                        AndroidComposeView androidComposeView = androidComposeViewAccessibilityDelegateCompat.A0J;
                        if (androidComposeView.isInTouchMode()) {
                            androidComposeView.requestFocusFromTouch();
                        }
                        c59567Tsa = c58572TUr.A05;
                        ts6 = AbstractC58316T9g.A0I;
                    } else if (i2 != 2) {
                        bool = null;
                        bool = null;
                        switch (i2) {
                            case 16:
                                TGV tgvA005 = AbstractC58467THl.A00(c58572TUr.A05, AbstractC58316T9g.A0A);
                                if (tgvA005 != null && (function02 = (Function0) tgvA005.A01) != null) {
                                    bool = (Boolean) function02.invoke();
                                }
                                AndroidComposeViewAccessibilityDelegateCompat.A0I(androidComposeViewAccessibilityDelegateCompat, null, null, i, 1);
                                break;
                            case 32:
                                c59567Tsa = c58572TUr.A05;
                                ts6 = AbstractC58316T9g.A0C;
                                break;
                            case 4096:
                                z2 = true;
                                z3 = false;
                                boolean z6 = true;
                                if (i2 == 16908345) {
                                    z6 = false;
                                    boolean z7 = true;
                                    if (i2 != 16908347) {
                                        z7 = false;
                                        boolean z8 = true;
                                        if (i2 != 16908344) {
                                            z8 = false;
                                            boolean z9 = i2 == 16908346;
                                            if (z6 || z7 || z2) {
                                                z4 = true;
                                                if (!z8 || z9 || z2) {
                                                    z5 = true;
                                                    if (!z2 || z3) {
                                                        C59567Tsa c59567Tsa2 = c58572TUr.A05;
                                                        c58444TGd = (C58444TGd) AbstractC58467THl.A01(c59567Tsa2, T9h.A0Q);
                                                        TGV tgvA006 = AbstractC58467THl.A00(c59567Tsa2, AbstractC58316T9g.A0M);
                                                        if (c58444TGd != null || tgvA006 == null) {
                                                            C58734Tbl c58734Tbl = c58572TUr.A04;
                                                            InterfaceC60153UAx interfaceC60153UAx = c58734Tbl.A0a.A05;
                                                            interfaceC60153UAxB4U = interfaceC60153UAx.B4U();
                                                            if (interfaceC60153UAxB4U == null) {
                                                                tno2 = interfaceC60153UAxB4U.BeX(interfaceC60153UAx, true);
                                                            } else {
                                                                long jBEH = interfaceC60153UAx.BEH();
                                                                tno2 = new TNO(0.0f, 0.0f, AbstractC56224RyX.A0A(jBEH), AbstractC36437HSs.A07(jBEH));
                                                            }
                                                            long jA0H = (AbstractC56224RyX.A0H(tno2.A00 - tno2.A03) & KeyPairVersion.UINT32MAX) | (AbstractC56224RyX.A0H(tno2.A02 - tno2.A01) << 32);
                                                            c59567Tsa = c58572TUr.A05;
                                                            arrayListA0t = AnonymousClass001.A0t();
                                                            tgvA002 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A07);
                                                            number = null;
                                                            if (tgvA002 != null && (function1 = (Function1) tgvA002.A01) != null && AbstractC165627oS.A1Z(arrayListA0t, function1)) {
                                                                number = (Number) arrayListA0t.get(0);
                                                            }
                                                            tgvA003 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A0J);
                                                            if (tgvA003 != null) {
                                                                C57251Sjg c57251Sjg = (C57251Sjg) AbstractC58467THl.A01(c59567Tsa, T9h.A0B);
                                                                if (c57251Sjg == null || !z4) {
                                                                    C57251Sjg c57251Sjg2 = (C57251Sjg) AbstractC58467THl.A01(c59567Tsa, T9h.A0c);
                                                                    if (c57251Sjg2 == null || !z5) {
                                                                        return false;
                                                                    }
                                                                    float fFloatValue = number != null ? number.floatValue() : AbstractC56224RyX.A04(KeyPairVersion.UINT32MAX, jA0H);
                                                                    if (z8 || z3) {
                                                                        fFloatValue = -fFloatValue;
                                                                    }
                                                                    if (c57251Sjg2.A02) {
                                                                        fFloatValue = -fFloatValue;
                                                                    }
                                                                    if (!AndroidComposeViewAccessibilityDelegateCompat.A0P(c57251Sjg2, fFloatValue)) {
                                                                        return false;
                                                                    }
                                                                    ts6 = AbstractC58316T9g.A0G;
                                                                    C42121sv c42121sv = c59567Tsa.A03;
                                                                    if (!c42121sv.A06(ts6) && !c42121sv.A06(AbstractC58316T9g.A0D)) {
                                                                        Function2 function2 = (Function2) tgvA003.A01;
                                                                        if (function2 != null) {
                                                                            objInvoke = function2.invoke(Float.valueOf(0.0f), Float.valueOf(fFloatValue));
                                                                            bool = (Boolean) objInvoke;
                                                                        }
                                                                    } else if (fFloatValue > 0.0f) {
                                                                        ts6 = AbstractC58316T9g.A0D;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    float fFloatValue2 = number != null ? number.floatValue() : AbstractC36439HSu.A01(jA0H);
                                                                    if (z6 || z3) {
                                                                        fFloatValue2 = -fFloatValue2;
                                                                    }
                                                                    if (c57251Sjg.A02) {
                                                                        fFloatValue2 = -fFloatValue2;
                                                                    }
                                                                    if (c58734Tbl.A0I == EnumC56738STv.A03 && (z6 || z7)) {
                                                                        fFloatValue2 = -fFloatValue2;
                                                                    }
                                                                    if (AndroidComposeViewAccessibilityDelegateCompat.A0P(c57251Sjg, fFloatValue2)) {
                                                                        ts6 = AbstractC58316T9g.A0E;
                                                                        C42121sv c42121sv2 = c59567Tsa.A03;
                                                                        if (!c42121sv2.A06(ts6) && !c42121sv2.A06(AbstractC58316T9g.A0F)) {
                                                                            Function2 function22 = (Function2) tgvA003.A01;
                                                                            if (function22 != null) {
                                                                                objInvoke = function22.invoke(Float.valueOf(fFloatValue2), Float.valueOf(0.0f));
                                                                                bool = (Boolean) objInvoke;
                                                                            }
                                                                        } else if (fFloatValue2 > 0.0f) {
                                                                            ts6 = AbstractC58316T9g.A0F;
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            float f = c58444TGd.A01.A00;
                                                            float f2 = f;
                                                            if (f < 0.0f) {
                                                                f2 = 0.0f;
                                                            }
                                                            float f3 = (f2 - (0.0f > f ? f : 0.0f)) / 20.0f;
                                                            if (z3) {
                                                                f3 = -f3;
                                                            }
                                                            Function1 function14 = (Function1) tgvA006.A01;
                                                            if (function14 != null) {
                                                                objInvoke = function14.invoke(Float.valueOf(c58444TGd.A00 + f3));
                                                                bool = (Boolean) objInvoke;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    z5 = false;
                                                    if (z3) {
                                                    }
                                                }
                                            } else {
                                                z4 = false;
                                                if (z3) {
                                                }
                                                if (z8) {
                                                    z5 = true;
                                                    if (!z2) {
                                                        C59567Tsa c59567Tsa22 = c58572TUr.A05;
                                                        c58444TGd = (C58444TGd) AbstractC58467THl.A01(c59567Tsa22, T9h.A0Q);
                                                        TGV tgvA0062 = AbstractC58467THl.A00(c59567Tsa22, AbstractC58316T9g.A0M);
                                                        if (c58444TGd != null) {
                                                            C58734Tbl c58734Tbl2 = c58572TUr.A04;
                                                            InterfaceC60153UAx interfaceC60153UAx2 = c58734Tbl2.A0a.A05;
                                                            interfaceC60153UAxB4U = interfaceC60153UAx2.B4U();
                                                            if (interfaceC60153UAxB4U == null) {
                                                            }
                                                            long jA0H2 = (AbstractC56224RyX.A0H(tno2.A00 - tno2.A03) & KeyPairVersion.UINT32MAX) | (AbstractC56224RyX.A0H(tno2.A02 - tno2.A01) << 32);
                                                            c59567Tsa = c58572TUr.A05;
                                                            arrayListA0t = AnonymousClass001.A0t();
                                                            tgvA002 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A07);
                                                            number = null;
                                                            if (tgvA002 != null) {
                                                                number = (Number) arrayListA0t.get(0);
                                                            }
                                                            tgvA003 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A0J);
                                                            if (tgvA003 != null) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                return bool.booleanValue();
                            case Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED /* 8192 */:
                                z2 = false;
                                z3 = true;
                                if (i2 != 8192) {
                                    z3 = false;
                                    boolean z62 = true;
                                    if (i2 == 16908345) {
                                    }
                                }
                                return bool.booleanValue();
                            case Constants.LOAD_RESULT_PGO /* 32768 */:
                                c59567Tsa = c58572TUr.A05;
                                ts6 = AbstractC58316T9g.A0H;
                                break;
                            case 65536:
                                c59567Tsa = c58572TUr.A05;
                                ts6 = AbstractC58316T9g.A04;
                                break;
                            case Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED /* 262144 */:
                                c59567Tsa = c58572TUr.A05;
                                ts6 = AbstractC58316T9g.A06;
                                break;
                            case Constants.LOAD_RESULT_WITH_VDEX_ODEX /* 524288 */:
                                c59567Tsa = c58572TUr.A05;
                                ts6 = AbstractC58316T9g.A01;
                                break;
                            case Constants.LOAD_RESULT_NEED_REOPTIMIZATION /* 1048576 */:
                                c59567Tsa = c58572TUr.A05;
                                ts6 = AbstractC58316T9g.A05;
                                break;
                            case 2097152:
                                String string = bundle != null ? bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE") : null;
                                TGV tgvA007 = AbstractC58467THl.A00(c58572TUr.A05, AbstractC58316T9g.A0O);
                                if (tgvA007 != null && (function13 = (Function1) tgvA007.A01) != null) {
                                    if (string == null) {
                                        string = "";
                                    }
                                    objInvoke = function13.invoke(new C59557TsM(string, C17700kr.A00));
                                    bool = (Boolean) objInvoke;
                                    return bool.booleanValue();
                                }
                                break;
                            case R.id.accessibilityActionShowOnScreen:
                                for (C58572TUr c58572TUrA09 = c58572TUr.A09(); c58572TUrA09 != null; c58572TUrA09 = c58572TUrA09.A09()) {
                                    C59567Tsa c59567Tsa3 = c58572TUrA09.A05;
                                    if (c59567Tsa3 != null && (tgvA00 = AbstractC58467THl.A00(c59567Tsa3, AbstractC58316T9g.A0J)) != null) {
                                        InterfaceC60153UAx interfaceC60153UAx3 = c58572TUrA09.A04.A0a.A05;
                                        InterfaceC60153UAx interfaceC60153UAxB4U2 = interfaceC60153UAx3.B4U();
                                        if (interfaceC60153UAxB4U2 != null) {
                                            tno = interfaceC60153UAxB4U2.BeX(interfaceC60153UAx3, true);
                                        } else {
                                            long jBEH2 = interfaceC60153UAx3.BEH();
                                            tno = new TNO(0.0f, 0.0f, AbstractC56224RyX.A0A(jBEH2), AbstractC36437HSs.A07(jBEH2));
                                        }
                                        InterfaceC60153UAx interfaceC60153UAxB4U3 = interfaceC60153UAx3.B4U();
                                        TNO tnoA02 = tno.A02(interfaceC60153UAxB4U3 != null ? interfaceC60153UAxB4U3.Bef(0L) : 0L);
                                        S7C s7cA07 = c58572TUr.A07();
                                        long jBef = (s7cA07 == null || !s7cA07.A0h().A09) ? 0L : s7cA07.Bef(0L);
                                        S7C s7cA072 = c58572TUr.A07();
                                        TNO tnoA00 = AbstractC57389SmT.A00(jBef, AbstractC57430Sn9.A00(s7cA072 != null ? ((TUX) s7cA072).A03 : 0L));
                                        C59567Tsa c59567Tsa4 = c58572TUrA09.A05;
                                        C57251Sjg c57251Sjg3 = (C57251Sjg) AbstractC58467THl.A01(c59567Tsa4, T9h.A0B);
                                        C57251Sjg c57251Sjg4 = (C57251Sjg) AbstractC58467THl.A01(c59567Tsa4, T9h.A0c);
                                        float f4 = tnoA00.A01 - tnoA02.A01;
                                        float f5 = tnoA00.A02 - tnoA02.A02;
                                        if (Math.signum(f4) != Math.signum(f5)) {
                                            f4 = 0.0f;
                                        } else if (Math.abs(f4) >= Math.abs(f5)) {
                                            f4 = f5;
                                        }
                                        if (c57251Sjg3 != null && c57251Sjg3.A02) {
                                            f4 = -f4;
                                        }
                                        if (c58572TUr.A04.A0I == EnumC56738STv.A03) {
                                            f4 = -f4;
                                        }
                                        float f6 = tnoA00.A03 - tnoA02.A03;
                                        float f7 = tnoA00.A00 - tnoA02.A00;
                                        if (Math.signum(f6) != Math.signum(f7)) {
                                            f6 = 0.0f;
                                        } else if (Math.abs(f6) >= Math.abs(f7)) {
                                            f6 = f7;
                                        }
                                        if (c57251Sjg4 != null && c57251Sjg4.A02) {
                                            f6 = -f6;
                                        }
                                        Function2 function23 = (Function2) tgvA00.A01;
                                        if (function23 != null && AnonymousClass001.A1U(function23.invoke(Float.valueOf(f4), Float.valueOf(f6)))) {
                                            return true;
                                        }
                                    }
                                }
                                TNO tnoA05 = c58572TUr.A05();
                                return androidComposeViewAccessibilityDelegateCompat.A0J.requestRectangleOnScreen(new Rect((int) Math.floor(tnoA05.A01), (int) Math.floor(tnoA05.A03), C09670Ly.A01((float) Math.ceil(tnoA05.A02)), C09670Ly.A01((float) Math.ceil(tnoA05.A00))));
                            case R.id.accessibilityActionSetProgress:
                                if (bundle != null) {
                                    String strA00 = AbstractC36434HSp.A00(268);
                                    if (bundle.containsKey(strA00) && (tgvA004 = AbstractC58467THl.A00(c58572TUr.A05, AbstractC58316T9g.A0M)) != null && (function12 = (Function1) tgvA004.A01) != null) {
                                        objInvoke = function12.invoke(Float.valueOf(bundle.getFloat(strA00)));
                                        bool = (Boolean) objInvoke;
                                        return bool.booleanValue();
                                    }
                                }
                                break;
                            case R.id.accessibilityActionImeEnter:
                                c59567Tsa = c58572TUr.A05;
                                ts6 = AbstractC58316T9g.A0B;
                                break;
                            default:
                                switch (i2) {
                                    case R.id.accessibilityActionScrollUp:
                                    case R.id.accessibilityActionScrollLeft:
                                    case R.id.accessibilityActionScrollDown:
                                    case R.id.accessibilityActionScrollRight:
                                        break;
                                    default:
                                        switch (i2) {
                                            case R.id.accessibilityActionPageUp:
                                                c59567Tsa = c58572TUr.A05;
                                                ts6 = AbstractC58316T9g.A0G;
                                                break;
                                            case R.id.accessibilityActionPageDown:
                                                c59567Tsa = c58572TUr.A05;
                                                ts6 = AbstractC58316T9g.A0D;
                                                break;
                                            case R.id.accessibilityActionPageLeft:
                                                c59567Tsa = c58572TUr.A05;
                                                ts6 = AbstractC58316T9g.A0E;
                                                break;
                                            case R.id.accessibilityActionPageRight:
                                                c59567Tsa = c58572TUr.A05;
                                                ts6 = AbstractC58316T9g.A0F;
                                                break;
                                            default:
                                                C0AF c0af = (C0AF) AbstractC07690Bw.A00(androidComposeViewAccessibilityDelegateCompat.A0H, i);
                                                if (c0af != null && AbstractC07690Bw.A00(c0af, i2) != null && (list = (List) AbstractC58467THl.A01(c58572TUr.A05, AbstractC58316T9g.A03)) != null && 0 < list.size()) {
                                                    list.get(0);
                                                    throw AnonymousClass001.A0R("getLabel");
                                                }
                                                break;
                                        }
                                }
                        }
                    } else if (C24750yX.areEqual(AbstractC58467THl.A01(c58572TUr.A05, T9h.A08), true)) {
                        androidComposeViewAccessibilityDelegateCompat.A0J.A0a.AFW(8, false, true);
                        return true;
                    }
                }
                TGV tgvA008 = AbstractC58467THl.A00(c59567Tsa, ts6);
                if (tgvA008 != null && (function0 = (Function0) tgvA008.A01) != null) {
                    objInvoke = function0.invoke();
                    bool = (Boolean) objInvoke;
                    return bool.booleanValue();
                }
            } else if (bundle != null) {
                int i8 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
                boolean z10 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
                zA0M = i2 == 256;
                int i9 = c58572TUr.A02;
                Integer num = androidComposeViewAccessibilityDelegateCompat.A0Q;
                if (num == null || i9 != num.intValue()) {
                    androidComposeViewAccessibilityDelegateCompat.A00 = -1;
                    androidComposeViewAccessibilityDelegateCompat.A0Q = Integer.valueOf(i9);
                }
                String strA0B2 = AndroidComposeViewAccessibilityDelegateCompat.A0B(c58572TUr);
                if (strA0B2 == null || (length = strA0B2.length()) == 0 || (strA0B = AndroidComposeViewAccessibilityDelegateCompat.A0B(c58572TUr)) == null || strA0B.length() == 0) {
                    return false;
                }
                if (i8 == 1) {
                    Locale locale = AbstractC165617oR.A0A(androidComposeViewAccessibilityDelegateCompat.A0J.getContext()).locale;
                    AbstractC58729Tbg abstractC58729Tbg2 = S84.A01;
                    AbstractC58729Tbg abstractC58729Tbg3 = abstractC58729Tbg2;
                    if (abstractC58729Tbg2 == null) {
                        S84 s84 = new S84();
                        s84.A00 = BreakIterator.getCharacterInstance(locale);
                        S84.A01 = s84;
                        abstractC58729Tbg3 = s84;
                    }
                    str = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator";
                    abstractC58729Tbg = abstractC58729Tbg3;
                } else if (i8 != 2) {
                    if (i8 != 4) {
                        if (i8 == 8) {
                            S85 s85 = S85.A00;
                            S85 s852 = s85;
                            if (s85 == null) {
                                S85 s853 = new S85();
                                S85.A00 = s853;
                                s852 = s853;
                            }
                            str = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator";
                            abstractC58729Tbg = s852;
                        } else if (i8 != 16) {
                            return false;
                        }
                    }
                    C59567Tsa c59567Tsa5 = c58572TUr.A05;
                    if (!C59567Tsa.A00(c59567Tsa5, AbstractC58316T9g.A08) || (tnsA00 = AbstractC58466THk.A00(c59567Tsa5)) == null) {
                        return false;
                    }
                    if (i8 == 4) {
                        S87 s87 = S87.A01;
                        S87 s872 = s87;
                        if (s87 == null) {
                            S87 s873 = new S87();
                            S87.A01 = s873;
                            s872 = s873;
                        }
                        C24750yX.A0K(s872, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
                        ((AbstractC58729Tbg) s872).A00 = strA0B;
                        s872.A00 = tnsA00;
                        s88 = s872;
                        if (s88 == 0) {
                            return false;
                        }
                        iA01 = AndroidComposeViewAccessibilityDelegateCompat.A01(androidComposeViewAccessibilityDelegateCompat, c58572TUr);
                        if (iA01 != -1) {
                            iA01 = length;
                            if (zA0M) {
                                iA01 = 0;
                            }
                        } else {
                            iArrAVC = zA0M ? s88.AVC(iA01) : s88.CiC(iA01);
                        }
                        if (iArrAVC != null) {
                            return false;
                        }
                        int i10 = iArrAVC[0];
                        int i11 = iArrAVC[1];
                        if (z10) {
                            C59567Tsa c59567Tsa6 = c58572TUr.A05;
                            TS6 ts62 = T9h.A03;
                            C42121sv c42121sv3 = c59567Tsa6.A03;
                            if (c42121sv3.A06(ts62) || !c42121sv3.A06(T9h.A06)) {
                                iA02 = i10;
                                if (zA0M) {
                                    iA02 = i11;
                                }
                                i4 = iA02;
                                i5 = zA0M ? 256 : 512;
                            } else {
                                iA02 = AndroidComposeViewAccessibilityDelegateCompat.A02(androidComposeViewAccessibilityDelegateCompat, c58572TUr);
                                if (iA02 == -1) {
                                    iA02 = i11;
                                    if (zA0M) {
                                        iA02 = i10;
                                        i4 = i11;
                                    }
                                    i4 = i10;
                                }
                            }
                        }
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        C57176Shy c57176Shy = new C57176Shy();
                        c57176Shy.A05 = c58572TUr;
                        c57176Shy.A00 = i5;
                        c57176Shy.A02 = i8;
                        c57176Shy.A01 = i10;
                        c57176Shy.A03 = i11;
                        c57176Shy.A04 = jUptimeMillis;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        androidComposeViewAccessibilityDelegateCompat.A0L = c57176Shy;
                        AndroidComposeViewAccessibilityDelegateCompat.A0M(androidComposeViewAccessibilityDelegateCompat, c58572TUr, iA02, i4, true);
                        return true;
                    }
                    S88 s882 = S88.A03;
                    s88 = s882;
                    if (s882 == null) {
                        S88 s883 = new S88();
                        S88.A03 = s883;
                        s88 = s883;
                    }
                    C24750yX.A0K(s88, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
                    ((AbstractC58729Tbg) s88).A00 = strA0B;
                    s88.A01 = tnsA00;
                    s88.A00 = c58572TUr;
                    iA01 = AndroidComposeViewAccessibilityDelegateCompat.A01(androidComposeViewAccessibilityDelegateCompat, c58572TUr);
                    if (iA01 != -1) {
                    }
                    if (iArrAVC != null) {
                    }
                } else {
                    Locale locale2 = AbstractC165617oR.A0A(androidComposeViewAccessibilityDelegateCompat.A0J.getContext()).locale;
                    S86 s86 = S86.A01;
                    S86 s862 = s86;
                    if (s86 == null) {
                        S86 s863 = new S86();
                        s863.A00 = BreakIterator.getWordInstance(locale2);
                        S86.A01 = s863;
                        s862 = s863;
                    }
                    str = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator";
                    abstractC58729Tbg = s862;
                }
                C24750yX.A0K(abstractC58729Tbg, str);
                AbstractC58729Tbg abstractC58729Tbg4 = abstractC58729Tbg;
                if (abstractC58729Tbg instanceof S86) {
                    S86 s864 = (S86) abstractC58729Tbg4;
                    ((AbstractC58729Tbg) s864).A00 = strA0B;
                    breakIterator = s864.A00;
                } else if (abstractC58729Tbg instanceof S84) {
                    S84 s842 = (S84) abstractC58729Tbg4;
                    ((AbstractC58729Tbg) s842).A00 = strA0B;
                    breakIterator = s842.A00;
                } else {
                    abstractC58729Tbg.A00 = strA0B;
                    s88 = abstractC58729Tbg;
                    if (s88 == 0) {
                    }
                    iA01 = AndroidComposeViewAccessibilityDelegateCompat.A01(androidComposeViewAccessibilityDelegateCompat, c58572TUr);
                    if (iA01 != -1) {
                    }
                    if (iArrAVC != null) {
                    }
                }
                if (breakIterator == null) {
                    C24750yX.A0O("impl");
                    throw C0RU.createAndThrow();
                }
                breakIterator.setText(strA0B);
                s88 = abstractC58729Tbg;
                if (s88 == 0) {
                }
                iA01 = AndroidComposeViewAccessibilityDelegateCompat.A01(androidComposeViewAccessibilityDelegateCompat, c58572TUr);
                if (iA01 != -1) {
                }
                if (iArrAVC != null) {
                }
            }
        }
        return zA0M;
    }
}
