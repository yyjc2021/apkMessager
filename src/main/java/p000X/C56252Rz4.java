package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import androidx.compose.p002ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.p002ui.input.nestedscroll.NestedScrollNode;
import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.compose.runtime.MutableState;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.Worker;
import androidx.work.impl.WorkDatabase;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Rz4 */
/* loaded from: classes11.dex */
public final class C56252Rz4 extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f3270$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C56252Rz4(Object obj, int i) {
        super(0);
        this.f3270$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0014  */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.TcA] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00() {
        C56440S6p c56440S6p;
        C56445S6u c56445S6u = (C56445S6u) this.A00;
        C58734Tbl c58734Tbl = c56445S6u.A0C.A04;
        S7C s7c = c58734Tbl.A0a.A09;
        S7C s7c2 = s7c.A08;
        if (s7c2 != null) {
            ?? r1 = ((AbstractC56446S6v) s7c2).A08;
            c56440S6p = r1;
            if (r1 == 0) {
                UCE uceA00 = TIq.A00(c58734Tbl);
                C56440S6p c56440S6p2 = new C56440S6p();
                c56440S6p2.A00 = uceA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c56440S6p = c56440S6p2;
            }
        }
        Function1 function1 = c56445S6u.A0J;
        GraphicsLayer graphicsLayer = c56445S6u.A0A;
        long j = c56445S6u.A07;
        if (graphicsLayer != null) {
            s7c.A0W(graphicsLayer, c56445S6u.A01, C58542TMw.A01(c56440S6p, s7c, j));
        } else if (function1 == null) {
            c56440S6p.A07(s7c, c56445S6u.A01, j);
        } else {
            s7c.A0X(function1, c56445S6u.A01, C58542TMw.A01(c56440S6p, s7c, j));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0091  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
        Activity activity;
        int iA0A;
        int iA0A2;
        Runnable tt2;
        Object obj;
        InterfaceC50497OVo interfaceC50497OVo;
        Object s8j;
        Aw1 aw1;
        int actionMasked;
        InterfaceC60164UBu interfaceC60164UBu;
        switch (this.f3270$t) {
            case 0:
                ((C56410S5e) this.A00).A0F();
                return C0Es.A00;
            case 1:
                return ((NestedScrollDispatcher) this.A00).A03;
            case 2:
                return NestedScrollNode.A00((NestedScrollNode) this.A00);
            case 3:
                C57182SiC c57182SiC = (C57182SiC) this.A00;
                if (!MutableState.A02(c57182SiC.A00) && (interfaceC60164UBu = c57182SiC.A01) != null) {
                    interfaceC60164UBu.deactivate();
                }
                return C0Es.A00;
            case 4:
                C58602TZa c58602TZa = ((TLB) this.A00).A00;
                if (c58602TZa == null) {
                    throw AnonymousClass001.A0L(AbstractC36434HSp.A00(87));
                }
                C58734Tbl c58734Tbl = c58602TZa.A0E;
                if (c58602TZa.A03 != C59779TxW.A00(c58734Tbl.A0Z.A00)) {
                    C42121sv c42121sv = c58602TZa.A05;
                    Object[] objArr = c42121sv.A04;
                    long[] jArr = c42121sv.A02;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        while (true) {
                            long j = jArr[i];
                            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                                for (int i2 = 0; i2 < iA06; i2++) {
                                    if ((255 & j) < 128) {
                                        ((C57182SiC) AbstractC56224RyX.A0g(objArr, i, i2)).A05 = true;
                                    }
                                    j >>= 8;
                                }
                                if (iA06 == 8) {
                                    if (i != length) {
                                        i++;
                                    }
                                }
                            }
                        }
                    }
                    if (c58734Tbl.A0D != null) {
                        if (!c58734Tbl.A0Y.A0G) {
                            C58734Tbl.A0B(c58734Tbl, false, true, true);
                        }
                    } else if (!c58734Tbl.A0Y.A06.A0Q) {
                        C58734Tbl.A0C(c58734Tbl, false, true, true);
                    }
                }
                return C0Es.A00;
            case 5:
                TDT tdt = (TDT) this.A00;
                tdt.A05 = false;
                HashSet hashSetA0x = AnonymousClass001.A0x();
                C59779TxW c59779TxW = tdt.A02;
                Object[] objArr2 = c59779TxW.A01;
                int i3 = c59779TxW.A00;
                for (int i4 = 0; i4 < i3; i4++) {
                    C58734Tbl c58734Tbl2 = (C58734Tbl) objArr2[i4];
                    C57099Sdq c57099Sdq = (C57099Sdq) tdt.A03.A01[i4];
                    if (c58734Tbl2.A0a.A03.A09) {
                        TDT.A00(c58734Tbl2.A0a.A03, c57099Sdq, hashSetA0x);
                    }
                }
                c59779TxW.A08();
                tdt.A03.A08();
                C59779TxW c59779TxW2 = tdt.A00;
                Object[] objArr3 = c59779TxW2.A01;
                int i5 = c59779TxW2.A00;
                for (int i6 = 0; i6 < i5; i6++) {
                    AbstractC58722TbZ abstractC58722TbZ = (AbstractC58722TbZ) objArr3[i6];
                    C57099Sdq c57099Sdq2 = (C57099Sdq) tdt.A01.A01[i6];
                    if (abstractC58722TbZ.A09) {
                        TDT.A00(abstractC58722TbZ, c57099Sdq2, hashSetA0x);
                    }
                }
                c59779TxW2.A08();
                tdt.A01.A08();
                Iterator it = hashSetA0x.iterator();
                while (it.hasNext()) {
                    ((S61) it.next()).A0F();
                }
                return C0Es.A00;
            case 6:
                ((S61) this.A00).A0F();
                return C0Es.A00;
            case 7:
                S61 s61 = (S61) this.A00;
                UCB ucb = s61.A00;
                C24750yX.A0K(ucb, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
                ((UC9) ucb).CFg(s61);
                return C0Es.A00;
            case 8:
                C58452TGr c58452TGr = ((C58734Tbl) this.A00).A0Y;
                c58452TGr.A06.A0K = true;
                C56444S6t c56444S6t = c58452TGr.A05;
                if (c56444S6t != null) {
                    c56444S6t.A0C = true;
                }
                return C0Es.A00;
            case 9:
                C56445S6u c56445S6u = (C56445S6u) this.A00;
                C58452TGr c58452TGr2 = c56445S6u.A0C;
                c58452TGr2.A03 = 0;
                C59779TxW c59779TxWA0E = c58452TGr2.A04.A0E();
                Object[] objArr4 = c59779TxWA0E.A01;
                int i7 = c59779TxWA0E.A00;
                for (int i8 = 0; i8 < i7; i8++) {
                    C56445S6u c56445S6u2 = ((C58734Tbl) objArr4[i8]).A0Y.A06;
                    c56445S6u2.A04 = c56445S6u2.A03;
                    c56445S6u2.A03 = Integer.MAX_VALUE;
                    c56445S6u2.A0M = false;
                    if (c56445S6u2.A0D == C0RG.A01) {
                        c56445S6u2.A0D = C0RG.A0C;
                    }
                }
                c56445S6u.AVF(U2P.A00);
                c56445S6u.AtB().A0b().ChG();
                C58734Tbl c58734Tbl3 = c56445S6u.A0C.A04;
                C59779TxW c59779TxWA0E2 = c58734Tbl3.A0E();
                Object[] objArr5 = c59779TxWA0E2.A01;
                int i9 = c59779TxWA0E2.A00;
                for (int i10 = 0; i10 < i9; i10++) {
                    C58734Tbl c58734Tbl4 = (C58734Tbl) objArr5[i10];
                    C56445S6u c56445S6u3 = c58734Tbl4.A0Y.A06;
                    if (c56445S6u3.A04 != c56445S6u3.A03) {
                        c58734Tbl3.A0P();
                        c58734Tbl3.A0J();
                        C58452TGr c58452TGr3 = c58734Tbl4.A0Y;
                        if (c58452TGr3.A06.A03 == Integer.MAX_VALUE) {
                            if (c58452TGr3.A0B) {
                                C56444S6t c56444S6t2 = c58452TGr3.A05;
                                C24750yX.A0F(c56444S6t2);
                                c56444S6t2.A0a(false);
                            }
                            C56445S6u.A04(c58452TGr3.A06);
                        }
                    }
                }
                c56445S6u.AVF(U2Q.A00);
                return C0Es.A00;
            case 10:
                C56445S6u c56445S6u4 = (C56445S6u) this.A00;
                TUX.A0Q(c56445S6u4).Bju(c56445S6u4.A06);
                return C0Es.A00;
            case 11:
                A00();
                return C0Es.A00;
            case 12:
                S7C s7c = (S7C) this.A00;
                float[] fArr = S7C.A0S;
                UB7 ub7 = s7c.A03;
                C24750yX.A0F(ub7);
                S7C.A0I(ub7, s7c.A04, s7c);
                return C0Es.A00;
            case 13:
                S7C s7c2 = ((S7C) this.A00).A08;
                if (s7c2 != null) {
                    s7c2.A0l();
                }
                return C0Es.A00;
            case 14:
                Function1 function1 = (Function1) this.A00;
                C58654TaR c58654TaR = S7C.A0M;
                function1.invoke(c58654TaR);
                c58654TaR.A0B = c58654TaR.A0C.ALI(c58654TaR.A0D, c58654TaR.A0E, c58654TaR.A08);
                return C0Es.A00;
            case 15:
                Context context = ((View) this.A00).getContext();
                Context baseContext = context;
                while (true) {
                    if (baseContext instanceof Activity) {
                        activity = (Activity) baseContext;
                    } else if (baseContext instanceof ContextWrapper) {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    } else {
                        activity = null;
                    }
                }
                if (activity != null) {
                    Rect rectAMV = C70543Lm.A00().AMV(activity);
                    iA0A = rectAMV.width();
                    iA0A2 = rectAMV.height();
                } else {
                    Configuration configurationA0A = AbstractC165617oR.A0A(context);
                    float fA05 = AbstractC36438HSt.A05(context);
                    iA0A = AbstractC36435HSq.A0A(configurationA0A.screenWidthDp, fA05);
                    iA0A2 = AbstractC36435HSq.A0A(configurationA0A.screenHeightDp, fA05);
                }
                return new TGM((KeyPairVersion.UINT32MAX & iA0A2) | (iA0A << 32));
            case 16:
                AndroidComposeView androidComposeView = (AndroidComposeView) this.A00;
                MotionEvent motionEvent = androidComposeView.A03;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    androidComposeView.A01 = SystemClock.uptimeMillis();
                    tt2 = androidComposeView.A0n;
                    aw1 = androidComposeView;
                    aw1.post(tt2);
                }
                return C0Es.A00;
            case 17:
                return ((AndroidComposeView) this.A00).A0R.getValue();
            case 18:
                return C0Es.A00;
            case 19:
                obj = ((C03G) this.A00).element;
                ((Function0) obj).invoke();
                return C0Es.A00;
            case 20:
                C58571TUp c58571TUp = (C58571TUp) this.A00;
                c58571TUp.A00 = null;
                C0T6.A01("OnPositionedDispatch", 1895160784);
                try {
                    c58571TUp.A04();
                    C0T6.A00(495299182);
                    return C0Es.A00;
                } catch (Throwable th) {
                    C0T6.A00(-218961951);
                    throw th;
                }
            case 21:
                Object systemService = ((A8X) this.A00).A00.getContext().getSystemService(AnonymousClass000.A00(133));
                C24750yX.A0K(systemService, AbstractC22351AkC.A00(3));
                return systemService;
            case 22:
                return new BaseInputConnection(((A8Y) this.A00).A00, false);
            case 23:
                interfaceC50497OVo = (InterfaceC50497OVo) this.A00;
                s8j = new S8I("androidx.credentials.TYPE_CLEAR_CREDENTIAL_UNSUPPORTED_EXCEPTION", "Your device doesn't support credential manager");
                interfaceC50497OVo.C3M(s8j);
                return C0Es.A00;
            case 24:
                interfaceC50497OVo = (InterfaceC50497OVo) this.A00;
                s8j = new S8J("androidx.credentials.TYPE_CREATE_CREDENTIAL_UNSUPPORTED_EXCEPTION", "Your device doesn't support credential manager");
                interfaceC50497OVo.C3M(s8j);
                return C0Es.A00;
            case 25:
            case 26:
            case 27:
            default:
                interfaceC50497OVo = (InterfaceC50497OVo) this.A00;
                s8j = new LKi(AbstractC44809L6o.A00(324), "Your device doesn't support credential manager");
                interfaceC50497OVo.C3M(s8j);
                return C0Es.A00;
            case 28:
                ((Worker) this.A00).getForegroundInfo();
                throw C0RU.createAndThrow();
            case 29:
                return ((Worker) this.A00).doWork();
            case 30:
                obj = this.A00;
                ((Function0) obj).invoke();
                return C0Es.A00;
            case 31:
                return new MMO[((InterfaceC17500kW[]) this.A00).length];
            case 32:
                final C101914pP c101914pP = (C101914pP) this.A00;
                final WorkDatabase workDatabase = c101914pP.A04;
                C24750yX.A0C(workDatabase);
                workDatabase.A0D(new Runnable() { // from class: X.O9t
                    public static final String __redex_internal_original_name = "CancelWorkRunnable$forAll$1$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        WorkDatabase workDatabase2 = workDatabase;
                        C101914pP c101914pP2 = c101914pP;
                        Iterator itA10 = AbstractC22353AkE.A10(DBUtil__DBUtil_androidKt.A02(((C102894rF) workDatabase2.A0M()).A02, new C50236OHw(2), true, false));
                        while (itA10.hasNext()) {
                            AbstractC118475hm.A01(c101914pP2, AnonymousClass001.A0h(itA10));
                        }
                        workDatabase2.A0I().BUI(new C103704t5(AbstractC93724aA.A00(1274), Long.valueOf(System.currentTimeMillis())));
                    }
                });
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ((LBU) this.A00).A00.A00();
                return C0Es.A00;
            case 34:
                return new C39095IgS((IQP) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                IQP iqp = (IQP) this.A00;
                return C58347TAy.A00(iqp.A02, iqp.A03, iqp.A06, iqp.A05);
            case 36:
                return Boolean.valueOf(!((IQP) this.A00).A08);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                JU7 ju7 = ((C58347TAy) this.A00).A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = ju7.A03;
                c1ye.A05(AbstractC22351AkC.A00(166), "getPlayerOrigin");
                PlayerOrigin playerOrigin = null;
                try {
                    if (JU7.A00(ju7)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04(AbstractC22351AkC.A00(69), "getPlayerOrigin");
                        try {
                            try {
                                PlayerOrigin playerOrigin2 = new PlayerOrigin("messenger_chat_entity", (String) null);
                                C18P.A18(c1ye);
                                c1ye.A00();
                                playerOrigin = playerOrigin2;
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th2) {
                            C18P.A18(c1ye);
                            throw th2;
                        }
                    }
                    return playerOrigin == null ? new PlayerOrigin(EnumC131616Hn.A0B, "bloks_xma_inline_video") : playerOrigin;
                } finally {
                    c1ye.A00();
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((AbstractC36482HUz) this.A00).A0L();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C59143Tj7 c59143Tj7 = (C59143Tj7) this.A00;
                return new GestureDetector(c59143Tj7.A0D, (AbstractC1932299r) c59143Tj7.A0T.getValue());
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new C56489SAd(this.A00, 0);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                LDX.A03((LDX) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ((LDV) this.A00).A00().A03();
                return C0Es.A00;
            case 44:
                return ((Fragment) this.A00).requireContext();
            case 45:
                FragmentActivity activity2 = ((Fragment) this.A00).getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
                return C0Es.A00;
            case 46:
                return ((C36536HXp) this.A00).A00.A00();
            case 47:
                C36949Hfz c36949Hfz = (C36949Hfz) this.A00;
                HTZ htz = c36949Hfz.A01;
                C24750yX.A0G(htz, 0);
                HTZ htzB0l = htz.B0l(71);
                if (htzB0l != null) {
                    return Integer.valueOf(AbstractC36660Hb9.A00(c36949Hfz.A00, htzB0l, 0));
                }
                return null;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C37016HhB c37016HhB = (C37016HhB) this.A00;
                Aw1 aw12 = c37016HhB.A01;
                tt2 = new Tt2(c37016HhB);
                aw1 = aw12;
                aw1.post(tt2);
                return C0Es.A00;
            case 49:
                CX8 cx8 = (CX8) this.A00;
                return new D4X(cx8, cx8.A02);
        }
    }
}
