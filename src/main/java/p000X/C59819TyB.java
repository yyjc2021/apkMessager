package p000X;

import android.os.Bundle;
import android.widget.EdgeEffect;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect;
import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Recomposer;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.TyB */
/* loaded from: classes11.dex */
public final class C59819TyB implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f3432$t;
    public final Object A00;

    public C59819TyB(Object obj, int i) {
        this.f3432$t = i;
        this.A00 = obj;
    }

    public static C59819TyB A00(Object obj, int i) {
        return new C59819TyB(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0285 A[PHI: r3
      0x0285: PHI (r3v14 java.lang.Object) = (r3v25 java.lang.Object), (r3v26 java.lang.Object) binds: [B:353:0x0283, B:349:0x0275] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:418:0x03e1 A[EDGE_INSN: B:418:0x03e1->B:481:0x03e6 BREAK  A[LOOP:3: B:408:0x03ad->B:419:0x03e3]] */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0465  */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v19, types: [X.Sl0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5, types: [X.S3v] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        Object objA0p;
        UA9 ua9;
        float fAy1;
        Object objA0p2;
        UA9 ua92;
        C0Es c0Es;
        int i;
        InterfaceC89104Dm interfaceC89104DmA01;
        Integer numValueOf;
        Object obj;
        boolean z;
        TNH tnh;
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        EdgeEffect edgeEffect3;
        EdgeEffect edgeEffect4;
        AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect;
        boolean zAreEqual;
        switch (this.f3432$t) {
            case 0:
                return Float.valueOf(SuspendAnimationKt.A00(((C4D0) this.A00).getCoroutineContext()));
            case 1:
            case 2:
                ((C58620TZt) this.A00).A03 = false;
                return C0Es.A00;
            case 3:
                S77 s77 = (S77) this.A00;
                InterfaceC60043U5d interfaceC60043U5d = (InterfaceC60043U5d) AbstractC57405Smj.A00(TIY.A00, s77);
                if (!(interfaceC60043U5d instanceof InterfaceC60159UBo)) {
                    throw AnonymousClass002.A05(interfaceC60043U5d, "clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. You can also use ComposeFoundationFlags.isNonComposedClickableEnabled to temporarily opt-out; note that this flag will be removed in a future release and is only intended to be a temporary migration aid. The Indication instance provided here was: ", AnonymousClass001.A0k());
                }
                InterfaceC60159UBo interfaceC60159UBo = s77.A00;
                InterfaceC60159UBo interfaceC60159UBo2 = (InterfaceC60159UBo) interfaceC60043U5d;
                s77.A00 = interfaceC60159UBo2;
                if (interfaceC60159UBo != null && !C24750yX.areEqual(interfaceC60159UBo2, interfaceC60159UBo)) {
                    U6A u6a = s77.A06;
                    if (u6a != null) {
                        s77.A0G(u6a);
                    } else if (!s77.A0A) {
                    }
                    s77.A06 = null;
                    S77.A03(s77);
                }
                return C0Es.A00;
            case 4:
                ((S77) this.A00).A07.invoke();
                return AnonymousClass001.A0K();
            case 5:
                Function0 function0 = ((S43) this.A00).A02;
                if (function0 != null) {
                    function0.invoke();
                }
                return AnonymousClass001.A0K();
            case 6:
                return Float.valueOf(((S62) this.A00).A00.A03.Atu());
            case 7:
                return Float.valueOf(((S62) this.A00).A00.A01.Atu());
            case 8:
                C58593TYq c58593TYq = (C58593TYq) this.A00;
                zAreEqual = c58593TYq.A03.Atu() < c58593TYq.A01.Atu();
                return Boolean.valueOf(zAreEqual);
            case 9:
                if (((C58593TYq) this.A00).A03.Atu() > 0) {
                }
                return Boolean.valueOf(zAreEqual);
            case 10:
                S75 s75 = (S75) this.A00;
                InterfaceC60044U5e interfaceC60044U5e = (InterfaceC60044U5e) AbstractC57405Smj.A00(TIZ.A00, s75);
                s75.A02 = interfaceC60044U5e;
                if (interfaceC60044U5e != null) {
                    C58583TYf c58583TYf = (C58583TYf) interfaceC60044U5e;
                    androidEdgeEffectOverscrollEffect = new AndroidEdgeEffectOverscrollEffect(c58583TYf.A01, c58583TYf.A02, c58583TYf.A03, c58583TYf.A00);
                } else {
                    androidEdgeEffectOverscrollEffect = null;
                }
                s75.A00 = androidEdgeEffectOverscrollEffect;
                return C0Es.A00;
            case 11:
                DragGestureNode dragGestureNode = (DragGestureNode) this.A00;
                if (dragGestureNode instanceof S4A) {
                    ScrollingLogic scrollingLogic = ((S4A) dragGestureNode).A07;
                    if (!scrollingLogic.A06.Bax()) {
                        U7J u7j = scrollingLogic.A01;
                        z = false;
                        if (u7j != null && (((edgeEffect = (tnh = ((AndroidEdgeEffectOverscrollEffect) u7j).A04).A09) != null && TV2.A00(edgeEffect) != 0.0f) || (((edgeEffect2 = tnh.A03) != null && TV2.A00(edgeEffect2) != 0.0f) || (((edgeEffect3 = tnh.A05) != null && TV2.A00(edgeEffect3) != 0.0f) || ((edgeEffect4 = tnh.A07) != null && TV2.A00(edgeEffect4) != 0.0f))))) {
                            z = true;
                        }
                    }
                } else {
                    z = ((S49) dragGestureNode).A04;
                }
                return Boolean.valueOf(!z);
            case 12:
                Object objDG8 = ((C4CZ) this.A00).DG8();
                boolean z2 = objDG8 instanceof C43251vD;
                obj = objDG8;
                if (z2) {
                    return null;
                }
                return obj;
            case 13:
                return Boolean.valueOf(((AbstractC58722TbZ) this.A00).A09);
            case 14:
                Function1 function1 = (Function1) ((U7V) this.A00).getValue();
                TZI tzi = new TZI();
                tzi.A00 = new C58436TFi();
                function1.invoke(tzi);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return tzi;
            case 15:
                return ((Function0) ((U7V) this.A00).getValue()).invoke();
            case 16:
                LazyListState lazyListState = ((TZR) ((S6G) this.A00).A01).A00;
                return Float.valueOf(lazyListState.A09.A04.Atu() + (lazyListState.A09.A03.Atu() * 500));
            case 17:
                LazyListState lazyListState2 = ((TZR) ((S6G) this.A00).A01).A00;
                fAy1 = lazyListState2.A09.A04.Atu() + (lazyListState2.A09.A03.Atu() * 500);
                if (MutableState.A02(lazyListState2.A0H)) {
                    fAy1 += 100.0f;
                }
                return Float.valueOf(fAy1);
            case 18:
                S6G s6g = (S6G) this.A00;
                LazyListState lazyListState3 = ((TZR) s6g.A01).A00;
                EnumC56735STs enumC56735STs = MutableState.A00(lazyListState3).A09;
                EnumC56735STs enumC56735STs2 = EnumC56735STs.A03;
                InterfaceC60141UAh interfaceC60141UAh = MutableState.A00(lazyListState3).A0B;
                long height = (interfaceC60141UAh.getHeight() & KeyPairVersion.UINT32MAX) | (interfaceC60141UAh.getWidth() << 32);
                long j = enumC56735STs == enumC56735STs2 ? height & KeyPairVersion.UINT32MAX : height >> 32;
                LazyListState lazyListState4 = ((TZR) s6g.A01).A00;
                return Float.valueOf(((int) j) - ((-MutableState.A00(lazyListState4).A07) + MutableState.A00(lazyListState4).A02));
            case 19:
                ((S45) this.A00).A01.invoke(Boolean.valueOf(!r0.A02));
                return C0Es.A00;
            case 20:
                return this.A00;
            case 21:
            case 22:
            default:
                C58426TEu c58426TEu = (C58426TEu) this.A00;
                if (c58426TEu != null) {
                    C59557TsM c59557TsM = c58426TEu.A03;
                    TNS tns = (TNS) c58426TEu.A00.getValue();
                    zAreEqual = C24750yX.areEqual(c59557TsM, tns != null ? tns.A04.A03 : null);
                }
                return Boolean.valueOf(zAreEqual);
            case 23:
                MutableState mutableState = (MutableState) this.A00;
                if (mutableState != null) {
                    return mutableState.getValue();
                }
                return null;
            case 24:
                TN4 tn4 = (TN4) this.A00;
                long jA0K = AbstractC56224RyX.A0K(tn4.A01, tn4.A03);
                C58542TMw c58542TMw = new C58542TMw();
                c58542TMw.A00 = jA0K;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c58542TMw;
            case 25:
                S66 s66 = (S66) this.A00;
                s66.A03 = null;
                AbstractC57412Smq.A00(s66);
                TVU.A07(s66);
                AbstractC57407Sml.A00(s66);
                return AnonymousClass001.A0K();
            case 26:
                S65 s65 = (S65) this.A00;
                s65.A03 = null;
                AbstractC57412Smq.A00(s65);
                TVU.A07(s65);
                AbstractC57407Sml.A00(s65);
                return AnonymousClass001.A0K();
            case 27:
                AbstractC57407Sml.A00((C56418S5m) this.A00);
                return C0Es.A00;
            case 28:
                List list = ((THQ) this.A00).A01;
                C42121sv c42121sv = new C42121sv(list.size());
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TFp tFp = (TFp) list.get(i2);
                    ?? r7 = tFp;
                    Object obj2 = tFp.A03;
                    int i3 = tFp.A00;
                    if (obj2 != null) {
                        Integer numValueOf2 = Integer.valueOf(i3);
                        ?? sl0 = new Sl0();
                        sl0.A00 = numValueOf2;
                        sl0.A01 = obj2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        numValueOf = sl0;
                    } else {
                        numValueOf = Integer.valueOf(i3);
                    }
                    int iA08 = c42121sv.A08(numValueOf);
                    if (iA08 < 0) {
                        iA08 ^= -1;
                        c42121sv.A03[iA08] = numValueOf;
                    } else {
                        Object obj3 = c42121sv.A04[iA08];
                        if (obj3 != null) {
                            if (obj3 instanceof C56376S3v) {
                                r7 = (C56376S3v) obj3;
                            } else {
                                C56376S3v c56376S3v = new C56376S3v(2);
                                c56376S3v.A06(obj3);
                                r7 = c56376S3v;
                            }
                            r7.A06(tFp);
                        }
                    }
                    c42121sv.A04[iA08] = r7;
                }
                TGD tgd = new TGD();
                tgd.A00 = c42121sv;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return tgd;
            case 29:
                Recomposer recomposer = (Recomposer) this.A00;
                synchronized (recomposer.A0A) {
                    interfaceC89104DmA01 = Recomposer.A01(recomposer);
                    if (AbstractC56224RyX.A0E(recomposer.A0L) <= 0) {
                        Throwable th = recomposer.A0B;
                        CancellationException cancellationException = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");
                        cancellationException.initCause(th);
                        throw cancellationException;
                    }
                }
                if (interfaceC89104DmA01 != null) {
                    interfaceC89104DmA01.resumeWith(C0Es.A00);
                }
                return C0Es.A00;
            case 30:
                C58613TZm c58613TZm = (C58613TZm) this.A00;
                U9A u9a = c58613TZm.A02;
                Object obj4 = c58613TZm.A03;
                if (obj4 != null) {
                    return u9a.CtY(c58613TZm, obj4);
                }
                throw AnonymousClass001.A0L("Value should be initialized");
            case 31:
                C58631Ta4 c58631Ta4 = (C58631Ta4) this.A00;
                Bundle bundleA00 = AbstractC071909t.A00((C03R[]) Arrays.copyOf(new C03R[0], 0));
                C24750yX.A0G(bundleA00, 0);
                c58631Ta4.A02.A02(bundleA00);
                boolean zIsEmpty = bundleA00.isEmpty();
                obj = bundleA00;
                if (zIsEmpty) {
                    return null;
                }
                break;
            case 32:
                C58537TMi c58537TMi = (C58537TMi) this.A00;
                do {
                    synchronized (c58537TMi.A06) {
                        if (!c58537TMi.A03) {
                            c58537TMi.A03 = true;
                            try {
                                C59779TxW c59779TxW = c58537TMi.A05;
                                Object[] objArr = c59779TxW.A01;
                                int i4 = c59779TxW.A00;
                                for (int i5 = 0; i5 < i4; i5++) {
                                    C58413TDv c58413TDv = (C58413TDv) objArr[i5];
                                    C2JQ c2jq = c58413TDv.A06;
                                    Function1 function12 = c58413TDv.A0B;
                                    Object[] objArr2 = c2jq.A03;
                                    long[] jArr = c2jq.A02;
                                    int length = jArr.length - 2;
                                    if (length >= 0) {
                                        while (true) {
                                            long j2 = jArr[i];
                                            if ((AbstractC56224RyX.A0M(j2) & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                                                for (int i6 = 0; i6 < iA06; i6++) {
                                                    if ((255 & j2) < 128) {
                                                        function12.invoke(AbstractC56224RyX.A0g(objArr2, i, i6));
                                                    }
                                                    j2 >>= 8;
                                                }
                                                if (iA06 == 8) {
                                                    i = i != length ? i + 1 : 0;
                                                }
                                            }
                                        }
                                    }
                                    c2jq.A06();
                                }
                                c58537TMi.A03 = false;
                            } catch (Throwable th2) {
                                c58537TMi.A03 = false;
                                throw th2;
                            }
                        }
                        c0Es = C0Es.A00;
                    }
                } while (C58537TMi.A00(c58537TMi));
                return c0Es;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                List list2 = ((C58744Tbv) this.A00).A01;
                if (list2.isEmpty()) {
                    objA0p2 = null;
                } else {
                    objA0p2 = C18N.A0p(list2);
                    float fB0U = ((Sl7) objA0p2).A02.B0U();
                    int iA05 = AnonymousClass001.A05(list2);
                    int i7 = 1;
                    if (1 <= iA05) {
                        while (true) {
                            Object obj5 = list2.get(i7);
                            float fB0U2 = ((Sl7) obj5).A02.B0U();
                            if (Float.compare(fB0U, fB0U2) < 0) {
                                objA0p2 = obj5;
                                fB0U = fB0U2;
                            }
                            if (i7 != iA05) {
                                i7++;
                            }
                        }
                    }
                }
                Sl7 sl7 = (Sl7) objA0p2;
                fAy1 = (sl7 == null || (ua92 = sl7.A02) == null) ? 0.0f : ua92.B0U();
                return Float.valueOf(fAy1);
            case 34:
                List list3 = ((C58744Tbv) this.A00).A01;
                if (list3.isEmpty()) {
                    objA0p = null;
                } else {
                    objA0p = C18N.A0p(list3);
                    float fAy12 = ((Sl7) objA0p).A02.Ay1();
                    int iA052 = AnonymousClass001.A05(list3);
                    int i8 = 1;
                    if (1 <= iA052) {
                        while (true) {
                            Object obj6 = list3.get(i8);
                            float fAy13 = ((Sl7) obj6).A02.Ay1();
                            if (Float.compare(fAy12, fAy13) < 0) {
                                objA0p = obj6;
                                fAy12 = fAy13;
                            }
                            if (i8 != iA052) {
                                i8++;
                            }
                        }
                    }
                }
                Sl7 sl72 = (Sl7) objA0p;
                if (sl72 != null && (ua9 = sl72.A02) != null) {
                    fAy1 = ua9.Ay1();
                }
                return Float.valueOf(fAy1);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new TWa((S6i) this.A00);
        }
    }
}
