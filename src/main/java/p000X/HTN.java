package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public abstract class HTN implements InterfaceC44594KzE {
    public final InterfaceC44594KzE A03;
    public final Object A01 = AnonymousClass001.A0S();
    public Function1 A00 = new HV9(this, 18);
    public final Function0 A02 = new HZH(this, 35);
    public final Function1 A04 = new HV9(this, 19);
    public final Function1 A05 = new HV9(this, 20);

    public HTN(InterfaceC44594KzE interfaceC44594KzE) {
        this.A03 = interfaceC44594KzE;
    }

    public static C80023nd A00(HTN htn) {
        return (C80023nd) htn.AqB().invoke();
    }

    @Override // p000X.InterfaceC44594KzE
    public abstract Function0 AqB();

    @Override // p000X.InterfaceC44594KzE
    public Object getState() {
        return AqB().invoke();
    }
}
