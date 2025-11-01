package p000X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", m489f = "Delay.kt", i = {0, 0, 0, 0, 1, 1, 1}, m490l = {215, 415}, m491m = "invokeSuspend", n = {"downstream", "values", "lastValue", "timeoutMillis", "downstream", "values", "lastValue"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
/* renamed from: X.0Qv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10660Qv extends C0NU implements Function3 {
    public final /* synthetic */ InterfaceC17500kW $this_debounceInternal;
    public final /* synthetic */ Function1 $timeoutMillisSelector;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10660Qv(InterfaceC09350Kg interfaceC09350Kg, Function1 function1, InterfaceC17500kW interfaceC17500kW) {
        super(3, interfaceC09350Kg);
        this.$timeoutMillisSelector = function1;
        this.$this_debounceInternal = interfaceC17500kW;
    }

    public static /* synthetic */ C4CZ A00(Function2 function2, C4D0 c4d0) {
        return AbstractC85313yE.A01(C0AR.A00, function2, c4d0, 0);
    }

    public static final void A01(Function1 function1, C1vB c1vB, long j) {
        C1719380t c1719380t = new C1719380t(j);
        C1719480u c1719480u = C1719480u.A00;
        C07260Aa.A04(c1719480u, 3);
        C1vB.A05(new C126915yT(c1719380t, AbstractC126885yQ.A02, function1, c1719480u, AbstractC126885yQ.A00, c1vB), c1vB, false);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        C10660Qv c10660Qv = new C10660Qv((InterfaceC09350Kg) obj3, this.$timeoutMillisSelector, this.$this_debounceInternal);
        c10660Qv.L$0 = obj;
        c10660Qv.L$1 = obj2;
        return c10660Qv.invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a8 -> B:9:0x0022). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC17470kT interfaceC17470kT;
        C4CZ c4czA00;
        C03G c03g;
        C10700Qz c10700Qz;
        C1vB c1vB;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            C4D0 c4d0 = (C4D0) this.L$0;
            interfaceC17470kT = (InterfaceC17470kT) this.L$1;
            c4czA00 = A00(new C10690Qy(null, this.$this_debounceInternal), c4d0);
            c03g = new C03G();
        } else if (i == 1) {
            c10700Qz = (C10700Qz) this.L$3;
            c03g = (C03G) this.L$2;
            c4czA00 = (C4CZ) this.L$1;
            interfaceC17470kT = (InterfaceC17470kT) this.L$0;
            C0AX.A01(obj);
            c03g.element = null;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1vB.A05;
            c1vB = new C1vB(getContext());
            if (c03g.element != null) {
                A01(new C0R6(null, c03g, interfaceC17470kT), c1vB, c10700Qz.element);
            }
            c1vB.A07(new C0R0(null, c03g, interfaceC17470kT), c4czA00.B3H());
            this.L$0 = interfaceC17470kT;
            this.L$1 = c4czA00;
            this.L$2 = c03g;
            this.L$3 = null;
            this.label = 2;
            if (c1vB.A06(this) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 2) {
                throw AnonymousClass001.A0N();
            }
            c03g = (C03G) this.L$2;
            c4czA00 = (C4CZ) this.L$1;
            interfaceC17470kT = (InterfaceC17470kT) this.L$0;
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
        }
        Object obj2 = c03g.element;
        if (obj2 == AbstractC07280Ac.A00) {
            c10700Qz = new C10700Qz();
            if (obj2 != null) {
                Function1 function1 = this.$timeoutMillisSelector;
                C0AO c0ao = AbstractC07280Ac.A01;
                if (obj2 == c0ao) {
                    obj2 = null;
                }
                long jLongValue = ((Number) function1.invoke(obj2)).longValue();
                c10700Qz.element = jLongValue;
                if (jLongValue < 0) {
                    throw AnonymousClass001.A0L("Debounce timeout should not be negative");
                }
                if (jLongValue == 0) {
                    Object obj3 = c03g.element;
                    if (obj3 == c0ao) {
                        obj3 = null;
                    }
                    this.L$0 = interfaceC17470kT;
                    this.L$1 = c4czA00;
                    this.L$2 = c03g;
                    this.L$3 = c10700Qz;
                    this.label = 1;
                    if (interfaceC17470kT.emit(obj3, this) == c0ay) {
                        return c0ay;
                    }
                    c03g.element = null;
                }
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C1vB.A05;
            c1vB = new C1vB(getContext());
            if (c03g.element != null) {
            }
            c1vB.A07(new C0R0(null, c03g, interfaceC17470kT), c4czA00.B3H());
            this.L$0 = interfaceC17470kT;
            this.L$1 = c4czA00;
            this.L$2 = c03g;
            this.L$3 = null;
            this.label = 2;
            if (c1vB.A06(this) == c0ay) {
            }
            Object obj22 = c03g.element;
            if (obj22 == AbstractC07280Ac.A00) {
                return C0Es.A00;
            }
        }
    }
}
