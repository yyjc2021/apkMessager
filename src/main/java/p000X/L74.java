package p000X;

import android.content.Context;
import android.os.IInterface;
import android.view.View;
import androidx.compose.foundation.gestures.MouseWheelScrollingLogic;
import androidx.compose.foundation.gestures.PressGestureScopeImpl;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.runtime.Recomposer;
import androidx.lifecycle.BlockRunner;
import androidx.lifecycle.CoroutineLiveData;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.LiveDataScopeImpl;
import androidx.lifecycle.Observer;
import androidx.room.TriggerBasedInvalidationTracker;
import androidx.work.multiprocess.RemoteExecuteKt;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.browser.lite.tabs.viewmodel.RecentTabsDataProvider;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.orca.R;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes9.dex */
public final class L74 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2630$t;
    public int A00;
    public Object A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public L74(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2630$t = i;
        this.A02 = obj;
        this.A01 = obj2;
    }

    public static Object A00(Object obj, L74 l74) throws Throwable {
        Object objA00;
        C0AY c0ay = C0AY.A02;
        int i = l74.A00;
        try {
            if (i == 0) {
                C0AX.A01(obj);
                objA00 = LBf.A00(l74.A02, 0);
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                C42651u4 c42651u4 = ((C42651u4) AbstractC42631u1.A00).A01;
                L74 l742 = new L74((LiveData) l74.A01, objA00, null, 19);
                l74.A02 = objA00;
                l74.A00 = 1;
                if (AbstractC42681u7.A00(l74, c42651u4, l742) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        Throwable th = (Throwable) l74.A02;
                        C0AX.A01(obj);
                        throw th;
                    }
                    objA00 = l74.A02;
                    C0AX.A01(obj);
                    throw new C20440pp();
                }
                objA00 = l74.A02;
                C0AX.A01(obj);
            }
            l74.A02 = objA00;
            l74.A00 = 2;
            if (AbstractC43451vZ.A03(l74) == c0ay) {
                return c0ay;
            }
            throw new C20440pp();
        } catch (Throwable th2) {
            AbstractC63382tr abstractC63382tr2 = AbstractC42501to.A00;
            InterfaceC09530Lf interfaceC09530LfA02 = C0AQ.A02(((C42651u4) AbstractC42631u1.A00).A01, C74783br.A00);
            L74 l743 = new L74(l74.A01, objA00, null, 20);
            l74.A02 = th2;
            l74.A00 = 3;
            if (AbstractC42681u7.A00(l74, interfaceC09530LfA02, l743) == c0ay) {
                return c0ay;
            }
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0033 A[Catch: all -> 0x007d, TryCatch #0 {all -> 0x007d, blocks: (B:41:0x0026, B:42:0x0029, B:44:0x0033, B:48:0x0047, B:47:0x0044), top: B:58:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0074  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x006f -> B:42:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(Object obj, L74 l74) {
        C4D0 c4d0;
        float fDFA;
        float fDFA2;
        MouseWheelScrollingLogic mouseWheelScrollingLogic;
        ScrollingLogic scrollingLogic;
        Object objClB = obj;
        C0AY c0ay = C0AY.A02;
        int i = l74.A00;
        try {
            if (i == 0) {
                C0AX.A01(obj);
                c4d0 = (C4D0) l74.A01;
            } else if (i == 1) {
                c4d0 = (C4D0) l74.A01;
                C0AX.A01(obj);
                fDFA = ((MouseWheelScrollingLogic) l74.A02).A03.DFA(6.0f);
                fDFA2 = ((MouseWheelScrollingLogic) l74.A02).A03.DFA(1.0f);
                mouseWheelScrollingLogic = (MouseWheelScrollingLogic) l74.A02;
                scrollingLogic = mouseWheelScrollingLogic.A02;
                l74.A01 = c4d0;
                l74.A00 = 2;
                if (MouseWheelScrollingLogic.A02((C57333SlX) objClB, mouseWheelScrollingLogic, scrollingLogic, l74, fDFA, fDFA2) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                c4d0 = (C4D0) l74.A01;
                C0AX.A01(obj);
            }
            if (!AbstractC42901uW.A04(c4d0.getCoroutineContext())) {
                InterfaceC43091uq interfaceC43091uq = ((MouseWheelScrollingLogic) l74.A02).A06;
                l74.A01 = c4d0;
                l74.A00 = 1;
                objClB = interfaceC43091uq.ClB(l74);
                if (objClB == c0ay) {
                    return c0ay;
                }
                fDFA = ((MouseWheelScrollingLogic) l74.A02).A03.DFA(6.0f);
                fDFA2 = ((MouseWheelScrollingLogic) l74.A02).A03.DFA(1.0f);
                mouseWheelScrollingLogic = (MouseWheelScrollingLogic) l74.A02;
                scrollingLogic = mouseWheelScrollingLogic.A02;
                l74.A01 = c4d0;
                l74.A00 = 2;
                if (MouseWheelScrollingLogic.A02((C57333SlX) objClB, mouseWheelScrollingLogic, scrollingLogic, l74, fDFA, fDFA2) == c0ay) {
                }
                if (!AbstractC42901uW.A04(c4d0.getCoroutineContext())) {
                    ((MouseWheelScrollingLogic) l74.A02).A05 = null;
                    return C0Es.A00;
                }
            }
        } catch (Throwable th) {
            ((MouseWheelScrollingLogic) l74.A02).A05 = null;
            throw th;
        }
    }

    public static Object A02(Object obj, L74 l74) {
        C103744tA c103744tA;
        C0AY c0ay = C0AY.A02;
        int i = l74.A00;
        try {
            if (i == 0) {
                C0AX.A01(obj);
                C0LZ c0lz = ((C4D0) l74.A02).getCoroutineContext().get(C103744tA.A02);
                C24750yX.A0F(c0lz);
                c103744tA = (C103744tA) c0lz;
                c103744tA.A00.incrementAndGet();
                Function1 function1 = (Function1) l74.A01;
                l74.A02 = c103744tA;
                l74.A00 = 1;
                obj = function1.invoke(l74);
                if (obj == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                c103744tA = (C103744tA) l74.A02;
                C0AX.A01(obj);
            }
            if (c103744tA.A00.decrementAndGet() >= 0) {
                return obj;
            }
            throw AnonymousClass001.A0P("Transaction was never started or was already released.");
        } finally {
        }
    }

    public static Object A03(Object obj, L74 l74) {
        Object obj2 = C0AY.A02;
        int i = l74.A00;
        try {
            if (i == 0) {
                C0AX.A01(obj);
                Recomposer recomposer = (Recomposer) l74.A01;
                l74.A00 = 1;
                Object objA00 = AbstractC12960b4.A00(l74, new C44832L7p(21, null), recomposer.A0L);
                if (objA00 != obj2) {
                    objA00 = C0Es.A00;
                }
                if (objA00 == obj2) {
                    return obj2;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
            return C0Es.A00;
        } finally {
            if (AbstractC58483TIu.A00((View) l74.A02) == l74.A01) {
                ((View) l74.A02).setTag(R.id._name_removed__res_0x7f0b0107, null);
            }
        }
    }

    public static Object A04(Object obj, L74 l74) {
        Object obj2;
        Iterable iterable;
        C0AY c0ay = C0AY.A02;
        int i = l74.A00;
        if (i == 0) {
            C0AX.A01(obj);
            Function1 function1 = ((C23222AzG) ((AbstractC27424Cur) l74.A01)).A00;
            l74.A00 = 1;
            obj = function1.invoke(l74);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        C22389Akp c22389Akp = new C22389Akp(l74.A01, obj, null, 24);
        AtomicReference atomicReference = ((C27564Cxf) l74.A02).A00;
        do {
            C24750yX.A0G(atomicReference, 0);
            obj2 = atomicReference.get();
            iterable = (Iterable) obj2;
            List list = AbstractC26623Cgo.A00;
            C24750yX.A0G(iterable, 1);
        } while (!C1GT.A00(atomicReference, obj2, AbstractC12100Xa.A0e(iterable, C24750yX.A07(c22389Akp))));
        return obj;
    }

    public static Object A05(Object obj, L74 l74) throws Throwable {
        InterfaceC880948m interfaceC880948mA02;
        C0AY c0ay = C0AY.A02;
        int i = l74.A00;
        if (i == 0) {
            C0AX.A01(obj);
            interfaceC880948mA02 = AbstractC42681u7.A02(null, null, new C44832L7p(7, null), (C4D0) l74.A02, 3);
            try {
                InterfaceC43091uq interfaceC43091uq = (InterfaceC43091uq) l74.A01;
                l74.A02 = interfaceC880948mA02;
                l74.A00 = 1;
                obj = interfaceC43091uq.ClB(l74);
                if (obj == c0ay) {
                    return c0ay;
                }
            } catch (Throwable th) {
                th = th;
                interfaceC880948mA02.ADv(null);
                throw th;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            interfaceC880948mA02 = (InterfaceC880948m) l74.A02;
            try {
                C0AX.A01(obj);
            } catch (Throwable th2) {
                th = th2;
                interfaceC880948mA02.ADv(null);
                throw th;
            }
        }
        C57333SlX c57333SlX = (C57333SlX) obj;
        interfaceC880948mA02.ADv(null);
        return c57333SlX;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        int i;
        Object obj4;
        int i2;
        Object obj5;
        int i3;
        Object obj6;
        Object obj7;
        int i4;
        switch (this.f2630$t) {
            case 0:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 0;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 1:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 1;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 2:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 2;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 3:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 3;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 4:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 4;
                return new L74(obj3, obj2, interfaceC09350Kg, i);
            case 5:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 5;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 6:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 6;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 7:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 7;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 8:
                obj4 = this.A01;
                i2 = 8;
                L74 l74 = new L74(interfaceC09350Kg, obj4, i2);
                l74.A02 = obj;
                return l74;
            case 9:
                obj5 = this.A02;
                i3 = 9;
                L74 l742 = new L74(obj5, interfaceC09350Kg, i3);
                l742.A01 = obj;
                return l742;
            case 10:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 10;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 11:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 11;
                return new L74(obj3, obj2, interfaceC09350Kg, i);
            case 12:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 12;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 13:
                obj5 = this.A02;
                i3 = 13;
                L74 l7422 = new L74(obj5, interfaceC09350Kg, i3);
                l7422.A01 = obj;
                return l7422;
            case 14:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 14;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 15:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 15;
                return new L74(obj3, obj2, interfaceC09350Kg, i);
            case 16:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 16;
                return new L74(obj3, obj2, interfaceC09350Kg, i);
            case 17:
                obj5 = this.A02;
                i3 = 17;
                L74 l74222 = new L74(obj5, interfaceC09350Kg, i3);
                l74222.A01 = obj;
                return l74222;
            case 18:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 18;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 19:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 19;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 20:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 20;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 21:
                obj4 = this.A01;
                i2 = 21;
                L74 l743 = new L74(interfaceC09350Kg, obj4, i2);
                l743.A02 = obj;
                return l743;
            case 22:
                obj4 = this.A01;
                i2 = 22;
                L74 l7432 = new L74(interfaceC09350Kg, obj4, i2);
                l7432.A02 = obj;
                return l7432;
            case 23:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 23;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 24:
                obj4 = this.A01;
                i2 = 24;
                L74 l74322 = new L74(interfaceC09350Kg, obj4, i2);
                l74322.A02 = obj;
                return l74322;
            case 25:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 25;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 26:
                obj4 = this.A01;
                i2 = 26;
                L74 l743222 = new L74(interfaceC09350Kg, obj4, i2);
                l743222.A02 = obj;
                return l743222;
            case 27:
                obj5 = this.A02;
                i3 = 27;
                L74 l742222 = new L74(obj5, interfaceC09350Kg, i3);
                l742222.A01 = obj;
                return l742222;
            case 28:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 28;
                return new L74(obj3, obj2, interfaceC09350Kg, i);
            case 29:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 29;
                return new L74(obj3, obj2, interfaceC09350Kg, i);
            case 30:
                obj4 = this.A01;
                i2 = 30;
                L74 l7432222 = new L74(interfaceC09350Kg, obj4, i2);
                l7432222.A02 = obj;
                return l7432222;
            case 31:
                obj4 = this.A01;
                i2 = 31;
                L74 l74322222 = new L74(interfaceC09350Kg, obj4, i2);
                l74322222.A02 = obj;
                return l74322222;
            case 32:
                obj4 = this.A01;
                i2 = 32;
                L74 l743222222 = new L74(interfaceC09350Kg, obj4, i2);
                l743222222.A02 = obj;
                return l743222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 33;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 34:
                obj4 = this.A01;
                i2 = 34;
                L74 l7432222222 = new L74(interfaceC09350Kg, obj4, i2);
                l7432222222.A02 = obj;
                return l7432222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 35;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 36:
                obj5 = this.A02;
                i3 = 36;
                L74 l7422222 = new L74(obj5, interfaceC09350Kg, i3);
                l7422222.A01 = obj;
                return l7422222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 37;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 38;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 39;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 40;
                return new L74(obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 41;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 42;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 43;
                return new L74(obj3, obj2, interfaceC09350Kg, i);
            case 44:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 44;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case 45:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 45;
                return new L74(obj3, obj2, interfaceC09350Kg, i);
            case 46:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 46;
                return new L74(obj3, obj2, interfaceC09350Kg, i);
            case 47:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 47;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 48;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
            default:
                obj6 = this.A02;
                obj7 = this.A01;
                i4 = 49;
                return new L74(obj6, obj7, interfaceC09350Kg, i4);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((L74) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:617:0x055d, code lost:
    
        if (r4.collect(r0, r13) == r1) goto L618;
     */
    /* JADX WARN: Removed duplicated region for block: B:589:0x04cf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:618:0x055f A[PHI: r1
      0x055f: PHI (r1v68 java.lang.Object) = (r1v15 java.lang.Object), (r1v17 java.lang.Object), (r1v69 java.lang.Object) binds: [B:610:0x051c, B:617:0x055d, B:588:0x04cd] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:668:0x065f A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        Object objA01;
        Function0 function0;
        Object objA00;
        C0AY c0ay2;
        int i;
        Function2 function2;
        Object obj2;
        switch (this.f2630$t) {
            case 0:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC60160UBq interfaceC60160UBq = (InterfaceC60160UBq) this.A02;
                C58600TYy c58600TYy = (C58600TYy) this.A01;
                this.A00 = 1;
                objA01 = interfaceC60160UBq.AQJ(c58600TYy, this);
                if (objA01 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 1:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC60160UBq interfaceC60160UBq2 = (InterfaceC60160UBq) this.A02;
                C58597TYv c58597TYv = (C58597TYv) this.A01;
                this.A00 = 1;
                objA01 = interfaceC60160UBq2.AQJ(c58597TYv, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 2:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                TZ1 tz1 = new TZ1((TZ0) this.A02);
                InterfaceC60160UBq interfaceC60160UBq3 = (InterfaceC60160UBq) this.A01;
                this.A00 = 1;
                objA01 = interfaceC60160UBq3.AQJ(tz1, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                TZ2 tz2 = new TZ2((TZ0) this.A02);
                InterfaceC60160UBq interfaceC60160UBq4 = (InterfaceC60160UBq) this.A01;
                this.A00 = 1;
                objA01 = interfaceC60160UBq4.AQJ(tz2, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 4:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC60160UBq interfaceC60160UBq5 = (InterfaceC60160UBq) this.A01;
                TZ0 tz0 = (TZ0) this.A02;
                this.A00 = 1;
                objA01 = interfaceC60160UBq5.AQJ(tz0, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 5:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC60160UBq interfaceC60160UBq6 = ((S77) this.A02).A02;
                if (interfaceC60160UBq6 != null) {
                    TZ1 tz12 = new TZ1((TZ0) this.A01);
                    this.A00 = 1;
                    objA01 = interfaceC60160UBq6.AQJ(tz12, this);
                    if (objA01 == c0ay) {
                    }
                }
                return C0Es.A00;
            case 6:
                c0ay = C0AY.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC60160UBq interfaceC60160UBq7 = ((S77) this.A02).A02;
                if (interfaceC60160UBq7 != null) {
                    TZ0 tz02 = (TZ0) this.A01;
                    this.A00 = 1;
                    objA01 = interfaceC60160UBq7.AQJ(tz02, this);
                    if (objA01 == c0ay) {
                    }
                }
                return C0Es.A00;
            case 7:
                c0ay = C0AY.A02;
                int i9 = this.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC60160UBq interfaceC60160UBq8 = ((S77) this.A02).A02;
                if (interfaceC60160UBq8 != null) {
                    TZ2 tz22 = new TZ2((TZ0) this.A01);
                    this.A00 = 1;
                    objA01 = interfaceC60160UBq8.AQJ(tz22, this);
                    if (objA01 == c0ay) {
                    }
                }
                return C0Es.A00;
            case 8:
                return A05(obj, this);
            case 9:
                return A01(obj, this);
            case 10:
                c0ay = C0AY.A02;
                int i10 = this.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                ScrollingLogic scrollingLogic = (ScrollingLogic) this.A02;
                EnumC39729Ity enumC39729Ity = EnumC39729Ity.A03;
                Function2 function22 = (Function2) this.A01;
                this.A00 = 1;
                objA01 = scrollingLogic.A05(enumC39729Ity, this, function22);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 11:
                C0AY c0ay3 = C0AY.A02;
                int i11 = this.A00;
                if (i11 == 0) {
                    C0AX.A01(obj);
                    InterfaceC880948m interfaceC880948m = (InterfaceC880948m) this.A01;
                    this.A00 = 1;
                    if (interfaceC880948m.Bcs(this) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj);
                        return C0Es.A00;
                    }
                    C0AX.A01(obj);
                }
                PressGestureScopeImpl pressGestureScopeImpl = (PressGestureScopeImpl) this.A02;
                this.A00 = 2;
                if (pressGestureScopeImpl.A00(this) == c0ay3) {
                    return c0ay3;
                }
                return C0Es.A00;
            case 12:
                c0ay = C0AY.A02;
                int i12 = this.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                AbstractC58722TbZ abstractC58722TbZ = (AbstractC58722TbZ) this.A02;
                Function0 function02 = (Function0) this.A01;
                this.A00 = 1;
                objA01 = AbstractC57417Smv.A00(abstractC58722TbZ, this, function02);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 13:
                c0ay = C0AY.A02;
                int i13 = this.A00;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                Object obj3 = this.A01;
                C56418S5m c56418S5m = (C56418S5m) this.A02;
                InterfaceC12030Wt interfaceC12030Wt = ((C58601TYz) c56418S5m.A04).A00;
                C59878TzA c59878TzA = new C59878TzA(obj3, c56418S5m, 1);
                this.A00 = 1;
                objA01 = interfaceC12030Wt.collect(c59878TzA, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 14:
                c0ay = C0AY.A02;
                int i14 = this.A00;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                TLL tll = ((C57166ShY) this.A02).A00;
                Float f = new Float(0.0f);
                U7F u7f = (U7F) this.A01;
                this.A00 = 1;
                objA01 = TLL.A00(tll, u7f, f, ((TYT) tll.A06).A00.invoke(tll.A02.A02), this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 15:
                return A03(obj, this);
            case 16:
                objA00 = C0AY.A02;
                int i15 = this.A00;
                if (i15 == 0) {
                    C0AX.A01(obj);
                    InterfaceC12090Wz interfaceC12090Wz = (InterfaceC12090Wz) this.A01;
                    OIA oia = new OIA(this.A02, 0);
                    this.A00 = 1;
                    break;
                } else {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw new C20440pp();
            case 17:
                C0AY c0ay4 = C0AY.A02;
                int i16 = this.A00;
                if (i16 == 0) {
                    C0AX.A01(obj);
                    LiveDataScopeImpl liveDataScopeImpl = new LiveDataScopeImpl(((BlockRunner) this.A02).liveData, ((C4D0) this.A01).getCoroutineContext());
                    Function2 function23 = ((BlockRunner) this.A02).block;
                    this.A00 = 1;
                    if (function23.invoke(liveDataScopeImpl, this) == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                function0 = ((BlockRunner) this.A02).onDone;
                function0.invoke();
                return C0Es.A00;
            case 18:
                c0ay = C0AY.A02;
                int i17 = this.A00;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) this.A02;
                C22412AlC c22412AlC = new C22412AlC(this.A01, 0);
                this.A00 = 1;
                objA01 = interfaceC17500kW.collect(c22412AlC, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 19:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ((LiveData) this.A02).observeForever((Observer) this.A01);
                return C0Es.A00;
            case 20:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ((LiveData) this.A02).removeObserver((Observer) this.A01);
                return C0Es.A00;
            case 21:
                return A00(obj, this);
            case 22:
                c0ay = C0AY.A02;
                int i18 = this.A00;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                Object obj4 = this.A02;
                InterfaceC17500kW interfaceC17500kW2 = (InterfaceC17500kW) this.A01;
                OIA oia2 = new OIA(obj4, 1);
                this.A00 = 1;
                objA01 = interfaceC17500kW2.collect(oia2, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 23:
                int i19 = this.A00;
                if (i19 == 0) {
                    C0AX.A01(obj);
                    CoroutineLiveData coroutineLiveData = ((LiveDataScopeImpl) this.A02).target;
                    this.A00 = 1;
                    coroutineLiveData.clearSource$lifecycle_livedata_release(this);
                } else {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                ((LiveDataScopeImpl) this.A02).target.setValue(this.A01);
                return C0Es.A00;
            case 24:
                c0ay = C0AY.A02;
                int i20 = this.A00;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                Object obj5 = this.A02;
                Function2 function24 = (Function2) this.A01;
                this.A00 = 1;
                objA01 = function24.invoke(obj5, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 25:
                c0ay = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC17500kW interfaceC17500kW3 = (InterfaceC17500kW) this.A02;
                C22412AlC c22412AlC2 = new C22412AlC(this.A01, 2);
                this.A00 = 1;
                objA01 = interfaceC17500kW3.collect(c22412AlC2, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 26:
                return A02(obj, this);
            case 27:
                c0ay2 = C0AY.A02;
                int i22 = this.A00;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                InterfaceC161867ho interfaceC161867ho = (InterfaceC161867ho) this.A01;
                TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = (TriggerBasedInvalidationTracker) this.A02;
                this.A00 = 1;
                objA00 = TriggerBasedInvalidationTracker.A00(interfaceC161867ho, triggerBasedInvalidationTracker, this);
                return objA00 != c0ay2 ? c0ay2 : objA00;
            case 28:
                c0ay2 = C0AY.A02;
                int i23 = this.A00;
                i = 1;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                function2 = (Function2) this.A01;
                obj2 = this.A02;
                this.A00 = i;
                objA00 = function2.invoke(obj2, this);
                if (objA00 != c0ay2) {
                }
                break;
            case 29:
                c0ay2 = C0AY.A02;
                int i24 = this.A00;
                i = 1;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                function2 = (Function2) this.A01;
                obj2 = ((C03G) this.A02).element;
                this.A00 = i;
                objA00 = function2.invoke(obj2, this);
                if (objA00 != c0ay2) {
                }
                break;
            case 30:
            case 34:
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                InterfaceC50574Oap interfaceC50574Oap = (InterfaceC50574Oap) this.A02;
                C24750yX.A0K(interfaceC50574Oap, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return ((Function1) this.A01).invoke(((InterfaceC50424OSc) interfaceC50574Oap).B8W());
            case 31:
            case 32:
                c0ay2 = C0AY.A02;
                int i25 = this.A00;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                Function1 function1 = (Function1) this.A01;
                this.A00 = 1;
                objA00 = function1.invoke(this);
                if (objA00 != c0ay2) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c0ay2 = C0AY.A02;
                int i26 = this.A00;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                C79B c79b = (C79B) this.A02;
                C44821L7c c44821L7c = new C44821L7c(c79b, null, (Function1) this.A01, 2, true, false);
                this.A00 = 1;
                objA00 = c79b.A06(this, c44821L7c, false);
                if (objA00 != c0ay2) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C0AY c0ay5 = C0AY.A02;
                int i27 = this.A00;
                if (i27 == 0) {
                    C0AX.A01(obj);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, 1000L) == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                C101804pE.A01();
                ((InterfaceC89424Fb) this.A01).DGA(new C45054LMv(7));
                return C0Es.A00;
            case 36:
                c0ay = C0AY.A02;
                int i28 = this.A00;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                final C4KY c4ky = (C4KY) this.A01;
                final L7n l7n = (L7n) this.A02;
                InterfaceC50428OSh interfaceC50428OSh = new InterfaceC50428OSh() { // from class: X.5Ke
                    @Override // p000X.InterfaceC50428OSh
                    @NeverInline
                    public void Bxj(Object obj6) {
                        L7n l7n2 = l7n;
                        c4ky.DGA(l7n2.A01(obj6) ? new C45054LMv(l7n2.A00()) : C111395Kh.A00);
                    }
                };
                AbstractC44830L7m abstractC44830L7m = l7n.A00;
                synchronized (abstractC44830L7m.A02) {
                    LinkedHashSet linkedHashSet = abstractC44830L7m.A03;
                    if (linkedHashSet.add(interfaceC50428OSh)) {
                        if (linkedHashSet.size() == 1) {
                            abstractC44830L7m.A00 = abstractC44830L7m.A00();
                            C101804pE.A01();
                            abstractC44830L7m.A01();
                        }
                        interfaceC50428OSh.Bxj(abstractC44830L7m.A00);
                    }
                }
                L73 l73 = new L73(11, this.A02, interfaceC50428OSh);
                this.A00 = 1;
                objA01 = AbstractC85313yE.A00(this, l73, c4ky);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay2 = C0AY.A02;
                int i29 = this.A00;
                try {
                    if (i29 == 0) {
                        C0AX.A01(obj);
                        ListenableFuture listenableFuture = (ListenableFuture) this.A02;
                        this.A00 = 1;
                        obj = AbstractC46997MZt.A00(listenableFuture, this);
                        if (obj == c0ay2) {
                            return c0ay2;
                        }
                    } else {
                        if (i29 != 1) {
                            if (i29 != 2) {
                                throw AnonymousClass001.A0N();
                            }
                            C0AX.A01(obj);
                            return obj;
                        }
                        C0AX.A01(obj);
                    }
                    IInterface iInterface = (IInterface) obj;
                    InterfaceC50430OSj interfaceC50430OSj = (InterfaceC50430OSj) this.A01;
                    this.A00 = 2;
                    objA00 = RemoteExecuteKt.A01(iInterface, interfaceC50430OSj, this);
                    if (objA00 != c0ay2) {
                    }
                } finally {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c0ay = C0AY.A02;
                int i30 = this.A00;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                Function3 function3 = (Function3) this.A02;
                Object obj6 = this.A01;
                C23221AzF c23221AzF = C23221AzF.A00;
                this.A00 = 1;
                objA01 = function3.invoke(obj6, c23221AzF, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                objA00 = obj;
                C0AY c0ay6 = C0AY.A02;
                int i31 = this.A00;
                if (i31 == 0) {
                    C0AX.A01(obj);
                    Object obj7 = ((C27564Cxf) this.A02).A00.get();
                    C24750yX.A0C(obj7);
                    CP7 cp7A00 = CZX.A00((Throwable) this.A01);
                    Throwable th = (Throwable) this.A01;
                    this.A00 = 1;
                    objA00 = AbstractC27653CzO.A00(cp7A00, th, (List) obj7, this);
                    if (objA00 == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i31 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                if (objA00 == null) {
                    return this.A01;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return A04(obj, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c0ay = C0AY.A02;
                int i32 = this.A00;
                if (i32 != 0) {
                    if (i32 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                SignInWithGoogleFetchHelper signInWithGoogleFetchHelper = (SignInWithGoogleFetchHelper) this.A02;
                Context context = (Context) this.A01;
                this.A00 = 1;
                objA01 = signInWithGoogleFetchHelper.fetchSignInWithGoogleCredentials(context, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                Object objA0c = AbstractC44810L6p.A0c(CallerContext.A06(C49186Nit.class), (C49493NpK) C273418w.A0D(((C49024NfE) this.A02).A01), (C1UK) C273418w.A0D(((C49024NfE) this.A02).A04), this.A01);
                C24750yX.A0C(objA0c);
                return objA0c;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                NJ8.A00((EnumC46581MGk) this.A02, (NG9) this.A01);
                return C0Es.A00;
            case 44:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                if (NQJ.A0I((LJ5) this.A02)) {
                    function0 = (Function0) this.A01;
                    function0.invoke();
                }
                return C0Es.A00;
            case 45:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ((CompletableFuture) this.A01).complete(Boolean.valueOf(NQJ.A0I((LJ5) this.A02)));
                return C0Es.A00;
            case 46:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                NHB.A00((LJ5) this.A02, (NG9) this.A01);
                return C0Es.A00;
            case 47:
                c0ay = C0AY.A02;
                int i33 = this.A00;
                if (i33 != 0) {
                    if (i33 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                RecentTabsDataProvider recentTabsDataProvider = ((C45045LLn) this.A02).A01;
                this.A00 = 1;
                objA01 = recentTabsDataProvider.A03(this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c0ay = C0AY.A02;
                int i34 = this.A00;
                if (i34 != 0) {
                    if (i34 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                RecentTabsDataProvider recentTabsDataProvider2 = ((C45045LLn) this.A02).A01;
                MFW mfw = (MFW) this.A01;
                this.A00 = 1;
                objA01 = recentTabsDataProvider2.A01(mfw, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 49:
                C0AY c0ay7 = C0AY.A02;
                int i35 = this.A00;
                if (i35 == 0) {
                    C0AX.A01(obj);
                    InterfaceC12090Wz interfaceC12090Wz2 = (InterfaceC12090Wz) this.A02;
                    OIA oia3 = new OIA(this.A01, 6);
                    this.A00 = 1;
                    if (interfaceC12090Wz2.collect(oia3, this) == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i35 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw new C20440pp();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public L74(InterfaceC09350Kg interfaceC09350Kg, Object obj, int i) {
        super(2, interfaceC09350Kg);
        this.f2630$t = i;
        this.A01 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public L74(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2630$t = i;
        this.A02 = obj;
    }
}
