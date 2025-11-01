package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.655 */
/* loaded from: classes4.dex */
public final class AnonymousClass655 implements InterfaceC881248q {
    public final C41681s6 A00;
    public final C120905mt A01 = new C120905mt();

    public AnonymousClass655(C41681s6 c41681s6) {
        this.A00 = c41681s6;
    }

    public static final void A00(C1GB c1gb, AnonymousClass655 anonymousClass655, Object obj, boolean z) {
        anonymousClass655.A01.A01(c1gb, null, obj, z, false);
    }

    public static final void A01(AnonymousClass655 anonymousClass655, Iterable iterable, Function1 function1, Function1 function12, Function2 function2) {
        C24750yX.A0G(iterable, 0);
        C120955my c120955my = new C120955my(anonymousClass655.A00);
        for (Object obj : iterable) {
            anonymousClass655.A01.A03(function1.invoke(obj), new L8D(21, c120955my, function2, obj), (Object[]) function12.invoke(obj), -1.0f, false);
        }
    }

    public static final void A02(AnonymousClass655 anonymousClass655, Iterable iterable, Function1 function1, Function2 function2) {
        C24750yX.A0I(iterable, function1);
        C120955my c120955my = new C120955my(anonymousClass655.A00);
        for (Object obj : iterable) {
            anonymousClass655.A01.A02((C1GB) function2.invoke(c120955my, obj), function1.invoke(obj));
        }
    }

    public static final void A03(AnonymousClass655 anonymousClass655, Object obj, Function1 function1, Function1 function12, Function1 function13, Function2 function2) {
        anonymousClass655.A01.A03(function1.invoke(obj), new L8D(20, new C120955my(anonymousClass655.A00), function2, obj), (Object[]) function12.invoke(obj), function13 != null ? C18N.A00(function13.invoke(obj)) : -1.0f, false);
    }

    @Override // p000X.InterfaceC881248q
    public C41681s6 AgU() {
        return this.A00;
    }

    @Override // p000X.C49D
    public C41731sB BAl() {
        return AbstractC480329m.A01(this);
    }
}
