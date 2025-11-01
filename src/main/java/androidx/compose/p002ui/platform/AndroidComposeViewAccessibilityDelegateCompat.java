package androidx.compose.p002ui.platform;

import android.content.ClipDescription;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.common.dextricks.Constants;
import com.facebook.orca.R;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import p000X.AbstractC07690Bw;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11690Vh;
import p000X.AbstractC11730Vl;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC36434HSp;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC42111su;
import p000X.AbstractC43451vZ;
import p000X.AbstractC44809L6o;
import p000X.AbstractC56224RyX;
import p000X.AbstractC56225RyY;
import p000X.AbstractC56226RyZ;
import p000X.AbstractC57225SjC;
import p000X.AbstractC57332SlW;
import p000X.AbstractC57413Smr;
import p000X.AbstractC57430Sn9;
import p000X.AbstractC57432SnB;
import p000X.AbstractC57732SuG;
import p000X.AbstractC57734SuI;
import p000X.AbstractC58316T9g;
import p000X.AbstractC58466THk;
import p000X.AbstractC58467THl;
import p000X.AbstractC58736Tbn;
import p000X.AbstractC58737Tbo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AF;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0QJ;
import p000X.C0RU;
import p000X.C0SN;
import p000X.C0U5;
import p000X.C11760Vo;
import p000X.C11780Vs;
import p000X.C14O;
import p000X.C17700kr;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C22613AoX;
import p000X.C24750yX;
import p000X.C42121sv;
import p000X.C43161ux;
import p000X.C56371S3q;
import p000X.C56372S3r;
import p000X.C56373S3s;
import p000X.C56375S3u;
import p000X.C57127Sew;
import p000X.C57128Sex;
import p000X.C57129Sey;
import p000X.C57176Shy;
import p000X.C57251Sjg;
import p000X.C57301Sko;
import p000X.C58348TBa;
import p000X.C58444TGd;
import p000X.C58555TNz;
import p000X.C58570TUn;
import p000X.C58572TUr;
import p000X.C58657TaU;
import p000X.C58727Tbe;
import p000X.C58734Tbl;
import p000X.C58739Tbq;
import p000X.C58741Tbs;
import p000X.C59557TsM;
import p000X.C59566TsV;
import p000X.C59567Tsa;
import p000X.C59749Twk;
import p000X.C59938U1c;
import p000X.C9A0;
import p000X.ECH;
import p000X.EnumC56737STu;
import p000X.EnumC56738STv;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC43091uq;
import p000X.InterfaceC60085U7f;
import p000X.InterfaceC60178UCi;
import p000X.L73;
import p000X.S1F;
import p000X.S1G;
import p000X.S1T;
import p000X.S3E;
import p000X.S6Q;
import p000X.S6R;
import p000X.S6S;
import p000X.S7C;
import p000X.S8B;
import p000X.S8C;
import p000X.S8H;
import p000X.T8Y;
import p000X.T9h;
import p000X.TCT;
import p000X.TGG;
import p000X.TGT;
import p000X.TGU;
import p000X.TGV;
import p000X.THB;
import p000X.THX;
import p000X.THo;
import p000X.TMz;
import p000X.TN4;
import p000X.TN6;
import p000X.TNM;
import p000X.TNO;
import p000X.TNS;
import p000X.TRZ;
import p000X.TS6;
import p000X.TSL;
import p000X.TSS;
import p000X.TSW;
import p000X.TUF;
import p000X.TUX;
import p000X.TVs;
import p000X.U2V;
import p000X.U2W;
import p000X.U2X;
import p000X.U3P;
import p000X.UBQ;
import p000X.UBX;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class AndroidComposeViewAccessibilityDelegateCompat extends C0U5 {
    public static final AbstractC57332SlW A0a;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Handler A04;
    public AccessibilityManager.AccessibilityStateChangeListener A05;
    public AccessibilityManager.TouchExplorationStateChangeListener A06;
    public AccessibilityManager A07;
    public C0SN A08;
    public THB A09;
    public C56371S3q A0A;
    public C56371S3q A0B;
    public C56371S3q A0C;
    public C56373S3s A0D;
    public C56373S3s A0E;
    public C56373S3s A0F;
    public S1G A0G;
    public C0AF A0H;
    public C0AF A0I;
    public AndroidComposeView A0J;
    public S8H A0K;
    public C57176Shy A0L;
    public C58348TBa A0M;
    public TCT A0N;
    public AccessibilityNodeInfoCompat A0O;
    public AccessibilityNodeInfoCompat A0P;
    public Integer A0Q;
    public Runnable A0R;
    public List A0S;
    public List A0T;
    public Function1 A0U;
    public Function1 A0V;
    public InterfaceC43091uq A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;

    static {
        int[] iArr = new int[32];
        boolean zA1X = C18O.A1X(new int[]{R.id._name_removed__res_0x7f0b001e, R.id._name_removed__res_0x7f0b001f, R.id._name_removed__res_0x7f0b002a, R.id._name_removed__res_0x7f0b0035, R.id._name_removed__res_0x7f0b0038, R.id._name_removed__res_0x7f0b0039, R.id._name_removed__res_0x7f0b003a, R.id._name_removed__res_0x7f0b003b, R.id._name_removed__res_0x7f0b003c, R.id._name_removed__res_0x7f0b003d, R.id._name_removed__res_0x7f0b0020, R.id._name_removed__res_0x7f0b0021, R.id._name_removed__res_0x7f0b0022, R.id._name_removed__res_0x7f0b0023, R.id._name_removed__res_0x7f0b0024, R.id._name_removed__res_0x7f0b0025, R.id._name_removed__res_0x7f0b0026, R.id._name_removed__res_0x7f0b0027, R.id._name_removed__res_0x7f0b0028, R.id._name_removed__res_0x7f0b0029, R.id._name_removed__res_0x7f0b002b, R.id._name_removed__res_0x7f0b002c, R.id._name_removed__res_0x7f0b002d, R.id._name_removed__res_0x7f0b002e, R.id._name_removed__res_0x7f0b002f, R.id._name_removed__res_0x7f0b0030, R.id._name_removed__res_0x7f0b0031}, iArr);
        ECH.A1X(new int[]{R.id._name_removed__res_0x7f0b0032, R.id._name_removed__res_0x7f0b0033, R.id._name_removed__res_0x7f0b0034, R.id._name_removed__res_0x7f0b0036, R.id._name_removed__res_0x7f0b0037}, zA1X ? 1 : 0, iArr);
        AbstractC57332SlW abstractC57332SlW = AbstractC57732SuG.A00;
        C56372S3r c56372S3r = new C56372S3r();
        c56372S3r.A01 = new int[32];
        int i = c56372S3r.A00;
        if (i < 0 || i > i) {
            THX.A01("");
            throw C0RU.createAndThrow();
        }
        C56372S3r.A00(c56372S3r, i + 32);
        int[] iArr2 = c56372S3r.A01;
        int i2 = c56372S3r.A00;
        if (i != i2) {
            C14O.A0N(iArr2, iArr2, i + 32, i, i2);
        }
        C14O.A0N(iArr, iArr2, i, zA1X ? 1 : 0, 32);
        c56372S3r.A00 += 32;
        A0a = c56372S3r;
    }

    public static final int A00(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, int i) {
        if (i == androidComposeViewAccessibilityDelegateCompat.A0J.A0v.A00().A02) {
            return -1;
        }
        return i;
    }

    public static final int A01(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, C58572TUr c58572TUr) {
        C59567Tsa c59567Tsa = c58572TUr.A05;
        TS6 ts6 = T9h.A03;
        C42121sv c42121sv = c59567Tsa.A03;
        if (!c42121sv.A06(ts6)) {
            TS6 ts62 = T9h.A0Y;
            if (c42121sv.A06(ts62)) {
                return AbstractC36437HSs.A07(((TGT) c59567Tsa.A01(ts62)).A00);
            }
        }
        return androidComposeViewAccessibilityDelegateCompat.A00;
    }

    public static final int A02(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, C58572TUr c58572TUr) {
        C59567Tsa c59567Tsa = c58572TUr.A05;
        TS6 ts6 = T9h.A03;
        C42121sv c42121sv = c59567Tsa.A03;
        if (!c42121sv.A06(ts6)) {
            TS6 ts62 = T9h.A0Y;
            if (c42121sv.A06(ts62)) {
                return AbstractC56224RyX.A0A(((TGT) c59567Tsa.A01(ts62)).A00);
            }
        }
        return androidComposeViewAccessibilityDelegateCompat.A00;
    }

    public static final Rect A03(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, C57129Sey c57129Sey) {
        TN4 tn4 = c57129Sey.A01;
        AndroidComposeView androidComposeView = androidComposeViewAccessibilityDelegateCompat.A0J;
        float f = tn4.A01;
        long jBeg = androidComposeView.Beg((AbstractC56224RyX.A0H(tn4.A03) & KeyPairVersion.UINT32MAX) | (AbstractC56224RyX.A0H(f) << 32));
        long jBeg2 = androidComposeView.Beg(AbstractC56226RyZ.A0S(tn4.A02, tn4.A00));
        return new Rect((int) Math.floor(Math.min(r9, r6)), (int) Math.floor(Math.min(r4, r7)), AbstractC56225RyY.A04(Math.max(AbstractC36439HSu.A01(jBeg), AbstractC36439HSu.A01(jBeg2))), AbstractC56225RyY.A04(Math.max(AbstractC56224RyX.A04(jBeg, KeyPairVersion.UINT32MAX), AbstractC56224RyX.A04(jBeg2, KeyPairVersion.UINT32MAX))));
    }

    private final Region A04(AbstractC57225SjC abstractC57225SjC) {
        if (!(abstractC57225SjC instanceof S6Q)) {
            return null;
        }
        S6Q s6q = (S6Q) abstractC57225SjC;
        Region region = new Region(AbstractC56225RyY.A0U(s6q.A00()));
        Region region2 = new Region();
        UBQ ubq = s6q.A00;
        if (!(ubq instanceof C58657TaU)) {
            throw AnonymousClass001.A0q("Unable to obtain android.graphics.Path");
        }
        region2.setPath(((C58657TaU) ubq).A00, region);
        return region2;
    }

    public static final AccessibilityEvent A05(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, int i, int i2) {
        C57129Sey c57129Sey;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName(C18M.A00(68));
        AndroidComposeView androidComposeView = androidComposeViewAccessibilityDelegateCompat.A0J;
        accessibilityEventObtain.setPackageName(androidComposeView.getContext().getPackageName());
        accessibilityEventObtain.setSource(androidComposeView, i);
        if (A0L(androidComposeViewAccessibilityDelegateCompat) && (c57129Sey = (C57129Sey) A07(androidComposeViewAccessibilityDelegateCompat).A02(i)) != null) {
            accessibilityEventObtain.setPassword(C59567Tsa.A00(c57129Sey.A00.A05, T9h.A0P));
            boolean zA1Y = C18O.A1Y(AbstractC58467THl.A01(c57129Sey.A00.A05, T9h.A0I), true);
            if (Build.VERSION.SDK_INT >= 34) {
                AbstractC11690Vh.A00(accessibilityEventObtain, zA1Y);
            }
        }
        return accessibilityEventObtain;
    }

    public static final AccessibilityEvent A06(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, CharSequence charSequence, Integer num, Integer num2, Integer num3, int i) {
        AccessibilityEvent accessibilityEventA05 = A05(androidComposeViewAccessibilityDelegateCompat, i, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
        if (num != null) {
            accessibilityEventA05.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventA05.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventA05.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventA05.getText().add(charSequence);
        }
        return accessibilityEventA05;
    }

    public static final THB A07(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat) {
        if (androidComposeViewAccessibilityDelegateCompat.A0Y) {
            androidComposeViewAccessibilityDelegateCompat.A0Y = false;
            AndroidComposeView androidComposeView = androidComposeViewAccessibilityDelegateCompat.A0J;
            androidComposeViewAccessibilityDelegateCompat.A09 = TUF.A00(androidComposeView.A0v);
            if (A0L(androidComposeViewAccessibilityDelegateCompat)) {
                THB thb = androidComposeViewAccessibilityDelegateCompat.A09;
                C56371S3q c56371S3q = androidComposeViewAccessibilityDelegateCompat.A0C;
                C56371S3q c56371S3q2 = androidComposeViewAccessibilityDelegateCompat.A0B;
                Resources resources = androidComposeView.getContext().getResources();
                c56371S3q.A06();
                c56371S3q2.A06();
                C57129Sey c57129Sey = (C57129Sey) thb.A02(-1);
                C58572TUr c58572TUr = c57129Sey != null ? c57129Sey.A00 : null;
                C24750yX.A0F(c58572TUr);
                ArrayList arrayListA00 = TRZ.A00(c58572TUr, C24750yX.A07(c58572TUr), U3P.A00(thb, 33), U3P.A00(resources, 34));
                C24750yX.A0G(arrayListA00, 0);
                int iA05 = AnonymousClass001.A05(arrayListA00);
                int i = 1;
                if (1 <= iA05) {
                    while (true) {
                        int i2 = ((C58572TUr) arrayListA00.get(i - 1)).A02;
                        int i3 = ((C58572TUr) arrayListA00.get(i)).A02;
                        c56371S3q.A07(i2, i3);
                        c56371S3q2.A07(i3, i2);
                        if (i == iA05) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return androidComposeViewAccessibilityDelegateCompat.A09;
    }

    private final AbstractC57225SjC A08(InterfaceC60085U7f interfaceC60085U7f, C58572TUr c58572TUr) {
        S7C s7cA07 = c58572TUr.A07();
        return interfaceC60085U7f.ALI((InterfaceC60178UCi) this.A0J.A0S.getValue(), c58572TUr.A04.A0I, AbstractC57430Sn9.A00(s7cA07 != null ? ((TUX) s7cA07).A03 : 0L));
    }

    /* JADX WARN: Code restructure failed: missing block: B:368:0x078b, code lost:
    
        r5.setMovementGranularities((r5.getMovementGranularities() | 4) | 16);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x07c2 A[PHI: r35
      0x07c2: PHI (r35v2 X.TsM) = (r35v1 X.TsM), (r35v3 X.TsM) binds: [B:85:0x01d4, B:87:0x01d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0879  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0887  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x08c4  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x08d4  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0ae1  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0ae5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:532:0x08d0 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v3, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v5, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AccessibilityNodeInfoCompat A09(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, int i) {
        C57129Sey c57129Sey;
        AccessibilityNodeInfo accessibilityNodeInfo;
        C0QJ c0qj;
        ?? A0r;
        ?? A0r2;
        CharSequence charSequenceA0A;
        Object obj;
        int i2;
        int i3;
        int size;
        AccessibilityNodeInfo.CollectionInfo collectionInfoObtain;
        C58572TUr c58572TUrA09;
        C57251Sjg c57251Sjg;
        C57251Sjg c57251Sjg2;
        int iA03;
        int iA032;
        String str;
        int i4;
        int i5;
        C57128Sex c57128Sex;
        ArrayList arrayListA0t;
        int size2;
        int i6;
        TGV tgvA00;
        ClipDescription primaryClipDescription;
        int i7;
        int i8;
        C58572TUr c58572TUr;
        C59567Tsa c59567TsaA08;
        int i9;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        AndroidComposeView androidComposeView = androidComposeViewAccessibilityDelegateCompat.A0J;
        C57127Sew c57127Sew = (C57127Sew) androidComposeView.A0V.getValue();
        if (((c57127Sew == null || (lifecycleOwner = c57127Sew.A00) == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) ? null : lifecycle.getCurrentState()) == Lifecycle.State.DESTROYED || (c57129Sey = (C57129Sey) A07(androidComposeViewAccessibilityDelegateCompat).A02(i)) == null) {
            if (androidComposeViewAccessibilityDelegateCompat.A07.isEnabled()) {
                return null;
            }
            return new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain());
        }
        C58572TUr c58572TUr2 = c57129Sey.A00;
        C59567Tsa c59567TsaA082 = c58572TUr2.A08();
        TS6 ts6 = T9h.A0I;
        boolean zAreEqual = C24750yX.areEqual(AbstractC58467THl.A01(c59567TsaA082, ts6), true);
        if (zAreEqual && !AbstractC11730Vl.A00(androidComposeViewAccessibilityDelegateCompat.A07)) {
            return null;
        }
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain());
        accessibilityNodeInfoCompat.A0I(zAreEqual);
        if (i != -1) {
            C58572TUr c58572TUrA092 = c58572TUr2.A09();
            if (c58572TUrA092 != null) {
                int i10 = c58572TUrA092.A02;
                if (Integer.valueOf(i10) != null) {
                    int i11 = i10 != androidComposeView.A0v.A00().A02 ? i10 : -1;
                    accessibilityNodeInfoCompat.A00 = i11;
                    accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
                    accessibilityNodeInfo.setParent(androidComposeView, i11);
                }
            }
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("semanticsNode ", " has null parent", i));
        }
        Object parentForAccessibility = androidComposeView.getParentForAccessibility();
        View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
        accessibilityNodeInfoCompat.A00 = -1;
        accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
        accessibilityNodeInfo.setParent(view);
        accessibilityNodeInfoCompat.A01 = i;
        accessibilityNodeInfo.setSource(androidComposeView, i);
        accessibilityNodeInfo.setBoundsInScreen(A03(androidComposeViewAccessibilityDelegateCompat, c57129Sey));
        AndroidComposeView androidComposeView2 = androidComposeViewAccessibilityDelegateCompat.A0J;
        Context context = androidComposeView2.getContext();
        Resources resources = context.getResources();
        accessibilityNodeInfoCompat.A0C(C18M.A00(68));
        C59567Tsa c59567Tsa = c58572TUr2.A05;
        TS6 ts62 = T9h.A06;
        C42121sv c42121sv = c59567Tsa.A03;
        if (c42121sv.A06(ts62)) {
            accessibilityNodeInfoCompat.A0C(AbstractC36434HSp.A00(17));
        }
        TS6 ts63 = T9h.A0X;
        if (c42121sv.A06(ts63)) {
            accessibilityNodeInfoCompat.A0C("android.widget.TextView");
        }
        TGG tgg = (TGG) AbstractC58467THl.A01(c59567Tsa, T9h.A0R);
        if (tgg != null && (c58572TUr2.A01 || c58572TUr2.A0A(false, true).isEmpty())) {
            int i12 = tgg.A00;
            if (i12 == 4) {
                i9 = 2132033850;
            } else if (i12 == 2) {
                i9 = 2132033832;
            } else {
                String strA01 = AbstractC58466THk.A01(i12);
                if (i12 != 5 || c58572TUr2.A0B() || c59567Tsa.A01) {
                    accessibilityNodeInfoCompat.A0C(strA01);
                }
            }
            accessibilityNodeInfoCompat.A0F(resources.getString(i9));
        }
        accessibilityNodeInfo.setPackageName(context.getPackageName());
        accessibilityNodeInfo.setImportantForAccessibility(TUF.A03(c58572TUr2));
        boolean zA00 = AbstractC11730Vl.A00(androidComposeViewAccessibilityDelegateCompat.A07);
        List listA0A = c58572TUr2.A0A(false, true);
        int size3 = listA0A.size();
        int i13 = 0;
        for (int i14 = 0; i14 < size3; i14++) {
            C58572TUr c58572TUr3 = (C58572TUr) listA0A.get(i14);
            if (A07(androidComposeViewAccessibilityDelegateCompat).A03(c58572TUr3.A02)) {
                androidComposeView2.A0L().A01.get(c58572TUr3.A04);
                if (c58572TUr3.A02 != -1) {
                    C57129Sey c57129Sey2 = (C57129Sey) A07(androidComposeViewAccessibilityDelegateCompat).A02(c58572TUr3.A02);
                    boolean zAreEqual2 = (c57129Sey2 == null || (c58572TUr = c57129Sey2.A00) == null || (c59567TsaA08 = c58572TUr.A08()) == null) ? false : C24750yX.areEqual(AbstractC58467THl.A01(c59567TsaA08, ts6), true);
                    if (zA00 || !zAreEqual2) {
                        accessibilityNodeInfo.addChild(androidComposeView2, c58572TUr3.A02);
                    }
                    androidComposeViewAccessibilityDelegateCompat.A0A.A07(c58572TUr3.A02, i13);
                    i13++;
                }
            }
        }
        if (i == androidComposeViewAccessibilityDelegateCompat.A01) {
            accessibilityNodeInfo.setAccessibilityFocused(true);
            c0qj = C0QJ.A05;
        } else {
            accessibilityNodeInfo.setAccessibilityFocused(false);
            c0qj = C0QJ.A04;
        }
        accessibilityNodeInfoCompat.A0A(c0qj);
        C59557TsM c59557TsM = (C59557TsM) AbstractC58467THl.A01(c59567Tsa, ts62);
        List list = (List) AbstractC58467THl.A01(c59567Tsa, ts63);
        C59557TsM c59557TsM2 = list != null ? (C59557TsM) AbstractC12100Xa.A0V(list) : null;
        if (c59557TsM == null) {
            c59557TsM = c59557TsM2;
            if (c59557TsM2 == null) {
                charSequenceA0A = null;
            } else {
                AndroidComposeView androidComposeView3 = androidComposeViewAccessibilityDelegateCompat.A0J;
                androidComposeView3.A0T.getValue();
                InterfaceC60178UCi interfaceC60178UCi = (InterfaceC60178UCi) androidComposeView3.A0S.getValue();
                TCT tct = androidComposeViewAccessibilityDelegateCompat.A0N;
                SpannableString spannableString = new SpannableString(c59557TsM.A00);
                List list2 = c59557TsM.A03;
                int i15 = 0;
                if (list2 != null) {
                    int size4 = list2.size();
                    for (int i16 = 0; i16 < size4; i16++) {
                        TSL tslA0a = AbstractC56225RyY.A0a(list2, i16);
                        C58741Tbs c58741Tbs = (C58741Tbs) tslA0a.A02;
                        int i17 = tslA0a.A01;
                        int i18 = tslA0a.A00;
                        UBX ubx = c58741Tbs.A0C;
                        long jAf4 = ubx.Af4();
                        long j = c58741Tbs.A01;
                        C59566TsV c59566TsV = c58741Tbs.A08;
                        C57301Sko c57301Sko = c58741Tbs.A06;
                        TMz tMz = c58741Tbs.A0D;
                        C59749Twk c59749Twk = c58741Tbs.A09;
                        long j2 = c58741Tbs.A00;
                        TGU tgu = c58741Tbs.A0B;
                        long jAf42 = ubx.Af4();
                        long j3 = TVs.A01;
                        long jAf43 = (jAf4 == jAf42 ? c58741Tbs.A0C : C58555TNz.A00(jAf4)).Af4();
                        if (jAf43 != 16) {
                            spannableString.setSpan(new ForegroundColorSpan(TSS.A01(jAf43)), i17, i18, 33);
                        }
                        THo.A01(spannableString, interfaceC60178UCi, i17, i18, j);
                        if (c59566TsV == null) {
                            if (c57301Sko != null) {
                                c59566TsV = C59566TsV.A04;
                            }
                            if (tgu != null) {
                                TGU tgu2 = TGU.A03;
                                int i19 = tgu.A00;
                                if ((tgu2.A00 | i19) == i19) {
                                    spannableString.setSpan(new UnderlineSpan(), i17, i18, 33);
                                }
                                TGU tgu3 = TGU.A01;
                                int i20 = tgu.A00;
                                if ((tgu3.A00 | i20) == i20) {
                                    spannableString.setSpan(new StrikethroughSpan(), i17, i18, 33);
                                }
                            }
                            if (tMz != null) {
                                spannableString.setSpan(new ScaleXSpan(tMz.A00), i17, i18, 33);
                            }
                            THo.A00(spannableString, c59749Twk, i17, i18);
                            if (j2 != 16) {
                                spannableString.setSpan(new BackgroundColorSpan(TSS.A01(j2)), i17, i18, 33);
                            }
                        } else {
                            if (c57301Sko == null) {
                                i2 = 0;
                            }
                            boolean zA1S = C18O.A1S(C24750yX.A00(c59566TsV.A00, 600));
                            if (i2 != 1) {
                                i3 = 2;
                                if (zA1S) {
                                    i3 = 3;
                                }
                            } else {
                                i3 = 0;
                                if (zA1S) {
                                    i3 = 1;
                                }
                            }
                            spannableString.setSpan(new StyleSpan(i3), i17, i18, 33);
                            if (tgu != null) {
                            }
                            if (tMz != null) {
                            }
                            THo.A00(spannableString, c59749Twk, i17, i18);
                            if (j2 != 16) {
                            }
                        }
                        i2 = c57301Sko.A00;
                        boolean zA1S2 = C18O.A1S(C24750yX.A00(c59566TsV.A00, 600));
                        if (i2 != 1) {
                        }
                        spannableString.setSpan(new StyleSpan(i3), i17, i18, 33);
                        if (tgu != null) {
                        }
                        if (tMz != null) {
                        }
                        THo.A00(spannableString, c59749Twk, i17, i18);
                        if (j2 != 16) {
                        }
                    }
                }
                int length = c59557TsM.length();
                List list3 = c59557TsM.A01;
                if (list3 != null) {
                    A0r = C18O.A0r(list3);
                    int size5 = list3.size();
                    for (int i21 = 0; i21 < size5; i21++) {
                        Object obj2 = list3.get(i21);
                        TSL tsl = (TSL) obj2;
                        if ((tsl.A02 instanceof AbstractC58736Tbn) && TSL.A01(tsl, 0, length)) {
                            A0r.add(obj2);
                        }
                    }
                } else {
                    A0r = C17700kr.A00;
                }
                C24750yX.A0K(A0r, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.TtsAnnotation>>");
                int size6 = A0r.size();
                for (int i22 = 0; i22 < size6; i22++) {
                    TSL tslA0a2 = AbstractC56225RyY.A0a(A0r, i22);
                    AbstractC58736Tbn abstractC58736Tbn = (AbstractC58736Tbn) tslA0a2.A02;
                    int i23 = tslA0a2.A01;
                    int i24 = tslA0a2.A00;
                    if (!(abstractC58736Tbn instanceof S8C)) {
                        throw C18N.A16();
                    }
                    spannableString.setSpan(new TtsSpan.VerbatimBuilder(((S8C) abstractC58736Tbn).A00).build(), i23, i24, 33);
                }
                if (list3 != null) {
                    A0r2 = C18O.A0r(list3);
                    int size7 = list3.size();
                    for (int i25 = 0; i25 < size7; i25++) {
                        Object obj3 = list3.get(i25);
                        TSL tsl2 = (TSL) obj3;
                        if ((tsl2.A02 instanceof C58739Tbq) && TSL.A01(tsl2, 0, length)) {
                            A0r2.add(obj3);
                        }
                    }
                } else {
                    A0r2 = C17700kr.A00;
                }
                C24750yX.A0K(A0r2, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.UrlAnnotation>>");
                int size8 = A0r2.size();
                for (int i26 = 0; i26 < size8; i26++) {
                    TSL tslA0a3 = AbstractC56225RyY.A0a(A0r2, i26);
                    C58739Tbq c58739Tbq = (C58739Tbq) tslA0a3.A02;
                    int i27 = tslA0a3.A01;
                    int i28 = tslA0a3.A00;
                    WeakHashMap weakHashMap = tct.A01;
                    Object uRLSpan = weakHashMap.get(c58739Tbq);
                    if (uRLSpan == null) {
                        uRLSpan = new URLSpan(c58739Tbq.A00);
                        weakHashMap.put(c58739Tbq, uRLSpan);
                    }
                    spannableString.setSpan(uRLSpan, i27, i28, 33);
                }
                List listA01 = c59557TsM.A01(length);
                int size9 = listA01.size();
                while (true) {
                    int i29 = i15;
                    if (i29 >= size9) {
                        break;
                    }
                    TSL tslA0a4 = AbstractC56225RyY.A0a(listA01, i29);
                    if (tslA0a4.A01 != tslA0a4.A00) {
                        if (tslA0a4.A02 instanceof S8B) {
                            Object obj4 = tslA0a4.A02;
                            C24750yX.A0K(obj4, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                            TSL tsl3 = new TSL(obj4, "", tslA0a4.A01, tslA0a4.A00);
                            WeakHashMap weakHashMap2 = tct.A02;
                            Object obj5 = weakHashMap2.get(tsl3);
                            obj = obj5;
                            if (obj5 == null) {
                                URLSpan uRLSpan2 = new URLSpan(((S8B) tsl3.A02).A01);
                                weakHashMap2.put(tsl3, uRLSpan2);
                                obj = uRLSpan2;
                            }
                        } else {
                            WeakHashMap weakHashMap3 = tct.A00;
                            Object obj6 = weakHashMap3.get(tslA0a4);
                            obj = obj6;
                            if (obj6 == null) {
                                AbstractC58737Tbo abstractC58737Tbo = (AbstractC58737Tbo) tslA0a4.A02;
                                S3E s3e = new S3E();
                                s3e.A00 = abstractC58737Tbo;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                weakHashMap3.put(tslA0a4, s3e);
                                obj = s3e;
                            }
                        }
                        spannableString.setSpan(obj, tslA0a4.A01, tslA0a4.A00, 33);
                    }
                    i15++;
                }
                charSequenceA0A = A0A(spannableString);
            }
        }
        accessibilityNodeInfo.setText(charSequenceA0A);
        TS6 ts64 = T9h.A07;
        if (c42121sv.A06(ts64)) {
            accessibilityNodeInfo.setContentInvalid(true);
            accessibilityNodeInfo.setError((CharSequence) AbstractC58467THl.A01(c59567Tsa, ts64));
        }
        accessibilityNodeInfoCompat.A0G(TSW.A00(resources, c58572TUr2));
        accessibilityNodeInfoCompat.A0J(TSW.A03(c58572TUr2));
        Object objA01 = AbstractC58467THl.A01(c59567Tsa, T9h.A0a);
        if (objA01 != null) {
            if (objA01 == EnumC56737STu.A03) {
                accessibilityNodeInfoCompat.A0K(true);
            } else if (objA01 == EnumC56737STu.A02) {
                accessibilityNodeInfoCompat.A0K(false);
            }
        }
        TS6 ts65 = T9h.A0T;
        Boolean bool = (Boolean) AbstractC58467THl.A01(c59567Tsa, ts65);
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (tgg == null || tgg.A00 != 4) {
                accessibilityNodeInfoCompat.A0K(zBooleanValue);
            } else {
                accessibilityNodeInfo.setSelected(zBooleanValue);
            }
        }
        if (!c59567Tsa.A01 || c58572TUr2.A0A(false, true).isEmpty()) {
            List list4 = (List) AbstractC58467THl.A01(c59567Tsa, T9h.A03);
            accessibilityNodeInfoCompat.A0E(list4 != null ? (String) AbstractC12100Xa.A0V(list4) : null);
        }
        TS6 ts66 = T9h.A0W;
        String str2 = (String) AbstractC58467THl.A01(c59567Tsa, ts66);
        if (str2 != null) {
            C58572TUr c58572TUrA093 = c58572TUr2;
            while (true) {
                C59567Tsa c59567Tsa2 = c58572TUrA093.A05;
                TS6 ts67 = T8Y.A01;
                if (!C59567Tsa.A00(c59567Tsa2, ts67)) {
                    c58572TUrA093 = c58572TUrA093.A09();
                    if (c58572TUrA093 == null) {
                        break;
                    }
                } else if (AnonymousClass001.A1U(c59567Tsa2.A01(ts67))) {
                    accessibilityNodeInfo.setViewIdResourceName(str2);
                }
            }
        }
        if (AbstractC58467THl.A01(c59567Tsa, T9h.A09) != null) {
            accessibilityNodeInfo.setHeading(true);
        }
        if (i != -1) {
            C56371S3q c56371S3q = androidComposeViewAccessibilityDelegateCompat.A0A;
            int iA033 = TNM.A03(c56371S3q, c58572TUr2.A02);
            if (iA033 < 0 || (i8 = c56371S3q.A03[iA033]) == -1) {
                Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
            } else {
                accessibilityNodeInfo.setDrawingOrder(i8);
            }
        }
        accessibilityNodeInfo.setPassword(c42121sv.A06(T9h.A0P));
        accessibilityNodeInfo.setEditable(c42121sv.A06(T9h.A0G));
        Number number = (Number) AbstractC58467THl.A01(c59567Tsa, T9h.A0N);
        accessibilityNodeInfo.setMaxTextLength(number != null ? number.intValue() : -1);
        accessibilityNodeInfo.setEnabled(TSW.A02(c58572TUr2));
        TS6 ts68 = T9h.A08;
        accessibilityNodeInfo.setFocusable(c42121sv.A06(ts68));
        if (accessibilityNodeInfo.isFocusable()) {
            accessibilityNodeInfo.setFocused(AnonymousClass001.A1U(c59567Tsa.A01(ts68)));
            if (accessibilityNodeInfo.isFocused()) {
                accessibilityNodeInfoCompat.A08(2);
                androidComposeViewAccessibilityDelegateCompat.A02 = i;
            } else {
                accessibilityNodeInfoCompat.A08(1);
            }
        }
        accessibilityNodeInfo.setVisibleToUser(!TUF.A02(c58572TUr2));
        AbstractC58467THl.A01(c59567Tsa, T9h.A0M);
        accessibilityNodeInfoCompat.A0L(false);
        TGV tgvA002 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A0A);
        if (tgvA002 != null) {
            accessibilityNodeInfoCompat.A0L(tgg == null || !(((i7 = tgg.A00) == 4 || i7 == 3) && C24750yX.areEqual(AbstractC58467THl.A01(c59567Tsa, ts65), true)));
            if (TSW.A02(c58572TUr2) && accessibilityNodeInfo.isClickable()) {
                AbstractC56225RyY.A1B(accessibilityNodeInfoCompat, tgvA002.A00, 16);
            }
        }
        accessibilityNodeInfo.setLongClickable(false);
        TGV tgvA003 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A0C);
        if (tgvA003 != null) {
            accessibilityNodeInfo.setLongClickable(true);
            if (TSW.A02(c58572TUr2)) {
                AbstractC56225RyY.A1B(accessibilityNodeInfoCompat, tgvA003.A00, 32);
            }
        }
        TGV tgvA004 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A02);
        if (tgvA004 != null) {
            AbstractC56225RyY.A1B(accessibilityNodeInfoCompat, tgvA004.A00, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
        }
        if (TSW.A02(c58572TUr2)) {
            TGV tgvA005 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A0O);
            if (tgvA005 != null) {
                AbstractC56225RyY.A1B(accessibilityNodeInfoCompat, tgvA005.A00, 2097152);
            }
            TGV tgvA006 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A0B);
            if (tgvA006 != null) {
                AbstractC56225RyY.A1B(accessibilityNodeInfoCompat, tgvA006.A00, android.R.id.accessibilityActionImeEnter);
            }
            TGV tgvA007 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A04);
            if (tgvA007 != null) {
                AbstractC56225RyY.A1B(accessibilityNodeInfoCompat, tgvA007.A00, 65536);
            }
            TGV tgvA008 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A0H);
            if (tgvA008 != null && accessibilityNodeInfo.isFocused() && (primaryClipDescription = androidComposeView2.A0m.A00.getPrimaryClipDescription()) != null && primaryClipDescription.hasMimeType("text/*")) {
                AbstractC56225RyY.A1B(accessibilityNodeInfoCompat, tgvA008.A00, Constants.LOAD_RESULT_PGO);
            }
        }
        String strA0B = A0B(c58572TUr2);
        if (strA0B != null && strA0B.length() != 0) {
            accessibilityNodeInfo.setTextSelection(A02(androidComposeViewAccessibilityDelegateCompat, c58572TUr2), A01(androidComposeViewAccessibilityDelegateCompat, c58572TUr2));
            TGV tgvA009 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A0N);
            AbstractC56225RyY.A1B(accessibilityNodeInfoCompat, tgvA009 != null ? tgvA009.A00 : null, 131072);
            accessibilityNodeInfoCompat.A08(256);
            accessibilityNodeInfoCompat.A08(512);
            accessibilityNodeInfo.setMovementGranularities(11);
            List list5 = (List) AbstractC58467THl.A01(c59567Tsa, T9h.A03);
            if ((list5 == null || list5.isEmpty()) && c42121sv.A06(AbstractC58316T9g.A08) && (!c42121sv.A06(ts62) || C24750yX.areEqual(AbstractC58467THl.A01(c59567Tsa, ts68), true))) {
                C58734Tbl c58734TblA0F = c58572TUr2.A04;
                U2X u2x = U2X.A00;
                while (true) {
                    c58734TblA0F = c58734TblA0F.A0F();
                    if (c58734TblA0F == null) {
                        break;
                    }
                    if (AbstractC165627oS.A1Z(c58734TblA0F, u2x)) {
                        C59567Tsa c59567TsaBCx = c58734TblA0F.BCx();
                        if (c59567TsaBCx != null && C24750yX.areEqual(AbstractC58467THl.A01(c59567TsaBCx, ts68), true)) {
                            break;
                        }
                    }
                }
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        arrayListA0t2.add("androidx.compose.ui.semantics.id");
        CharSequence charSequenceA05 = accessibilityNodeInfoCompat.A05();
        if (charSequenceA05 != null && charSequenceA05.length() != 0 && c42121sv.A06(AbstractC58316T9g.A08)) {
            arrayListA0t2.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
        }
        if (c42121sv.A06(ts66)) {
            arrayListA0t2.add("androidx.compose.ui.semantics.testTag");
        }
        if (c42121sv.A06(T9h.A0U)) {
            arrayListA0t2.add("androidx.compose.ui.semantics.shapeType");
            arrayListA0t2.add("androidx.compose.ui.semantics.shapeRect");
            arrayListA0t2.add("androidx.compose.ui.semantics.shapeCorners");
            arrayListA0t2.add("androidx.compose.ui.semantics.shapeRegion");
        }
        accessibilityNodeInfo.setAvailableExtraData(arrayListA0t2);
        C58444TGd c58444TGd = (C58444TGd) AbstractC58467THl.A01(c59567Tsa, T9h.A0Q);
        if (c58444TGd != null) {
            TS6 ts69 = AbstractC58316T9g.A0M;
            accessibilityNodeInfoCompat.A0C(AbstractC36434HSp.A00(c42121sv.A06(ts69) ? 272 : 271));
            if (c58444TGd != C58444TGd.A02) {
                accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, 0.0f, c58444TGd.A01.A00, c58444TGd.A00));
            }
            if (c42121sv.A06(ts69) && TSW.A02(c58572TUr2)) {
                float f = c58444TGd.A00;
                float f2 = c58444TGd.A01.A00;
                float f3 = f2;
                if (f2 < 0.0f) {
                    f3 = 0.0f;
                }
                if (f < f3) {
                    accessibilityNodeInfoCompat.A0A(C0QJ.A0Z);
                }
                if (f > (0.0f > f2 ? f2 : 0.0f)) {
                    accessibilityNodeInfoCompat.A0A(C0QJ.A0X);
                }
            }
        }
        if (TSW.A02(c58572TUr2) && (tgvA00 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A0M)) != null) {
            AbstractC56225RyY.A1B(accessibilityNodeInfoCompat, tgvA00.A00, android.R.id.accessibilityActionSetProgress);
        }
        C59567Tsa c59567TsaA083 = c58572TUr2.A08();
        TS6 ts610 = T9h.A00;
        C57128Sex c57128Sex2 = (C57128Sex) AbstractC58467THl.A01(c59567TsaA083, ts610);
        if (c57128Sex2 == null) {
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            if (AbstractC58467THl.A01(c58572TUr2.A08(), T9h.A0S) != null) {
                List listA0A2 = c58572TUr2.A0A(false, true);
                int size10 = listA0A2.size();
                for (int i30 = 0; i30 < size10; i30++) {
                    C58572TUr c58572TUr4 = (C58572TUr) listA0A2.get(i30);
                    if (C59567Tsa.A00(c58572TUr4.A08(), ts65)) {
                        arrayListA0t3.add(c58572TUr4);
                    }
                }
            }
            if (!arrayListA0t3.isEmpty()) {
                int size11 = 1;
                if (A0Q(arrayListA0t3)) {
                    size = 1;
                    size11 = arrayListA0t3.size();
                } else {
                    size = arrayListA0t3.size();
                }
                collectionInfoObtain = AccessibilityNodeInfo.CollectionInfo.obtain(size, size11, false, 0);
            }
            AbstractC58467THl.A01(c58572TUr2.A08(), T9h.A01);
            c58572TUrA09 = c58572TUr2.A09();
            if (c58572TUrA09 != null && AbstractC58467THl.A01(c58572TUrA09.A08(), T9h.A0S) != null && (((c57128Sex = (C57128Sex) AbstractC58467THl.A01(c58572TUrA09.A08(), ts610)) == null || (c57128Sex.A01 >= 0 && c57128Sex.A00 >= 0)) && C59567Tsa.A00(c58572TUr2.A08(), ts65))) {
                arrayListA0t = AnonymousClass001.A0t();
                List listA0A3 = c58572TUrA09.A0A(false, true);
                size2 = listA0A3.size();
                int i31 = 0;
                for (i6 = 0; i6 < size2; i6++) {
                    C58572TUr c58572TUr5 = (C58572TUr) listA0A3.get(i6);
                    if (C59567Tsa.A00(c58572TUr5.A08(), ts65)) {
                        arrayListA0t.add(c58572TUr5);
                        if (c58572TUr5.A04.A0Y.A06.A03 < c58572TUr2.A04.A0Y.A06.A03) {
                            i31++;
                        }
                    }
                }
                if (!arrayListA0t.isEmpty()) {
                    int i32 = i31;
                    int i33 = 0;
                    if (A0Q(arrayListA0t)) {
                        i32 = 0;
                        i33 = i31;
                    }
                    C59567Tsa c59567TsaA084 = c58572TUr2.A08();
                    C59938U1c c59938U1c = C59938U1c.A00;
                    Object objA04 = c59567TsaA084.A03.A04(ts65);
                    if (objA04 == null) {
                        objA04 = c59938U1c.invoke();
                    }
                    accessibilityNodeInfoCompat.A0H(C11760Vo.A00(i32, 1, i33, 1, false, AnonymousClass001.A1U(objA04)));
                }
            }
            c57251Sjg = (C57251Sjg) AbstractC58467THl.A01(c59567Tsa, T9h.A0B);
            Object objA012 = AbstractC58467THl.A01(c59567Tsa, AbstractC58316T9g.A0J);
            if (c57251Sjg != null && objA012 != null) {
                if (AbstractC58467THl.A01(c58572TUr2.A08(), ts610) == null && AbstractC58467THl.A01(c58572TUr2.A08(), T9h.A0S) == null) {
                    accessibilityNodeInfoCompat.A0C(AbstractC36434HSp.A00(269));
                }
                if (AbstractC56225RyY.A01(c57251Sjg.A00) > 0.0f) {
                    accessibilityNodeInfo.setScrollable(true);
                }
                if (TSW.A02(c58572TUr2)) {
                    if (A0O(c57251Sjg)) {
                        accessibilityNodeInfoCompat.A0A(C0QJ.A0Z);
                        accessibilityNodeInfoCompat.A0A(c58572TUr2.A04.A0I == EnumC56738STv.A03 ? C0QJ.A0b : C0QJ.A0c);
                    }
                    if (A0N(c57251Sjg)) {
                        accessibilityNodeInfoCompat.A0A(C0QJ.A0X);
                        accessibilityNodeInfoCompat.A0A(c58572TUr2.A04.A0I == EnumC56738STv.A03 ? C0QJ.A0c : C0QJ.A0b);
                    }
                }
            }
            c57251Sjg2 = (C57251Sjg) AbstractC58467THl.A01(c59567Tsa, T9h.A0c);
            if (c57251Sjg2 != null && objA012 != null) {
                if (AbstractC58467THl.A01(c58572TUr2.A08(), ts610) == null && AbstractC58467THl.A01(c58572TUr2.A08(), T9h.A0S) == null) {
                    accessibilityNodeInfoCompat.A0C(AbstractC36434HSp.A00(95));
                }
                if (AbstractC56225RyY.A01(c57251Sjg2.A00) > 0.0f) {
                    accessibilityNodeInfo.setScrollable(true);
                }
                if (TSW.A02(c58572TUr2)) {
                    if (A0O(c57251Sjg2)) {
                        accessibilityNodeInfoCompat.A0A(C0QJ.A0Z);
                        accessibilityNodeInfoCompat.A0A(C0QJ.A0Y);
                    }
                    if (A0N(c57251Sjg2)) {
                        accessibilityNodeInfoCompat.A0A(C0QJ.A0X);
                        accessibilityNodeInfoCompat.A0A(C0QJ.A0e);
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                AbstractC57413Smr.A00(c58572TUr2, accessibilityNodeInfoCompat);
            }
            accessibilityNodeInfo.setPaneTitle((CharSequence) AbstractC58467THl.A01(c59567Tsa, T9h.A0O));
            if (TSW.A02(c58572TUr2)) {
                TGV tgvA0010 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A06);
                if (tgvA0010 != null) {
                    AbstractC56225RyY.A1B(accessibilityNodeInfoCompat, tgvA0010.A00, Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED);
                }
                TGV tgvA0011 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A01);
                if (tgvA0011 != null) {
                    AbstractC56225RyY.A1B(accessibilityNodeInfoCompat, tgvA0011.A00, Constants.LOAD_RESULT_WITH_VDEX_ODEX);
                }
                TGV tgvA0012 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A05);
                if (tgvA0012 != null) {
                    AbstractC56225RyY.A1B(accessibilityNodeInfoCompat, tgvA0012.A00, Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
                }
                TS6 ts611 = AbstractC58316T9g.A03;
                if (c42121sv.A06(ts611)) {
                    List list6 = (List) c59567Tsa.A01(ts611);
                    int size12 = list6.size();
                    AbstractC57332SlW abstractC57332SlW = A0a;
                    int i34 = abstractC57332SlW.A00;
                    if (size12 >= i34) {
                        throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("Can't have more than ", " custom actions for one widget", i34));
                    }
                    C0AF c0af = new C0AF(10);
                    C56375S3u c56375S3u = AbstractC57734SuI.A00;
                    C56375S3u c56375S3uA02 = C56375S3u.A02();
                    C0AF c0af2 = androidComposeViewAccessibilityDelegateCompat.A0I;
                    if (c0af2.A01(i) >= 0) {
                        Object objA00 = AbstractC07690Bw.A00(c0af2, i);
                        C56372S3r c56372S3r = new C56372S3r();
                        c56372S3r.A01 = new int[16];
                        int[] iArr = abstractC57332SlW.A01;
                        int i35 = abstractC57332SlW.A00;
                        for (int i36 = 0; i36 < i35; i36++) {
                            c56372S3r.A02(iArr[i36]);
                        }
                        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                        if (0 < list6.size()) {
                            list6.get(0);
                            C24750yX.A0F(objA00);
                            throw AnonymousClass001.A0R("getLabel");
                        }
                        if (0 < arrayListA0t4.size()) {
                            arrayListA0t4.get(0);
                            c56372S3r.A01(0);
                            throw AnonymousClass001.A0R("getLabel");
                        }
                    } else if (0 < list6.size()) {
                        list6.get(0);
                        abstractC57332SlW.A01(0);
                        throw AnonymousClass001.A0R("getLabel");
                    }
                    androidComposeViewAccessibilityDelegateCompat.A0H.A08(i, c0af);
                    c0af2.A08(i, c56375S3uA02);
                }
            }
            accessibilityNodeInfo.setScreenReaderFocusable(TSW.A01(resources, c58572TUr2));
            C56371S3q c56371S3q2 = androidComposeViewAccessibilityDelegateCompat.A0C;
            iA03 = TNM.A03(c56371S3q2, i);
            if (iA03 >= 0 && (i5 = c56371S3q2.A03[iA03]) != -1) {
                A0K(androidComposeView2.A0L(), i5);
                accessibilityNodeInfo.setTraversalBefore(androidComposeView2, i5);
                A0C(null, androidComposeViewAccessibilityDelegateCompat, accessibilityNodeInfoCompat, "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL", i);
            }
            C56371S3q c56371S3q3 = androidComposeViewAccessibilityDelegateCompat.A0B;
            iA032 = TNM.A03(c56371S3q3, i);
            if (iA032 >= 0 && (i4 = c56371S3q3.A03[iA032]) != -1) {
                A0K(androidComposeView2.A0L(), i4);
            }
            str = (String) AbstractC58467THl.A01(c59567Tsa, T8Y.A00);
            if (str != null) {
                return accessibilityNodeInfoCompat;
            }
            accessibilityNodeInfoCompat.A0C(str);
            return accessibilityNodeInfoCompat;
        }
        collectionInfoObtain = AccessibilityNodeInfo.CollectionInfo.obtain(c57128Sex2.A01, c57128Sex2.A00, false, 0);
        accessibilityNodeInfo.setCollectionInfo(collectionInfoObtain);
        AbstractC58467THl.A01(c58572TUr2.A08(), T9h.A01);
        c58572TUrA09 = c58572TUr2.A09();
        if (c58572TUrA09 != null) {
            arrayListA0t = AnonymousClass001.A0t();
            List listA0A32 = c58572TUrA09.A0A(false, true);
            size2 = listA0A32.size();
            int i312 = 0;
            while (i6 < size2) {
            }
            if (!arrayListA0t.isEmpty()) {
            }
        }
        c57251Sjg = (C57251Sjg) AbstractC58467THl.A01(c59567Tsa, T9h.A0B);
        Object objA0122 = AbstractC58467THl.A01(c59567Tsa, AbstractC58316T9g.A0J);
        if (c57251Sjg != null) {
            if (AbstractC58467THl.A01(c58572TUr2.A08(), ts610) == null) {
                accessibilityNodeInfoCompat.A0C(AbstractC36434HSp.A00(269));
            }
            if (AbstractC56225RyY.A01(c57251Sjg.A00) > 0.0f) {
            }
            if (TSW.A02(c58572TUr2)) {
            }
        }
        c57251Sjg2 = (C57251Sjg) AbstractC58467THl.A01(c59567Tsa, T9h.A0c);
        if (c57251Sjg2 != null) {
            if (AbstractC58467THl.A01(c58572TUr2.A08(), ts610) == null) {
                accessibilityNodeInfoCompat.A0C(AbstractC36434HSp.A00(95));
            }
            if (AbstractC56225RyY.A01(c57251Sjg2.A00) > 0.0f) {
            }
            if (TSW.A02(c58572TUr2)) {
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
        }
        accessibilityNodeInfo.setPaneTitle((CharSequence) AbstractC58467THl.A01(c59567Tsa, T9h.A0O));
        if (TSW.A02(c58572TUr2)) {
        }
        accessibilityNodeInfo.setScreenReaderFocusable(TSW.A01(resources, c58572TUr2));
        C56371S3q c56371S3q22 = androidComposeViewAccessibilityDelegateCompat.A0C;
        iA03 = TNM.A03(c56371S3q22, i);
        if (iA03 >= 0) {
            A0K(androidComposeView2.A0L(), i5);
            accessibilityNodeInfo.setTraversalBefore(androidComposeView2, i5);
            A0C(null, androidComposeViewAccessibilityDelegateCompat, accessibilityNodeInfoCompat, "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL", i);
        }
        C56371S3q c56371S3q32 = androidComposeViewAccessibilityDelegateCompat.A0B;
        iA032 = TNM.A03(c56371S3q32, i);
        if (iA032 >= 0) {
            A0K(androidComposeView2.A0L(), i4);
        }
        str = (String) AbstractC58467THl.A01(c59567Tsa, T8Y.A00);
        if (str != null) {
        }
    }

    public static final CharSequence A0A(CharSequence charSequence) {
        int i = LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
        if (charSequence == null || charSequence.length() == 0 || charSequence.length() <= 100000) {
            return charSequence;
        }
        if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(LocationComponentCompassEngine.SENSOR_DELAY_MICROS))) {
            i = 99999;
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(0, i);
        C24750yX.A0K(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
        return charSequenceSubSequence;
    }

    public static final String A0B(C58572TUr c58572TUr) {
        Object objA0V;
        if (c58572TUr == null) {
            return null;
        }
        C59567Tsa c59567Tsa = c58572TUr.A05;
        TS6 ts6 = T9h.A03;
        C42121sv c42121sv = c59567Tsa.A03;
        if (c42121sv.A06(ts6)) {
            return AbstractC57432SnB.A00(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, (List) c59567Tsa.A01(ts6));
        }
        TS6 ts62 = T9h.A06;
        if (c42121sv.A06(ts62)) {
            objA0V = AbstractC58467THl.A01(c59567Tsa, ts62);
        } else {
            List list = (List) AbstractC58467THl.A01(c59567Tsa, T9h.A0X);
            if (list == null) {
                return null;
            }
            objA0V = AbstractC12100Xa.A0V(list);
        }
        C59557TsM c59557TsM = (C59557TsM) objA0V;
        if (c59557TsM != null) {
            return c59557TsM.A00;
        }
        return null;
    }

    public static final void A0C(Bundle bundle, AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, String str, int i) {
        C58572TUr c58572TUr;
        InterfaceC60085U7f interfaceC60085U7f;
        Region regionA04;
        float[] fArrA0R;
        Rect rectA0U;
        RectF rectF;
        C56371S3q c56371S3q;
        int i2;
        C57129Sey c57129Sey = (C57129Sey) A07(androidComposeViewAccessibilityDelegateCompat).A02(i);
        if (c57129Sey == null || (c58572TUr = c57129Sey.A00) == null) {
            return;
        }
        String strA0B = A0B(c58572TUr);
        if (C24750yX.areEqual(str, "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL")) {
            c56371S3q = androidComposeViewAccessibilityDelegateCompat.A0C;
        } else {
            if (!C24750yX.areEqual(str, "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL")) {
                C59567Tsa c59567Tsa = c58572TUr.A05;
                TS6 ts6 = AbstractC58316T9g.A08;
                C42121sv c42121sv = c59567Tsa.A03;
                if (c42121sv.A06(ts6) && bundle != null && C24750yX.areEqual(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
                    int i3 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
                    int i4 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
                    if (i4 > 0 && i3 >= 0) {
                        if (i3 < (strA0B != null ? strA0B.length() : Integer.MAX_VALUE)) {
                            TNS tnsA00 = AbstractC58466THk.A00(c59567Tsa);
                            if (tnsA00 != null) {
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                int i5 = 0;
                                do {
                                    if (i3 + i5 >= tnsA00.A04.A03.length()) {
                                        rectF = null;
                                    } else {
                                        TNO tnoA05 = tnsA00.A05(i3 + i5);
                                        rectF = null;
                                        S7C s7cA07 = c58572TUr.A07();
                                        TNO tnoA02 = tnoA05.A02((s7cA07 == null || !s7cA07.A0h().A09) ? 0L : s7cA07.Bef(0L));
                                        TNO tnoA052 = c58572TUr.A05();
                                        boolean zA1S = AbstractC93754aD.A1S((tnoA02.A01 > tnoA052.A02 ? 1 : (tnoA02.A01 == tnoA052.A02 ? 0 : -1))) & AbstractC93754aD.A1S((tnoA052.A01 > tnoA02.A02 ? 1 : (tnoA052.A01 == tnoA02.A02 ? 0 : -1))) & AbstractC93754aD.A1S((tnoA02.A03 > tnoA052.A00 ? 1 : (tnoA02.A03 == tnoA052.A00 ? 0 : -1)));
                                        if (tnoA052.A03 < tnoA02.A00 && (zA1S & true)) {
                                            TNO tnoA03 = tnoA02.A03(tnoA052);
                                            AndroidComposeView androidComposeView = androidComposeViewAccessibilityDelegateCompat.A0J;
                                            long jBeg = androidComposeView.Beg((AbstractC56224RyX.A0H(tnoA03.A03) & KeyPairVersion.UINT32MAX) | (AbstractC56224RyX.A0H(tnoA03.A01) << 32));
                                            long jBeg2 = androidComposeView.Beg(AbstractC56226RyZ.A0S(tnoA03.A02, tnoA03.A00));
                                            float fA01 = AbstractC36439HSu.A01(jBeg);
                                            float fA012 = AbstractC36439HSu.A01(jBeg2);
                                            float fMin = Math.min(fA01, fA012);
                                            float fA04 = AbstractC56224RyX.A04(jBeg, KeyPairVersion.UINT32MAX);
                                            float fA042 = AbstractC56224RyX.A04(jBeg2, KeyPairVersion.UINT32MAX);
                                            rectF = new RectF(fMin, Math.min(fA04, fA042), Math.max(fA01, fA012), Math.max(fA04, fA042));
                                        }
                                    }
                                    arrayListA0t.add(rectF);
                                    i5++;
                                } while (i5 < i4);
                                accessibilityNodeInfoCompat.A02.getExtras().putParcelableArray(str, (Parcelable[]) arrayListA0t.toArray(new RectF[0]));
                                return;
                            }
                            return;
                        }
                    }
                    Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
                    return;
                }
                TS6 ts62 = T9h.A0W;
                if (c42121sv.A06(ts62) && bundle != null && C24750yX.areEqual(str, "androidx.compose.ui.semantics.testTag")) {
                    String str2 = (String) AbstractC58467THl.A01(c59567Tsa, ts62);
                    if (str2 != null) {
                        accessibilityNodeInfoCompat.A02.getExtras().putCharSequence(str, str2);
                        return;
                    }
                    return;
                }
                if (C24750yX.areEqual(str, "androidx.compose.ui.semantics.id")) {
                    accessibilityNodeInfoCompat.A02.getExtras().putInt(str, c58572TUr.A02);
                    return;
                }
                if (C24750yX.areEqual(str, "androidx.compose.ui.semantics.shapeType")) {
                    InterfaceC60085U7f interfaceC60085U7f2 = (InterfaceC60085U7f) AbstractC58467THl.A01(c59567Tsa, T9h.A0U);
                    if (interfaceC60085U7f2 != null) {
                        AbstractC57225SjC abstractC57225SjCA08 = androidComposeViewAccessibilityDelegateCompat.A08(interfaceC60085U7f2, c58572TUr);
                        if (abstractC57225SjCA08 instanceof S6R) {
                            AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
                            accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                            accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", AbstractC56225RyY.A0U(abstractC57225SjCA08.A00()));
                            return;
                        } else {
                            if (abstractC57225SjCA08 instanceof S6S) {
                                AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfoCompat.A02;
                                accessibilityNodeInfo2.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                                accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", AbstractC56225RyY.A0U(abstractC57225SjCA08.A00()));
                                accessibilityNodeInfo2.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", A0R(abstractC57225SjCA08));
                                return;
                            }
                            if (!(abstractC57225SjCA08 instanceof S6Q)) {
                                throw C18N.A16();
                            }
                            AccessibilityNodeInfo accessibilityNodeInfo3 = accessibilityNodeInfoCompat.A02;
                            accessibilityNodeInfo3.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                            accessibilityNodeInfo3.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", androidComposeViewAccessibilityDelegateCompat.A04(abstractC57225SjCA08));
                            return;
                        }
                    }
                    return;
                }
                if (C24750yX.areEqual(str, "androidx.compose.ui.semantics.shapeRect")) {
                    InterfaceC60085U7f interfaceC60085U7f3 = (InterfaceC60085U7f) AbstractC58467THl.A01(c59567Tsa, T9h.A0U);
                    if (interfaceC60085U7f3 != null) {
                        AbstractC57225SjC abstractC57225SjCA082 = androidComposeViewAccessibilityDelegateCompat.A08(interfaceC60085U7f3, c58572TUr);
                        if (((abstractC57225SjCA082 instanceof S6R) || (abstractC57225SjCA082 instanceof S6S)) && (rectA0U = AbstractC56225RyY.A0U(abstractC57225SjCA082.A00())) != null) {
                            accessibilityNodeInfoCompat.A02.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", rectA0U);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (C24750yX.areEqual(str, "androidx.compose.ui.semantics.shapeCorners")) {
                    InterfaceC60085U7f interfaceC60085U7f4 = (InterfaceC60085U7f) AbstractC58467THl.A01(c59567Tsa, T9h.A0U);
                    if (interfaceC60085U7f4 == null || (fArrA0R = A0R(androidComposeViewAccessibilityDelegateCompat.A08(interfaceC60085U7f4, c58572TUr))) == null) {
                        return;
                    }
                    accessibilityNodeInfoCompat.A02.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrA0R);
                    return;
                }
                if (!C24750yX.areEqual(str, "androidx.compose.ui.semantics.shapeRegion") || (interfaceC60085U7f = (InterfaceC60085U7f) AbstractC58467THl.A01(c59567Tsa, T9h.A0U)) == null || (regionA04 = androidComposeViewAccessibilityDelegateCompat.A04(androidComposeViewAccessibilityDelegateCompat.A08(interfaceC60085U7f, c58572TUr))) == null) {
                    return;
                }
                accessibilityNodeInfoCompat.A02.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionA04);
                return;
            }
            c56371S3q = androidComposeViewAccessibilityDelegateCompat.A0B;
        }
        int iA03 = TNM.A03(c56371S3q, i);
        if (iA03 < 0 || (i2 = c56371S3q.A03[iA03]) == -1) {
            return;
        }
        accessibilityNodeInfoCompat.A02.getExtras().putInt(str, i2);
    }

    public static final void A0D(AccessibilityEvent accessibilityEvent, AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat) {
        if (A0L(androidComposeViewAccessibilityDelegateCompat)) {
            if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
                androidComposeViewAccessibilityDelegateCompat.A0Z = true;
            }
            try {
                androidComposeViewAccessibilityDelegateCompat.A0U.invoke(accessibilityEvent);
            } finally {
                androidComposeViewAccessibilityDelegateCompat.A0Z = false;
            }
        }
    }

    public static final void A0E(C58734Tbl c58734Tbl, AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat) {
        if (androidComposeViewAccessibilityDelegateCompat.A08.add(c58734Tbl)) {
            androidComposeViewAccessibilityDelegateCompat.A0W.DGA(C0Es.A00);
        }
    }

    public static final void A0F(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, int i) {
        C57176Shy c57176Shy = androidComposeViewAccessibilityDelegateCompat.A0L;
        if (c57176Shy != null) {
            int i2 = c57176Shy.A05.A02;
            if (i != i2) {
                return;
            }
            if (SystemClock.uptimeMillis() - c57176Shy.A04 <= 1000) {
                AccessibilityEvent accessibilityEventA05 = A05(androidComposeViewAccessibilityDelegateCompat, A00(androidComposeViewAccessibilityDelegateCompat, i2), 131072);
                accessibilityEventA05.setFromIndex(c57176Shy.A01);
                accessibilityEventA05.setToIndex(c57176Shy.A03);
                accessibilityEventA05.setAction(c57176Shy.A00);
                accessibilityEventA05.setMovementGranularity(c57176Shy.A02);
                accessibilityEventA05.getText().add(A0B(c57176Shy.A05));
                A0D(accessibilityEventA05, androidComposeViewAccessibilityDelegateCompat);
            }
        }
        androidComposeViewAccessibilityDelegateCompat.A0L = null;
    }

    public static final void A0G(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, C58727Tbe c58727Tbe) {
        if (c58727Tbe.A05.contains(c58727Tbe)) {
            androidComposeViewAccessibilityDelegateCompat.A0J.A0j.A00(c58727Tbe, new L73(6, androidComposeViewAccessibilityDelegateCompat, c58727Tbe), androidComposeViewAccessibilityDelegateCompat.A0V);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0H(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, C58348TBa c58348TBa, C58572TUr c58572TUr) {
        int[] iArr = S1T.A00;
        S1G s1g = new S1G(6);
        List listA0A = c58572TUr.A0A(false, true);
        int size = listA0A.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                S1G s1g2 = c58348TBa.A00;
                int[] iArr2 = s1g2.A02;
                long[] jArr = s1g2.A03;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    loop1: while (true) {
                        long j = jArr[i2];
                        if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                            int iA06 = 8 - AbstractC56224RyX.A06(i2, length);
                            for (int i3 = 0; i3 < iA06; i3++) {
                                if ((255 & j) < 128 && !s1g.A04(iArr2[(i2 << 3) + i3])) {
                                    break loop1;
                                }
                                j >>= 8;
                            }
                            if (iA06 != 8) {
                                break;
                            } else if (i2 == length) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                List listA0A2 = c58572TUr.A0A(false, true);
                int size2 = listA0A2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    C58572TUr c58572TUr2 = (C58572TUr) listA0A2.get(i4);
                    C58348TBa c58348TBa2 = (C58348TBa) androidComposeViewAccessibilityDelegateCompat.A0F.A02(c58572TUr2.A02);
                    if (c58348TBa2 != null && A07(androidComposeViewAccessibilityDelegateCompat).A03(c58572TUr2.A02)) {
                        A0H(androidComposeViewAccessibilityDelegateCompat, c58348TBa2, c58572TUr2);
                    }
                }
                return;
            }
            C58572TUr c58572TUr3 = (C58572TUr) listA0A.get(i);
            if (A07(androidComposeViewAccessibilityDelegateCompat).A03(c58572TUr3.A02)) {
                if (!c58348TBa.A00.A04(c58572TUr3.A02)) {
                    break;
                } else {
                    s1g.A05(c58572TUr3.A02);
                }
            }
            i++;
        }
        A0E(c58572TUr.A04, androidComposeViewAccessibilityDelegateCompat);
    }

    public static final void A0I(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, Integer num, List list, int i, int i2) {
        if (i == Integer.MIN_VALUE || !A0L(androidComposeViewAccessibilityDelegateCompat)) {
            return;
        }
        AccessibilityEvent accessibilityEventA05 = A05(androidComposeViewAccessibilityDelegateCompat, i, i2);
        if (num != null) {
            accessibilityEventA05.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventA05.setContentDescription(AbstractC57432SnB.A00(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, list));
        }
        A0D(accessibilityEventA05, androidComposeViewAccessibilityDelegateCompat);
    }

    public static final void A0J(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, String str, int i, int i2) {
        AccessibilityEvent accessibilityEventA05 = A05(androidComposeViewAccessibilityDelegateCompat, A00(androidComposeViewAccessibilityDelegateCompat, i), 32);
        accessibilityEventA05.setContentChangeTypes(i2);
        if (str != null) {
            accessibilityEventA05.getText().add(str);
        }
        A0D(accessibilityEventA05, androidComposeViewAccessibilityDelegateCompat);
    }

    public static final void A0K(C9A0 c9a0, int i) {
        Object next;
        Iterator itA10 = AnonymousClass001.A10(c9a0.A01);
        do {
            next = null;
            if (!itA10.hasNext()) {
                break;
            } else {
                next = itA10.next();
            }
        } while (((C58734Tbl) ((Map.Entry) next).getKey()).A02 != i);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            entry.getValue();
        }
    }

    public static final boolean A0L(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat) {
        return androidComposeViewAccessibilityDelegateCompat.A07.isEnabled() && !androidComposeViewAccessibilityDelegateCompat.A0S.isEmpty();
    }

    public static final boolean A0M(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, C58572TUr c58572TUr, int i, int i2, boolean z) {
        String strA0B;
        Integer numValueOf;
        C59567Tsa c59567Tsa = c58572TUr.A05;
        TS6 ts6 = AbstractC58316T9g.A0N;
        if (C59567Tsa.A00(c59567Tsa, ts6) && TSW.A02(c58572TUr)) {
            Function3 function3 = (Function3) ((TGV) c59567Tsa.A01(ts6)).A01;
            if (function3 != null) {
                return AnonymousClass001.A1U(function3.invoke(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)));
            }
        } else if ((i != i2 || i2 != androidComposeViewAccessibilityDelegateCompat.A00) && (strA0B = A0B(c58572TUr)) != null) {
            if (i < 0 || i != i2 || i2 > strA0B.length()) {
                i = -1;
            }
            androidComposeViewAccessibilityDelegateCompat.A00 = i;
            int length = strA0B.length();
            boolean z2 = length > 0;
            int i3 = c58572TUr.A02;
            int iA00 = A00(androidComposeViewAccessibilityDelegateCompat, i3);
            Integer numValueOf2 = null;
            if (z2) {
                numValueOf = Integer.valueOf(androidComposeViewAccessibilityDelegateCompat.A00);
                numValueOf2 = Integer.valueOf(length);
            } else {
                numValueOf = null;
            }
            A0D(A06(androidComposeViewAccessibilityDelegateCompat, strA0B, numValueOf, numValueOf, numValueOf2, iA00), androidComposeViewAccessibilityDelegateCompat);
            A0F(androidComposeViewAccessibilityDelegateCompat, i3);
            return true;
        }
        return false;
    }

    public static final boolean A0N(C57251Sjg c57251Sjg) {
        Function0 function0 = c57251Sjg.A01;
        if (AbstractC56225RyY.A01(function0) <= 0.0f || c57251Sjg.A02) {
            return AbstractC56225RyY.A01(function0) < AbstractC56225RyY.A01(c57251Sjg.A00) && c57251Sjg.A02;
        }
        return true;
    }

    public static final boolean A0O(C57251Sjg c57251Sjg) {
        Function0 function0 = c57251Sjg.A01;
        if (AbstractC56225RyY.A01(function0) >= AbstractC56225RyY.A01(c57251Sjg.A00) || c57251Sjg.A02) {
            return AbstractC56225RyY.A01(function0) > 0.0f && c57251Sjg.A02;
        }
        return true;
    }

    public static final boolean A0P(C57251Sjg c57251Sjg, float f) {
        if (f >= 0.0f || AbstractC56225RyY.A01(c57251Sjg.A01) <= 0.0f) {
            return f > 0.0f && AbstractC56225RyY.A01(c57251Sjg.A01) < AbstractC56225RyY.A01(c57251Sjg.A00);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.0kr] */
    public static final boolean A0Q(List list) {
        ?? A0t;
        Object objA0U;
        if (list.size() < 2) {
            return true;
        }
        int i = 0;
        if (list.size() <= 1) {
            A0t = C17700kr.A00;
        } else {
            A0t = AnonymousClass001.A0t();
            Object obj = list.get(0);
            int iA05 = AnonymousClass001.A05(list);
            while (i < iA05) {
                i++;
                Object obj2 = list.get(i);
                C58572TUr c58572TUr = (C58572TUr) obj2;
                C58572TUr c58572TUr2 = (C58572TUr) obj;
                A0t.add(new C58570TUn(AbstractC56226RyZ.A0S(AbstractC165607oQ.A01(AbstractC36439HSu.A01(c58572TUr2.A05().A00()), AbstractC36439HSu.A01(c58572TUr.A05().A00())), AbstractC165607oQ.A01(AbstractC56224RyX.A04(c58572TUr2.A05().A00(), KeyPairVersion.UINT32MAX), AbstractC56224RyX.A04(c58572TUr.A05().A00(), KeyPairVersion.UINT32MAX)))));
                obj = obj2;
            }
        }
        if (A0t.size() == 1) {
            objA0U = AbstractC12100Xa.A0U(A0t);
        } else {
            if (A0t.isEmpty()) {
                throw AnonymousClass001.A0q(AbstractC44809L6o.A00(226));
            }
            objA0U = AbstractC12100Xa.A0U(A0t);
            int iA052 = AnonymousClass001.A05(A0t);
            if (1 <= iA052) {
                int i2 = 1;
                while (true) {
                    objA0U = new C58570TUn(C58570TUn.A02(((C58570TUn) objA0U).A00, ((C58570TUn) A0t.get(i2)).A00));
                    if (i2 == iA052) {
                        break;
                    }
                    i2++;
                }
            }
        }
        long j = ((C58570TUn) objA0U).A00;
        return AbstractC56224RyX.A04(KeyPairVersion.UINT32MAX, j) < AbstractC36439HSu.A01(j);
    }

    public static final float[] A0R(AbstractC57225SjC abstractC57225SjC) {
        if (!(abstractC57225SjC instanceof S6S)) {
            return null;
        }
        TN6 tn6 = ((S6S) abstractC57225SjC).A00;
        long j = tn6.A06;
        long j2 = tn6.A07;
        long j3 = tn6.A05;
        long j4 = tn6.A04;
        return new float[]{AbstractC36439HSu.A01(j), AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX), AbstractC36439HSu.A01(j2), AbstractC56224RyX.A04(j2, KeyPairVersion.UINT32MAX), AbstractC36439HSu.A01(j3), AbstractC56224RyX.A04(j3, KeyPairVersion.UINT32MAX), AbstractC36439HSu.A01(j4), AbstractC56224RyX.A04(j4, KeyPairVersion.UINT32MAX)};
    }

    @Override // p000X.C0U5
    public C11780Vs A0a(View view) {
        return this.A0K;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0069 A[Catch: all -> 0x0197, TryCatch #0 {all -> 0x0197, blocks: (B:13:0x0031, B:19:0x0052, B:23:0x0063, B:25:0x0069, B:27:0x0072, B:29:0x007b, B:31:0x0086, B:33:0x0094, B:35:0x009e, B:36:0x00a0, B:38:0x00a6, B:43:0x00b0, B:45:0x00b6, B:47:0x00ba, B:48:0x00bd, B:50:0x00c3, B:56:0x00ce, B:58:0x00d6, B:59:0x00e4, B:61:0x00e8, B:63:0x00f6, B:67:0x0110, B:69:0x0118, B:71:0x012e, B:72:0x0142, B:66:0x010c, B:73:0x0146, B:75:0x014f, B:76:0x015f, B:78:0x0166, B:79:0x016f, B:22:0x0060, B:18:0x0046), top: B:89:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b0 A[Catch: all -> 0x0197, PHI: r12
      0x00b0: PHI (r12v3 X.Tbl) = (r12v0 X.Tbl), (r12v10 X.Tbl) binds: [B:34:0x009c, B:42:0x00ae] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0197, blocks: (B:13:0x0031, B:19:0x0052, B:23:0x0063, B:25:0x0069, B:27:0x0072, B:29:0x007b, B:31:0x0086, B:33:0x0094, B:35:0x009e, B:36:0x00a0, B:38:0x00a6, B:43:0x00b0, B:45:0x00b6, B:47:0x00ba, B:48:0x00bd, B:50:0x00c3, B:56:0x00ce, B:58:0x00d6, B:59:0x00e4, B:61:0x00e8, B:63:0x00f6, B:67:0x0110, B:69:0x0118, B:71:0x012e, B:72:0x0142, B:66:0x010c, B:73:0x0146, B:75:0x014f, B:76:0x015f, B:78:0x0166, B:79:0x016f, B:22:0x0060, B:18:0x0046), top: B:89:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x018a -> B:19:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0b(InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoX;
        S1G s1g;
        C43161ux c43161uxBcq;
        if (C22613AoX.A03(2, interfaceC09350Kg)) {
            c22613AoX = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoX.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoX.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoX = new C22613AoX(this, interfaceC09350Kg, 2);
            }
        }
        Object objA01 = c22613AoX.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoX.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA01);
                s1g = new S1G(6);
                c43161uxBcq = this.A0W.Bcq();
            } else if (i2 == 1) {
                c43161uxBcq = (C43161ux) c22613AoX.A02;
                s1g = (S1G) c22613AoX.A01;
                C0AX.A01(objA01);
                if (AnonymousClass001.A1U(objA01)) {
                    this.A08.clear();
                    return C0Es.A00;
                }
                c43161uxBcq.A00();
                if (A0L(this)) {
                    C0SN c0sn = this.A08;
                    int size = c0sn.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        C58734Tbl c58734Tbl = (C58734Tbl) c0sn.A02[i3];
                        C58734Tbl c58734TblA0F = c58734Tbl;
                        if (c58734Tbl.A0F != null && !this.A0J.A0L().A01.containsKey(c58734Tbl)) {
                            if (!c58734Tbl.A0a.A09(8)) {
                                U2W u2w = U2W.A00;
                                while (true) {
                                    c58734TblA0F = c58734TblA0F.A0F();
                                    if (c58734TblA0F == null) {
                                        c58734TblA0F = null;
                                        break;
                                    }
                                    if (AbstractC165627oS.A1Z(c58734TblA0F, u2w)) {
                                        break;
                                    }
                                }
                                if (c58734TblA0F != null) {
                                    C59567Tsa c59567TsaBCx = c58734TblA0F.BCx();
                                    if (c59567TsaBCx != null) {
                                        if (!c59567TsaBCx.A01) {
                                            U2V u2v = U2V.A00;
                                            C58734Tbl c58734TblA0F2 = c58734TblA0F;
                                            while (true) {
                                                c58734TblA0F2 = c58734TblA0F2.A0F();
                                                if (c58734TblA0F2 == null) {
                                                    c58734TblA0F2 = null;
                                                    break;
                                                }
                                                if (AbstractC165627oS.A1Z(c58734TblA0F2, u2v)) {
                                                    break;
                                                }
                                            }
                                            if (c58734TblA0F2 != null) {
                                                c58734TblA0F = c58734TblA0F2;
                                            }
                                        }
                                        int i4 = c58734TblA0F.A02;
                                        if (s1g.A05(i4)) {
                                            A0I(this, 1, null, A00(this, i4), EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
                                        }
                                    }
                                }
                            }
                        }
                        if (c58734Tbl.A0F != null && !this.A0J.A0L().A01.containsKey(c58734Tbl)) {
                            int i5 = c58734Tbl.A02;
                            C57251Sjg c57251Sjg = (C57251Sjg) this.A0D.A02(i5);
                            C57251Sjg c57251Sjg2 = (C57251Sjg) this.A0E.A02(i5);
                            if (c57251Sjg != null || c57251Sjg2 != null) {
                                AccessibilityEvent accessibilityEventA05 = A05(this, i5, 4096);
                                if (c57251Sjg != null) {
                                    accessibilityEventA05.setScrollX((int) AbstractC56225RyY.A01(c57251Sjg.A01));
                                    accessibilityEventA05.setMaxScrollX((int) AbstractC56225RyY.A01(c57251Sjg.A00));
                                }
                                if (c57251Sjg2 != null) {
                                    accessibilityEventA05.setScrollY((int) AbstractC56225RyY.A01(c57251Sjg2.A01));
                                    accessibilityEventA05.setMaxScrollY((int) AbstractC56225RyY.A01(c57251Sjg2.A00));
                                }
                                A0D(accessibilityEventA05, this);
                            }
                        }
                    }
                    s1g.A01 = 0;
                    long[] jArr = s1g.A03;
                    if (jArr != AbstractC42111su.A00) {
                        Arrays.fill(jArr, 0, jArr.length, -9187201950435737472L);
                        AbstractC56226RyZ.A16(((S1F) s1g).A00, s1g.A03);
                    }
                    S1G.A03(s1g);
                    if (!this.A0X) {
                        this.A0X = true;
                        this.A04.post(this.A0R);
                    }
                }
                this.A08.clear();
                this.A0D.A04();
                this.A0E.A04();
                c22613AoX.A01 = s1g;
                c22613AoX.A02 = c43161uxBcq;
                c22613AoX.A00 = 2;
                if (AbstractC43451vZ.A01(c22613AoX, 100L) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                c43161uxBcq = (C43161ux) c22613AoX.A02;
                s1g = (S1G) c22613AoX.A01;
                C0AX.A01(objA01);
            }
            c22613AoX.A01 = s1g;
            c22613AoX.A02 = c43161uxBcq;
            c22613AoX.A00 = 1;
            objA01 = c43161uxBcq.A01(c22613AoX);
            if (objA01 == c0ay) {
                return c0ay;
            }
            if (AnonymousClass001.A1U(objA01)) {
            }
        } catch (Throwable th) {
            this.A08.clear();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0c(int i, long j, boolean z) {
        C57251Sjg c57251Sjg;
        if (AbstractC165637oT.A1W(Looper.getMainLooper())) {
            THB thbA07 = A07(this);
            if (j != 9205357640488583168L && (((9223372034707292159L & j) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                TS6 ts6 = z ? T9h.A0c : T9h.A0B;
                Object[] objArr = thbA07.A04;
                long[] jArr = thbA07.A03;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    boolean z2 = false;
                    while (true) {
                        long j2 = jArr[i2];
                        if ((AbstractC56224RyX.A0M(j2) & (-9187201950435737472L)) != -9187201950435737472L) {
                            int iA06 = 8 - AbstractC56224RyX.A06(i2, length);
                            for (int i3 = 0; i3 < iA06; i3++) {
                                if ((j2 & 255) < 128) {
                                    C57129Sey c57129Sey = (C57129Sey) AbstractC56224RyX.A0g(objArr, i2, i3);
                                    TN4 tn4 = c57129Sey.A01;
                                    float f = tn4.A01;
                                    float f2 = tn4.A03;
                                    float f3 = tn4.A02;
                                    float f4 = tn4.A00;
                                    float fA00 = AbstractC36440HSv.A00(j);
                                    float fA03 = AbstractC56224RyX.A03(j);
                                    boolean zA1S = C18O.A1S((fA00 > f ? 1 : (fA00 == f ? 0 : -1))) & AbstractC93754aD.A1S((fA00 > f3 ? 1 : (fA00 == f3 ? 0 : -1))) & C18O.A1S((fA03 > f2 ? 1 : (fA03 == f2 ? 0 : -1)));
                                    if (fA03 < f4 && (zA1S & true) && (c57251Sjg = (C57251Sjg) AbstractC58467THl.A01(c57129Sey.A00.A05, ts6)) != null) {
                                        boolean z3 = c57251Sjg.A02;
                                        int i4 = i;
                                        if (z3) {
                                            i4 = -i;
                                        }
                                        if (!(i == 0 && z3) && i4 >= 0) {
                                            if (AbstractC56225RyY.A01(c57251Sjg.A01) < AbstractC56225RyY.A01(c57251Sjg.A00)) {
                                                z2 = true;
                                            }
                                        } else if (AbstractC56225RyY.A01(c57251Sjg.A01) > 0.0f) {
                                        }
                                    }
                                }
                                j2 >>= 8;
                            }
                            if (iA06 != 8) {
                                return z2;
                            }
                        }
                        if (i2 == length) {
                            return z2;
                        }
                        i2++;
                    }
                }
            }
        }
        return false;
    }
}
