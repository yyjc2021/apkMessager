package p000X;

import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.snapshots.Snapshot;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Collection;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.TyN */
/* loaded from: classes11.dex */
public final class C59831TyN implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3444$t;
    public final Object A00;

    public C59831TyN(Function1 function1, int i) {
        this.f3444$t = i;
        switch (i) {
            case 0:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                this.A00 = function1;
                break;
            default:
                this.A00 = function1;
                break;
        }
    }

    public static C59831TyN A00(Object obj, int i) {
        return new C59831TyN(obj, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:401:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0575  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        InterfaceC60090U7k interfaceC60090U7k;
        List list;
        TNS tns;
        UAR uar;
        InterfaceC60178UCi interfaceC60178UCi;
        S66 s66;
        boolean zADP;
        S66 s662;
        long j;
        TNO tnoA02;
        int iA04;
        Object obj2;
        switch (this.f3444$t) {
            case 0:
                return ((Function1) this.A00).invoke(Long.valueOf(AnonymousClass001.A07(obj) / 1));
            case 1:
            case 14:
                return C0Es.A00;
            case 2:
                S43 s43 = (S43) this.A00;
                Function0 function0 = s43.A02;
                if (function0 != null) {
                    function0.invoke();
                }
                if (s43.A03) {
                    ((InterfaceC60087U7h) AbstractC57405Smj.A00(TRj.A03, s43)).Ch4();
                }
                return C0Es.A00;
            case 3:
                S77 s77 = (S77) this.A00;
                if (s77.A09) {
                    s77.A07.invoke();
                }
                return C0Es.A00;
            case 4:
                C58593TYq c58593TYq = (C58593TYq) this.A00;
                float fA00 = C18N.A00(obj);
                InterfaceC60167UBx interfaceC60167UBx = c58593TYq.A03;
                float fAtu = interfaceC60167UBx.Atu() + fA00 + c58593TYq.A00;
                float fA01 = AbstractC066207a.A01(fAtu, 0.0f, c58593TYq.A01.Atu());
                boolean zA1O = AnonymousClass001.A1O((fAtu > fA01 ? 1 : (fAtu == fA01 ? 0 : -1)));
                float fAtu2 = fA01 - interfaceC60167UBx.Atu();
                int iRound = Math.round(fAtu2);
                interfaceC60167UBx.D0D(interfaceC60167UBx.Atu() + iRound);
                c58593TYq.A00 = fAtu2 - iRound;
                if (!zA1O) {
                    fA00 = fAtu2;
                }
                return Float.valueOf(fA00);
            case 5:
                return ((DragGestureNode) this.A00).A04.invoke(obj);
            case 6:
                C56417S5l c56417S5l = ((S4A) this.A00).A01;
                c56417S5l.A05 = (InterfaceC60153UAx) obj;
                if (c56417S5l.A06 && (tnoA02 = C56417S5l.A02(c56417S5l)) != null && !C56417S5l.A04(c56417S5l, tnoA02, c56417S5l.A00)) {
                    c56417S5l.A09 = true;
                    C56417S5l.A03(c56417S5l);
                }
                c56417S5l.A06 = false;
                return C0Es.A00;
            case 7:
                ScrollingLogic scrollingLogic = (ScrollingLogic) this.A00;
                return new C58570TUn(ScrollingLogic.A00(scrollingLogic.A05, scrollingLogic, scrollingLogic.A00, ((C58570TUn) obj).A00));
            case 8:
            case 9:
            case 11:
            case 12:
            default:
                AbstractC58758TcA.A01((AbstractC58758TcA) obj, (TUX) this.A00, 0, 0);
                return C0Es.A00;
            case 10:
                TUX tux = (TUX) this.A00;
                AbstractC58758TcA abstractC58758TcA = (AbstractC58758TcA) obj;
                long j2 = 0;
                if (abstractC58758TcA.A05() != EnumC56738STv.A02 && (iA04 = abstractC58758TcA.A04()) != 0) {
                    j2 = ((iA04 - tux.A01) - ((int) (0 >> 32))) << 32;
                }
                tux.A0X(null, 0.0f, C58542TMw.A01(abstractC58758TcA, tux, j2));
                return C0Es.A00;
            case 13:
                LazyListState lazyListState = (LazyListState) this.A00;
                float fA002 = C18N.A00(obj);
                U9A u9a = LazyListState.A0O;
                float f = -fA002;
                if ((f >= 0.0f || MutableState.A02(lazyListState.A0H)) && (f <= 0.0f || MutableState.A02(lazyListState.A0G))) {
                    float f2 = lazyListState.A00;
                    if (Math.abs(f2) > 0.5f) {
                        throw AnonymousClass001.A0P("entered drag with non-zero pending scroll");
                    }
                    lazyListState.A03 = true;
                    float f3 = f2 + f;
                    lazyListState.A00 = f3;
                    if (Math.abs(f3) > 0.5f) {
                        int iRound2 = Math.round(f3);
                        MutableState mutableState = lazyListState.A0I;
                        C58709TbL c58709TbLA00 = ((C58709TbL) mutableState.getValue()).A00(iRound2, !lazyListState.A04);
                        if (c58709TbLA00 == null) {
                            interfaceC60090U7k = lazyListState.A02;
                            if (interfaceC60090U7k != null) {
                                interfaceC60090U7k.AVO();
                            }
                            LazyListState.A00((InterfaceC60054U5o) mutableState.getValue(), lazyListState, f3 - lazyListState.A00);
                        } else {
                            C58709TbL c58709TbL = lazyListState.A01;
                            if (c58709TbL != null) {
                                C58709TbL c58709TbLA002 = c58709TbL.A00(iRound2, true);
                                if (c58709TbLA002 != null) {
                                    lazyListState.A01 = c58709TbLA002;
                                }
                                interfaceC60090U7k = lazyListState.A02;
                                if (interfaceC60090U7k != null) {
                                }
                                LazyListState.A00((InterfaceC60054U5o) mutableState.getValue(), lazyListState, f3 - lazyListState.A00);
                            }
                            LazyListState.A01(c58709TbLA00, lazyListState, lazyListState.A04, true);
                            lazyListState.A0K.D60(C0Es.A00);
                            LazyListState.A00(c58709TbLA00, lazyListState, f3 - lazyListState.A00);
                        }
                    }
                    float f4 = lazyListState.A00;
                    if (Math.abs(f4) > 0.5f) {
                        f -= f4;
                        lazyListState.A00 = 0.0f;
                    }
                } else {
                    f = 0.0f;
                }
                return Float.valueOf(-f);
            case 15:
            case 25:
            case 32:
                ((AbstractC58758TcA) obj).A06((TUX) this.A00, 0.0f, 0, 0);
                return C0Es.A00;
            case 16:
                return new C58606TZe(this.A00, 0);
            case 17:
                return new C58606TZe(this.A00, 2);
            case 18:
                UA5 ua5 = (UA5) ((S6G) this.A00).A02.invoke();
                int i = ((TZF) ua5).A01.A00.A00;
                int i2 = 0;
                while (true) {
                    if (i2 >= i) {
                        i2 = -1;
                    } else if (!C24750yX.areEqual(ua5.Av0(i2), obj)) {
                        i2++;
                    }
                }
                return Integer.valueOf(i2);
            case 19:
                S6G s6g = (S6G) this.A00;
                int iA01 = AnonymousClass001.A01(obj);
                UA5 ua52 = (UA5) s6g.A02.invoke();
                if (iA01 < 0 || iA01 >= ((TZF) ua52).A01.A00.A00) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A0g("Can't scroll to index ", ", it is out of bounds [0, ", ')', iA01, ((TZF) ua52).A01.A00.A00));
                }
                AbstractC42681u7.A02(null, null, new C22587Ao6(s6g, null, iA01, 0), s6g.A07(), 3);
                return AnonymousClass001.A0K();
            case 20:
                uar = (UAR) this.A00;
                zADP = uar == null ? uar.ADP(obj) : true;
                return Boolean.valueOf(zADP);
            case 21:
                C03G c03g = (C03G) this.A00;
                InterfaceC60171UCb interfaceC60171UCb = (InterfaceC60171UCb) obj;
                C24750yX.A0K(interfaceC60171UCb, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
                TDQ tdq = ((TraversablePrefetchStateNode) interfaceC60171UCb).A00;
                List listA1E = (List) c03g.element;
                if (listA1E != null) {
                    listA1E.add(tdq);
                } else {
                    listA1E = AbstractC16250gj.A1E(tdq);
                }
                c03g.element = listA1E;
                return SUC.A04;
            case 22:
                List list2 = (List) this.A00;
                AbstractC58758TcA abstractC58758TcA2 = (AbstractC58758TcA) obj;
                int size = list2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    AbstractC58758TcA.A01(abstractC58758TcA2, (TUX) list2.get(i3), 0, 0);
                }
                return C0Es.A00;
            case 23:
                MutableState mutableState2 = (MutableState) this.A00;
                if (mutableState2 != null) {
                    mutableState2.D60(obj);
                }
                return C0Es.A00;
            case 24:
                C57313SlC c57313SlC = (C57313SlC) obj;
                ((MutableState) this.A00).D60(c57313SlC.A03 ? c57313SlC.A02 : c57313SlC.A01);
                return C0Es.A00;
            case 26:
                S66 s663 = (S66) this.A00;
                list = (List) obj;
                TNS tns2 = S66.A00(s663).A0A;
                if (tns2 != null) {
                    C59557TsM c59557TsM = tns2.A04.A03;
                    TNE tne = s663.A06;
                    U7d u7d = s663.A04;
                    long jBUp = u7d != null ? u7d.BUp() : TVs.A05;
                    TNE tne2 = TNE.A03;
                    long j3 = C58567TSv.A01;
                    long j4 = TVs.A05;
                    C58741Tbs c58741Tbs = tne.A02;
                    C58741Tbs c58741TbsA01 = TRg.A01(c58741Tbs, jBUp, j3, j3, j4);
                    C58740Tbr c58740Tbr = tne.A00;
                    C58740Tbr c58740TbrA00 = AbstractC58554TNy.A00(c58740Tbr, Integer.MIN_VALUE, j3);
                    if (c58741Tbs != c58741TbsA01 || c58740Tbr != c58740TbrA00) {
                        tne = new TNE(c58740TbrA00, c58741TbsA01);
                    }
                    C57327SlQ c57327SlQ = tns2.A04;
                    List list3 = c57327SlQ.A08;
                    int i4 = c57327SlQ.A00;
                    boolean z = c57327SlQ.A09;
                    int i5 = c57327SlQ.A01;
                    InterfaceC60178UCi interfaceC60178UCi2 = c57327SlQ.A06;
                    EnumC56738STv enumC56738STv = c57327SlQ.A07;
                    U6H u6h = c57327SlQ.A05;
                    long j5 = c57327SlQ.A02;
                    C57327SlQ c57327SlQ2 = new C57327SlQ();
                    c57327SlQ2.A03 = c59557TsM;
                    c57327SlQ2.A04 = tne;
                    c57327SlQ2.A08 = list3;
                    c57327SlQ2.A00 = i4;
                    c57327SlQ2.A09 = z;
                    c57327SlQ2.A01 = i5;
                    c57327SlQ2.A06 = interfaceC60178UCi2;
                    c57327SlQ2.A07 = enumC56738STv;
                    c57327SlQ2.A05 = u6h;
                    c57327SlQ2.A02 = j5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    tns = new TNS(tns2.A03, c57327SlQ2, tns2.A02);
                    list.add(tns);
                    return Boolean.valueOf(zADP);
                }
                zADP = false;
                return Boolean.valueOf(zADP);
            case 27:
                S66 s664 = (S66) this.A00;
                C59557TsM c59557TsM2 = (C59557TsM) obj;
                C57313SlC c57313SlC2 = s664.A03;
                if (c57313SlC2 != null) {
                    s66 = s664;
                    if (!C24750yX.areEqual(c59557TsM2, c57313SlC2.A02)) {
                        c57313SlC2.A02 = c59557TsM2;
                        TNI tni = c57313SlC2.A00;
                        s66 = s664;
                        if (tni != null) {
                            tni.A03(c59557TsM2, s664.A06, s664.A07, C17700kr.A00, s664.A02, s664.A00, s664.A01, s664.A0D);
                            s66 = s664;
                        }
                    }
                } else {
                    C59557TsM c59557TsM3 = s664.A05;
                    C57313SlC c57313SlC3 = new C57313SlC();
                    c57313SlC3.A01 = c59557TsM3;
                    c57313SlC3.A02 = c59557TsM2;
                    c57313SlC3.A03 = false;
                    c57313SlC3.A00 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    TNE tne3 = s664.A06;
                    U6H u6h2 = s664.A07;
                    int i6 = s664.A02;
                    boolean z2 = s664.A0D;
                    int i7 = s664.A00;
                    int i8 = s664.A01;
                    C17700kr c17700kr = C17700kr.A00;
                    TNI tni2 = new TNI();
                    tni2.A08 = c59557TsM2;
                    tni2.A0C = u6h2;
                    tni2.A04 = i6;
                    tni2.A0F = z2;
                    tni2.A02 = i7;
                    tni2.A03 = i8;
                    tni2.A0E = c17700kr;
                    tni2.A06 = AbstractC57747SuV.A00;
                    tni2.A0B = tne3;
                    tni2.A01 = -1;
                    tni2.A00 = -1;
                    tni2.A04(S66.A00(s664).A0D);
                    c57313SlC3.A00 = tni2;
                    s664.A03 = c57313SlC3;
                    s66 = s664;
                }
                AbstractC57412Smq.A00(s66);
                TVU.A07(s66);
                AbstractC57407Sml.A00(s66);
                return AnonymousClass001.A0K();
            case 28:
                S66 s665 = (S66) this.A00;
                boolean zA1U = AnonymousClass001.A1U(obj);
                C57313SlC c57313SlC4 = s665.A03;
                if (c57313SlC4 != null) {
                    Function1 function1 = s665.A0A;
                    if (function1 != null) {
                        function1.invoke(c57313SlC4);
                    }
                    C57313SlC c57313SlC5 = s665.A03;
                    s662 = s665;
                    if (c57313SlC5 != null) {
                        c57313SlC5.A03 = zA1U;
                        s662 = s665;
                    }
                    AbstractC57412Smq.A00(s662);
                    TVU.A07(s662);
                    AbstractC57407Sml.A00(s662);
                    return Boolean.valueOf(zADP);
                }
                zADP = false;
                return Boolean.valueOf(zADP);
            case 29:
                S65 s65 = (S65) this.A00;
                list = (List) obj;
                TUU tuuA01 = S65.A01(s65);
                TNE tne4 = s65.A05;
                U7d u7d2 = s65.A04;
                long jBUp2 = u7d2 != null ? u7d2.BUp() : TVs.A05;
                TNE tne5 = TNE.A03;
                long j6 = C58567TSv.A01;
                long j7 = TVs.A05;
                C58741Tbs c58741Tbs2 = tne4.A02;
                C58741Tbs c58741TbsA012 = TRg.A01(c58741Tbs2, jBUp2, j6, j6, j7);
                C58740Tbr c58740Tbr2 = tne4.A00;
                C58740Tbr c58740TbrA002 = AbstractC58554TNy.A00(c58740Tbr2, Integer.MIN_VALUE, j6);
                if (c58741Tbs2 != c58741TbsA012 || c58740Tbr2 != c58740TbrA002) {
                    tne4 = new TNE(c58740TbrA002, c58741TbsA012);
                }
                EnumC56738STv enumC56738STv2 = tuuA01.A0C;
                if (enumC56738STv2 != null && (interfaceC60178UCi = tuuA01.A0B) != null) {
                    String str = tuuA01.A0D;
                    C17700kr c17700kr2 = C17700kr.A00;
                    C59557TsM c59557TsM4 = new C59557TsM(str, c17700kr2);
                    if (tuuA01.A07 != null && tuuA01.A08 != null) {
                        long j8 = tuuA01.A05 & (-8589934589L);
                        int i9 = tuuA01.A00;
                        boolean z3 = tuuA01.A0F;
                        int i10 = tuuA01.A02;
                        U6H u6h3 = tuuA01.A0A;
                        C57327SlQ c57327SlQ3 = new C57327SlQ();
                        c57327SlQ3.A03 = c59557TsM4;
                        c57327SlQ3.A04 = tne4;
                        c57327SlQ3.A08 = c17700kr2;
                        c57327SlQ3.A00 = i9;
                        c57327SlQ3.A09 = z3;
                        c57327SlQ3.A01 = i10;
                        c57327SlQ3.A06 = interfaceC60178UCi;
                        c57327SlQ3.A07 = enumC56738STv2;
                        c57327SlQ3.A05 = u6h3;
                        c57327SlQ3.A02 = j8;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        tns = new TNS(new TMJ(new C58744Tbv(c59557TsM4, tne4, u6h3, interfaceC60178UCi, c17700kr2), tuuA01.A00, tuuA01.A02, j8), c57327SlQ3, tuuA01.A04);
                        list.add(tns);
                        return Boolean.valueOf(zADP);
                    }
                }
                zADP = false;
                return Boolean.valueOf(zADP);
            case 30:
                S65 s652 = (S65) this.A00;
                String str2 = ((C59557TsM) obj).A00;
                C57314SlD c57314SlD = s652.A03;
                if (c57314SlD != null) {
                    s66 = s652;
                    if (!C24750yX.areEqual(str2, c57314SlD.A02)) {
                        c57314SlD.A02 = str2;
                        TUU tuu = c57314SlD.A00;
                        s66 = s652;
                        if (tuu != null) {
                            TUU.A03(tuu, s652, str2);
                            s66 = s652;
                        }
                    }
                } else {
                    String str3 = s652.A07;
                    C57314SlD c57314SlD2 = new C57314SlD();
                    c57314SlD2.A01 = str3;
                    c57314SlD2.A02 = str2;
                    c57314SlD2.A03 = false;
                    c57314SlD2.A00 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    TUU tuu2 = new TUU(s652.A05, s652.A06, str2, s652.A02, s652.A00, s652.A01, s652.A09);
                    tuu2.A05(S65.A01(s652).A0B);
                    c57314SlD2.A00 = tuu2;
                    s652.A03 = c57314SlD2;
                    s66 = s652;
                }
                AbstractC57412Smq.A00(s66);
                TVU.A07(s66);
                AbstractC57407Sml.A00(s66);
                return AnonymousClass001.A0K();
            case 31:
                S65 s653 = (S65) this.A00;
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                C57314SlD c57314SlD3 = s653.A03;
                if (c57314SlD3 != null) {
                    c57314SlD3.A03 = zA1U2;
                    s662 = s653;
                    AbstractC57412Smq.A00(s662);
                    TVU.A07(s662);
                    AbstractC57407Sml.A00(s662);
                    return Boolean.valueOf(zADP);
                }
                zADP = false;
                return Boolean.valueOf(zADP);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                InterfaceC60165UBv interfaceC60165UBv = (InterfaceC60165UBv) this.A00;
                C0WC c0wc = Recomposer.A0Q;
                interfaceC60165UBv.ClX(obj);
                return C0Es.A00;
            case 34:
                Recomposer recomposer = (Recomposer) this.A00;
                Throwable th = (Throwable) obj;
                C0WC c0wc2 = Recomposer.A0Q;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th);
                obj2 = recomposer.A0A;
                synchronized (obj2) {
                    InterfaceC880948m interfaceC880948m = recomposer.A0J;
                    if (interfaceC880948m != null) {
                        recomposer.A0L.D60(SUM.A07);
                        interfaceC880948m.ADv(cancellationException);
                        recomposer.A0I = null;
                        interfaceC880948m.BUu(new C59830TyM(recomposer, th, 16));
                    } else {
                        recomposer.A0B = cancellationException;
                        recomposer.A0L.D60(SUM.A06);
                    }
                    return C0Es.A00;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C2JQ c2jq = (C2JQ) this.A00;
                if (obj instanceof AbstractC58634Ta7) {
                    ((AbstractC58634Ta7) obj).A04(4);
                }
                c2jq.A0C(obj);
                return C0Es.A00;
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return Boolean.valueOf(((Collection) this.A00).contains(obj));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                uar = ((C58626TZz) this.A00).A00;
                if (uar == null) {
                }
                return Boolean.valueOf(zADP);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C59569Tsc c59569Tsc = (C59569Tsc) obj;
                synchronized (TWG.A08) {
                    j = TWG.A00;
                    TWG.A00 = j + 1;
                }
                Function1 function12 = (Function1) this.A00;
                S5K s5k = new S5K(c59569Tsc, j);
                s5k.A01 = function12;
                s5k.A00 = 1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return s5k;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                Function1 function13 = (Function1) this.A00;
                C58531TMa c58531TMa = TWG.A05;
                Snapshot snapshot = (Snapshot) function13.invoke(obj);
                synchronized (TWG.A08) {
                    Snapshot.A02(snapshot);
                }
                return snapshot;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return Boolean.valueOf(((List) obj).retainAll((Collection) this.A00));
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C58537TMi c58537TMi = (C58537TMi) this.A00;
                if (!c58537TMi.A02) {
                    obj2 = c58537TMi.A06;
                    synchronized (obj2) {
                        C58413TDv c58413TDv = c58537TMi.A01;
                        C24750yX.A0F(c58413TDv);
                        Object obj3 = c58413TDv.A09;
                        C24750yX.A0F(obj3);
                        int i11 = c58413TDv.A00;
                        C56375S3u c56375S3uA02 = c58413TDv.A02;
                        if (c56375S3uA02 == null) {
                            c56375S3uA02 = C56375S3u.A02();
                            c58413TDv.A02 = c56375S3uA02;
                            c58413TDv.A04.A0E(obj3, c56375S3uA02);
                        }
                        C58413TDv.A00(c56375S3uA02, c58413TDv, obj, obj3, i11);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C58771TcP c58771TcP = (C58771TcP) this.A00;
                InterfaceC44831L7o interfaceC44831L7o = (InterfaceC44831L7o) obj;
                TreeMap treeMap = C58771TcP.A07;
                C24750yX.A0G(interfaceC44831L7o, 1);
                int i12 = c58771TcP.A00;
                if (1 <= i12) {
                    int i13 = 1;
                    while (true) {
                        int i14 = c58771TcP.A02[i13];
                        if (i14 == 1) {
                            interfaceC44831L7o.ABs(i13);
                        } else if (i14 == 2) {
                            interfaceC44831L7o.ABr(i13, c58771TcP.A03[i13]);
                        } else if (i14 == 3) {
                            interfaceC44831L7o.ABm(i13, c58771TcP.A01[i13]);
                        } else if (i14 == 4) {
                            String str4 = c58771TcP.A04[i13];
                            if (str4 == null) {
                                throw AnonymousClass001.A0L("Required value was null.");
                            }
                            interfaceC44831L7o.ABy(i13, str4);
                        } else if (i14 == 5) {
                            byte[] bArr = c58771TcP.A05[i13];
                            if (bArr == null) {
                                throw AnonymousClass001.A0L("Required value was null.");
                            }
                            interfaceC44831L7o.ABk(i13, bArr);
                        }
                        if (i13 != i12) {
                            i13++;
                        }
                    }
                }
                return C0Es.A00;
        }
    }

    public C59831TyN(Object obj, int i) {
        this.f3444$t = i;
        this.A00 = obj;
    }
}
