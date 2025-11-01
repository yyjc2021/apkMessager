package p000X;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;

/* renamed from: X.5Nu, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5Nu extends AnonymousClass794 {
    public final HOW A00;
    public final HOW A01;
    public final InterfaceC163977lN A02;
    public final InterfaceC163977lN A03;
    public final AtomicReference A04;
    public final AtomicReference A05;
    public final AtomicReference A06;
    public final Function2 A07;

    public C5Nu(InterfaceC163977lN interfaceC163977lN, InterfaceC163977lN interfaceC163977lN2, Function2 function2) {
        C24750yX.A0G(interfaceC163977lN, 1);
        C24750yX.A0G(interfaceC163977lN2, 2);
        this.A02 = interfaceC163977lN;
        this.A03 = interfaceC163977lN2;
        this.A07 = function2;
        this.A04 = new AtomicReference();
        this.A05 = new AtomicReference();
        this.A06 = new AtomicReference();
        this.A00 = new C187278rV(this, 3);
        this.A01 = new C187278rV(this, 4);
    }

    public static final void A00(C5Nu c5Nu) {
        C02M.A05("DataSource.combine", -314054332);
        try {
            Object objInvoke = c5Nu.A07.invoke(c5Nu.A04.get(), c5Nu.A05.get());
            C02M.A00(-1107293909);
            AtomicReference atomicReference = c5Nu.A06;
            if (C24750yX.areEqual(objInvoke, atomicReference)) {
                return;
            }
            atomicReference.set(objInvoke);
            c5Nu.A09(objInvoke);
        } catch (Throwable th) {
            C02M.A00(-809988053);
            throw th;
        }
    }
}
