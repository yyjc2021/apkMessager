package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.5ms */
/* loaded from: classes4.dex */
public final class C120895ms implements InterfaceC881248q {
    public final C41681s6 A00;
    public final C120905mt A01 = new C120905mt();

    public C120895ms(C41681s6 c41681s6) {
        this.A00 = c41681s6;
    }

    public static final void A00(C1GB c1gb, C120895ms c120895ms) {
        A01(c1gb, c120895ms, null, null, false, true);
    }

    public static final void A01(C1GB c1gb, C120895ms c120895ms, Integer num, Object obj, boolean z, boolean z2) {
        c120895ms.A01.A01(c1gb, num, obj, z, z2);
    }

    public static final void A02(C1GB c1gb, C120895ms c120895ms, Object obj) {
        A01(c1gb, c120895ms, null, obj, false, true);
    }

    public static final void A03(C120895ms c120895ms, Iterable iterable, Function1 function1, Function1 function12, Function1 function13, Function2 function2) {
        C24750yX.A0G(iterable, 0);
        C120955my c120955my = new C120955my(c120895ms.A00);
        for (Object obj : iterable) {
            c120895ms.A01.A01((C1GB) function2.invoke(c120955my, obj), function13 != null ? (Integer) function13.invoke(obj) : null, function1.invoke(obj), false, function12 != null ? AnonymousClass001.A1U(function12.invoke(obj)) : false);
        }
    }

    public static final void A04(C120895ms c120895ms, Iterable iterable, Function1 function1, Function2 function2) {
        A03(c120895ms, iterable, function1, null, null, function2);
    }

    public static final void A05(C120895ms c120895ms, Object obj, Function1 function1, Object[] objArr, boolean z) {
        c120895ms.A01.A03(obj, new C22532AnB(14, function1, c120895ms), objArr, -1.0f, z);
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
