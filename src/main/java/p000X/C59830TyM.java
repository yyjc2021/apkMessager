package p000X;

import android.os.Parcel;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.foundation.gestures.UpdatableAnimationState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Recomposer;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.TyM, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59830TyM implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3443$t;
    public final Object A00;
    public final Object A01;

    public C59830TyM(Function1 function1, Function1 function12, int i) {
        this.f3443$t = i;
        if (18 - i != 0) {
            this.A00 = function1;
            this.A01 = function12;
        } else {
            this.A00 = function1;
            this.A01 = function12;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ab  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        Object obj2;
        int i;
        C58630Ta3 c58630Ta3;
        C0Es c0Es;
        long j;
        TUX tux;
        AbstractC58758TcA abstractC58758TcA;
        boolean z;
        int iA01;
        float f;
        Function1 function1;
        TNS tns;
        switch (this.f3443$t) {
            case 0:
                C57258Sjq c57258Sjq = (C57258Sjq) this.A00;
                Object obj3 = this.A01;
                c57258Sjq.A03.A0E(obj3);
                MutableState.A01(c57258Sjq.A02, true);
                return new C58608TZg(obj3, c57258Sjq, 0);
            case 1:
                C58403TDi c58403TDi = (C58403TDi) obj;
                ((Function2) this.A00).invoke(c58403TDi.A06.getValue(), ((TYT) ((InterfaceC60042U5c) this.A01)).A00.invoke(c58403TDi.A02));
                return C0Es.A00;
            case 2:
                ((C58601TYz) ((InterfaceC60160UBq) this.A00)).A00.DG3(this.A01);
                return C0Es.A00;
            case 3:
                ((TEO) this.A00).A00.A0G(this.A01);
                return C0Es.A00;
            case 4:
                ((U7K) this.A00).CuB(((ScrollingLogic) this.A01).A04(((S46) obj).A00), 1);
                return C0Es.A00;
            case 5:
                UpdatableAnimationState updatableAnimationState = (UpdatableAnimationState) this.A00;
                Function1 function12 = (Function1) this.A01;
                float f2 = updatableAnimationState.A00;
                updatableAnimationState.A00 = 0.0f;
                function12.invoke(Float.valueOf(f2));
                return C0Es.A00;
            case 6:
                S5s s5s = (S5s) this.A00;
                tux = (TUX) this.A01;
                abstractC58758TcA = (AbstractC58758TcA) obj;
                z = s5s.A02;
                iA01 = AbstractC58547TNg.A01(abstractC58758TcA, s5s.A00);
                f = s5s.A01;
                int iA012 = AbstractC58547TNg.A01(abstractC58758TcA, f);
                if (z) {
                    abstractC58758TcA.A06(tux, 0.0f, iA01, iA012);
                } else {
                    AbstractC58758TcA.A01(abstractC58758TcA, tux, iA01, iA012);
                }
                return C0Es.A00;
            case 7:
                C56422S5u c56422S5u = (C56422S5u) this.A00;
                tux = (TUX) this.A01;
                abstractC58758TcA = (AbstractC58758TcA) obj;
                z = c56422S5u.A04;
                iA01 = AbstractC58547TNg.A01(abstractC58758TcA, c56422S5u.A02);
                f = c56422S5u.A03;
                int iA0122 = AbstractC58547TNg.A01(abstractC58758TcA, f);
                if (z) {
                }
                return C0Es.A00;
            case 8:
                C58630Ta3 c58630Ta32 = (C58630Ta3) this.A00;
                obj2 = this.A01;
                c58630Ta32.A00.A09(obj2);
                i = 1;
                c58630Ta3 = c58630Ta32;
                return new C58608TZg(c58630Ta3, obj2, i);
            case 9:
                return new C58630Ta3((U99) this.A01, (UAR) this.A00, (Map) obj);
            case 10:
                C58426TEu c58426TEu = (C58426TEu) this.A00;
                function1 = (Function1) this.A01;
                if (c58426TEu != null) {
                    c58426TEu.A00.D60(obj);
                }
                if (function1 != null) {
                    function1.invoke(obj);
                }
                return C0Es.A00;
            case 11:
                AbstractC58758TcA abstractC58758TcA2 = (AbstractC58758TcA) obj;
                ArrayList arrayListA00 = TSQ.A00((List) this.A00, ((C58694Tb6) this.A01).A00);
                if (arrayListA00 != null) {
                    int size = arrayListA00.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        C03R c03r = (C03R) arrayListA00.get(i2);
                        TUX tux2 = (TUX) c03r.first;
                        Function0 function0 = (Function0) c03r.second;
                        abstractC58758TcA2.A07(tux2, 0.0f, function0 != null ? ((C58542TMw) function0.invoke()).A00 : 0L);
                    }
                }
                return C0Es.A00;
            case 12:
                C58426TEu c58426TEu2 = (C58426TEu) this.A00;
                TSL tsl = (TSL) this.A01;
                InterfaceC60175UCf interfaceC60175UCf = (InterfaceC60175UCf) obj;
                C59557TsM c59557TsM = c58426TEu2.A03;
                TNS tns2 = (TNS) c58426TEu2.A00.getValue();
                if (C24750yX.areEqual(c59557TsM, tns2 != null ? tns2.A04.A03 : null) && (tns = (TNS) c58426TEu2.A00.getValue()) != null) {
                    int iA013 = tns.A03.A01(r2.A02 - 1);
                    int i3 = tsl.A01;
                    TSL tsl2 = i3 < iA013 ? new TSL(tsl.A02, tsl.A03, i3, Math.min(tsl.A00, iA013)) : null;
                    if (tsl2 != null) {
                        int i4 = tsl2.A01;
                        int i5 = tsl2.A00;
                        C58657TaU c58657TaUA06 = tns.A06(i4, i5);
                        TNO tnoA05 = tns.A05(i4);
                        int i6 = i5 - 1;
                        c58657TaUA06.A01(AbstractC56225RyY.A0O(tns.A03(i4) == tns.A03(i6) ? Math.min(tns.A05(i6).A01, tnoA05.A01) : 0.0f, tnoA05.A03) ^ (-9223372034707292160L));
                        interfaceC60175UCf.D4Z(new C58659TaW(c58657TaUA06));
                        interfaceC60175UCf.CxM(true);
                    }
                }
                return C0Es.A00;
            case 13:
                C58426TEu c58426TEu3 = (C58426TEu) this.A00;
                obj2 = this.A01;
                c58426TEu3.A01.add(obj2);
                i = 2;
                c58630Ta3 = c58426TEu3;
                return new C58608TZg(c58630Ta3, obj2, i);
            case 14:
                List list = (List) this.A00;
                List list2 = (List) this.A01;
                AbstractC58758TcA abstractC58758TcA3 = (AbstractC58758TcA) obj;
                if (list != null) {
                    int size2 = list.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        C03R c03r2 = (C03R) list.get(i7);
                        abstractC58758TcA3.A07((TUX) c03r2.first, 0.0f, ((C58542TMw) c03r2.second).A00);
                    }
                }
                if (list2 != null) {
                    int size3 = list2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        C03R c03r3 = (C03R) list2.get(i8);
                        TUX tux3 = (TUX) c03r3.first;
                        Function0 function02 = (Function0) c03r3.second;
                        abstractC58758TcA3.A07(tux3, 0.0f, function02 != null ? ((C58542TMw) function02.invoke()).A00 : 0L);
                    }
                }
                return C0Es.A00;
            case 15:
                C58390TCq c58390TCq = (C58390TCq) this.A01;
                Object obj4 = c58390TCq.A03;
                Object obj5 = this.A00;
                synchronized (obj4) {
                    c58390TCq.A00.remove(obj5);
                }
                return C0Es.A00;
            case 16:
                Recomposer recomposer = (Recomposer) this.A00;
                Throwable th = (Throwable) this.A01;
                Throwable th2 = (Throwable) obj;
                C0WC c0wc = Recomposer.A0Q;
                synchronized (recomposer.A0A) {
                    if (th == null) {
                        th = null;
                    } else if (th2 != null) {
                        if (th2 instanceof CancellationException) {
                            th2 = null;
                        }
                        if (th2 != null) {
                            AbstractC22810u3.A01(th, th2);
                        }
                    }
                    recomposer.A0B = th;
                    recomposer.A0L.D60(SUM.A06);
                    c0Es = C0Es.A00;
                }
                return c0Es;
            case 17:
                InterfaceC60165UBv interfaceC60165UBv = (InterfaceC60165UBv) this.A00;
                C2JQ c2jq = (C2JQ) this.A01;
                C0WC c0wc2 = Recomposer.A0Q;
                interfaceC60165UBv.Clb(obj);
                if (c2jq != null) {
                    c2jq.A0C(obj);
                }
                return C0Es.A00;
            case 18:
                C59569Tsc c59569Tsc = (C59569Tsc) obj;
                synchronized (TWG.A08) {
                    j = TWG.A00;
                    TWG.A00 = j + 1;
                }
                return new S5M(c59569Tsc, (Function1) this.A00, (Function1) this.A01, j);
            case 19:
            case 20:
            default:
                Function1 function13 = (Function1) this.A00;
                function1 = (Function1) this.A01;
                C58531TMa c58531TMa = TWG.A05;
                function13.invoke(obj);
                function1.invoke(obj);
                return C0Es.A00;
            case 21:
                return ((Parcel) this.A00).readValue((ClassLoader) this.A01);
            case 22:
                ((C42911uX) this.A00).DGa(null);
                return C0Es.A00;
        }
    }

    @NeverInline
    public C59830TyM(Object obj, Object obj2, int i) {
        this.f3443$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }
}
