package androidx.compose.p002ui.platform;

import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.p002ui.contentcapture.AndroidContentCaptureManager;
import androidx.compose.p002ui.input.key.KeyInputElement;
import androidx.compose.p002ui.input.rotary.RotaryInputElement;
import androidx.compose.p002ui.layout.RulerProviderModifierElement;
import androidx.compose.p002ui.layout.WindowInsetsRulers;
import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.compose.p002ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.compose.p002ui.semantics.EmptySemanticsElement;
import androidx.compose.p002ui.text.font.AndroidFontLoader;
import androidx.compose.p002ui.text.font.FontFamilyResolverImpl;
import androidx.compose.p002ui.unit.Constraints;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.orca.R;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.A08;
import p000X.A0I;
import p000X.A6X;
import p000X.A7c;
import p000X.A8P;
import p000X.A8Q;
import p000X.A8R;
import p000X.A8S;
import p000X.A8T;
import p000X.A8U;
import p000X.A8V;
import p000X.A8X;
import p000X.A8Y;
import p000X.AXO;
import p000X.Aa0;
import p000X.Aa1;
import p000X.AbstractC061004r;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC201749hp;
import p000X.AbstractC201759hq;
import p000X.AbstractC201769hr;
import p000X.AbstractC201779hs;
import p000X.AbstractC201789ht;
import p000X.AbstractC201799hu;
import p000X.AbstractC204369mv;
import p000X.AbstractC204379mw;
import p000X.AbstractC204389mx;
import p000X.AbstractC204829nk;
import p000X.AbstractC209669yN;
import p000X.AbstractC36434HSp;
import p000X.AbstractC37240HlW;
import p000X.AbstractC41557JjZ;
import p000X.AbstractC42111su;
import p000X.AbstractC43111us;
import p000X.AbstractC44809L6o;
import p000X.AbstractC52896PvK;
import p000X.AbstractC53814Qbp;
import p000X.AbstractC56223RyW;
import p000X.AbstractC56408S5c;
import p000X.AbstractC57375SmF;
import p000X.AbstractC57388SmS;
import p000X.AbstractC57397Smb;
import p000X.AbstractC57418Smw;
import p000X.AbstractC57420Smy;
import p000X.AbstractC57427Sn6;
import p000X.AbstractC57428Sn7;
import p000X.AbstractC57436SnG;
import p000X.AbstractC57733SuH;
import p000X.AbstractC58316T9g;
import p000X.AbstractC58462THf;
import p000X.AbstractC58463THh;
import p000X.AbstractC58465THj;
import p000X.AbstractC58466THk;
import p000X.AbstractC58467THl;
import p000X.AbstractC58484TIv;
import p000X.AbstractC58544TNc;
import p000X.AbstractC58639TaC;
import p000X.AbstractC58722TbZ;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C03G;
import p000X.C0AF;
import p000X.C0AH;
import p000X.C0AR;
import p000X.C0DX;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0SN;
import p000X.C0T6;
import p000X.C11490Un;
import p000X.C14O;
import p000X.C17700kr;
import p000X.C187908sm;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C199359bL;
import p000X.C199369bM;
import p000X.C199379bN;
import p000X.C199699cF;
import p000X.C200339e3;
import p000X.C200549et;
import p000X.C201459hE;
import p000X.C201639hW;
import p000X.C201679hc;
import p000X.C205169oK;
import p000X.C206689rA;
import p000X.C206699rB;
import p000X.C207809tb;
import p000X.C210249za;
import p000X.C210259zb;
import p000X.C21753AZo;
import p000X.C21754AZp;
import p000X.C21755AZq;
import p000X.C21756AZr;
import p000X.C21757AZs;
import p000X.C21758AZt;
import p000X.C21759AZu;
import p000X.C21760AZv;
import p000X.C21761AZw;
import p000X.C21762AZx;
import p000X.C21763AZy;
import p000X.C21764AZz;
import p000X.C22397Akx;
import p000X.C24750yX;
import p000X.C25040zi;
import p000X.C27945DFt;
import p000X.C2JP;
import p000X.C2JQ;
import p000X.C42121sv;
import p000X.C42161t3;
import p000X.C48686NKj;
import p000X.C54176Qxi;
import p000X.C54177Qxj;
import p000X.C56252Rz4;
import p000X.C56371S3q;
import p000X.C56373S3s;
import p000X.C56375S3u;
import p000X.C56376S3v;
import p000X.C56410S5e;
import p000X.C56445S6u;
import p000X.C57099Sdq;
import p000X.C57124Set;
import p000X.C57127Sew;
import p000X.C57167ShZ;
import p000X.C57268Sk1;
import p000X.C57291SkZ;
import p000X.C57298Skl;
import p000X.C57328SlS;
import p000X.C58320T9o;
import p000X.C58321T9p;
import p000X.C58348TBa;
import p000X.C58349TBb;
import p000X.C58350TBc;
import p000X.C58413TDv;
import p000X.C58445TGe;
import p000X.C58452TGr;
import p000X.C58524TKv;
import p000X.C58537TMi;
import p000X.C58571TUp;
import p000X.C58572TUr;
import p000X.C58615TZo;
import p000X.C58645TaI;
import p000X.C58647TaK;
import p000X.C58649TaM;
import p000X.C58653TaQ;
import p000X.C58667Tae;
import p000X.C58668Taf;
import p000X.C58678Taq;
import p000X.C58733Tbk;
import p000X.C58734Tbl;
import p000X.C58747Tby;
import p000X.C58748Tc0;
import p000X.C58755Tc7;
import p000X.C59557TsM;
import p000X.C59567Tsa;
import p000X.C59767TxJ;
import p000X.C59779TxW;
import p000X.C59929U0k;
import p000X.C8s2;
import p000X.C9A0;
import p000X.C9A1;
import p000X.C9AA;
import p000X.C9Y8;
import p000X.D8E;
import p000X.E53;
import p000X.EBC;
import p000X.EnumC56737STu;
import p000X.EnumC56738STv;
import p000X.InterfaceC09530Lf;
import p000X.InterfaceC09720Mh;
import p000X.InterfaceC21861Abg;
import p000X.InterfaceC21862Abh;
import p000X.InterfaceC21863Abi;
import p000X.InterfaceC21867Abm;
import p000X.InterfaceC21920Ace;
import p000X.InterfaceC21921Acf;
import p000X.InterfaceC22264Aik;
import p000X.InterfaceC22291AjC;
import p000X.InterfaceC60087U7h;
import p000X.InterfaceC60142UAi;
import p000X.InterfaceC60178UCi;
import p000X.JUV;
import p000X.L73;
import p000X.RunnableC21497AOz;
import p000X.RunnableC37414Hq7;
import p000X.S1G;
import p000X.S1O;
import p000X.S5R;
import p000X.S61;
import p000X.S6E;
import p000X.S6M;
import p000X.S7B;
import p000X.S80;
import p000X.S8H;
import p000X.Sg3;
import p000X.T9h;
import p000X.TCT;
import p000X.TDT;
import p000X.TFB;
import p000X.TFG;
import p000X.TFU;
import p000X.TFj;
import p000X.TGF;
import p000X.TGG;
import p000X.TGT;
import p000X.TGV;
import p000X.TGn;
import p000X.THH;
import p000X.THp;
import p000X.TMG;
import p000X.TNO;
import p000X.TSR;
import p000X.TST;
import p000X.TUF;
import p000X.TUR;
import p000X.TUX;
import p000X.TUt;
import p000X.TV7;
import p000X.TVU;
import p000X.TVt;
import p000X.TVy;
import p000X.TWG;
import p000X.TXu;
import p000X.U3P;
import p000X.U68;
import p000X.U6A;
import p000X.U6B;
import p000X.U6G;
import p000X.U7V;
import p000X.U7Z;
import p000X.U7e;
import p000X.U9B;
import p000X.UAS;
import p000X.UAj;
import p000X.UC0;
import p000X.UCC;
import p000X.UCE;
import p000X.UCO;
import p000X.ViewTreeObserverOnGlobalLayoutListenerC42265K0w;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AndroidComposeView extends ViewGroup implements UCE, DefaultLifecycleObserver, U9B, InterfaceC22291AjC, ViewRootForTest {
    public static Class A1O;
    public static Runnable A1P;
    public static Method A1Q;
    public static Method A1R;
    public static Method A1S;
    public static final C56376S3v A1T = new C56376S3v(16);
    public long A00;
    public long A01;
    public long A02;
    public MotionEvent A03;
    public AndroidContentCaptureManager A04;
    public List A05;
    public InterfaceC09530Lf A06;
    public Function1 A07;
    public Function1 A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public float A0E;
    public float A0F;
    public int A0G;
    public long A0H;
    public long A0I;
    public View A0J;
    public View A0K;
    public C9A0 A0L;
    public Constraints A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public final C56373S3s A0Q;
    public final MutableState A0R;
    public final MutableState A0S;
    public final MutableState A0T;
    public final MutableState A0U;
    public final U7V A0V;
    public final C200339e3 A0W;
    public final A8Q A0X;
    public final C205169oK A0Y;
    public final TXu A0Z;
    public final UAS A0a;
    public final U7e A0b;
    public final InterfaceC60087U7h A0c;
    public final A8S A0d;
    public final U68 A0e;
    public final TDT A0f;
    public final C58734Tbl A0g;
    public final C58668Taf A0h;
    public final TVt A0i;
    public final C57268Sk1 A0j;
    public final C199359bL A0k;
    public final C199369bM A0l;
    public final C199379bN A0m;
    public final RunnableC21497AOz A0n;
    public final AndroidComposeViewAccessibilityDelegateCompat A0o;
    public final InterfaceC21920Ace A0p;
    public final C206689rA A0q;
    public final InterfaceC21862Abh A0r;
    public final InterfaceC21863Abi A0s;
    public final UAj A0t;
    public final C58349TBb A0u;
    public final C201459hE A0v;
    public final C58571TUp A0w;
    public final U6G A0x;
    public final C199699cF A0y;
    public final List A0z;
    public final boolean A10;
    public final float[] A11;
    public final float[] A12;
    public final ViewTreeObserver.OnGlobalLayoutListener A13;
    public final ViewTreeObserver.OnScrollChangedListener A14;
    public final ViewTreeObserver.OnTouchModeChangeListener A15;
    public final C56376S3v A16;
    public final UCC A17;
    public final UCC A18;
    public final C58320T9o A19;
    public final TFB A1A;
    public final C57291SkZ A1B;
    public final RunnableC37414Hq7 A1C;
    public final InterfaceC21861Abg A1D;
    public final AndroidComposeView$bringIntoViewNode$1 A1E;
    public final C58733Tbk A1F;
    public final EmptySemanticsElement A1G;
    public final S6E A1H;
    public final A8Y A1I;
    public final Runnable A1J;
    public final AtomicReference A1K;
    public final Function0 A1L;
    public final float[] A1M;
    public final int[] A1N;

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidComposeView(Context context, InterfaceC09530Lf interfaceC09530Lf) {
        String str;
        C54176Qxi c54176Qxi;
        super(context);
        this.A0I = 9205357640488583168L;
        this.A0P = true;
        C58667Tae c58667Tae = new C58667Tae();
        C58668Taf c58668Taf = new C58668Taf();
        c58668Taf.A00 = c58667Tae;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0h = c58668Taf;
        C58755Tc7 c58755Tc7A00 = AbstractC57427Sn6.A00(context);
        C58615TZo c58615TZo = C58615TZo.A00;
        String strA00 = AnonymousClass000.A00(30);
        C24750yX.A0K(c58615TZo, strA00);
        this.A0S = new ParcelableSnapshotMutableState(c58615TZo, c58755Tc7A00);
        int i = Build.VERSION.SDK_INT;
        boolean zA1U = C18O.A1U(i, 35);
        this.A10 = zA1U;
        S6E s6e = new S6E();
        this.A1H = s6e;
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement();
        emptySemanticsElement.A00 = s6e;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A1G = emptySemanticsElement;
        AndroidComposeView$bringIntoViewNode$1 androidComposeView$bringIntoViewNode$1 = new AndroidComposeView$bringIntoViewNode$1(this);
        this.A1E = androidComposeView$bringIntoViewNode$1;
        final C58647TaK c58647TaK = new C58647TaK();
        c58647TaK.A06 = this;
        c58647TaK.A07 = this;
        C56410S5e c56410S5e = new C56410S5e();
        c56410S5e.A01 = null;
        c56410S5e.A00 = 2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c58647TaK.A05 = c56410S5e;
        C57167ShZ c57167ShZ = new C57167ShZ();
        c57167ShZ.A02 = c58647TaK;
        c57167ShZ.A03 = this;
        C2JQ c2jq = C2JP.A00;
        c57167ShZ.A01 = new C2JQ(6);
        c57167ShZ.A00 = new C2JQ(6);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c58647TaK.A03 = c57167ShZ;
        c58647TaK.A02 = new AbstractC58639TaC() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
            @Override // p000X.AbstractC58639TaC
            public /* bridge */ /* synthetic */ AbstractC58722TbZ A01() {
                return c58647TaK.A05;
            }

            @Override // p000X.AbstractC58639TaC
            public /* bridge */ /* synthetic */ void A02(AbstractC58722TbZ abstractC58722TbZ) {
            }

            @Override // p000X.AbstractC58639TaC
            public boolean equals(Object obj) {
                return obj == this;
            }

            @Override // p000X.AbstractC58639TaC
            public int hashCode() {
                return c58647TaK.A05.hashCode();
            }
        };
        c58647TaK.A01 = new C56376S3v(1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0a = c58647TaK;
        this.A06 = interfaceC09530Lf;
        C187908sm c187908sm = new C187908sm(this, 0);
        final TXu tXu = new TXu();
        tXu.A03 = c187908sm;
        S6M s6m = new S6M();
        s6m.A02 = C210259zb.A00;
        s6m.A00 = 0L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        tXu.A02 = s6m;
        tXu.A00 = new C0SN(0);
        tXu.A01 = new AbstractC58639TaC() { // from class: androidx.compose.ui.draganddrop.AndroidDragAndDropManager$modifier$1
            @Override // p000X.AbstractC58639TaC
            public /* bridge */ /* synthetic */ AbstractC58722TbZ A01() {
                return tXu.A02;
            }

            @Override // p000X.AbstractC58639TaC
            public /* bridge */ /* synthetic */ void A02(AbstractC58722TbZ abstractC58722TbZ) {
            }

            @Override // p000X.AbstractC58639TaC
            public boolean equals(Object obj) {
                return obj == this;
            }

            @Override // p000X.AbstractC58639TaC
            public int hashCode() {
                return tXu.A02.hashCode();
            }
        };
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0Z = tXu;
        this.A0q = new C206689rA();
        U3P u3p = new U3P(this, 29);
        KeyInputElement keyInputElement = new KeyInputElement();
        keyInputElement.A00 = u3p;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A17 = keyInputElement;
        C21763AZy c21763AZy = C21763AZy.A00;
        RotaryInputElement rotaryInputElement = new RotaryInputElement();
        rotaryInputElement.A00 = c21763AZy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A18 = rotaryInputElement;
        this.A19 = new C58320T9o();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        A8V a8v = new A8V();
        a8v.A00 = viewConfiguration;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0t = a8v;
        RunnableC37414Hq7 runnableC37414Hq7 = new RunnableC37414Hq7(1);
        runnableC37414Hq7.A04 = this;
        C42121sv c42121sv = new C42121sv(9);
        A0I a0i = WindowInsetsRulers.A00;
        A09(c42121sv, A0I.A00, "caption bar");
        A09(c42121sv, A0I.A01, "display cutout");
        A09(c42121sv, A0I.A02, "ime");
        A09(c42121sv, A0I.A03, "mandatory system gestures");
        A09(c42121sv, A0I.A04, "navigation bars");
        A09(c42121sv, A0I.A05, "status bars");
        A09(c42121sv, A0I.A06, "system gestures");
        A09(c42121sv, A0I.A07, "tappable element");
        A09(c42121sv, A0I.A08, "waterfall");
        runnableC37414Hq7.A01 = c42121sv;
        runnableC37414Hq7.A02 = new ParcelableSnapshotMutableIntState(0);
        runnableC37414Hq7.A00 = new C56376S3v(4);
        runnableC37414Hq7.A03 = new SnapshotStateList();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A1C = runnableC37414Hq7;
        C58734Tbl c58734Tbl = new C58734Tbl(false, AbstractC58484TIv.A00.addAndGet(1));
        c58734Tbl.D19(S7B.A00);
        c58734Tbl.CyP((InterfaceC60178UCi) this.A0S.getValue());
        c58734Tbl.D6c(this.A0t);
        WindowInsetsRulers[] windowInsetsRulersArr = AbstractC41557JjZ.A02;
        RulerProviderModifierElement rulerProviderModifierElement = new RulerProviderModifierElement();
        rulerProviderModifierElement.A00 = runnableC37414Hq7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c58734Tbl.D1R(rulerProviderModifierElement.DEr(emptySemanticsElement).DEr(rotaryInputElement).DEr(keyInputElement).DEr(((C58647TaK) this.A0a).A02).DEr(this.A0Z.A01).DEr(androidComposeView$bringIntoViewNode$1));
        this.A0g = c58734Tbl;
        C56373S3s c56373S3s = AbstractC57733SuH.A00;
        C56373S3s c56373S3s2 = new C56373S3s(6);
        this.A0Q = c56373S3s2;
        this.A0w = new C58571TUp(c56373S3s2);
        this.A1D = this;
        C58734Tbl c58734Tbl2 = this.A0g;
        C56373S3s c56373S3s3 = this.A0Q;
        C201459hE c201459hE = new C201459hE();
        c201459hE.A02 = c58734Tbl2;
        c201459hE.A03 = s6e;
        c201459hE.A00 = c56373S3s3;
        c201459hE.A01 = new C56376S3v(2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0v = c201459hE;
        final AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = new AndroidComposeViewAccessibilityDelegateCompat();
        androidComposeViewAccessibilityDelegateCompat.A0J = this;
        androidComposeViewAccessibilityDelegateCompat.A03 = Integer.MIN_VALUE;
        androidComposeViewAccessibilityDelegateCompat.A0U = new U3P(androidComposeViewAccessibilityDelegateCompat, 31);
        Context context2 = getContext();
        Object systemService = context2.getSystemService("accessibility");
        String strA002 = C18M.A00(50);
        C24750yX.A0K(systemService, strA002);
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        androidComposeViewAccessibilityDelegateCompat.A07 = accessibilityManager;
        androidComposeViewAccessibilityDelegateCompat.A05 = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: X.A8J
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z) {
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat2 = androidComposeViewAccessibilityDelegateCompat;
                AbstractC57332SlW abstractC57332SlW = AndroidComposeViewAccessibilityDelegateCompat.A0a;
                androidComposeViewAccessibilityDelegateCompat2.A0S = z ? androidComposeViewAccessibilityDelegateCompat2.A07.getEnabledAccessibilityServiceList(-1) : C17700kr.A00;
            }
        };
        androidComposeViewAccessibilityDelegateCompat.A06 = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: X.A8K
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat2 = androidComposeViewAccessibilityDelegateCompat;
                AbstractC57332SlW abstractC57332SlW = AndroidComposeViewAccessibilityDelegateCompat.A0a;
                androidComposeViewAccessibilityDelegateCompat2.A0S = androidComposeViewAccessibilityDelegateCompat2.A07.getEnabledAccessibilityServiceList(-1);
            }
        };
        androidComposeViewAccessibilityDelegateCompat.A0S = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        androidComposeViewAccessibilityDelegateCompat.A04 = AnonymousClass001.A09();
        androidComposeViewAccessibilityDelegateCompat.A0K = new S8H(androidComposeViewAccessibilityDelegateCompat);
        androidComposeViewAccessibilityDelegateCompat.A01 = Integer.MIN_VALUE;
        androidComposeViewAccessibilityDelegateCompat.A02 = Integer.MIN_VALUE;
        androidComposeViewAccessibilityDelegateCompat.A0D = new C56373S3s(6);
        androidComposeViewAccessibilityDelegateCompat.A0E = new C56373S3s(6);
        androidComposeViewAccessibilityDelegateCompat.A0H = new C0AF(10);
        androidComposeViewAccessibilityDelegateCompat.A0I = new C0AF(10);
        androidComposeViewAccessibilityDelegateCompat.A00 = -1;
        androidComposeViewAccessibilityDelegateCompat.A08 = new C0SN(0);
        Integer num = C0RG.A00;
        androidComposeViewAccessibilityDelegateCompat.A0W = AbstractC43111us.A00(num, 1);
        androidComposeViewAccessibilityDelegateCompat.A0Y = true;
        C56373S3s c56373S3s4 = AbstractC57733SuH.A00;
        C24750yX.A0K(c56373S3s4, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        androidComposeViewAccessibilityDelegateCompat.A09 = c56373S3s4;
        androidComposeViewAccessibilityDelegateCompat.A0G = new S1G(6);
        C56371S3q c56371S3q = new C56371S3q();
        C42121sv c42121sv2 = AbstractC42111su.A01;
        C56371S3q.A02(c56371S3q, 6);
        androidComposeViewAccessibilityDelegateCompat.A0C = c56371S3q;
        C56371S3q c56371S3q2 = new C56371S3q();
        C56371S3q.A02(c56371S3q2, 6);
        androidComposeViewAccessibilityDelegateCompat.A0B = c56371S3q2;
        androidComposeViewAccessibilityDelegateCompat.A0N = new TCT();
        androidComposeViewAccessibilityDelegateCompat.A0F = new C56373S3s(6);
        C58572TUr c58572TUrA00 = this.A0v.A00();
        C24750yX.A0K(c56373S3s4, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        androidComposeViewAccessibilityDelegateCompat.A0M = new C58348TBa(c56373S3s4, c58572TUrA00);
        C56371S3q c56371S3q3 = AbstractC204369mv.A00;
        C56371S3q c56371S3q4 = new C56371S3q();
        C56371S3q.A02(c56371S3q4, 6);
        androidComposeViewAccessibilityDelegateCompat.A0A = c56371S3q4;
        addOnAttachStateChangeListener(new A7c(androidComposeViewAccessibilityDelegateCompat, 1));
        androidComposeViewAccessibilityDelegateCompat.A0R = new Runnable() { // from class: X.Twd
            public static final String __redex_internal_original_name = "AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda2";

            public static void A00(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat2, int i2) {
                AndroidComposeViewAccessibilityDelegateCompat.A0I(androidComposeViewAccessibilityDelegateCompat2, 64, null, AndroidComposeViewAccessibilityDelegateCompat.A00(androidComposeViewAccessibilityDelegateCompat2, i2), EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
                AndroidComposeViewAccessibilityDelegateCompat.A0I(androidComposeViewAccessibilityDelegateCompat2, 0, null, AndroidComposeViewAccessibilityDelegateCompat.A00(androidComposeViewAccessibilityDelegateCompat2, i2), EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
            }

            public static void A01(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat2, int i2, int i3) {
                AndroidComposeViewAccessibilityDelegateCompat.A0I(androidComposeViewAccessibilityDelegateCompat2, Integer.valueOf(i3), null, AndroidComposeViewAccessibilityDelegateCompat.A00(androidComposeViewAccessibilityDelegateCompat2, i2), EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
            }

            /* JADX WARN: Code restructure failed: missing block: B:272:0x0619, code lost:
            
                if ((p000X.AbstractC56224RyX.A0N(r3, 6) & (-9187201950435737472L)) != 0) goto L381;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x0107, code lost:
            
                r1.get(0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x0110, code lost:
            
                throw p000X.AnonymousClass001.A0R("getLabel");
             */
            /* JADX WARN: Code restructure failed: missing block: B:390:?, code lost:
            
                throw p000X.AnonymousClass001.A0P("no value for specified key");
             */
            /* JADX WARN: Removed duplicated region for block: B:102:0x0210 A[Catch: all -> 0x06dc, TryCatch #3 {all -> 0x06dc, blocks: (B:10:0x004f, B:13:0x0072, B:20:0x00a1, B:22:0x00b1, B:24:0x00bd, B:26:0x00c1, B:82:0x01a3, B:69:0x0171, B:83:0x01a6, B:85:0x01b8, B:99:0x0202, B:102:0x0210, B:104:0x0218, B:106:0x022c, B:107:0x0231, B:109:0x0239, B:111:0x0241, B:113:0x0249, B:114:0x024e, B:116:0x0257, B:118:0x0263, B:120:0x0267, B:122:0x0273, B:124:0x0296, B:125:0x029a, B:127:0x02a8, B:131:0x02b4, B:133:0x02b9, B:134:0x02c0, B:135:0x02c5, B:136:0x02ca, B:137:0x02cf, B:139:0x02d7, B:140:0x02f0, B:142:0x02fa, B:144:0x030a, B:147:0x0317, B:150:0x0322, B:156:0x033b, B:158:0x0345, B:160:0x0349, B:162:0x034d, B:164:0x035d, B:165:0x0360, B:177:0x038e, B:179:0x03c4, B:182:0x03d4, B:178:0x03ae, B:183:0x03f3, B:184:0x03fa, B:186:0x0402, B:188:0x040c, B:191:0x0411, B:192:0x0449, B:194:0x044f, B:196:0x0457, B:30:0x00e2, B:32:0x00ea, B:34:0x00fc, B:36:0x0107, B:37:0x0110, B:38:0x0111, B:40:0x011c, B:41:0x0126, B:43:0x012c, B:47:0x0137, B:50:0x013e, B:52:0x0142, B:54:0x014c, B:56:0x0150, B:58:0x015c, B:60:0x0160, B:63:0x0165, B:198:0x045f, B:200:0x046d, B:201:0x047c, B:202:0x0483, B:206:0x0492, B:208:0x049e, B:209:0x04a6, B:210:0x04c2, B:211:0x04c5, B:87:0x01c0, B:89:0x01c7, B:91:0x01d3, B:97:0x01fb, B:94:0x01de, B:96:0x01e3, B:218:0x04ec, B:213:0x04cc, B:214:0x04d2, B:216:0x04d8, B:29:0x00db, B:219:0x04ef, B:224:0x04ff), top: B:322:0x004f }] */
            /* JADX WARN: Removed duplicated region for block: B:170:0x0382  */
            /* JADX WARN: Removed duplicated region for block: B:175:0x038a A[PHI: r14
              0x038a: PHI (r14v10 boolean) = (r14v7 boolean), (r14v7 boolean), (r14v7 boolean), (r14v11 boolean) binds: [B:171:0x0383, B:172:0x0385, B:173:0x0387, B:169:0x0380] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:182:0x03d4 A[Catch: all -> 0x06dc, TryCatch #3 {all -> 0x06dc, blocks: (B:10:0x004f, B:13:0x0072, B:20:0x00a1, B:22:0x00b1, B:24:0x00bd, B:26:0x00c1, B:82:0x01a3, B:69:0x0171, B:83:0x01a6, B:85:0x01b8, B:99:0x0202, B:102:0x0210, B:104:0x0218, B:106:0x022c, B:107:0x0231, B:109:0x0239, B:111:0x0241, B:113:0x0249, B:114:0x024e, B:116:0x0257, B:118:0x0263, B:120:0x0267, B:122:0x0273, B:124:0x0296, B:125:0x029a, B:127:0x02a8, B:131:0x02b4, B:133:0x02b9, B:134:0x02c0, B:135:0x02c5, B:136:0x02ca, B:137:0x02cf, B:139:0x02d7, B:140:0x02f0, B:142:0x02fa, B:144:0x030a, B:147:0x0317, B:150:0x0322, B:156:0x033b, B:158:0x0345, B:160:0x0349, B:162:0x034d, B:164:0x035d, B:165:0x0360, B:177:0x038e, B:179:0x03c4, B:182:0x03d4, B:178:0x03ae, B:183:0x03f3, B:184:0x03fa, B:186:0x0402, B:188:0x040c, B:191:0x0411, B:192:0x0449, B:194:0x044f, B:196:0x0457, B:30:0x00e2, B:32:0x00ea, B:34:0x00fc, B:36:0x0107, B:37:0x0110, B:38:0x0111, B:40:0x011c, B:41:0x0126, B:43:0x012c, B:47:0x0137, B:50:0x013e, B:52:0x0142, B:54:0x014c, B:56:0x0150, B:58:0x015c, B:60:0x0160, B:63:0x0165, B:198:0x045f, B:200:0x046d, B:201:0x047c, B:202:0x0483, B:206:0x0492, B:208:0x049e, B:209:0x04a6, B:210:0x04c2, B:211:0x04c5, B:87:0x01c0, B:89:0x01c7, B:91:0x01d3, B:97:0x01fb, B:94:0x01de, B:96:0x01e3, B:218:0x04ec, B:213:0x04cc, B:214:0x04d2, B:216:0x04d8, B:29:0x00db, B:219:0x04ef, B:224:0x04ff), top: B:322:0x004f }] */
            /* JADX WARN: Removed duplicated region for block: B:213:0x04cc A[Catch: all -> 0x06dc, TryCatch #3 {all -> 0x06dc, blocks: (B:10:0x004f, B:13:0x0072, B:20:0x00a1, B:22:0x00b1, B:24:0x00bd, B:26:0x00c1, B:82:0x01a3, B:69:0x0171, B:83:0x01a6, B:85:0x01b8, B:99:0x0202, B:102:0x0210, B:104:0x0218, B:106:0x022c, B:107:0x0231, B:109:0x0239, B:111:0x0241, B:113:0x0249, B:114:0x024e, B:116:0x0257, B:118:0x0263, B:120:0x0267, B:122:0x0273, B:124:0x0296, B:125:0x029a, B:127:0x02a8, B:131:0x02b4, B:133:0x02b9, B:134:0x02c0, B:135:0x02c5, B:136:0x02ca, B:137:0x02cf, B:139:0x02d7, B:140:0x02f0, B:142:0x02fa, B:144:0x030a, B:147:0x0317, B:150:0x0322, B:156:0x033b, B:158:0x0345, B:160:0x0349, B:162:0x034d, B:164:0x035d, B:165:0x0360, B:177:0x038e, B:179:0x03c4, B:182:0x03d4, B:178:0x03ae, B:183:0x03f3, B:184:0x03fa, B:186:0x0402, B:188:0x040c, B:191:0x0411, B:192:0x0449, B:194:0x044f, B:196:0x0457, B:30:0x00e2, B:32:0x00ea, B:34:0x00fc, B:36:0x0107, B:37:0x0110, B:38:0x0111, B:40:0x011c, B:41:0x0126, B:43:0x012c, B:47:0x0137, B:50:0x013e, B:52:0x0142, B:54:0x014c, B:56:0x0150, B:58:0x015c, B:60:0x0160, B:63:0x0165, B:198:0x045f, B:200:0x046d, B:201:0x047c, B:202:0x0483, B:206:0x0492, B:208:0x049e, B:209:0x04a6, B:210:0x04c2, B:211:0x04c5, B:87:0x01c0, B:89:0x01c7, B:91:0x01d3, B:97:0x01fb, B:94:0x01de, B:96:0x01e3, B:218:0x04ec, B:213:0x04cc, B:214:0x04d2, B:216:0x04d8, B:29:0x00db, B:219:0x04ef, B:224:0x04ff), top: B:322:0x004f }] */
            /* JADX WARN: Removed duplicated region for block: B:222:0x04fb  */
            /* JADX WARN: Removed duplicated region for block: B:251:0x0596  */
            /* JADX WARN: Removed duplicated region for block: B:278:0x063b  */
            /* JADX WARN: Removed duplicated region for block: B:297:0x06b0  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x016a  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x019f A[PHI: r43
              0x019f: PHI (r43v2 boolean) = (r43v1 boolean), (r43v4 boolean) binds: [B:71:0x0184, B:79:0x019d] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:99:0x0202 A[Catch: all -> 0x06dc, TryCatch #3 {all -> 0x06dc, blocks: (B:10:0x004f, B:13:0x0072, B:20:0x00a1, B:22:0x00b1, B:24:0x00bd, B:26:0x00c1, B:82:0x01a3, B:69:0x0171, B:83:0x01a6, B:85:0x01b8, B:99:0x0202, B:102:0x0210, B:104:0x0218, B:106:0x022c, B:107:0x0231, B:109:0x0239, B:111:0x0241, B:113:0x0249, B:114:0x024e, B:116:0x0257, B:118:0x0263, B:120:0x0267, B:122:0x0273, B:124:0x0296, B:125:0x029a, B:127:0x02a8, B:131:0x02b4, B:133:0x02b9, B:134:0x02c0, B:135:0x02c5, B:136:0x02ca, B:137:0x02cf, B:139:0x02d7, B:140:0x02f0, B:142:0x02fa, B:144:0x030a, B:147:0x0317, B:150:0x0322, B:156:0x033b, B:158:0x0345, B:160:0x0349, B:162:0x034d, B:164:0x035d, B:165:0x0360, B:177:0x038e, B:179:0x03c4, B:182:0x03d4, B:178:0x03ae, B:183:0x03f3, B:184:0x03fa, B:186:0x0402, B:188:0x040c, B:191:0x0411, B:192:0x0449, B:194:0x044f, B:196:0x0457, B:30:0x00e2, B:32:0x00ea, B:34:0x00fc, B:36:0x0107, B:37:0x0110, B:38:0x0111, B:40:0x011c, B:41:0x0126, B:43:0x012c, B:47:0x0137, B:50:0x013e, B:52:0x0142, B:54:0x014c, B:56:0x0150, B:58:0x015c, B:60:0x0160, B:63:0x0165, B:198:0x045f, B:200:0x046d, B:201:0x047c, B:202:0x0483, B:206:0x0492, B:208:0x049e, B:209:0x04a6, B:210:0x04c2, B:211:0x04c5, B:87:0x01c0, B:89:0x01c7, B:91:0x01d3, B:97:0x01fb, B:94:0x01de, B:96:0x01e3, B:218:0x04ec, B:213:0x04cc, B:214:0x04d2, B:216:0x04d8, B:29:0x00db, B:219:0x04ef, B:224:0x04ff), top: B:322:0x004f }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() throws Throwable {
                int i2;
                int i3;
                THB thbA07;
                List list;
                ArrayList arrayListA0v;
                int[] iArr;
                long[] jArr;
                int length;
                C59567Tsa c59567Tsa;
                C58572TUr c58572TUr;
                C58572TUr c58572TUr2;
                C58727Tbe c58727Tbe;
                boolean z;
                C58727Tbe c58727Tbe2;
                String str2;
                boolean z2;
                AccessibilityEvent accessibilityEventA06;
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat2 = androidComposeViewAccessibilityDelegateCompat;
                AbstractC57332SlW abstractC57332SlW = AndroidComposeViewAccessibilityDelegateCompat.A0a;
                C0T6.A01("measureAndLayout", -124528466);
                try {
                    androidComposeViewAccessibilityDelegateCompat2.A0J.Bjv(true);
                    C0T6.A00(1721594934);
                    C0T6.A01("checkForSemanticsChanges", 1838311308);
                } catch (Throwable th) {
                    th = th;
                    i2 = 1860175142;
                }
                try {
                    C0T6.A01("sendAccessibilitySemanticsStructureChangeEvents", -983242524);
                    try {
                        if (AndroidComposeViewAccessibilityDelegateCompat.A0L(androidComposeViewAccessibilityDelegateCompat2)) {
                            AndroidComposeViewAccessibilityDelegateCompat.A0H(androidComposeViewAccessibilityDelegateCompat2, androidComposeViewAccessibilityDelegateCompat2.A0M, androidComposeViewAccessibilityDelegateCompat2.A0J.A0v.A00());
                        }
                        C0T6.A00(2028571907);
                        C0T6.A01("sendSemanticsPropertyChangeEvents", -732992044);
                        try {
                            thbA07 = AndroidComposeViewAccessibilityDelegateCompat.A07(androidComposeViewAccessibilityDelegateCompat2);
                            list = androidComposeViewAccessibilityDelegateCompat2.A0T;
                            arrayListA0v = AnonymousClass001.A0v(list);
                            list.clear();
                            iArr = thbA07.A02;
                            jArr = thbA07.A03;
                            length = jArr.length - 2;
                        } catch (Throwable th2) {
                            th = th2;
                            i3 = 29821337;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i3 = 1736274366;
                    }
                    if (length >= 0) {
                        int i4 = 0;
                        loop0: while (true) {
                            long j = jArr[i4];
                            if ((((j ^ (-1)) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int iA09 = AbstractC56224RyX.A09(i4, length);
                                for (int i5 = 0; i5 < iA09; i5++) {
                                    if ((j & 255) < 128) {
                                        int i6 = iArr[(i4 << 3) + i5];
                                        C58348TBa c58348TBa = (C58348TBa) androidComposeViewAccessibilityDelegateCompat2.A0F.A02(i6);
                                        if (c58348TBa == null) {
                                            continue;
                                        } else {
                                            C57129Sey c57129Sey = (C57129Sey) thbA07.A02(i6);
                                            if (c57129Sey == null || (c58572TUr2 = c57129Sey.A00) == null) {
                                                break loop0;
                                            }
                                            C42121sv c42121sv3 = c58572TUr2.A05.A03;
                                            Object[] objArr = c42121sv3.A03;
                                            Object[] objArr2 = c42121sv3.A04;
                                            long[] jArr2 = c42121sv3.A02;
                                            int length2 = jArr2.length - 2;
                                            if (length2 >= 0) {
                                                int i7 = 0;
                                                boolean z3 = false;
                                                while (true) {
                                                    long j2 = jArr2[i7];
                                                    if ((AbstractC56224RyX.A0N(j2, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int iA092 = AbstractC56224RyX.A09(i7, length2);
                                                        for (int i8 = 0; i8 < iA092; i8++) {
                                                            boolean z4 = true;
                                                            if ((j2 & 255) < 128) {
                                                                int i9 = (i7 << 3) + i8;
                                                                Object obj = objArr[i9];
                                                                Object obj2 = objArr2[i9];
                                                                TS6 ts6 = (TS6) obj;
                                                                TS6 ts62 = T9h.A0B;
                                                                if (C24750yX.areEqual(ts6, ts62) || C24750yX.areEqual(ts6, T9h.A0c)) {
                                                                    int size = arrayListA0v.size();
                                                                    int i10 = 0;
                                                                    while (true) {
                                                                        if (i10 >= size) {
                                                                            break;
                                                                        }
                                                                        if (((C58727Tbe) arrayListA0v.get(i10)).A00 == i6) {
                                                                            c58727Tbe = (C58727Tbe) arrayListA0v.get(i10);
                                                                            z = c58727Tbe == null;
                                                                        } else {
                                                                            i10++;
                                                                        }
                                                                    }
                                                                    List list2 = androidComposeViewAccessibilityDelegateCompat2.A0T;
                                                                    c58727Tbe = new C58727Tbe();
                                                                    c58727Tbe.A00 = i6;
                                                                    c58727Tbe.A05 = list2;
                                                                    c58727Tbe.A03 = null;
                                                                    c58727Tbe.A04 = null;
                                                                    c58727Tbe.A01 = null;
                                                                    c58727Tbe.A02 = null;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    androidComposeViewAccessibilityDelegateCompat2.A0T.add(c58727Tbe);
                                                                    if (!z) {
                                                                        if (!C24750yX.areEqual(obj2, AbstractC58467THl.A01(c58348TBa.A01, ts6))) {
                                                                            TS6 ts63 = T9h.A0O;
                                                                            if (C24750yX.areEqual(ts6, ts63)) {
                                                                                C24750yX.A0K(obj2, C18M.A00(5));
                                                                                String str3 = (String) obj2;
                                                                                if (C59567Tsa.A00(c58348TBa.A01, ts63)) {
                                                                                    AndroidComposeViewAccessibilityDelegateCompat.A0J(androidComposeViewAccessibilityDelegateCompat2, str3, i6, 8);
                                                                                }
                                                                            } else if (C24750yX.areEqual(ts6, T9h.A0V) || C24750yX.areEqual(ts6, T9h.A0a)) {
                                                                                A00(androidComposeViewAccessibilityDelegateCompat2, i6);
                                                                            } else if (C24750yX.areEqual(ts6, T9h.A0Q)) {
                                                                                A00(androidComposeViewAccessibilityDelegateCompat2, i6);
                                                                            } else {
                                                                                TS6 ts64 = T9h.A0T;
                                                                                if (C24750yX.areEqual(ts6, ts64)) {
                                                                                    C59567Tsa c59567Tsa2 = c58572TUr2.A05;
                                                                                    TGG tgg = (TGG) AbstractC58467THl.A01(c59567Tsa2, T9h.A0R);
                                                                                    if (tgg == null || tgg.A00 != 4) {
                                                                                        A00(androidComposeViewAccessibilityDelegateCompat2, i6);
                                                                                    } else if (C18O.A1Y(AbstractC58467THl.A01(c59567Tsa2, ts64), true)) {
                                                                                        AccessibilityEvent accessibilityEventA05 = AndroidComposeViewAccessibilityDelegateCompat.A05(androidComposeViewAccessibilityDelegateCompat2, AndroidComposeViewAccessibilityDelegateCompat.A00(androidComposeViewAccessibilityDelegateCompat2, i6), 4);
                                                                                        C58572TUr c58572TUr3 = new C58572TUr(c58572TUr2.A03, c58572TUr2.A04, c59567Tsa2, true);
                                                                                        List list3 = (List) AbstractC58467THl.A01(c58572TUr3.A08(), T9h.A03);
                                                                                        String strA003 = list3 != null ? AbstractC57432SnB.A00(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, list3) : null;
                                                                                        List list4 = (List) AbstractC58467THl.A01(c58572TUr3.A08(), T9h.A0X);
                                                                                        String strA004 = list4 != null ? AbstractC57432SnB.A00(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, list4) : null;
                                                                                        if (strA003 != null) {
                                                                                            accessibilityEventA05.setContentDescription(strA003);
                                                                                        }
                                                                                        if (strA004 != null) {
                                                                                            accessibilityEventA05.getText().add(strA004);
                                                                                        }
                                                                                        AndroidComposeViewAccessibilityDelegateCompat.A0D(accessibilityEventA05, androidComposeViewAccessibilityDelegateCompat2);
                                                                                    } else {
                                                                                        A01(androidComposeViewAccessibilityDelegateCompat2, i6, 0);
                                                                                    }
                                                                                } else if (C24750yX.areEqual(ts6, T9h.A03)) {
                                                                                    int iA00 = AndroidComposeViewAccessibilityDelegateCompat.A00(androidComposeViewAccessibilityDelegateCompat2, i6);
                                                                                    C24750yX.A0K(obj2, AbstractC44809L6o.A00(3));
                                                                                    AndroidComposeViewAccessibilityDelegateCompat.A0I(androidComposeViewAccessibilityDelegateCompat2, 4, (List) obj2, iA00, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
                                                                                } else {
                                                                                    TS6 ts65 = T9h.A06;
                                                                                    String str4 = "";
                                                                                    if (C24750yX.areEqual(ts6, ts65)) {
                                                                                        C59567Tsa c59567Tsa3 = c58572TUr2.A05;
                                                                                        TS6 ts66 = AbstractC58316T9g.A0O;
                                                                                        C42121sv c42121sv4 = c59567Tsa3.A03;
                                                                                        if (c42121sv4.A06(ts66)) {
                                                                                            C59567Tsa c59567Tsa4 = c58348TBa.A01;
                                                                                            CharSequence charSequence = (C59557TsM) AbstractC58467THl.A01(c59567Tsa4, ts65);
                                                                                            if (charSequence == null) {
                                                                                                charSequence = "";
                                                                                            }
                                                                                            CharSequence charSequence2 = (C59557TsM) AbstractC58467THl.A01(c59567Tsa3, ts65);
                                                                                            if (charSequence2 == null) {
                                                                                                charSequence2 = "";
                                                                                            }
                                                                                            CharSequence charSequenceA0A = AndroidComposeViewAccessibilityDelegateCompat.A0A(charSequence2);
                                                                                            int length3 = charSequence.length();
                                                                                            int length4 = charSequence2.length();
                                                                                            int i11 = length3;
                                                                                            if (length3 > length4) {
                                                                                                i11 = length4;
                                                                                            }
                                                                                            int i12 = 0;
                                                                                            while (i12 < i11 && charSequence.charAt(i12) == charSequence2.charAt(i12)) {
                                                                                                i12++;
                                                                                            }
                                                                                            int i13 = 0;
                                                                                            while (i13 < i11 - i12 && charSequence.charAt((length3 - 1) - i13) == charSequence2.charAt((length4 - 1) - i13)) {
                                                                                                i13++;
                                                                                            }
                                                                                            int i14 = (length3 - i13) - i12;
                                                                                            int i15 = (length4 - i13) - i12;
                                                                                            TS6 ts67 = T9h.A0P;
                                                                                            C42121sv c42121sv5 = c59567Tsa4.A03;
                                                                                            boolean zA06 = c42121sv5.A06(ts67);
                                                                                            boolean zA062 = c42121sv4.A06(ts67);
                                                                                            boolean zA063 = c42121sv5.A06(ts65);
                                                                                            if (!zA063 || zA06) {
                                                                                                z2 = false;
                                                                                                if (!zA063 || !zA06 || zA062) {
                                                                                                    z4 = false;
                                                                                                    if (!z2) {
                                                                                                        accessibilityEventA06 = AndroidComposeViewAccessibilityDelegateCompat.A05(androidComposeViewAccessibilityDelegateCompat2, AndroidComposeViewAccessibilityDelegateCompat.A00(androidComposeViewAccessibilityDelegateCompat2, i6), 16);
                                                                                                        accessibilityEventA06.setFromIndex(i12);
                                                                                                        accessibilityEventA06.setRemovedCount(i14);
                                                                                                        accessibilityEventA06.setAddedCount(i15);
                                                                                                        accessibilityEventA06.setBeforeText(charSequence);
                                                                                                        accessibilityEventA06.getText().add(charSequenceA0A);
                                                                                                    }
                                                                                                    accessibilityEventA06.setClassName(AbstractC36434HSp.A00(17));
                                                                                                    AndroidComposeViewAccessibilityDelegateCompat.A0D(accessibilityEventA06, androidComposeViewAccessibilityDelegateCompat2);
                                                                                                    if (!z2 || z4) {
                                                                                                        long j3 = ((TGT) c59567Tsa3.A01(T9h.A0Y)).A00;
                                                                                                        accessibilityEventA06.setFromIndex(AbstractC56224RyX.A0A(j3));
                                                                                                        accessibilityEventA06.setToIndex(AbstractC36437HSs.A07(j3));
                                                                                                        AndroidComposeViewAccessibilityDelegateCompat.A0D(accessibilityEventA06, androidComposeViewAccessibilityDelegateCompat2);
                                                                                                    }
                                                                                                }
                                                                                                accessibilityEventA06 = AndroidComposeViewAccessibilityDelegateCompat.A06(androidComposeViewAccessibilityDelegateCompat2, charSequenceA0A, 0, 0, Integer.valueOf(length4), AndroidComposeViewAccessibilityDelegateCompat.A00(androidComposeViewAccessibilityDelegateCompat2, i6));
                                                                                                accessibilityEventA06.setClassName(AbstractC36434HSp.A00(17));
                                                                                                AndroidComposeViewAccessibilityDelegateCompat.A0D(accessibilityEventA06, androidComposeViewAccessibilityDelegateCompat2);
                                                                                                if (!z2) {
                                                                                                    long j32 = ((TGT) c59567Tsa3.A01(T9h.A0Y)).A00;
                                                                                                    accessibilityEventA06.setFromIndex(AbstractC56224RyX.A0A(j32));
                                                                                                    accessibilityEventA06.setToIndex(AbstractC36437HSs.A07(j32));
                                                                                                    AndroidComposeViewAccessibilityDelegateCompat.A0D(accessibilityEventA06, androidComposeViewAccessibilityDelegateCompat2);
                                                                                                }
                                                                                            } else {
                                                                                                z2 = true;
                                                                                                if (!zA062) {
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            A01(androidComposeViewAccessibilityDelegateCompat2, i6, 2);
                                                                                        }
                                                                                    } else {
                                                                                        TS6 ts68 = T9h.A0Y;
                                                                                        if (C24750yX.areEqual(ts6, ts68)) {
                                                                                            C59567Tsa c59567Tsa5 = c58572TUr2.A05;
                                                                                            C59557TsM c59557TsM = (C59557TsM) AbstractC58467THl.A01(c59567Tsa5, ts65);
                                                                                            if (c59557TsM != null && (str2 = c59557TsM.A00) != null) {
                                                                                                str4 = str2;
                                                                                            }
                                                                                            long j4 = ((TGT) c59567Tsa5.A01(ts68)).A00;
                                                                                            AndroidComposeViewAccessibilityDelegateCompat.A0D(AndroidComposeViewAccessibilityDelegateCompat.A06(androidComposeViewAccessibilityDelegateCompat2, AndroidComposeViewAccessibilityDelegateCompat.A0A(str4), Integer.valueOf(AbstractC56224RyX.A0A(j4)), Integer.valueOf(AbstractC36437HSs.A07(j4)), Integer.valueOf(str4.length()), AndroidComposeViewAccessibilityDelegateCompat.A00(androidComposeViewAccessibilityDelegateCompat2, i6)), androidComposeViewAccessibilityDelegateCompat2);
                                                                                            AndroidComposeViewAccessibilityDelegateCompat.A0F(androidComposeViewAccessibilityDelegateCompat2, c58572TUr2.A02);
                                                                                        } else if (C24750yX.areEqual(ts6, ts62) || C24750yX.areEqual(ts6, T9h.A0c)) {
                                                                                            AndroidComposeViewAccessibilityDelegateCompat.A0E(c58572TUr2.A04, androidComposeViewAccessibilityDelegateCompat2);
                                                                                            int size2 = list.size();
                                                                                            int i16 = 0;
                                                                                            while (true) {
                                                                                                if (i16 >= size2) {
                                                                                                    c58727Tbe2 = null;
                                                                                                    break;
                                                                                                } else {
                                                                                                    if (((C58727Tbe) list.get(i16)).A00 == i6) {
                                                                                                        c58727Tbe2 = (C58727Tbe) list.get(i16);
                                                                                                        break;
                                                                                                    }
                                                                                                    i16++;
                                                                                                }
                                                                                            }
                                                                                            C24750yX.A0F(c58727Tbe2);
                                                                                            C59567Tsa c59567Tsa6 = c58572TUr2.A05;
                                                                                            c58727Tbe2.A01 = (C57251Sjg) AbstractC58467THl.A01(c59567Tsa6, ts62);
                                                                                            c58727Tbe2.A02 = (C57251Sjg) AbstractC58467THl.A01(c59567Tsa6, T9h.A0c);
                                                                                            AndroidComposeViewAccessibilityDelegateCompat.A0G(androidComposeViewAccessibilityDelegateCompat2, c58727Tbe2);
                                                                                        } else if (C24750yX.areEqual(ts6, T9h.A08)) {
                                                                                            C24750yX.A0K(obj2, C18M.A00(1));
                                                                                            if (AnonymousClass001.A1U(obj2)) {
                                                                                                AndroidComposeViewAccessibilityDelegateCompat.A0D(AndroidComposeViewAccessibilityDelegateCompat.A05(androidComposeViewAccessibilityDelegateCompat2, AndroidComposeViewAccessibilityDelegateCompat.A00(androidComposeViewAccessibilityDelegateCompat2, c58572TUr2.A02), 8), androidComposeViewAccessibilityDelegateCompat2);
                                                                                            }
                                                                                            A01(androidComposeViewAccessibilityDelegateCompat2, c58572TUr2.A02, 0);
                                                                                        } else {
                                                                                            TS6 ts69 = AbstractC58316T9g.A03;
                                                                                            if (C24750yX.areEqual(ts6, ts69)) {
                                                                                                List list5 = (List) c58572TUr2.A05.A01(ts69);
                                                                                                List list6 = (List) AbstractC58467THl.A01(c58348TBa.A01, ts69);
                                                                                                if (list6 != null) {
                                                                                                    Collection<?> linkedHashSet = new LinkedHashSet<>();
                                                                                                    if (0 < list5.size()) {
                                                                                                        break loop0;
                                                                                                    }
                                                                                                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                                                                                    if (0 < list6.size()) {
                                                                                                        list6.get(0);
                                                                                                        throw AnonymousClass001.A0R("getLabel");
                                                                                                    }
                                                                                                    if (linkedHashSet.containsAll(linkedHashSet2) && linkedHashSet2.containsAll(linkedHashSet)) {
                                                                                                        z4 = false;
                                                                                                    }
                                                                                                    z3 = z4;
                                                                                                } else if (!list5.isEmpty()) {
                                                                                                    z3 = true;
                                                                                                }
                                                                                            } else {
                                                                                                if (obj2 instanceof TGV) {
                                                                                                    TGV tgv = (TGV) obj2;
                                                                                                    Object objA01 = AbstractC58467THl.A01(c58348TBa.A01, ts6);
                                                                                                    if (tgv == objA01) {
                                                                                                        z4 = false;
                                                                                                    } else if (objA01 instanceof TGV) {
                                                                                                        TGV tgv2 = (TGV) objA01;
                                                                                                        if (C24750yX.areEqual(tgv.A00, tgv2.A00)) {
                                                                                                            if (tgv.A01 == null) {
                                                                                                                if (tgv2.A01 != null) {
                                                                                                                }
                                                                                                            } else if (tgv2.A01 == null) {
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                z3 = z4;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            j2 >>= 8;
                                                        }
                                                        if (iA092 != 8) {
                                                            break;
                                                        } else if (i7 == length2) {
                                                            break;
                                                        } else {
                                                            i7++;
                                                        }
                                                    }
                                                }
                                                if (!z3) {
                                                    Iterator it = c58348TBa.A01.iterator();
                                                    while (it.hasNext()) {
                                                        if (!C59567Tsa.A00(c58572TUr2.A08(), (TS6) AnonymousClass001.A13(it).getKey())) {
                                                            A01(androidComposeViewAccessibilityDelegateCompat2, i6, 0);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    A01(androidComposeViewAccessibilityDelegateCompat2, i6, 0);
                                                    break;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    j >>= 8;
                                }
                                if (iA09 != 8) {
                                    break;
                                } else if (i4 == length) {
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                            C0T6.A00(i3);
                            throw th;
                        }
                    }
                    C0T6.A00(-1928965047);
                    C0T6.A01("updateSemanticsNodesCopyAndPanes", -2142660324);
                    try {
                        S1G s1g = new S1G(6);
                        S1G s1g2 = androidComposeViewAccessibilityDelegateCompat2.A0G;
                        int[] iArr2 = s1g2.A02;
                        long[] jArr3 = s1g2.A03;
                        int length5 = jArr3.length - 2;
                        if (length5 >= 0) {
                            int i17 = 0;
                            while (true) {
                                long j5 = jArr3[i17];
                                if ((AbstractC56224RyX.A0N(j5, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int iA093 = AbstractC56224RyX.A09(i17, length5);
                                    for (int i18 = 0; i18 < iA093; i18++) {
                                        if ((j5 & 255) < 128) {
                                            int i19 = iArr2[(i17 << 3) + i18];
                                            C57129Sey c57129Sey2 = (C57129Sey) AndroidComposeViewAccessibilityDelegateCompat.A07(androidComposeViewAccessibilityDelegateCompat2).A02(i19);
                                            if (c57129Sey2 == null || (c58572TUr = c57129Sey2.A00) == null || !C59567Tsa.A00(c58572TUr.A05, T9h.A0O)) {
                                                s1g.A05(i19);
                                                C58348TBa c58348TBa2 = (C58348TBa) androidComposeViewAccessibilityDelegateCompat2.A0F.A02(i19);
                                                AndroidComposeViewAccessibilityDelegateCompat.A0J(androidComposeViewAccessibilityDelegateCompat2, (c58348TBa2 == null || (c59567Tsa = c58348TBa2.A01) == null) ? null : (String) AbstractC58467THl.A01(c59567Tsa, T9h.A0O), i19, 32);
                                            }
                                        }
                                        j5 >>= 8;
                                    }
                                    if (iA093 != 8) {
                                        break;
                                    } else if (i17 == length5) {
                                        break;
                                    } else {
                                        i17++;
                                    }
                                }
                            }
                        }
                        int[] iArr3 = s1g.A02;
                        long[] jArr4 = s1g.A03;
                        int length6 = jArr4.length - 2;
                        if (length6 >= 0) {
                            int i20 = 0;
                            while (true) {
                                long j6 = jArr4[i20];
                                if (((((-1) ^ j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int iA094 = AbstractC56224RyX.A09(i20, length6);
                                    for (int i21 = 0; i21 < iA094; i21++) {
                                        if ((255 & j6) < 128) {
                                            int i22 = iArr3[(i20 << 3) + i21];
                                            int iA07 = AbstractC56224RyX.A07(-862048943, i22);
                                            int i23 = iA07 & StringTreeSet.OFFSET_BASE_ENCODING;
                                            int i24 = ((S1F) s1g2).A00;
                                            int i25 = (iA07 >>> 7) & i24;
                                            int i26 = 0;
                                            while (true) {
                                                long jA06 = C18Q.A06(s1g2.A03, i25);
                                                long j7 = (i23 * 72340172838076673L) ^ jA06;
                                                long j8 = (j7 ^ (-1)) & (j7 - 72340172838076673L);
                                                long j9 = -9187201950435737472L;
                                                while (true) {
                                                    j8 &= j9;
                                                    if (j8 == 0) {
                                                        break;
                                                    }
                                                    int iA01 = C18Q.A01(j8, i25, i24);
                                                    if (s1g2.A02[iA01] != i22) {
                                                        j9 = j8 - 1;
                                                    } else if (iA01 >= 0) {
                                                        s1g2.A01--;
                                                        long[] jArr5 = s1g2.A03;
                                                        C18Q.A0c(jArr5, iA01, ((S1F) s1g2).A00, C18Q.A05(jArr5, iA01));
                                                    }
                                                }
                                                i26 += 8;
                                                i25 = (i25 + i26) & i24;
                                            }
                                        }
                                        j6 >>= 8;
                                    }
                                    if (iA094 != 8) {
                                        break;
                                    } else if (i20 == length6) {
                                        break;
                                    } else {
                                        i20++;
                                    }
                                }
                            }
                        }
                        C56373S3s c56373S3s5 = androidComposeViewAccessibilityDelegateCompat2.A0F;
                        c56373S3s5.A04();
                        THB thbA072 = AndroidComposeViewAccessibilityDelegateCompat.A07(androidComposeViewAccessibilityDelegateCompat2);
                        int[] iArr4 = thbA072.A02;
                        Object[] objArr3 = thbA072.A04;
                        long[] jArr6 = thbA072.A03;
                        int length7 = jArr6.length - 2;
                        if (length7 >= 0) {
                            int i27 = 0;
                            while (true) {
                                long j10 = jArr6[i27];
                                if ((((j10 ^ (-1)) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int iA095 = AbstractC56224RyX.A09(i27, length7);
                                    for (int i28 = 0; i28 < iA095; i28++) {
                                        if ((j10 & 255) < 128) {
                                            int i29 = (i27 << 3) + i28;
                                            int i30 = iArr4[i29];
                                            C57129Sey c57129Sey3 = (C57129Sey) objArr3[i29];
                                            C59567Tsa c59567Tsa7 = c57129Sey3.A00.A05;
                                            TS6 ts610 = T9h.A0O;
                                            if (C59567Tsa.A00(c59567Tsa7, ts610) && s1g2.A05(i30)) {
                                                AndroidComposeViewAccessibilityDelegateCompat.A0J(androidComposeViewAccessibilityDelegateCompat2, (String) c57129Sey3.A00.A05.A01(ts610), i30, 16);
                                            }
                                            c56373S3s5.A06(i30, new C58348TBa(AndroidComposeViewAccessibilityDelegateCompat.A07(androidComposeViewAccessibilityDelegateCompat2), c57129Sey3.A00));
                                        }
                                        j10 >>= 8;
                                    }
                                    if (iA095 != 8) {
                                        break;
                                    } else if (i27 == length7) {
                                        break;
                                    } else {
                                        i27++;
                                    }
                                }
                            }
                        }
                        androidComposeViewAccessibilityDelegateCompat2.A0M = new C58348TBa(AndroidComposeViewAccessibilityDelegateCompat.A07(androidComposeViewAccessibilityDelegateCompat2), androidComposeViewAccessibilityDelegateCompat2.A0J.A0v.A00());
                        C0T6.A00(1450548188);
                        C0T6.A00(599226816);
                        androidComposeViewAccessibilityDelegateCompat2.A0X = false;
                    } catch (Throwable th4) {
                        th = th4;
                        i3 = -440013516;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    i2 = -126441617;
                    C0T6.A00(i2);
                    throw th;
                }
            }
        };
        androidComposeViewAccessibilityDelegateCompat.A0T = AnonymousClass001.A0t();
        androidComposeViewAccessibilityDelegateCompat.A0V = new U3P(androidComposeViewAccessibilityDelegateCompat, 32);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0o = androidComposeViewAccessibilityDelegateCompat;
        C59929U0k c59929U0k = new C59929U0k(this);
        final AndroidContentCaptureManager androidContentCaptureManager = new AndroidContentCaptureManager();
        androidContentCaptureManager.A04 = this;
        androidContentCaptureManager.A0A = c59929U0k;
        androidContentCaptureManager.A09 = AnonymousClass001.A0t();
        androidContentCaptureManager.A07 = num;
        androidContentCaptureManager.A0D = true;
        androidContentCaptureManager.A0B = AbstractC43111us.A00(num, 1);
        androidContentCaptureManager.A01 = AnonymousClass001.A09();
        C24750yX.A0K(c56373S3s4, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        androidContentCaptureManager.A02 = c56373S3s4;
        androidContentCaptureManager.A03 = new C56373S3s(6);
        C58572TUr c58572TUrA002 = this.A0v.A00();
        C24750yX.A0K(c56373S3s4, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        androidContentCaptureManager.A05 = new C58348TBa(c56373S3s4, c58572TUrA002);
        androidContentCaptureManager.A08 = new Runnable() { // from class: X.Tsw
            public static final String __redex_internal_original_name = "AndroidContentCaptureManager$$ExternalSyntheticLambda0";

            /* JADX WARN: Code restructure failed: missing block: B:114:0x023d, code lost:
            
                throw p000X.AnonymousClass001.A0P("no value for specified key");
             */
            /* JADX WARN: Removed duplicated region for block: B:107:0x0212  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0135 A[EDGE_INSN: B:59:0x0135->B:137:0x01a8 BREAK  A[LOOP:4: B:42:0x00ea->B:60:0x0137]] */
            /* JADX WARN: Removed duplicated region for block: B:87:0x01a3 A[EDGE_INSN: B:87:0x01a3->B:140:0x01a8 BREAK  A[LOOP:6: B:63:0x013d->B:88:0x01a5]] */
            /* JADX WARN: Removed duplicated region for block: B:92:0x01b4  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                C58572TUr c58572TUr;
                int i2;
                int i3;
                AndroidContentCaptureManager androidContentCaptureManager2 = androidContentCaptureManager;
                if (androidContentCaptureManager2.A06 != null) {
                    C0T6.A01("ContentCapture:changeChecker", -1264420955);
                    try {
                        AndroidComposeView androidComposeView = androidContentCaptureManager2.A04;
                        androidComposeView.Bjv(true);
                        C56373S3s c56373S3s5 = androidContentCaptureManager2.A03;
                        int[] iArr = c56373S3s5.A02;
                        long[] jArr = c56373S3s5.A03;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i4 = 0;
                            while (true) {
                                long j = jArr[i4];
                                if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int iA06 = 8 - AbstractC56224RyX.A06(i4, length);
                                    for (int i5 = 0; i5 < iA06; i5++) {
                                        if ((255 & j) < 128) {
                                            int i6 = iArr[(i4 << 3) + i5];
                                            if (!androidContentCaptureManager2.A07().A03(i6)) {
                                                AndroidContentCaptureManager.A01(androidContentCaptureManager2, i6);
                                                androidContentCaptureManager2.A0B.DGA(C0Es.A00);
                                            }
                                        }
                                        j >>= 8;
                                    }
                                    if (iA06 != 8) {
                                        break;
                                    } else if (i4 == length) {
                                        break;
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                        }
                        C0T6.A01("ContentCapture:sendAppearEvents", -1152880980);
                        try {
                            AndroidContentCaptureManager.A02(androidContentCaptureManager2, androidContentCaptureManager2.A05, androidComposeView.A0v.A00());
                            C0T6.A00(564770807);
                            THB thbA07 = androidContentCaptureManager2.A07();
                            int[] iArr2 = thbA07.A02;
                            long[] jArr2 = thbA07.A03;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i7 = 0;
                                loop2: while (true) {
                                    long j2 = jArr2[i7];
                                    if ((((j2 ^ (-1)) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int iA09 = AbstractC56224RyX.A09(i7, length2);
                                        for (int i8 = 0; i8 < iA09; i8++) {
                                            if ((j2 & 255) < 128) {
                                                int i9 = iArr2[(i7 << 3) + i8];
                                                C58348TBa c58348TBa = (C58348TBa) androidContentCaptureManager2.A03.A02(i9);
                                                C57129Sey c57129Sey = (C57129Sey) thbA07.A02(i9);
                                                if (c57129Sey == null || (c58572TUr = c57129Sey.A00) == null) {
                                                    break loop2;
                                                }
                                                C42121sv c42121sv3 = c58572TUr.A05.A03;
                                                Object[] objArr = c42121sv3.A03;
                                                long[] jArr3 = c42121sv3.A02;
                                                int length3 = jArr3.length - 2;
                                                if (c58348TBa == null) {
                                                    if (length3 >= 0) {
                                                        while (true) {
                                                            long j3 = jArr3[i3];
                                                            if ((AbstractC56224RyX.A0N(j3, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                int iA092 = AbstractC56224RyX.A09(i3, length3);
                                                                for (int i10 = 0; i10 < iA092; i10++) {
                                                                    if ((j3 & 255) < 128) {
                                                                        Object objA0g = AbstractC56224RyX.A0g(objArr, i3, i10);
                                                                        TS6 ts6 = T9h.A0X;
                                                                        if (C24750yX.areEqual(objA0g, ts6)) {
                                                                            List list = (List) AbstractC58467THl.A01(c58572TUr.A05, ts6);
                                                                            AndroidContentCaptureManager.A04(androidContentCaptureManager2, String.valueOf(list != null ? AbstractC12100Xa.A0V(list) : null), c58572TUr.A02);
                                                                        }
                                                                    }
                                                                    j3 >>= 8;
                                                                }
                                                                if (iA092 == 8) {
                                                                    i3 = i3 != length3 ? i3 + 1 : 0;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (length3 >= 0) {
                                                    while (true) {
                                                        long j4 = jArr3[i2];
                                                        if ((AbstractC56224RyX.A0N(j4, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int iA093 = AbstractC56224RyX.A09(i2, length3);
                                                            for (int i11 = 0; i11 < iA093; i11++) {
                                                                if ((j4 & 255) < 128) {
                                                                    Object objA0g2 = AbstractC56224RyX.A0g(objArr, i2, i11);
                                                                    TS6 ts62 = T9h.A0X;
                                                                    if (C24750yX.areEqual(objA0g2, ts62)) {
                                                                        List list2 = (List) AbstractC58467THl.A01(c58348TBa.A01, ts62);
                                                                        Object objA0V = list2 != null ? AbstractC12100Xa.A0V(list2) : null;
                                                                        List list3 = (List) AbstractC58467THl.A01(c58572TUr.A05, ts62);
                                                                        Object objA0V2 = list3 != null ? AbstractC12100Xa.A0V(list3) : null;
                                                                        if (!C24750yX.areEqual(objA0V, objA0V2)) {
                                                                            AndroidContentCaptureManager.A04(androidContentCaptureManager2, String.valueOf(objA0V2), c58572TUr.A02);
                                                                        }
                                                                    }
                                                                }
                                                                j4 >>= 8;
                                                            }
                                                            if (iA093 == 8) {
                                                                i2 = i2 != length3 ? i2 + 1 : 0;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            j2 >>= 8;
                                        }
                                        if (iA09 != 8) {
                                            break;
                                        } else if (i7 == length2) {
                                            break;
                                        } else {
                                            i7++;
                                        }
                                    }
                                }
                            }
                            C56373S3s c56373S3s6 = androidContentCaptureManager2.A03;
                            c56373S3s6.A04();
                            THB thbA072 = androidContentCaptureManager2.A07();
                            int[] iArr3 = thbA072.A02;
                            Object[] objArr2 = thbA072.A04;
                            long[] jArr4 = thbA072.A03;
                            int length4 = jArr4.length - 2;
                            if (length4 >= 0) {
                                int i12 = 0;
                                while (true) {
                                    long j5 = jArr4[i12];
                                    if ((AbstractC56224RyX.A0M(j5) & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int iA062 = 8 - AbstractC56224RyX.A06(i12, length4);
                                        for (int i13 = 0; i13 < iA062; i13++) {
                                            if ((255 & j5) < 128) {
                                                int i14 = (i12 << 3) + i13;
                                                c56373S3s6.A06(iArr3[i14], new C58348TBa(androidContentCaptureManager2.A07(), ((C57129Sey) objArr2[i14]).A00));
                                            }
                                            j5 >>= 8;
                                        }
                                        if (iA062 != 8) {
                                            break;
                                        } else if (i12 == length4) {
                                            break;
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                            }
                            androidContentCaptureManager2.A05 = new C58348TBa(androidContentCaptureManager2.A07(), androidContentCaptureManager2.A04.A0v.A00());
                            androidContentCaptureManager2.A0C = false;
                            C0T6.A00(-1776414780);
                        } catch (Throwable th) {
                            C0T6.A00(-1185307770);
                        }
                    } catch (Throwable th2) {
                        C0T6.A00(-669670729);
                        throw th2;
                    }
                }
            }
        };
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = androidContentCaptureManager;
        C199359bL c199359bL = new C199359bL();
        Object systemService2 = context.getSystemService("accessibility");
        C24750yX.A0K(systemService2, strA002);
        c199359bL.A00 = (AccessibilityManager) systemService2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0k = c199359bL;
        C58653TaQ c58653TaQ = new C58653TaQ();
        c58653TaQ.A01 = this;
        c58653TaQ.A03 = new Object();
        c58653TaQ.A00 = new A6X(c58653TaQ);
        if (isAttachedToWindow() && !c58653TaQ.A04) {
            context2.getApplicationContext().registerComponentCallbacks(c58653TaQ.A00);
            c58653TaQ.A04 = true;
        }
        addOnAttachStateChangeListener(new A7c(c58653TaQ, 0));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0b = c58653TaQ;
        this.A0Y = new C205169oK();
        this.A0z = AnonymousClass001.A0t();
        this.A1A = new TFB();
        C58734Tbl c58734Tbl3 = this.A0g;
        C57291SkZ c57291SkZ = new C57291SkZ();
        c57291SkZ.A03 = c58734Tbl3;
        S80 s80 = c58734Tbl3.A0a.A05;
        TFG tfg = new TFG();
        tfg.A03 = s80;
        tfg.A01 = new C56376S3v(16);
        tfg.A02 = new THH();
        C42161t3 c42161t3 = new C42161t3();
        C42161t3.A02(c42161t3, 11);
        tfg.A00 = c42161t3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c57291SkZ.A00 = tfg;
        c57291SkZ.A01 = new C58321T9p();
        c57291SkZ.A02 = new C59767TxJ();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A1B = c57291SkZ;
        this.A07 = C21761AZw.A00;
        C205169oK c205169oK = this.A0Y;
        C200339e3 c200339e3 = new C200339e3();
        c200339e3.A00 = this;
        c200339e3.A03 = c205169oK;
        AutofillManager autofillManager = (AutofillManager) context2.getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw AnonymousClass001.A0P("Autofill service could not be located.");
        }
        c200339e3.A02 = autofillManager;
        setImportantForAutofill(1);
        AutofillId autofillId = getAutofillId();
        if (autofillId != null) {
            c200339e3.A01 = autofillId;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0W = c200339e3;
            AutofillManager autofillManager2 = (AutofillManager) context.getSystemService(AutofillManager.class);
            if (autofillManager2 != null) {
                C58645TaI c58645TaI = new C58645TaI();
                c58645TaI.A00 = autofillManager2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C201459hE c201459hE2 = this.A0v;
                C58571TUp c58571TUp = this.A0w;
                String packageName = context.getPackageName();
                A8Q a8q = new A8Q();
                a8q.A04 = c58645TaI;
                a8q.A05 = c201459hE2;
                a8q.A01 = this;
                a8q.A06 = c58571TUp;
                a8q.A07 = packageName;
                a8q.A00 = new Rect();
                setImportantForAutofill(1);
                AutofillId autofillId2 = getAutofillId();
                if (autofillId2 != null) {
                    a8q.A02 = autofillId2;
                    a8q.A03 = new S1G(6);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0X = a8q;
                    Object systemService3 = context.getSystemService("clipboard");
                    C24750yX.A0K(systemService3, AnonymousClass000.A00(3));
                    C199379bN c199379bN = new C199379bN();
                    c199379bN.A00 = (ClipboardManager) systemService3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0m = c199379bN;
                    C199369bM c199369bM = new C199369bM();
                    c199369bM.A00 = c199379bN;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0l = c199369bM;
                    U3P u3p2 = new U3P(this, 30);
                    C57268Sk1 c57268Sk1 = new C57268Sk1();
                    c57268Sk1.A00 = new C58537TMi(u3p2);
                    c57268Sk1.A05 = C21758AZt.A00;
                    c57268Sk1.A06 = C21759AZu.A00;
                    c57268Sk1.A07 = C21760AZv.A00;
                    c57268Sk1.A01 = C21754AZp.A00;
                    c57268Sk1.A02 = C21755AZq.A00;
                    c57268Sk1.A03 = C21756AZr.A00;
                    c57268Sk1.A04 = C21757AZs.A00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0j = c57268Sk1;
                    C58734Tbl c58734Tbl4 = this.A0g;
                    TVt tVt = new TVt();
                    tVt.A03 = c58734Tbl4;
                    TFj tFj = new TFj();
                    tFj.A01 = new TFU();
                    tFj.A02 = new TFU();
                    tFj.A00 = new TFU();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    tVt.A02 = tFj;
                    tVt.A04 = new C58524TKv();
                    tVt.A00 = new C59779TxW(new U6B[16]);
                    tVt.A01 = new C59779TxW(new Sg3[16]);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0i = tVt;
                    this.A0H = (2147483647L << 32) | 2147483647L;
                    this.A1N = new int[]{0, 0};
                    float[] fArrA03 = TST.A03();
                    this.A1M = fArrA03;
                    this.A11 = TST.A03();
                    this.A12 = TST.A03();
                    this.A00 = -1L;
                    this.A02 = 9187343241974906880L;
                    this.A0R = new ParcelableSnapshotMutableState(AbstractC57375SmF.A00(), null);
                    this.A0V = new S5R(null, new C56252Rz4(this, 17));
                    this.A13 = new ViewTreeObserverOnGlobalLayoutListenerC42265K0w(this, 0);
                    this.A14 = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.A8G
                        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                        public final void onScrollChanged() {
                            AndroidComposeView.A0E(this.A00);
                        }
                    };
                    this.A15 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: X.A8H
                        @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
                        public final void onTouchModeChanged(boolean z) {
                            A8S a8s = this.A00.A0d;
                            int iA00 = AbstractC165627oS.A00(z ? 1 : 0);
                            MutableState mutableState = a8s.A00;
                            C57298Skl c57298Skl = new C57298Skl();
                            c57298Skl.A00 = iA00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            mutableState.D60(c57298Skl);
                        }
                    };
                    A8X a8x = new A8X();
                    a8x.A00 = this;
                    Integer num2 = C0RG.A0C;
                    a8x.A02 = AnonymousClass016.A00(num2, new C56252Rz4(a8x, 21));
                    a8x.A01 = new C11490Un(this);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C8s2 c8s2 = new C8s2(Choreographer.getInstance(), 0);
                    A8Y a8y = new A8Y();
                    a8y.A00 = this;
                    a8y.A04 = a8x;
                    a8y.A07 = c8s2;
                    a8y.A09 = Aa0.A00;
                    a8y.A0A = Aa1.A00;
                    long j = TGT.A01;
                    C59557TsM c59557TsM = new C59557TsM("", C17700kr.A00);
                    C58445TGe c58445TGe = new C58445TGe();
                    c58445TGe.A01 = c59557TsM;
                    c58445TGe.A00 = AbstractC57420Smy.A00(j, c59557TsM.A00.length());
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    a8y.A05 = c58445TGe;
                    a8y.A03 = TGn.A04;
                    a8y.A06 = AnonymousClass001.A0t();
                    a8y.A08 = AnonymousClass016.A00(num2, new C56252Rz4(a8y, 22));
                    C200549et c200549et = new C200549et();
                    c200549et.A02 = this;
                    c200549et.A03 = a8x;
                    c200549et.A04 = C21764AZz.A00;
                    c200549et.A01 = new CursorAnchorInfo.Builder();
                    c200549et.A05 = TST.A03();
                    c200549et.A00 = new Matrix();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    a8y.A02 = c200549et;
                    a8y.A01 = new C59779TxW(new C9Y8[16]);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A1I = a8y;
                    InterfaceC21867Abm interfaceC21867Abm = (InterfaceC21867Abm) AbstractC53814Qbp.A00.invoke(a8y);
                    C199699cF c199699cF = new C199699cF();
                    c199699cF.A00 = interfaceC21867Abm;
                    c199699cF.A01 = new AtomicReference(null);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0y = c199699cF;
                    this.A1K = new AtomicReference(null);
                    C199699cF c199699cF2 = this.A0y;
                    A8T a8t = new A8T();
                    a8t.A00 = c199699cF2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0r = a8t;
                    C58747Tby c58747Tby = new C58747Tby();
                    c58747Tby.A00 = context;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0x = c58747Tby;
                    FontFamilyResolverImpl fontFamilyResolverImplA05 = A05(context);
                    C24750yX.A0K(c58615TZo, strA00);
                    this.A0T = new ParcelableSnapshotMutableState(c58615TZo, fontFamilyResolverImplA05);
                    this.A0G = i >= 31 ? AbstractC165617oR.A0A(context).fontWeightAdjustment : 0;
                    int layoutDirection = AbstractC165617oR.A0A(context).getLayoutDirection();
                    EnumC56738STv enumC56738STv = (layoutDirection == 0 || layoutDirection != 1) ? EnumC56738STv.A02 : EnumC56738STv.A03;
                    this.A0U = new ParcelableSnapshotMutableState(AbstractC57375SmF.A00(), enumC56738STv);
                    A8R a8r = new A8R();
                    a8r.A00 = this;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0c = a8r;
                    int iA00 = AbstractC165627oS.A00(isInTouchMode() ? 1 : 0);
                    U3P u3p3 = new U3P(this, 25);
                    A8S a8s = new A8S();
                    a8s.A01 = u3p3;
                    C57298Skl c57298Skl = new C57298Skl();
                    c57298Skl.A00 = iA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    a8s.A00 = new ParcelableSnapshotMutableState(AbstractC57375SmF.A00(), c57298Skl);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0d = a8s;
                    TDT tdt = new TDT();
                    tdt.A04 = this;
                    tdt.A00 = new C59779TxW(new S61[16]);
                    tdt.A01 = new C59779TxW(new C57099Sdq[16]);
                    tdt.A02 = new C59779TxW(new C58734Tbl[16]);
                    tdt.A03 = new C59779TxW(new C57099Sdq[16]);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0f = tdt;
                    A8U a8u = new A8U();
                    a8u.A00 = this;
                    C56252Rz4 c56252Rz4 = new C56252Rz4(a8u, 18);
                    TNO tno = TNO.A04;
                    C206699rB c206699rB = new C206699rB();
                    c206699rB.A01 = c56252Rz4;
                    c206699rB.A00 = tno;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    a8u.A01 = c206699rB;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0s = a8u;
                    this.A0u = new C58349TBb();
                    this.A16 = new C56376S3v(16);
                    this.A0n = new RunnableC21497AOz(this);
                    this.A1J = new Runnable() { // from class: X.AOy
                        public static final String __redex_internal_original_name = "AndroidComposeView$$ExternalSyntheticLambda3";

                        @Override // java.lang.Runnable
                        public final void run() {
                            AndroidComposeView androidComposeView = this.A00;
                            androidComposeView.A09 = false;
                            MotionEvent motionEvent = androidComposeView.A03;
                            C24750yX.A0F(motionEvent);
                            if (motionEvent.getActionMasked() != 10) {
                                throw AnonymousClass001.A0P("The ACTION_HOVER_EXIT event was not cleared.");
                            }
                            AndroidComposeView.A01(motionEvent, androidComposeView);
                        }
                    };
                    this.A1L = new C56252Rz4(this, 16);
                    if (i < 29) {
                        C54177Qxj c54177Qxj = new C54177Qxj();
                        c54177Qxj.A00 = fArrA03;
                        c54177Qxj.A01 = new int[2];
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c54176Qxi = c54177Qxj;
                    } else {
                        c54176Qxi = new C54176Qxi();
                    }
                    this.A0p = c54176Qxi;
                    addOnAttachStateChangeListener(this.A04);
                    setWillNotDraw(false);
                    setFocusable(true);
                    setFocusable(1);
                    setDefaultFocusHighlightEnabled(false);
                    setFocusableInTouchMode(true);
                    setClipChildren(false);
                    C0AH.A0B(this, androidComposeViewAccessibilityDelegateCompat);
                    setOnDragListener(this.A0Z);
                    this.A0g.A0a(this);
                    if (i >= 29) {
                        AbstractC201759hq.A00(this);
                    }
                    if (zA1U) {
                        View view = new View(context);
                        view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
                        view.setTag(R.id._name_removed__res_0x7f0b09db, true);
                        this.A0K = view;
                        addView(view, -1);
                    }
                    this.A1F = i >= 31 ? new C58733Tbk() : null;
                    this.A0e = new C58678Taq(this);
                    return;
                }
                str = "Required value was null.";
            } else {
                str = "Autofill service could not be located.";
            }
        } else {
            str = "Required value was null.";
        }
        throw AnonymousClass001.A0P(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int A00(MotionEvent motionEvent) {
        boolean z;
        int actionMasked;
        removeCallbacks(this.A0n);
        try {
            this.A00 = AnimationUtils.currentAnimationTimeMillis();
            InterfaceC21920Ace interfaceC21920Ace = this.A0p;
            float[] fArr = this.A11;
            interfaceC21920Ace.ADC(this, fArr);
            AbstractC209669yN.A01(fArr, this.A12);
            long jA00 = TST.A00(fArr, (Float.floatToRawIntBits(motionEvent.getY()) & KeyPairVersion.UINT32MAX) | (Float.floatToRawIntBits(motionEvent.getX()) << 32));
            this.A02 = (Float.floatToRawIntBits(motionEvent.getRawX() - Float.intBitsToFloat((int) (jA00 >> 32))) << 32) | (Float.floatToRawIntBits(motionEvent.getRawY() - Float.intBitsToFloat((int) (jA00 & KeyPairVersion.UINT32MAX))) & KeyPairVersion.UINT32MAX);
            this.A0N = true;
            Bjv(false);
            C0T6.A01("AndroidOwner:onTouch", -1881957031);
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.A03;
                if (motionEvent2 != null) {
                    z = motionEvent2.getToolType(0) == 3;
                }
                if (motionEvent2 != null && (motionEvent2.getSource() != motionEvent.getSource() || motionEvent2.getToolType(0) != motionEvent.getToolType(0))) {
                    if (motionEvent2.getButtonState() != 0 || (actionMasked = motionEvent2.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                        this.A1B.A01();
                    } else if (motionEvent2.getActionMasked() != 10 && z) {
                        A06(motionEvent2, this, 10, motionEvent2.getEventTime(), true);
                    }
                }
                boolean zA1P = AnonymousClass001.A1P(motionEvent.getToolType(0), 3);
                if (!z && zA1P && actionMasked2 != 3 && actionMasked2 != 9 && A0G(motionEvent)) {
                    A06(motionEvent, this, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent3 = this.A03;
                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                    MotionEvent motionEvent4 = this.A03;
                    int pointerId = motionEvent4 != null ? motionEvent4.getPointerId(0) : -1;
                    if (motionEvent.getAction() == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            TFB tfb = this.A1A;
                            tfb.A03.delete(pointerId);
                            tfb.A04.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent5 = this.A03;
                        float x = motionEvent5 != null ? motionEvent5.getX() : Float.NaN;
                        MotionEvent motionEvent6 = this.A03;
                        float y = motionEvent6 != null ? motionEvent6.getY() : Float.NaN;
                        float x2 = motionEvent.getX();
                        float y2 = motionEvent.getY();
                        if (x == x2) {
                            boolean z2 = y != y2;
                            MotionEvent motionEvent7 = this.A03;
                            boolean zA1N = AnonymousClass001.A1N(((motionEvent7 != null ? motionEvent7.getEventTime() : -1L) > motionEvent.getEventTime() ? 1 : ((motionEvent7 != null ? motionEvent7.getEventTime() : -1L) == motionEvent.getEventTime() ? 0 : -1)));
                            if (z2 || zA1N) {
                                if (pointerId >= 0) {
                                    TFB tfb2 = this.A1A;
                                    tfb2.A03.delete(pointerId);
                                    tfb2.A04.delete(pointerId);
                                }
                                this.A1B.A00.A01();
                            }
                        }
                    }
                }
                this.A03 = MotionEvent.obtainNoHistory(motionEvent);
                int iA01 = A01(motionEvent, this);
                C0T6.A00(-1029101029);
                return iA01;
            } catch (Throwable th) {
                C0T6.A00(1318469015);
                throw th;
            }
        } finally {
            this.A0N = false;
        }
    }

    public static final int A01(MotionEvent motionEvent, AndroidComposeView androidComposeView) {
        Object obj;
        if (androidComposeView.A0O) {
            androidComposeView.A0O = false;
            int metaState = motionEvent.getMetaState();
            MutableState mutableState = AbstractC204389mx.A00;
            C201639hW c201639hW = new C201639hW();
            c201639hW.A00 = metaState;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mutableState.D60(c201639hW);
        }
        TFB tfb = androidComposeView.A1A;
        C57124Set c57124SetA00 = tfb.A00(motionEvent, androidComposeView);
        if (c57124SetA00 == null) {
            androidComposeView.A1B.A01();
            return 0;
        }
        List list = c57124SetA00.A01;
        int iA05 = AnonymousClass001.A05(list);
        if (iA05 >= 0) {
            while (true) {
                int i = iA05 - 1;
                obj = list.get(iA05);
                if (!((C57328SlS) obj).A0A) {
                    if (i < 0) {
                        break;
                    }
                    iA05 = i;
                } else {
                    break;
                }
            }
            obj = null;
        } else {
            obj = null;
        }
        C57328SlS c57328SlS = (C57328SlS) obj;
        if (c57328SlS != null) {
            androidComposeView.A0I = c57328SlS.A04;
        }
        int iA00 = androidComposeView.A1B.A00(c57124SetA00, androidComposeView, androidComposeView.A0G(motionEvent));
        c57124SetA00.A00 = null;
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked == 0 || actionMasked == 5) && (iA00 & 1) == 0) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            tfb.A03.delete(pointerId);
            tfb.A04.delete(pointerId);
        }
        return iA00;
    }

    private final long A02(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    throw new IllegalStateException();
                }
                long j = size;
                return j | (j << 32);
            }
            size = Integer.MAX_VALUE;
        }
        return size | (0 << 32);
    }

    private final View A03(View view, int i) throws NoSuchMethodException, SecurityException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = Class.forName("android.view.View").getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (C24750yX.areEqual(declaredMethod.invoke(view, null), Integer.valueOf(i))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View viewA03 = A03(viewGroup.getChildAt(i2), i);
                    if (viewA03 != null) {
                        return viewA03;
                    }
                }
            }
        }
        return null;
    }

    public static final TNO A04(View view, View view2) {
        int[] iArr = AbstractC204379mw.A00;
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        view2.getLocationInWindow(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        float f = i - i3;
        float f2 = i2 - i4;
        return new TNO(f, f2, view.getWidth() + f, view.getHeight() + f2);
    }

    public static final FontFamilyResolverImpl A05(Context context) {
        AndroidFontLoader androidFontLoader = new AndroidFontLoader();
        androidFontLoader.A00 = context.getApplicationContext();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int iA00 = Build.VERSION.SDK_INT >= 31 ? AbstractC201799hu.A00(context) : 0;
        C58748Tc0 c58748Tc0 = new C58748Tc0();
        c58748Tc0.A00 = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C58350TBc c58350TBc = AbstractC204829nk.A01;
        C48686NKj c48686NKj = new C48686NKj(AbstractC204829nk.A00, C0AR.A00);
        FontFamilyResolverImpl fontFamilyResolverImpl = new FontFamilyResolverImpl();
        fontFamilyResolverImpl.A01 = androidFontLoader;
        fontFamilyResolverImpl.A02 = c58748Tc0;
        fontFamilyResolverImpl.A03 = c58350TBc;
        fontFamilyResolverImpl.A00 = c48686NKj;
        fontFamilyResolverImpl.A04 = new S1O(fontFamilyResolverImpl, 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fontFamilyResolverImpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(MotionEvent motionEvent, AndroidComposeView androidComposeView, int i, long j, boolean z) {
        int i2;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount != 0) {
            MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
            for (int i3 = 0; i3 < pointerCount; i3++) {
                pointerPropertiesArr[i3] = new MotionEvent.PointerProperties();
            }
            MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
            for (int i4 = 0; i4 < pointerCount; i4++) {
                pointerCoordsArr[i4] = new MotionEvent.PointerCoords();
            }
            for (int i5 = 0; i5 < pointerCount; i5++) {
                if (actionIndex >= 0) {
                    i2 = 1;
                    if (i5 < actionIndex) {
                        i2 = 0;
                    }
                }
                int i6 = i2 + i5;
                motionEvent.getPointerProperties(i6, pointerPropertiesArr[i5]);
                MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i5];
                motionEvent.getPointerCoords(i6, pointerCoords);
                long jBeg = androidComposeView.Beg((Float.floatToRawIntBits(pointerCoords.y) & KeyPairVersion.UINT32MAX) | (Float.floatToRawIntBits(pointerCoords.x) << 32));
                pointerCoords.x = Float.intBitsToFloat((int) (jBeg >> 32));
                pointerCoords.y = Float.intBitsToFloat((int) (jBeg & KeyPairVersion.UINT32MAX));
            }
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
            C57124Set c57124SetA00 = androidComposeView.A1A.A00(motionEventObtain, androidComposeView);
            C24750yX.A0F(c57124SetA00);
            androidComposeView.A1B.A00(c57124SetA00, androidComposeView, true);
            motionEventObtain.recycle();
        }
    }

    private final void A07(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).C2t();
            } else if (childAt instanceof ViewGroup) {
                A07((ViewGroup) childAt);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:272:0x015c A[PHI: r3 r5 r10 r23 r24 r25 r26 r27 r28
      0x015c: PHI (r3v5 X.TGG) = (r3v4 X.TGG), (r3v6 X.TGG) binds: [B:221:0x0044, B:271:0x015a] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r5v8 java.lang.Object) = (r5v7 java.lang.Object), (r5v9 java.lang.Object) binds: [B:221:0x0044, B:271:0x015a] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r10v6 X.Aik) = (r10v5 X.Aik), (r10v7 X.Aik) binds: [B:221:0x0044, B:271:0x015a] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r23v4 boolean) = (r23v3 boolean), (r23v5 boolean) binds: [B:221:0x0044, B:271:0x015a] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r24v4 boolean) = (r24v3 boolean), (r24v5 boolean) binds: [B:221:0x0044, B:271:0x015a] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r25v4 X.TsM) = (r25v3 X.TsM), (r25v5 X.TsM) binds: [B:221:0x0044, B:271:0x015a] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r26v4 java.lang.Number) = (r26v3 java.lang.Number), (r26v5 java.lang.Number) binds: [B:221:0x0044, B:271:0x015a] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r27v4 java.lang.Boolean) = (r27v3 java.lang.Boolean), (r27v5 java.lang.Boolean) binds: [B:221:0x0044, B:271:0x015a] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r28v4 java.lang.Object) = (r28v3 java.lang.Object), (r28v5 java.lang.Object) binds: [B:221:0x0044, B:271:0x015a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0270 A[PHI: r7
      0x0270: PHI (r7v4 java.util.List) = (r7v3 java.util.List), (r7v5 java.util.List) binds: [B:304:0x022a, B:317:0x026e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:424:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A08(ViewStructure viewStructure, AutofillId autofillId, InterfaceC21921Acf interfaceC21921Acf, C58571TUp c58571TUp, String str) {
        Object obj;
        InterfaceC22264Aik interfaceC22264Aik;
        Object obj2;
        Boolean bool;
        TGG tgg;
        Number number;
        C59557TsM c59557TsM;
        boolean z;
        boolean z2;
        List list;
        Integer numValueOf;
        boolean zBooleanValue;
        boolean z3;
        boolean z4;
        String strA01;
        Object[] array;
        String[] strArr;
        C210249za c210249za = C210249za.A00;
        C59567Tsa c59567TsaBCx = interfaceC21921Acf.BCx();
        long j = -9187201950435737472L;
        if (c59567TsaBCx != null) {
            C42121sv c42121sv = c59567TsaBCx.A03;
            Object[] objArr = c42121sv.A03;
            Object[] objArr2 = c42121sv.A04;
            long[] jArr = c42121sv.A02;
            int length = jArr.length - 2;
            interfaceC22264Aik = null;
            obj = null;
            obj2 = null;
            bool = null;
            tgg = null;
            number = null;
            c59557TsM = null;
            z = false;
            z2 = false;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j2 = jArr[i];
                    if ((j2 & ((j2 ^ (-1)) << 7) & j) != j) {
                        int i2 = 8 - (((i - length) ^ (-1)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((j2 & 255) < 128) {
                                int i4 = (i << 3) + i3;
                                Object obj3 = objArr[i4];
                                Object obj4 = objArr2[i4];
                                if (C24750yX.areEqual(obj3, T9h.A02)) {
                                    C24750yX.A0K(obj4, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentDataType");
                                    interfaceC22264Aik = (InterfaceC22264Aik) obj4;
                                } else if (C24750yX.areEqual(obj3, T9h.A03)) {
                                    C24750yX.A0K(obj4, AbstractC44809L6o.A00(3));
                                    CharSequence charSequence = (String) AbstractC12100Xa.A0V((List) obj4);
                                    if (charSequence != null) {
                                        viewStructure.setContentDescription(charSequence);
                                    }
                                } else if (C24750yX.areEqual(obj3, T9h.A04)) {
                                    C24750yX.A0K(obj4, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentType");
                                    obj2 = (EBC) obj4;
                                } else if (C24750yX.areEqual(obj3, T9h.A06)) {
                                    C24750yX.A0K(obj4, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString");
                                    c59557TsM = (C59557TsM) obj4;
                                } else {
                                    boolean zAreEqual = C24750yX.areEqual(obj3, T9h.A08);
                                    String strA00 = C18M.A00(1);
                                    if (zAreEqual) {
                                        C24750yX.A0K(obj4, strA00);
                                        viewStructure.setFocused(AnonymousClass001.A1U(obj4));
                                    } else if (C24750yX.areEqual(obj3, T9h.A0N)) {
                                        C24750yX.A0K(obj4, "null cannot be cast to non-null type kotlin.Int");
                                        number = (Number) obj4;
                                    } else if (C24750yX.areEqual(obj3, T9h.A0P)) {
                                        z2 = true;
                                    } else if (C24750yX.areEqual(obj3, T9h.A0R)) {
                                        C24750yX.A0K(obj4, "null cannot be cast to non-null type androidx.compose.ui.semantics.Role");
                                        tgg = (TGG) obj4;
                                    } else if (C24750yX.areEqual(obj3, T9h.A0T)) {
                                        C24750yX.A0K(obj4, strA00);
                                        bool = (Boolean) obj4;
                                    } else if (C24750yX.areEqual(obj3, T9h.A0a)) {
                                        C24750yX.A0K(obj4, "null cannot be cast to non-null type androidx.compose.ui.state.ToggleableState");
                                        obj = obj4;
                                    } else if (C24750yX.areEqual(obj3, AbstractC58316T9g.A0A)) {
                                        viewStructure.setClickable(true);
                                    } else if (C24750yX.areEqual(obj3, AbstractC58316T9g.A0C)) {
                                        viewStructure.setLongClickable(true);
                                    } else if (C24750yX.areEqual(obj3, AbstractC58316T9g.A0I)) {
                                        viewStructure.setFocusable(true);
                                    } else if (C24750yX.areEqual(obj3, AbstractC58316T9g.A0O)) {
                                        z = true;
                                    }
                                }
                            }
                            j2 >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                        if (i == length) {
                            break;
                        }
                        i++;
                        j = -9187201950435737472L;
                    }
                }
            }
        } else {
            obj = null;
            interfaceC22264Aik = null;
            obj2 = null;
            bool = null;
            tgg = null;
            number = null;
            c59557TsM = null;
            z = false;
            z2 = false;
        }
        InterfaceC21921Acf interfaceC21921Acf2 = interfaceC21921Acf;
        C59567Tsa c59567TsaBCx2 = interfaceC21921Acf.BCx();
        if (c59567TsaBCx2 == null) {
            list = null;
        } else {
            if (c59567TsaBCx2.A01 && !c59567TsaBCx2.A00) {
                C59567Tsa c59567Tsa = new C59567Tsa();
                c59567Tsa.A01 = c59567TsaBCx2.A01;
                c59567Tsa.A00 = c59567TsaBCx2.A00;
                c59567Tsa.A03.A0C(c59567TsaBCx2.A03);
                c59567TsaBCx2 = c59567Tsa;
                C56376S3v c56376S3v = new C56376S3v(((C58734Tbl) interfaceC21921Acf).A0E().A07().size());
                loop2: while (true) {
                    List listA07 = ((C58734Tbl) interfaceC21921Acf2).A0E().A07();
                    if (!listA07.isEmpty()) {
                        int i5 = c56376S3v.A00;
                        int size = listA07.size() + i5;
                        Object[] objArr3 = c56376S3v.A01;
                        if (objArr3.length < size) {
                            C56376S3v.A00(c56376S3v, objArr3, size);
                        }
                        Object[] objArr4 = c56376S3v.A01;
                        int size2 = listA07.size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            objArr4[i6 + i5] = listA07.get(i6);
                        }
                        c56376S3v.A00 += listA07.size();
                    }
                    while (true) {
                        int i7 = c56376S3v.A00;
                        if (i7 == 0) {
                            break loop2;
                        }
                        interfaceC21921Acf2 = (InterfaceC21921Acf) c56376S3v.A03(i7 - 1);
                        C59567Tsa c59567TsaBCx3 = interfaceC21921Acf2.BCx();
                        if (c59567TsaBCx3 != null && !c59567TsaBCx3.A01) {
                            c59567Tsa.A02(c59567TsaBCx3);
                            if (!c59567TsaBCx3.A00) {
                                break;
                            }
                        }
                    }
                }
            }
            C42121sv c42121sv2 = c59567TsaBCx2.A03;
            Object[] objArr5 = c42121sv2.A03;
            Object[] objArr6 = c42121sv2.A04;
            long[] jArr2 = c42121sv2.A02;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                list = null;
                int i8 = 0;
                while (true) {
                    long j3 = jArr2[i8];
                    if ((j3 & ((j3 ^ (-1)) << 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i9 = 8 - (((i8 - length2) ^ (-1)) >>> 31);
                        for (int i10 = 0; i10 < i9; i10++) {
                            if ((j3 & 255) < 128) {
                                int i11 = (i8 << 3) + i10;
                                Object obj5 = objArr5[i11];
                                Object obj6 = objArr6[i11];
                                if (C24750yX.areEqual(obj5, T9h.A05)) {
                                    viewStructure.setEnabled(false);
                                } else if (C24750yX.areEqual(obj5, T9h.A0X)) {
                                    C24750yX.A0K(obj6, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString>");
                                    list = (List) obj6;
                                }
                            }
                            j3 >>= 8;
                        }
                        if (i9 != 8) {
                            break;
                        } else if (i8 == length2) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                }
            }
        }
        C58734Tbl c58734Tbl = (C58734Tbl) interfaceC21921Acf;
        int i12 = c58734Tbl.A02;
        Integer numValueOf2 = Integer.valueOf(i12);
        if (c58734Tbl.A0F() == null || numValueOf2 == null) {
            i12 = -1;
        }
        viewStructure.setAutofillId(autofillId, i12);
        viewStructure.setId(i12, str, null, null);
        if (interfaceC22264Aik != null) {
            numValueOf = Integer.valueOf(((A8P) interfaceC22264Aik).A00);
            if (numValueOf != null) {
                viewStructure.setAutofillType(numValueOf.intValue());
            }
        } else {
            if (z) {
                numValueOf = 1;
            } else if (obj != null) {
                numValueOf = 2;
            }
            viewStructure.setAutofillType(numValueOf.intValue());
        }
        if (obj2 != null && (strArr = (String[]) ((C27945DFt) obj2).A00.toArray(new String[0])) != null) {
            viewStructure.setAutofillHints(strArr);
        }
        c58571TUp.A04.A01(new E53(0, c210249za, viewStructure), c58734Tbl.A02);
        if (bool != null) {
            viewStructure.setSelected(bool.booleanValue());
        }
        if (obj == null) {
            if (bool != null && (tgg == null || tgg.A00 != 4)) {
                viewStructure.setCheckable(true);
                zBooleanValue = bool.booleanValue();
            }
            EBC ebc = D8E.A00;
            C24750yX.A0K(ebc, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidContentType");
            Object objA02 = AbstractC061004r.A02(((C27945DFt) ebc).A00.toArray(new String[0]));
            if (obj2 != null || (array = ((C27945DFt) obj2).A00.toArray(new String[0])) == null) {
                z3 = false;
            } else {
                boolean zA0I = AbstractC061004r.A0I(objA02, array);
                z3 = true;
                if (!zA0I) {
                }
            }
            if (z2) {
                z4 = false;
                if (z3) {
                    z4 = true;
                    viewStructure.setDataIsSensitive(true);
                }
            }
            viewStructure.setVisibility(c58734Tbl.A0a.A09.A0v() ? 4 : 0);
            if (list != null) {
                int size3 = list.size();
                String strA0a = "";
                for (int i13 = 0; i13 < size3; i13++) {
                    strA0a = AbstractC10760Rg.A0a(strA0a, ((C59557TsM) list.get(i13)).A00, '\n');
                }
                viewStructure.setText(strA0a);
                viewStructure.setClassName(AbstractC56223RyW.A00(95));
            }
            if (c58734Tbl.A0E().A07().isEmpty() && tgg != null && (strA01 = AbstractC58466THk.A01(tgg.A00)) != null) {
                viewStructure.setClassName(strA01);
            }
            if (z) {
                return;
            }
            viewStructure.setClassName(AbstractC36434HSp.A00(17));
            if (number != null) {
                viewStructure.setMaxTextLength(number.intValue());
            }
            if (c59557TsM != null) {
                viewStructure.setAutofillValue(AutofillValue.forText(c59557TsM.A00));
            }
            if (z4) {
                viewStructure.setInputType(129);
                return;
            }
            return;
        }
        viewStructure.setCheckable(true);
        zBooleanValue = C18O.A1W(obj, EnumC56737STu.A03);
        viewStructure.setChecked(zBooleanValue);
        EBC ebc2 = D8E.A00;
        C24750yX.A0K(ebc2, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidContentType");
        Object objA022 = AbstractC061004r.A02(((C27945DFt) ebc2).A00.toArray(new String[0]));
        if (obj2 != null) {
            z3 = false;
        }
        if (z2) {
        }
        viewStructure.setVisibility(c58734Tbl.A0a.A09.A0v() ? 4 : 0);
        if (list != null) {
        }
        if (c58734Tbl.A0E().A07().isEmpty()) {
            viewStructure.setClassName(strA01);
        }
        if (z) {
        }
    }

    public static void A09(C42121sv c42121sv, Object obj, String str) {
        c42121sv.A0E(obj, new JUV(str));
    }

    private final void A0A(C58734Tbl c58734Tbl) {
        this.A0i.A0C(c58734Tbl, false);
        C59779TxW c59779TxWA0E = c58734Tbl.A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            A0A((C58734Tbl) objArr[i2]);
        }
    }

    public static final void A0B(C58734Tbl c58734Tbl, AndroidComposeView androidComposeView) {
        c58734Tbl.A0K();
        C59779TxW c59779TxWA0E = c58734Tbl.A0E();
        Object[] objArr = c59779TxWA0E.A01;
        int i = c59779TxWA0E.A00;
        for (int i2 = 0; i2 < i; i2++) {
            A0B((C58734Tbl) objArr[i2], androidComposeView);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0C(C58734Tbl c58734Tbl, AndroidComposeView androidComposeView) {
        if (androidComposeView.isLayoutRequested() || !androidComposeView.isAttachedToWindow()) {
            return;
        }
        if (c58734Tbl != null) {
            while (c58734Tbl.A0Y.A06.A0D == C0RG.A00) {
                if (!androidComposeView.A0D) {
                    C58734Tbl c58734TblA0F = c58734Tbl.A0F();
                    if (c58734TblA0F == null) {
                        break;
                    }
                    long j = ((TUX) c58734TblA0F.A0a.A05).A04;
                    if (Constraints.A08(j) && Constraints.A07(j)) {
                        break;
                    }
                } else {
                    c58734Tbl = c58734Tbl.A0F();
                    if (c58734Tbl == null) {
                        break;
                    }
                }
            }
            if (c58734Tbl != androidComposeView.A0g) {
                if (androidComposeView.getWidth() != 0 && androidComposeView.getHeight() != 0) {
                    androidComposeView.invalidate();
                    return;
                }
            }
        }
        androidComposeView.requestLayout();
    }

    public static final void A0D(AndroidComposeView androidComposeView) {
        if (androidComposeView.A0N) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != androidComposeView.A00) {
            androidComposeView.A00 = jCurrentAnimationTimeMillis;
            InterfaceC21920Ace interfaceC21920Ace = androidComposeView.A0p;
            float[] fArr = androidComposeView.A11;
            interfaceC21920Ace.ADC(androidComposeView, fArr);
            AbstractC209669yN.A01(fArr, androidComposeView.A12);
            ViewParent parent = androidComposeView.getParent();
            View view = androidComposeView;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = view.getParent();
            }
            int[] iArr = androidComposeView.A1N;
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            float f3 = iArr[0];
            float f4 = f2 - iArr[1];
            androidComposeView.A02 = (Float.floatToRawIntBits(f - f3) << 32) | (Float.floatToRawIntBits(f4) & KeyPairVersion.UINT32MAX);
        }
    }

    public static final void A0E(AndroidComposeView androidComposeView) {
        boolean z;
        boolean z2;
        int[] iArr = androidComposeView.A1N;
        androidComposeView.getLocationOnScreen(iArr);
        long j = androidComposeView.A0H;
        int i = (int) (j >> 32);
        int i2 = (int) (j & KeyPairVersion.UINT32MAX);
        boolean z3 = false;
        int i3 = iArr[0];
        if (i != i3 || i2 != iArr[1] || androidComposeView.A00 < 0) {
            androidComposeView.A0H = (i3 << 32) | (iArr[1] & KeyPairVersion.UINT32MAX);
            if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
                androidComposeView.A0g.A0Y.A06.A0Z();
                z3 = true;
            }
        }
        A0D(androidComposeView);
        View rootView = androidComposeView.A0J;
        if (rootView == null) {
            rootView = androidComposeView.getRootView();
            androidComposeView.A0J = rootView;
        }
        C58571TUp c58571TUp = androidComposeView.A0w;
        long j2 = androidComposeView.A0H;
        long jA00 = AbstractC57428Sn7.A00(androidComposeView.A02);
        float[] fArr = androidComposeView.A11;
        int width = rootView.getWidth();
        int height = rootView.getHeight();
        int iA00 = AbstractC201789ht.A00(fArr);
        C207809tb c207809tb = c58571TUp.A05;
        if ((iA00 & 2) != 0) {
            fArr = null;
        }
        if (jA00 == c207809tb.A01) {
            z = false;
        } else {
            c207809tb.A01 = jA00;
            z = true;
        }
        if (j2 != c207809tb.A00) {
            c207809tb.A00 = j2;
            z = true;
        }
        if (fArr != null) {
            c207809tb.A03 = fArr;
            z = true;
        }
        long j3 = (width << 32) | (height & KeyPairVersion.UINT32MAX);
        if (j3 == c207809tb.A02) {
            if (!z) {
                z2 = false;
                if (c58571TUp.A02) {
                }
            }
            c58571TUp.A02 = z2;
            androidComposeView.A0i.A0B(z3);
            c58571TUp.A04();
        }
        c207809tb.A02 = j3;
        z2 = true;
        c58571TUp.A02 = z2;
        androidComposeView.A0i.A0B(z3);
        c58571TUp.A04();
    }

    private final boolean A0G(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    private final boolean A0H(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.A03) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public static final boolean A0I(MotionEvent motionEvent) {
        if ((Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) < 2139095040) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                if ((Float.floatToRawIntBits(motionEvent.getX(i)) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(motionEvent.getY(i)) & Integer.MAX_VALUE) < 2139095040 && (Build.VERSION.SDK_INT < 29 || AbstractC52896PvK.A00(motionEvent, i))) {
                }
            }
            return false;
        }
        return true;
    }

    public TNO A0K() {
        if (isFocused()) {
            C56410S5e c56410S5eA00 = TSR.A00(((C58647TaK) this.A0a).A05);
            if (c56410S5eA00 != null) {
                return TSR.A02(c56410S5eA00);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return A04(viewFindFocus, this);
        }
        return null;
    }

    public final C9A0 A0L() {
        if (this.A0L == null) {
            C9A0 c9a0 = new C9A0(getContext());
            c9a0.setClipChildren(false);
            c9a0.A00 = AnonymousClass001.A0w();
            c9a0.A01 = AnonymousClass001.A0w();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0L = c9a0;
            addView(c9a0, -1);
            requestLayout();
        }
        C9A0 c9a02 = this.A0L;
        C24750yX.A0F(c9a02);
        return c9a02;
    }

    public final boolean A0M() {
        C58733Tbk c58733Tbk;
        if (Build.VERSION.SDK_INT < 31 || (c58733Tbk = this.A1F) == null) {
            return false;
        }
        return c58733Tbk.A02();
    }

    @Override // p000X.U9B
    public void AFl() {
        if (isFocused() || hasFocus()) {
            super.clearFocus();
        } else if (hasFocus()) {
            View viewFindFocus = findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            super.clearFocus();
        }
    }

    @Override // p000X.UCE
    public boolean BE6() {
        return Build.VERSION.SDK_INT >= 30 ? AbstractC201769hr.A00(this) : this.A0C;
    }

    @Override // p000X.U9E
    public long Beg(long j) {
        A0D(this);
        long jA00 = TST.A00(this.A11, j);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jA00 >> 32));
        long j2 = this.A02;
        float fIntBitsToFloat2 = fIntBitsToFloat + Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jA00 & KeyPairVersion.UINT32MAX)) + Float.intBitsToFloat((int) (j2 & KeyPairVersion.UINT32MAX));
        return (Float.floatToRawIntBits(fIntBitsToFloat3) & KeyPairVersion.UINT32MAX) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32);
    }

    @Override // p000X.UCE
    public void Bjv(boolean z) {
        TVt tVt = this.A0i;
        if ((!TFj.A00(tVt.A02)) || tVt.A04.A01.A00 != 0) {
            C0T6.A01("AndroidOwner:measureAndLayout", 767398991);
            Function0 function0 = null;
            if (z) {
                try {
                    function0 = this.A1L;
                } catch (Throwable th) {
                    C0T6.A00(1535746549);
                    throw th;
                }
            }
            if (tVt.A0D(function0)) {
                requestLayout();
            }
            tVt.A0B(false);
            C0T6.A00(-969295948);
        }
    }

    @Override // p000X.UCE
    public void Bjw(C58734Tbl c58734Tbl, long j) {
        String str;
        C0T6.A01("AndroidOwner:measureAndLayout", 1618529064);
        try {
            TVt tVt = this.A0i;
            if (!c58734Tbl.A0O) {
                C58734Tbl c58734Tbl2 = tVt.A03;
                if (c58734Tbl.equals(c58734Tbl2)) {
                    str = "measureAndLayout called on root";
                } else if (c58734Tbl2.A0F == null) {
                    str = "performMeasureAndLayout called with unattached root";
                } else if (!c58734Tbl2.A0Y.A06.A0L) {
                    str = "performMeasureAndLayout called with unplaced root";
                } else if (tVt.A07) {
                    str = "performMeasureAndLayout called during measure layout";
                } else {
                    if (tVt.A05 != null) {
                        tVt.A07 = true;
                        tVt.A06 = false;
                        try {
                            TFj tFj = tVt.A02;
                            tFj.A01.A00(c58734Tbl);
                            tFj.A02.A00(c58734Tbl);
                            tFj.A00.A00(c58734Tbl);
                            if ((TVt.A07(c58734Tbl, new Constraints(j)) || c58734Tbl.A0Y.A0E) && C18O.A1Y(c58734Tbl.A0G(), true)) {
                                c58734Tbl.A0N();
                            }
                            TVt.A00(c58734Tbl, tVt);
                            TVt.A08(c58734Tbl, new Constraints(j));
                            C56445S6u c56445S6u = c58734Tbl.A0Y.A06;
                            if (c56445S6u.A0O && c56445S6u.A0L) {
                                c58734Tbl.A0R();
                                C58524TKv c58524TKv = tVt.A04;
                                if (c58734Tbl.A01 > 0) {
                                    c58524TKv.A01.A0E(c58734Tbl);
                                    c58734Tbl.A0Q = true;
                                }
                            }
                            TVt.A04(tVt);
                            tVt.A07 = false;
                            tVt.A06 = false;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                tVt.A07 = false;
                                tVt.A06 = false;
                                throw th2;
                            }
                        }
                    }
                    TVt.A03(tVt);
                }
                throw AnonymousClass001.A0L(str);
            }
            if (!(!TFj.A00(tVt.A02))) {
                tVt.A0B(false);
            }
            this.A0w.A04();
            C0T6.A00(642791449);
        } catch (Throwable th3) {
            C0T6.A00(-1499958399);
            throw th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x00ee  */
    @Override // p000X.UCE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C2t() {
        C56376S3v c56376S3v;
        int i;
        if (this.A0B) {
            C58537TMi c58537TMi = this.A0j.A00;
            C21753AZo c21753AZo = C21753AZo.A00;
            synchronized (c58537TMi.A06) {
                C59779TxW c59779TxW = c58537TMi.A05;
                int i2 = c59779TxW.A00;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    C58413TDv c58413TDv = (C58413TDv) c59779TxW.A01[i4];
                    C42121sv c42121sv = c58413TDv.A04;
                    long[] jArr = c42121sv.A02;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((j ^ (-1)) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i6 = 8 - (((i5 - length) ^ (-1)) >>> 31);
                                for (int i7 = 0; i7 < i6; i7++) {
                                    if ((j & 255) < 128) {
                                        int i8 = (i5 << 3) + i7;
                                        Object obj = c42121sv.A03[i8];
                                        C56375S3u c56375S3u = (C56375S3u) c42121sv.A04[i8];
                                        boolean zA1U = AnonymousClass001.A1U(c21753AZo.invoke(obj));
                                        if (zA1U) {
                                            Object[] objArr = c56375S3u.A04;
                                            long[] jArr2 = c56375S3u.A03;
                                            int length2 = jArr2.length - 2;
                                            if (length2 >= 0) {
                                                int i9 = 0;
                                                while (true) {
                                                    long j2 = jArr2[i9];
                                                    if ((j2 & ((j2 ^ (-1)) << 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i10 = 8 - (((i9 - length2) ^ (-1)) >>> 31);
                                                        for (int i11 = 0; i11 < i10; i11++) {
                                                            if ((j2 & 255) < 128) {
                                                                Object obj2 = objArr[(i9 << 3) + i11];
                                                                C42121sv c42121sv2 = c58413TDv.A05;
                                                                AbstractC58544TNc.A02(c42121sv2, obj2, obj);
                                                                if ((obj2 instanceof UC0) && !c42121sv2.A06(obj2)) {
                                                                    AbstractC58544TNc.A00(c58413TDv.A03, obj2);
                                                                    c58413TDv.A0A.remove(obj2);
                                                                }
                                                            }
                                                            j2 >>= 8;
                                                        }
                                                        if (i10 != 8) {
                                                            break;
                                                        } else if (i9 == length2) {
                                                            break;
                                                        } else {
                                                            i9++;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        if (zA1U) {
                                            c42121sv.A09(i8);
                                        }
                                    }
                                    j >>= 8;
                                }
                                if (i6 != 8) {
                                    break;
                                } else if (i5 == length) {
                                    break;
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                    if (c58413TDv.A04.A01 == 0) {
                        i3++;
                    } else if (i3 > 0) {
                        Object[] objArr2 = c59779TxW.A01;
                        objArr2[i4 - i3] = objArr2[i4];
                    }
                }
                int i12 = i2 - i3;
                C14O.A0O(c59779TxW.A01, i12, i2);
                c59779TxW.A00 = i12;
            }
            this.A0B = false;
        }
        C9A0 c9a0 = this.A0L;
        if (c9a0 != null) {
            A07(c9a0);
        }
        A8Q a8q = this.A0X;
        if (a8q != null) {
            S1G s1g = a8q.A03;
            if (s1g.A01 == 0 && a8q.A08) {
                ((C58645TaI) a8q.A04).A00.commit();
                a8q.A08 = false;
            }
            if (s1g.A01 != 0) {
                a8q.A08 = true;
            }
        }
        loop5: while (true) {
            c56376S3v = this.A16;
            if (c56376S3v.A00 == 0 || c56376S3v.A01(0) == null) {
                return;
            }
            int i13 = c56376S3v.A00;
            i = 0;
            while (i < i13) {
                Function0 function0 = (Function0) c56376S3v.A01(i);
                if (i < 0 || i >= c56376S3v.A00) {
                    break loop5;
                }
                c56376S3v.A01[i] = null;
                if (function0 != null) {
                    function0.invoke();
                }
                i++;
            }
            c56376S3v.A05(0, i13);
        }
        c56376S3v.A02(i);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.UCE
    public void CBU(C58734Tbl c58734Tbl) {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.A0o;
        androidComposeViewAccessibilityDelegateCompat.A0Y = true;
        if (AndroidComposeViewAccessibilityDelegateCompat.A0L(androidComposeViewAccessibilityDelegateCompat)) {
            AndroidComposeViewAccessibilityDelegateCompat.A0E(c58734Tbl, androidComposeViewAccessibilityDelegateCompat);
        }
        AndroidContentCaptureManager androidContentCaptureManager = this.A04;
        androidContentCaptureManager.A0D = true;
        if (androidContentCaptureManager.A06 != null) {
            androidContentCaptureManager.A0B.DGA(C0Es.A00);
        }
    }

    @Override // p000X.UCE
    public void CTH() {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.A0o;
        androidComposeViewAccessibilityDelegateCompat.A0Y = true;
        if (AndroidComposeViewAccessibilityDelegateCompat.A0L(androidComposeViewAccessibilityDelegateCompat) && !androidComposeViewAccessibilityDelegateCompat.A0X) {
            androidComposeViewAccessibilityDelegateCompat.A0X = true;
            androidComposeViewAccessibilityDelegateCompat.A04.post(androidComposeViewAccessibilityDelegateCompat.A0R);
        }
        AndroidContentCaptureManager androidContentCaptureManager = this.A04;
        androidContentCaptureManager.A0D = true;
        if (androidContentCaptureManager.A06 == null || androidContentCaptureManager.A0C) {
            return;
        }
        androidContentCaptureManager.A0C = true;
        androidContentCaptureManager.A01.post(androidContentCaptureManager.A08);
    }

    @Override // p000X.UCE
    public void CmU(Function0 function0) {
        C56376S3v c56376S3v = this.A16;
        int i = 0;
        Object[] objArr = c56376S3v.A01;
        int i2 = c56376S3v.A00;
        while (true) {
            if (i >= i2) {
                break;
            }
            if (!function0.equals(objArr[i])) {
                i++;
            } else if (i >= 0) {
                return;
            }
        }
        c56376S3v.A06(function0);
    }

    @Override // p000X.U9B
    public boolean CrV() {
        if (isFocused() || hasFocus()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    @Override // p000X.U9E
    public long Cu6(long j) {
        A0D(this);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        long j2 = this.A02;
        float fIntBitsToFloat2 = fIntBitsToFloat - Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j & KeyPairVersion.UINT32MAX)) - Float.intBitsToFloat((int) (j2 & KeyPairVersion.UINT32MAX));
        return TST.A00(this.A12, (Float.floatToRawIntBits(fIntBitsToFloat2) << 32) | (KeyPairVersion.UINT32MAX & Float.floatToRawIntBits(fIntBitsToFloat3)));
    }

    @Override // p000X.UCE
    public void DLD(float f) {
        if (this.A10) {
            if (f > 0.0f) {
                float f2 = this.A0E;
                if (Float.isNaN(f2) || f > f2) {
                    this.A0E = f;
                    return;
                }
                return;
            }
            if (f < 0.0f) {
                float f3 = this.A0F;
                if (Float.isNaN(f3) || f < f3) {
                    this.A0F = f;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public void autofill(SparseArray sparseArray) {
        String str;
        C59567Tsa c59567TsaBCx;
        TGV tgv;
        Function1 function1;
        A8Q a8q = this.A0X;
        if (a8q != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                if (autofillValue.isText()) {
                    InterfaceC21921Acf interfaceC21921Acf = (InterfaceC21921Acf) a8q.A05.A00.A02(iKeyAt);
                    if (interfaceC21921Acf != null && (c59567TsaBCx = interfaceC21921Acf.BCx()) != null && (tgv = (TGV) AbstractC58467THl.A01(c59567TsaBCx, AbstractC58316T9g.A09)) != null && (function1 = (Function1) tgv.A01) != null) {
                        function1.invoke(new C59557TsM(autofillValue.getTextValue().toString(), C17700kr.A00));
                    }
                } else {
                    if (autofillValue.isDate()) {
                        str = "Auto filling Date fields is not yet supported.";
                    } else if (autofillValue.isList()) {
                        str = "Auto filling dropdown lists is not yet supported.";
                    } else if (autofillValue.isToggle()) {
                        str = "Auto filling toggle fields are not yet supported.";
                    }
                    Log.w("ComposeAutofillManager", str);
                }
            }
        }
        C200339e3 c200339e3 = this.A0W;
        if (c200339e3 != null) {
            C205169oK c205169oK = c200339e3.A03;
            if (c205169oK.A00.isEmpty()) {
                return;
            }
            int size2 = sparseArray.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int iKeyAt2 = sparseArray.keyAt(i2);
                AutofillValue autofillValue2 = (AutofillValue) sparseArray.get(iKeyAt2);
                if (autofillValue2.isText()) {
                    autofillValue2.getTextValue().toString();
                    c205169oK.A00.get(Integer.valueOf(iKeyAt2));
                } else {
                    if (autofillValue2.isDate()) {
                        throw new C25040zi(AbstractC10760Rg.A0Z("An operation is not implemented: ", "b/138604541: Add onFill() callback for date"));
                    }
                    if (autofillValue2.isList()) {
                        throw new C25040zi(AbstractC10760Rg.A0Z("An operation is not implemented: ", "b/138604541: Add onFill() callback for list"));
                    }
                    if (autofillValue2.isToggle()) {
                        throw new C25040zi(AbstractC10760Rg.A0Z("An operation is not implemented: ", "b/138604541:  Add onFill() callback for toggle"));
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        return this.A0o.A0c(i, this.A0I, false);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return this.A0o.A0c(i, this.A0I, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!isAttachedToWindow()) {
            A0B(this.A0g, this);
        }
        Bjv(true);
        TWG.A00().A0D();
        this.A0A = true;
        C58649TaM c58649TaM = this.A19.A00;
        Canvas canvas2 = c58649TaM.A00;
        c58649TaM.A00 = canvas;
        this.A0g.A0X(c58649TaM, null);
        c58649TaM.A00 = canvas2;
        List list = this.A0z;
        if (!list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ((InterfaceC60142UAi) list.get(i)).DHu();
            }
        }
        Function2 function2 = AbstractC37240HlW.A01;
        list.clear();
        this.A0A = false;
        List list2 = this.A05;
        if (list2 != null) {
            list.addAll(list2);
            list2.clear();
        }
        if (this.A10) {
            AbstractC201779hs.A00(this, this.A0E);
            View view = this.A0K;
            if (view == null) {
                C24750yX.A0O("frameRateCategoryView");
                throw C0RU.createAndThrow();
            }
            AbstractC201779hs.A00(view, this.A0F);
            if (!Float.isNaN(this.A0F)) {
                view.invalidate();
                drawChild(canvas, view, getDrawingTime());
            }
            this.A0E = Float.NaN;
            this.A0F = Float.NaN;
        }
        this.A0w.A04();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:369:0x00e5 A[PHI: r6
      0x00e5: PHI (r6v15 ??) = (r6v14 ??), (r6v14 ??), (r6v17 ??) binds: [B:351:0x00b4, B:353:0x00b8, B:367:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:537:0x02eb A[PHI: r4
      0x02eb: PHI (r4v2 X.TxW) = (r4v1 X.TxW), (r4v1 X.TxW), (r4v4 X.TxW) binds: [B:521:0x02bd, B:523:0x02c1, B:538:0x02f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:564:? A[LOOP:2: B:348:0x00ad->B:564:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v20, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [X.TxW] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [X.TxW] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19, types: [X.TxW] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [X.TxW] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v5, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [X.TbZ] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        String strA00;
        AbstractC56408S5c abstractC56408S5cA00;
        int size;
        if (this.A09) {
            Runnable runnable = this.A1J;
            removeCallbacks(runnable);
            if (motionEvent.getActionMasked() == 8) {
                this.A09 = false;
            } else {
                runnable.run();
            }
        }
        if (A0I(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() != 8) {
            if (!motionEvent.isFromSource(2)) {
                motionEvent.getX();
                motionEvent.getY();
                motionEvent.getEventTime();
                motionEvent.getActionMasked();
                C58647TaK c58647TaK = (C58647TaK) this.A0a;
                if (c58647TaK.A03.A04) {
                    System.out.println((Object) "FocusRelatedWarning: Dispatching indirect touch event while the focus system is invalidated.");
                } else {
                    C56410S5e c56410S5eA00 = TSR.A00(c58647TaK.A05);
                    strA00 = AbstractC56223RyW.A00(16);
                    if (c56410S5eA00 != null) {
                        AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) c56410S5eA00).A03;
                        if (abstractC58722TbZ.A09) {
                            C58734Tbl c58734TblA02 = TVU.A02(c56410S5eA00);
                            if (c58734TblA02 != null) {
                                while (true) {
                                    if ((c58734TblA02.A0a.A03.A00 & 2097152) != 0) {
                                        while (abstractC58722TbZ != null) {
                                            if ((abstractC58722TbZ.A01 & 2097152) != 0) {
                                                C59779TxW c59779TxW = null;
                                                AbstractC58722TbZ abstractC58722TbZA00 = abstractC58722TbZ;
                                                do {
                                                    if ((abstractC58722TbZA00.A01 & 2097152) == 0 || !(abstractC58722TbZA00 instanceof AbstractC56408S5c)) {
                                                        abstractC58722TbZA00 = TVU.A00(c59779TxW);
                                                    } else {
                                                        int i = 0;
                                                        for (AbstractC58722TbZ abstractC58722TbZ2 = ((AbstractC56408S5c) abstractC58722TbZA00).A00; abstractC58722TbZ2 != null; abstractC58722TbZ2 = abstractC58722TbZ2.A02) {
                                                            if ((abstractC58722TbZ2.A01 & 2097152) != 0) {
                                                                i++;
                                                                if (i == 1) {
                                                                    abstractC58722TbZA00 = abstractC58722TbZ2;
                                                                } else {
                                                                    if (c59779TxW == null) {
                                                                        c59779TxW = new C59779TxW(new AbstractC58722TbZ[16]);
                                                                    }
                                                                    if (abstractC58722TbZA00 != null) {
                                                                        c59779TxW.A0E(abstractC58722TbZA00);
                                                                        abstractC58722TbZA00 = null;
                                                                    }
                                                                    c59779TxW.A0E(abstractC58722TbZ2);
                                                                }
                                                            }
                                                        }
                                                        if (i == 1) {
                                                        }
                                                    }
                                                } while (abstractC58722TbZA00 != null);
                                            }
                                            abstractC58722TbZ = abstractC58722TbZ.A04;
                                        }
                                    }
                                    c58734TblA02 = c58734TblA02.A0F();
                                    if (c58734TblA02 == null) {
                                        break;
                                    }
                                    TV7 tv7 = c58734TblA02.A0a;
                                    abstractC58722TbZ = tv7 != null ? tv7.A04 : null;
                                }
                            }
                        }
                    }
                }
            }
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (motionEvent.isFromSource(4194304)) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
            float f = -motionEvent.getAxisValue(26);
            float scaledVerticalScrollFactor = f * viewConfiguration.getScaledVerticalScrollFactor();
            float scaledHorizontalScrollFactor = f * viewConfiguration.getScaledHorizontalScrollFactor();
            long eventTime = motionEvent.getEventTime();
            int deviceId = motionEvent.getDeviceId();
            C201679hc c201679hc = new C201679hc();
            c201679hc.A01 = scaledVerticalScrollFactor;
            c201679hc.A00 = scaledHorizontalScrollFactor;
            c201679hc.A03 = eventTime;
            c201679hc.A02 = deviceId;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            UAS uas = this.A0a;
            L73 l73 = new L73(5, this, motionEvent);
            C58647TaK c58647TaK2 = (C58647TaK) uas;
            if (c58647TaK2.A03.A04) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated.");
            } else {
                C56410S5e c56410S5eA002 = TSR.A00(c58647TaK2.A05);
                strA00 = AbstractC56223RyW.A00(16);
                if (c56410S5eA002 != null) {
                    AbstractC58722TbZ abstractC58722TbZ3 = ((AbstractC58722TbZ) c56410S5eA002).A03;
                    if (abstractC58722TbZ3.A09) {
                        C58734Tbl c58734TblA022 = TVU.A02(c56410S5eA002);
                        if (c58734TblA022 != null) {
                            loop0: while (true) {
                                if ((c58734TblA022.A0a.A03.A00 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
                                    while (abstractC58722TbZ3 != null) {
                                        if ((abstractC58722TbZ3.A01 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
                                            ?? c59779TxW2 = 0;
                                            abstractC56408S5cA00 = abstractC58722TbZ3;
                                            while (!(abstractC56408S5cA00 instanceof UCO)) {
                                                if ((abstractC56408S5cA00.A01 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0 && (abstractC56408S5cA00 instanceof AbstractC56408S5c)) {
                                                    AbstractC58722TbZ abstractC58722TbZ4 = abstractC56408S5cA00.A00;
                                                    int i2 = 0;
                                                    abstractC56408S5cA00 = abstractC56408S5cA00;
                                                    c59779TxW2 = c59779TxW2;
                                                    while (abstractC58722TbZ4 != null) {
                                                        if ((abstractC58722TbZ4.A01 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
                                                            i2++;
                                                            c59779TxW2 = c59779TxW2;
                                                            if (i2 == 1) {
                                                                abstractC56408S5cA00 = abstractC58722TbZ4;
                                                            } else {
                                                                if (c59779TxW2 == 0) {
                                                                    c59779TxW2 = new C59779TxW(new AbstractC58722TbZ[16]);
                                                                }
                                                                if (abstractC56408S5cA00 != 0) {
                                                                    c59779TxW2.A0E(abstractC56408S5cA00);
                                                                    abstractC56408S5cA00 = 0;
                                                                }
                                                                c59779TxW2.A0E(abstractC58722TbZ4);
                                                            }
                                                        }
                                                        abstractC58722TbZ4 = abstractC58722TbZ4.A02;
                                                        abstractC56408S5cA00 = abstractC56408S5cA00;
                                                        c59779TxW2 = c59779TxW2;
                                                    }
                                                    if (i2 == 1) {
                                                    }
                                                    if (abstractC56408S5cA00 == 0) {
                                                        break;
                                                    }
                                                } else {
                                                    abstractC56408S5cA00 = TVU.A00(c59779TxW2);
                                                    if (abstractC56408S5cA00 == 0) {
                                                    }
                                                }
                                            }
                                            break loop0;
                                        }
                                        abstractC58722TbZ3 = abstractC58722TbZ3.A04;
                                    }
                                }
                                c58734TblA022 = c58734TblA022.A0F();
                                if (c58734TblA022 == null) {
                                    break;
                                }
                                TV7 tv72 = c58734TblA022.A0a;
                                abstractC58722TbZ3 = tv72 != null ? tv72.A04 : null;
                            }
                        }
                        abstractC56408S5cA00 = 0;
                        U6A u6a = (UCO) abstractC56408S5cA00;
                        if (u6a != null) {
                            AbstractC58722TbZ abstractC58722TbZ5 = (AbstractC58722TbZ) u6a;
                            AbstractC58722TbZ abstractC58722TbZ6 = abstractC58722TbZ5.A03;
                            if (abstractC58722TbZ6.A09) {
                                AbstractC58722TbZ abstractC58722TbZ7 = abstractC58722TbZ6.A04;
                                C58734Tbl c58734TblA023 = TVU.A02(u6a);
                                ArrayList arrayListA0t = null;
                                if (c58734TblA023 != null) {
                                    while (true) {
                                        if ((c58734TblA023.A0a.A03.A00 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
                                            while (abstractC58722TbZ7 != null) {
                                                if ((abstractC58722TbZ7.A01 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
                                                    AbstractC58722TbZ abstractC58722TbZA002 = abstractC58722TbZ7;
                                                    C59779TxW c59779TxW3 = null;
                                                    do {
                                                        if (abstractC58722TbZA002 instanceof UCO) {
                                                            if (arrayListA0t == null) {
                                                                arrayListA0t = AnonymousClass001.A0t();
                                                            }
                                                            arrayListA0t.add(abstractC58722TbZA002);
                                                        } else if ((abstractC58722TbZA002.A01 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0 && (abstractC58722TbZA002 instanceof AbstractC56408S5c)) {
                                                            int i3 = 0;
                                                            for (AbstractC58722TbZ abstractC58722TbZ8 = ((AbstractC56408S5c) abstractC58722TbZA002).A00; abstractC58722TbZ8 != null; abstractC58722TbZ8 = abstractC58722TbZ8.A02) {
                                                                if ((abstractC58722TbZ8.A01 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
                                                                    i3++;
                                                                    if (i3 == 1) {
                                                                        abstractC58722TbZA002 = abstractC58722TbZ8;
                                                                    } else {
                                                                        if (c59779TxW3 == null) {
                                                                            c59779TxW3 = new C59779TxW(new AbstractC58722TbZ[16]);
                                                                        }
                                                                        if (abstractC58722TbZA002 != null) {
                                                                            c59779TxW3.A0E(abstractC58722TbZA002);
                                                                            abstractC58722TbZA002 = null;
                                                                        }
                                                                        c59779TxW3.A0E(abstractC58722TbZ8);
                                                                    }
                                                                }
                                                            }
                                                            if (i3 == 1) {
                                                            }
                                                        }
                                                        abstractC58722TbZA002 = TVU.A00(c59779TxW3);
                                                    } while (abstractC58722TbZA002 != null);
                                                }
                                                abstractC58722TbZ7 = abstractC58722TbZ7.A04;
                                            }
                                        }
                                        c58734TblA023 = c58734TblA023.A0F();
                                        if (c58734TblA023 == null) {
                                            break;
                                        }
                                        TV7 tv73 = c58734TblA023.A0a;
                                        abstractC58722TbZ7 = tv73 != null ? tv73.A04 : null;
                                    }
                                    if (arrayListA0t != null && arrayListA0t.size() - 1 >= 0) {
                                        while (true) {
                                            int i4 = size - 1;
                                            arrayListA0t.get(size);
                                            if (i4 < 0) {
                                                break;
                                            }
                                            size = i4;
                                        }
                                    }
                                }
                                AbstractC58722TbZ abstractC58722TbZA003 = abstractC58722TbZ5.A03;
                                C59779TxW c59779TxW4 = null;
                                while (abstractC58722TbZA003 != null) {
                                    if (!(abstractC58722TbZA003 instanceof UCO) && (abstractC58722TbZA003.A01 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0 && (abstractC58722TbZA003 instanceof AbstractC56408S5c)) {
                                        int i5 = 0;
                                        for (AbstractC58722TbZ abstractC58722TbZ9 = ((AbstractC56408S5c) abstractC58722TbZA003).A00; abstractC58722TbZ9 != null; abstractC58722TbZ9 = abstractC58722TbZ9.A02) {
                                            if ((abstractC58722TbZ9.A01 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
                                                i5++;
                                                if (i5 == 1) {
                                                    abstractC58722TbZA003 = abstractC58722TbZ9;
                                                } else {
                                                    if (c59779TxW4 == null) {
                                                        c59779TxW4 = new C59779TxW(new AbstractC58722TbZ[16]);
                                                    }
                                                    if (abstractC58722TbZA003 != null) {
                                                        c59779TxW4.A0E(abstractC58722TbZA003);
                                                        abstractC58722TbZA003 = null;
                                                    }
                                                    c59779TxW4.A0E(abstractC58722TbZ9);
                                                }
                                            }
                                        }
                                        if (i5 == 1) {
                                        }
                                    }
                                    abstractC58722TbZA003 = TVU.A00(c59779TxW4);
                                }
                                if (AnonymousClass001.A1U(l73.invoke())) {
                                    return true;
                                }
                                AbstractC56408S5c abstractC56408S5cA002 = abstractC58722TbZ5.A03;
                                ?? c59779TxW5 = 0;
                                while (abstractC56408S5cA002 != 0) {
                                    if (abstractC56408S5cA002 instanceof UCO) {
                                        Function1 function1 = ((C9AA) ((UCO) abstractC56408S5cA002)).A00;
                                        if (function1 != null && AbstractC165627oS.A1Z(c201679hc, function1)) {
                                            return true;
                                        }
                                    } else if ((abstractC56408S5cA002.A01 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0 && (abstractC56408S5cA002 instanceof AbstractC56408S5c)) {
                                        AbstractC58722TbZ abstractC58722TbZ10 = abstractC56408S5cA002.A00;
                                        int i6 = 0;
                                        c59779TxW5 = c59779TxW5;
                                        abstractC56408S5cA002 = abstractC56408S5cA002;
                                        while (abstractC58722TbZ10 != null) {
                                            if ((abstractC58722TbZ10.A01 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
                                                i6++;
                                                c59779TxW5 = c59779TxW5;
                                                if (i6 == 1) {
                                                    abstractC56408S5cA002 = abstractC58722TbZ10;
                                                } else {
                                                    if (c59779TxW5 == 0) {
                                                        c59779TxW5 = new C59779TxW(new AbstractC58722TbZ[16]);
                                                    }
                                                    if (abstractC56408S5cA002 != 0) {
                                                        c59779TxW5.A0E(abstractC56408S5cA002);
                                                        abstractC56408S5cA002 = 0;
                                                    }
                                                    c59779TxW5.A0E(abstractC58722TbZ10);
                                                }
                                            }
                                            abstractC58722TbZ10 = abstractC58722TbZ10.A02;
                                            c59779TxW5 = c59779TxW5;
                                            abstractC56408S5cA002 = abstractC56408S5cA002;
                                        }
                                        if (i6 == 1) {
                                        }
                                    }
                                    abstractC56408S5cA002 = TVU.A00(c59779TxW5);
                                }
                                if (arrayListA0t != null) {
                                    int size2 = arrayListA0t.size();
                                    for (int i7 = 0; i7 < size2; i7++) {
                                        Function1 function12 = ((C9AA) ((UCO) arrayListA0t.get(i7))).A00;
                                        if (function12 != null && AbstractC165627oS.A1Z(c201679hc, function12)) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else if ((A00(motionEvent) & 1) != 0) {
            return true;
        }
        return false;
        AbstractC58463THh.A01(strA00);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0104 A[PHI: r2 r5
      0x0104: PHI (r2v4 int) = (r2v3 int), (r2v5 int) binds: [B:113:0x0100, B:83:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0104: PHI (r5v6 int) = (r5v4 int), (r5v0 int) binds: [B:113:0x0100, B:83:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i;
        if (this.A09) {
            Runnable runnable = this.A1J;
            removeCallbacks(runnable);
            runnable.run();
        }
        if (!A0I(motionEvent) && isAttachedToWindow()) {
            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.A0o;
            AccessibilityManager accessibilityManager = androidComposeViewAccessibilityDelegateCompat.A07;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                int iA00 = Integer.MIN_VALUE;
                if (action == 7 || action == 9) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    AndroidComposeView androidComposeView = androidComposeViewAccessibilityDelegateCompat.A0J;
                    androidComposeView.Bjv(true);
                    C59767TxJ c59767TxJ = new C59767TxJ();
                    androidComposeView.A0g.A0Y(c59767TxJ, (Float.floatToRawIntBits(y) & KeyPairVersion.UINT32MAX) | (Float.floatToRawIntBits(x) << 32), true);
                    int iA05 = AnonymousClass001.A05(c59767TxJ);
                    while (true) {
                        iA00 = Integer.MIN_VALUE;
                        if (-1 >= iA05) {
                            break;
                        }
                        Object objA01 = c59767TxJ.A02.A01(iA05);
                        C24750yX.A0K(objA01, AbstractC56223RyW.A00(186));
                        C58734Tbl c58734TblA02 = TVU.A02((AbstractC58722TbZ) objA01);
                        androidComposeView.A0L().A01.get(c58734TblA02);
                        if (c58734TblA02.A0a.A09(8)) {
                            iA00 = AndroidComposeViewAccessibilityDelegateCompat.A00(androidComposeViewAccessibilityDelegateCompat, c58734TblA02.A02);
                            C58572TUr c58572TUrA00 = AbstractC57418Smw.A00(c58734TblA02, false);
                            if (TUF.A03(c58572TUrA00)) {
                                if (!c58572TUrA00.A08().A03.A06(T9h.A0L)) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                        iA05--;
                    }
                    androidComposeViewAccessibilityDelegateCompat.A0J.A0L().dispatchGenericMotionEvent(motionEvent);
                    i = androidComposeViewAccessibilityDelegateCompat.A03;
                    if (i != iA00) {
                        androidComposeViewAccessibilityDelegateCompat.A03 = iA00;
                        AndroidComposeViewAccessibilityDelegateCompat.A0I(androidComposeViewAccessibilityDelegateCompat, null, null, iA00, 128);
                        AndroidComposeViewAccessibilityDelegateCompat.A0I(androidComposeViewAccessibilityDelegateCompat, null, null, i, 256);
                    }
                } else if (action == 10) {
                    i = androidComposeViewAccessibilityDelegateCompat.A03;
                    if (i == Integer.MIN_VALUE) {
                        androidComposeViewAccessibilityDelegateCompat.A0J.A0L().dispatchGenericMotionEvent(motionEvent);
                    }
                }
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 7) {
                if (actionMasked == 10 && A0G(motionEvent)) {
                    if (motionEvent.getToolType(0) != 3 || motionEvent.getButtonState() == 0) {
                        MotionEvent motionEvent2 = this.A03;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.A03 = MotionEvent.obtainNoHistory(motionEvent);
                        this.A09 = true;
                        postDelayed(this.A1J, 8L);
                        return false;
                    }
                }
            } else if (!A0H(motionEvent)) {
                return false;
            }
            if ((A00(motionEvent) & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return this.A0a.AOx(keyEvent, new L73(4, this, keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        MutableState mutableState = AbstractC204389mx.A00;
        C201639hW c201639hW = new C201639hW();
        c201639hW.A00 = metaState;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mutableState.D60(c201639hW);
        return this.A0a.AOx(keyEvent, AXO.A00) || super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x008a A[PHI: r4
      0x008a: PHI (r4v2 X.TxW) = (r4v1 X.TxW), (r4v1 X.TxW), (r4v4 X.TxW) binds: [B:97:0x005c, B:99:0x0060, B:114:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (isFocused()) {
            C58647TaK c58647TaK = (C58647TaK) this.A0a;
            if (c58647TaK.A03.A04) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                C56410S5e c56410S5eA00 = TSR.A00(c58647TaK.A05);
                String strA00 = AbstractC56223RyW.A00(16);
                if (c56410S5eA00 != null) {
                    AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) c56410S5eA00).A03;
                    if (!abstractC58722TbZ.A09) {
                        AbstractC58463THh.A01(strA00);
                        throw C0RU.createAndThrow();
                    }
                    C58734Tbl c58734TblA02 = TVU.A02(c56410S5eA00);
                    if (c58734TblA02 != null) {
                        while (true) {
                            if ((c58734TblA02.A0a.A03.A00 & 131072) != 0) {
                                while (abstractC58722TbZ != null) {
                                    if ((abstractC58722TbZ.A01 & 131072) != 0) {
                                        C59779TxW c59779TxW = null;
                                        AbstractC58722TbZ abstractC58722TbZA00 = abstractC58722TbZ;
                                        do {
                                            if ((abstractC58722TbZA00.A01 & 131072) == 0 || !(abstractC58722TbZA00 instanceof AbstractC56408S5c)) {
                                                abstractC58722TbZA00 = TVU.A00(c59779TxW);
                                            } else {
                                                int i = 0;
                                                for (AbstractC58722TbZ abstractC58722TbZ2 = ((AbstractC56408S5c) abstractC58722TbZA00).A00; abstractC58722TbZ2 != null; abstractC58722TbZ2 = abstractC58722TbZ2.A02) {
                                                    if ((abstractC58722TbZ2.A01 & 131072) != 0) {
                                                        i++;
                                                        if (i == 1) {
                                                            abstractC58722TbZA00 = abstractC58722TbZ2;
                                                        } else {
                                                            if (c59779TxW == null) {
                                                                c59779TxW = new C59779TxW(new AbstractC58722TbZ[16]);
                                                            }
                                                            if (abstractC58722TbZA00 != null) {
                                                                c59779TxW.A0E(abstractC58722TbZA00);
                                                                abstractC58722TbZA00 = null;
                                                            }
                                                            c59779TxW.A0E(abstractC58722TbZ2);
                                                        }
                                                    }
                                                }
                                                if (i == 1) {
                                                }
                                            }
                                        } while (abstractC58722TbZA00 != null);
                                    }
                                    abstractC58722TbZ = abstractC58722TbZ.A04;
                                }
                            }
                            c58734TblA02 = c58734TblA02.A0F();
                            if (c58734TblA02 == null) {
                                break;
                            }
                            TV7 tv7 = c58734TblA02.A0a;
                            abstractC58722TbZ = tv7 != null ? tv7.A04 : null;
                        }
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(ViewStructure viewStructure) {
        super.dispatchProvideStructure(viewStructure);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.A09) {
            Runnable runnable = this.A1J;
            removeCallbacks(runnable);
            MotionEvent motionEvent2 = this.A03;
            C24750yX.A0F(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.A09 = false;
            } else {
                runnable.run();
            }
        }
        if (!A0I(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || A0H(motionEvent))) {
            int iA00 = A00(motionEvent);
            if ((iA00 & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if ((iA00 & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final View findViewByAccessibilityIdTraversal(int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT < 29) {
            return A03(this, i);
        }
        Method declaredMethod = Class.forName("android.view.View").getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
        declaredMethod.setAccessible(true);
        Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i));
        if (objInvoke instanceof View) {
            return (View) objInvoke;
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i) {
        C56410S5e c56410S5eA00;
        if (view == null || this.A0i.A07) {
            return super.focusSearch(view, i);
        }
        Object obj = TMG.A05.get();
        C24750yX.A0F(obj);
        View viewA00 = ((TMG) obj).A00(this, view, i);
        TNO tnoA04 = (view != this || (c56410S5eA00 = TSR.A00(((C58647TaK) this.A0a).A05)) == null) ? A04(view, this) : TSR.A02(c56410S5eA00);
        TGF tgfA00 = AbstractC57388SmS.A00(i);
        int i2 = tgfA00 != null ? tgfA00.A00 : 6;
        C03G c03g = new C03G();
        if (this.A0a.AVA(tnoA04, new U3P(c03g, 26), i2) != null) {
            Object obj2 = c03g.element;
            if (obj2 != null) {
                if (viewA00 != null) {
                    if (i2 == 1 || i2 == 2) {
                        return super.focusSearch(view, i);
                    }
                    if (TVy.A09(TSR.A02((C56410S5e) obj2), A04(viewA00, this), tnoA04, i2)) {
                    }
                }
                return this;
            }
            if (viewA00 == null) {
            }
            return viewA00;
        }
        return view;
    }

    @Override // android.view.View
    public void getFocusedRect(Rect rect) {
        TNO tnoA0K = A0K();
        if (tnoA0K != null) {
            rect.left = Math.round(tnoA0K.A01);
            rect.top = Math.round(tnoA0K.A03);
            rect.right = Math.round(tnoA0K.A02);
            rect.bottom = Math.round(tnoA0K.A00);
            return;
        }
        if (C18O.A1Y(this.A0a.AVA(null, C21762AZx.A00, 6), true)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x00c4, code lost:
    
        if (r6 != r0) goto L116;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAttachedToWindow() {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        C57127Sew c57127Sew;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        int iA06 = C0DX.A06(-1959921902);
        super.onAttachedToWindow();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 30) {
            this.A0C = AbstractC201749hp.A00();
        }
        this.A1C.onViewAttachedToWindow(this);
        if (i2 > 28) {
            if (A1P == null) {
                Runnable runnable = new Runnable() { // from class: X.AOw
                    public static final String __redex_internal_original_name = "AndroidComposeView$Companion$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C56376S3v c56376S3v = AndroidComposeView.A1T;
                        synchronized (c56376S3v) {
                            int i3 = 0;
                            if (Build.VERSION.SDK_INT < 30) {
                                Object[] objArr = c56376S3v.A01;
                                int i4 = c56376S3v.A00;
                                while (i3 < i4) {
                                    AndroidComposeView androidComposeView = (AndroidComposeView) objArr[i3];
                                    boolean zBE6 = androidComposeView.BE6();
                                    androidComposeView.A0C = AbstractC201749hp.A00();
                                    if (zBE6 != androidComposeView.BE6()) {
                                        AndroidComposeView.A0B(androidComposeView.A0g, androidComposeView);
                                    }
                                    i3++;
                                }
                            } else {
                                Object[] objArr2 = c56376S3v.A01;
                                int i5 = c56376S3v.A00;
                                while (i3 < i5) {
                                    AndroidComposeView androidComposeView2 = (AndroidComposeView) objArr2[i3];
                                    AndroidComposeView.A0B(androidComposeView2.A0g, androidComposeView2);
                                    i3++;
                                }
                            }
                        }
                    }
                };
                A1P = runnable;
                StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                try {
                    if (A1O == null) {
                        A1O = Class.forName("android.os.SystemProperties");
                    }
                    Method declaredMethod = A1Q;
                    if (declaredMethod == null) {
                        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                        Class cls = A1O;
                        declaredMethod = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                        A1Q = declaredMethod;
                    }
                    if (declaredMethod != null) {
                        declaredMethod.invoke(null, runnable);
                    }
                } catch (Throwable unused) {
                }
                StrictMode.setVmPolicy(vmPolicy);
            }
            C56376S3v c56376S3v = A1T;
            synchronized (c56376S3v) {
                c56376S3v.A06(this);
            }
        }
        C206689rA c206689rA = this.A0q;
        c206689rA.A01.D60(Boolean.valueOf(hasWindowFocus()));
        c206689rA.A00 = new C56252Rz4(this, 15);
        C58734Tbl c58734Tbl = this.A0g;
        A0A(c58734Tbl);
        A0B(c58734Tbl, this);
        C58537TMi c58537TMi = this.A0j.A00;
        c58537TMi.A00 = TUt.A01(c58537TMi.A09);
        C200339e3 c200339e3 = this.A0W;
        if (c200339e3 != null) {
            c200339e3.A02.registerCallback(C9A1.A00);
        }
        LifecycleOwner lifecycleOwner2 = ViewTreeLifecycleOwner.get(this);
        InterfaceC09720Mh interfaceC09720MhA00 = AbstractC57436SnG.A00(this);
        U7V u7v = this.A0V;
        C57127Sew c57127Sew2 = (C57127Sew) u7v.getValue();
        if (c57127Sew2 == null) {
            if (lifecycleOwner2 == null) {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
                i = 300320207;
            } else if (interfaceC09720MhA00 == null) {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
                i = -1768683960;
            }
            C0DX.A0C(i, iA06);
            throw illegalStateExceptionA0P;
        }
        if (lifecycleOwner2 != null && interfaceC09720MhA00 != null) {
            LifecycleOwner lifecycleOwner3 = c57127Sew2.A00;
            if (lifecycleOwner2 != lifecycleOwner3) {
                if (lifecycleOwner3 != null) {
                }
            }
            Lifecycle lifecycle2 = lifecycleOwner3.getLifecycle();
            if (lifecycle2 != null) {
                lifecycle2.removeObserver(this);
            }
        }
        A8S a8s = this.A0d;
        int iA00 = AbstractC165627oS.A00(isInTouchMode() ? 1 : 0);
        MutableState mutableState = a8s.A00;
        C57298Skl c57298Skl = new C57298Skl();
        c57298Skl.A00 = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mutableState.D60(c57298Skl);
        c57127Sew = (C57127Sew) u7v.getValue();
        if (c57127Sew != null || (lifecycleOwner = c57127Sew.A00) == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            throw AnonymousClass001.A0P("No lifecycle owner exists");
        }
        lifecycle.addObserver(this);
        lifecycle.addObserver(this.A04);
        getViewTreeObserver().addOnGlobalLayoutListener(this.A13);
        getViewTreeObserver().addOnScrollChangedListener(this.A14);
        getViewTreeObserver().addOnTouchModeChangeListener(this.A15);
        if (i2 >= 31) {
            AbstractC58465THj.A01(this);
        }
        A8Q a8q = this.A0X;
        if (a8q != null) {
            ((C58647TaK) this.A0a).A01.A06(a8q);
            this.A0v.A01.A06(a8q);
        }
        C0DX.A0C(-1067590519, iA06);
        return;
        lifecycleOwner2.getLifecycle().addObserver(this);
        C57127Sew c57127Sew3 = new C57127Sew();
        c57127Sew3.A00 = lifecycleOwner2;
        c57127Sew3.A01 = interfaceC09720MhA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0R.D60(c57127Sew3);
        Function1 function1 = this.A08;
        if (function1 != null) {
            function1.invoke(c57127Sew3);
        }
        this.A08 = null;
        A8S a8s2 = this.A0d;
        int iA002 = AbstractC165627oS.A00(isInTouchMode() ? 1 : 0);
        MutableState mutableState2 = a8s2.A00;
        C57298Skl c57298Skl2 = new C57298Skl();
        c57298Skl2.A00 = iA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mutableState2.D60(c57298Skl2);
        c57127Sew = (C57127Sew) u7v.getValue();
        if (c57127Sew != null) {
        }
        throw AnonymousClass001.A0P("No lifecycle owner exists");
    }

    @Override // android.view.View
    public boolean onCheckIsTextEditor() {
        return false;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Context context = getContext();
        this.A0S.D60(AbstractC57427Sn6.A00(context));
        int i = Build.VERSION.SDK_INT >= 31 ? configuration.fontWeightAdjustment : 0;
        if (i != this.A0G) {
            this.A0G = i;
            this.A0T.D60(A05(context));
        }
        this.A07.invoke(configuration);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return null;
    }

    @Override // android.view.View
    public void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        TUR.A02(this.A04, consumer, jArr);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        int iA06 = C0DX.A06(-1116022190);
        super.onDetachedFromWindow();
        this.A1C.onViewDetachedFromWindow(this);
        if (this.A10) {
            View view = this.A0K;
            if (view == null) {
                C24750yX.A0O("frameRateCategoryView");
                throw C0RU.createAndThrow();
            }
            removeView(view);
        }
        int i = Build.VERSION.SDK_INT;
        if (i > 28) {
            C56376S3v c56376S3v = A1T;
            synchronized (c56376S3v) {
                c56376S3v.A07(this);
            }
        }
        C58537TMi c58537TMi = this.A0j.A00;
        U7Z u7z = c58537TMi.A00;
        if (u7z != null) {
            u7z.dispose();
        }
        c58537TMi.A01();
        this.A0q.A00 = null;
        C57127Sew c57127Sew = (C57127Sew) this.A0V.getValue();
        if (c57127Sew == null || (lifecycleOwner = c57127Sew.A00) == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            throw AnonymousClass001.A0P("No lifecycle owner exists");
        }
        lifecycle.removeObserver(this.A04);
        lifecycle.removeObserver(this);
        C200339e3 c200339e3 = this.A0W;
        if (c200339e3 != null) {
            c200339e3.A02.unregisterCallback(C9A1.A00);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.A13);
        getViewTreeObserver().removeOnScrollChangedListener(this.A14);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.A15);
        if (i >= 31) {
            AbstractC58465THj.A00(this);
        }
        A8Q a8q = this.A0X;
        if (a8q != null) {
            this.A0v.A01.A07(a8q);
            ((C58647TaK) this.A0a).A01.A07(a8q);
        }
        C0DX.A0C(-1851654044, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        int iA06 = C0DX.A06(-860137054);
        super.onFocusChanged(z, i, rect);
        if (!z && !hasFocus()) {
            AbstractC58462THf.A01(((C58647TaK) this.A0a).A05, true);
        }
        C0DX.A0C(977271201, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.A00 = 0L;
        this.A0i.A0D(this.A1L);
        this.A0M = null;
        A0E(this);
        if (this.A0L != null) {
            A0L().layout(0, 0, i3 - i, i4 - i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x0113 A[Catch: all -> 0x0133, TRY_LEAVE, TryCatch #0 {all -> 0x0133, blocks: (B:86:0x0008, B:88:0x000e, B:89:0x0013, B:91:0x0035, B:92:0x003e, B:94:0x0044, B:96:0x004a, B:98:0x0054, B:100:0x005a, B:103:0x0064, B:104:0x0068, B:105:0x0069, B:108:0x0070, B:110:0x0074, B:151:0x00fe, B:135:0x00bd, B:152:0x0102, B:154:0x0113, B:137:0x00c5, B:140:0x00cc, B:142:0x00d9, B:143:0x00de, B:145:0x00e9, B:146:0x00eb, B:147:0x00f0, B:148:0x00f3, B:150:0x00f9, B:111:0x0079, B:113:0x0083, B:115:0x008d, B:117:0x0091, B:119:0x0095, B:121:0x0099, B:122:0x009e, B:131:0x00b6, B:123:0x00a1, B:125:0x00a5, B:127:0x00a9, B:128:0x00ae, B:133:0x00bb), top: B:160:0x0008, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0054 A[Catch: all -> 0x0133, TryCatch #0 {all -> 0x0133, blocks: (B:86:0x0008, B:88:0x000e, B:89:0x0013, B:91:0x0035, B:92:0x003e, B:94:0x0044, B:96:0x004a, B:98:0x0054, B:100:0x005a, B:103:0x0064, B:104:0x0068, B:105:0x0069, B:108:0x0070, B:110:0x0074, B:151:0x00fe, B:135:0x00bd, B:152:0x0102, B:154:0x0113, B:137:0x00c5, B:140:0x00cc, B:142:0x00d9, B:143:0x00de, B:145:0x00e9, B:146:0x00eb, B:147:0x00f0, B:148:0x00f3, B:150:0x00f9, B:111:0x0079, B:113:0x0083, B:115:0x008d, B:117:0x0091, B:119:0x0095, B:121:0x0099, B:122:0x009e, B:131:0x00b6, B:123:0x00a1, B:125:0x00a5, B:127:0x00a9, B:128:0x00ae, B:133:0x00bb), top: B:160:0x0008, inners: #1, #2 }] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        String str;
        TFj tFj;
        Constraints constraints;
        Constraints constraints2;
        C0T6.A01("AndroidOwner:onMeasure", 1325845068);
        try {
            if (!isAttachedToWindow()) {
                A0A(this.A0g);
            }
            long jA02 = A02(i);
            int i3 = (int) (jA02 & KeyPairVersion.UINT32MAX);
            long jA022 = A02(i2);
            long jA00 = THp.A00((int) (jA02 >>> 32), i3, (int) (jA022 >>> 32), (int) (KeyPairVersion.UINT32MAX & jA022));
            Constraints constraints3 = this.A0M;
            if (constraints3 == null) {
                this.A0M = new Constraints(jA00);
                this.A0D = false;
            } else if (constraints3.A00 != jA00) {
                this.A0D = true;
            }
            TVt tVt = this.A0i;
            Constraints constraints4 = tVt.A05;
            if (constraints4 != null && constraints4.A00 == jA00) {
                tFj = tVt.A02;
                if (!TFj.A00(tFj)) {
                }
                C58452TGr c58452TGr = this.A0g.A0Y;
                C56445S6u c56445S6u = c58452TGr.A06;
                setMeasuredDimension(((TUX) c56445S6u).A01, ((TUX) c56445S6u).A00);
                if (this.A0L != null) {
                }
                C0T6.A00(134025815);
                return;
            }
            if (!tVt.A07) {
                tVt.A05 = new Constraints(jA00);
                C58734Tbl c58734Tbl = tVt.A03;
                C58734Tbl c58734Tbl2 = c58734Tbl.A0D;
                if (c58734Tbl2 != null) {
                    c58734Tbl.A0Y.A0G = true;
                }
                c58734Tbl.A0Y.A06.A0Q = true;
                tVt.A02.A01(c58734Tbl, c58734Tbl2 != null ? C0RG.A00 : C0RG.A0C);
                tFj = tVt.A02;
                if (!TFj.A00(tFj)) {
                    C58734Tbl c58734Tbl3 = tVt.A03;
                    if (c58734Tbl3.A0F == null) {
                        str = "performMeasureAndLayout called with unattached root";
                    } else if (!c58734Tbl3.A0Y.A06.A0L) {
                        str = "performMeasureAndLayout called with unplaced root";
                    } else if (tVt.A07) {
                        str = "performMeasureAndLayout called during measure layout";
                    } else if (tVt.A05 != null) {
                        tVt.A07 = true;
                        tVt.A06 = false;
                        try {
                            if (!tFj.A00.A00.isEmpty() && !tFj.A01.A00.isEmpty()) {
                                if (c58734Tbl3.A0D == null) {
                                    TVt.A01(c58734Tbl3, tVt);
                                } else if (!c58734Tbl3.A0O) {
                                    if (c58734Tbl3 == tVt.A03) {
                                        constraints2 = tVt.A05;
                                        C24750yX.A0F(constraints2);
                                    } else {
                                        constraints2 = null;
                                    }
                                    TVt.A07(c58734Tbl3, constraints2);
                                }
                            }
                            if (!c58734Tbl3.A0O) {
                                if (c58734Tbl3 == tVt.A03) {
                                    constraints = tVt.A05;
                                    C24750yX.A0F(constraints);
                                } else {
                                    constraints = null;
                                }
                                TVt.A08(c58734Tbl3, constraints);
                            }
                            tVt.A07 = false;
                            tVt.A06 = false;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                tVt.A07 = false;
                                tVt.A06 = false;
                                throw th2;
                            }
                        }
                    }
                }
                C58452TGr c58452TGr2 = this.A0g.A0Y;
                C56445S6u c56445S6u2 = c58452TGr2.A06;
                setMeasuredDimension(((TUX) c56445S6u2).A01, ((TUX) c56445S6u2).A00);
                if (this.A0L != null) {
                    A0L().measure(View.MeasureSpec.makeMeasureSpec(((TUX) c58452TGr2.A06).A01, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(((TUX) c58452TGr2.A06).A00, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                }
                C0T6.A00(134025815);
                return;
            }
            str = "updateRootConstraints called while measuring";
            throw AnonymousClass001.A0L(str);
        } catch (Throwable th3) {
            C0T6.A00(-1463227767);
            throw th3;
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00a2  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        if (viewStructure != null) {
            A8Q a8q = this.A0X;
            if (a8q != null) {
                C58734Tbl c58734Tbl = a8q.A05.A02;
                AutofillId autofillId = a8q.A02;
                String str = a8q.A07;
                C58571TUp c58571TUp = a8q.A06;
                A08(viewStructure, autofillId, c58734Tbl, c58571TUp, str);
                C56376S3v c56376S3v = new C56376S3v(2);
                c56376S3v.A06(c58734Tbl);
                c56376S3v.A06(viewStructure);
                while (true) {
                    int i2 = c56376S3v.A00;
                    if (i2 == 0) {
                        break;
                    }
                    Object objA03 = c56376S3v.A03(i2 - 1);
                    C24750yX.A0K(objA03, "null cannot be cast to non-null type android.view.ViewStructure");
                    ViewStructure viewStructure2 = (ViewStructure) objA03;
                    Object objA032 = c56376S3v.A03(c56376S3v.A00 - 1);
                    C24750yX.A0K(objA032, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsInfo");
                    List listA07 = ((C58734Tbl) ((InterfaceC21921Acf) objA032)).A0E().A07();
                    int size = listA07.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        InterfaceC21921Acf interfaceC21921Acf = (InterfaceC21921Acf) listA07.get(i3);
                        if (!((C58734Tbl) interfaceC21921Acf).A0O && ((C58734Tbl) interfaceC21921Acf).A0F != null && ((C58734Tbl) interfaceC21921Acf).A0Y.A06.A0L) {
                            C59567Tsa c59567TsaBCx = interfaceC21921Acf.BCx();
                            if (c59567TsaBCx != null) {
                                C42121sv c42121sv = c59567TsaBCx.A03;
                                if (c42121sv.A05(AbstractC58316T9g.A09) || c42121sv.A05(T9h.A04) || c42121sv.A05(T9h.A02)) {
                                    ViewStructure viewStructureNewChild = viewStructure2.newChild(viewStructure2.addChildCount(1));
                                    A08(viewStructureNewChild, autofillId, interfaceC21921Acf, c58571TUp, str);
                                    c56376S3v.A06(interfaceC21921Acf);
                                    c56376S3v.A06(viewStructureNewChild);
                                } else {
                                    c56376S3v.A06(interfaceC21921Acf);
                                    c56376S3v.A06(viewStructure2);
                                }
                            }
                        }
                    }
                }
            }
            C200339e3 c200339e3 = this.A0W;
            if (c200339e3 != null) {
                Map map = c200339e3.A03.A00;
                if (map.isEmpty()) {
                    return;
                }
                int iAddChildCount = viewStructure.addChildCount(map.size());
                Iterator itA12 = AnonymousClass001.A12(map);
                if (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    int iA01 = AnonymousClass001.A01(entryA13.getKey());
                    entryA13.getValue();
                    ViewStructure viewStructureNewChild2 = viewStructure.newChild(iAddChildCount);
                    viewStructureNewChild2.setAutofillId(c200339e3.A01, iA01);
                    viewStructureNewChild2.setId(iA01, c200339e3.A00.getContext().getPackageName(), null, null);
                    InterfaceC22264Aik interfaceC22264Aik = A08.A00;
                    C24750yX.A0K(interfaceC22264Aik, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidContentDataType");
                    viewStructureNewChild2.setAutofillType(((A8P) interfaceC22264Aik).A00);
                    throw AnonymousClass001.A0R("getAutofillTypes");
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        motionEvent.getToolType(i);
        if (!motionEvent.isFromSource(8194)) {
            motionEvent.isFromSource(16386);
        }
        return super.onResolvePointerIcon(motionEvent, i);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        if (Build.VERSION.SDK_INT < 30) {
            this.A0C = AbstractC201749hp.A00();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        if (this.A0P) {
            this.A0U.D60((i == 0 || i != 1) ? EnumC56738STv.A02 : EnumC56738STv.A03);
        }
    }

    @Override // android.view.View
    public void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        C58733Tbk c58733Tbk;
        if (Build.VERSION.SDK_INT < 31 || (c58733Tbk = this.A1F) == null) {
            return;
        }
        c58733Tbk.A01(this, this.A0v, consumer, this.A06);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
    }

    @Override // android.view.View
    public void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        TUR.A00.A03(longSparseArray, this.A04);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        boolean zA00;
        int iA06 = C0DX.A06(-1134802228);
        this.A0q.A01.D60(Boolean.valueOf(z));
        this.A0O = true;
        super.onWindowFocusChanged(z);
        if (z && Build.VERSION.SDK_INT < 30 && BE6() != (zA00 = AbstractC201749hp.A00())) {
            this.A0C = zA00;
            A0B(this.A0g, this);
        }
        C0DX.A0C(-192035441, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        if (isFocused()) {
            return true;
        }
        UAS uas = this.A0a;
        int iOrdinal = ((C58647TaK) uas).A05.A0G().ordinal();
        if (iOrdinal == 2 || iOrdinal == 0 || iOrdinal == 1) {
            return super.requestFocus(i, rect);
        }
        if (iOrdinal != 3) {
            throw C18N.A16();
        }
        TGF tgfA00 = AbstractC57388SmS.A00(i);
        int i2 = tgfA00 != null ? tgfA00.A00 : 7;
        return C24750yX.areEqual(uas.AVA(rect != null ? AbstractC57397Smb.A00(rect) : null, new C22397Akx(i2, 0), i2), true);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i;
        layoutParamsGenerateDefaultLayoutParams.height = i2;
        addView(view, -1, layoutParamsGenerateDefaultLayoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        C24750yX.A0F(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addView(view, -1, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }
}
