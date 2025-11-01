package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;

/* renamed from: X.2vs */
/* loaded from: classes2.dex */
public final class C64382vs implements InterfaceC883549s {

    /* renamed from: $t */
    public final int f273$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C64382vs(int i, Object obj, Object obj2, Object obj3) {
        this.f273$t = i;
        this.A01 = obj3;
        this.A02 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.InterfaceC883549s
    public C2K7 ABU(C49442Fu c49442Fu, Object obj, Object obj2) {
        C4MF c4mf;
        if (this.f273$t != 0) {
            C24750yX.A0G(c49442Fu, 1);
            C24750yX.A0G(obj, 1);
            AbstractC24230xQ abstractC24230xQ = (AbstractC24230xQ) this.A01;
            abstractC24230xQ.A02(obj, this.A02);
            c4mf = new C4MF(1, abstractC24230xQ, obj, this.A00);
        } else {
            C24750yX.A0G(c49442Fu, 1);
            C24750yX.A0G(obj, 1);
            C0K0 c0k0 = (C0K0) this.A01;
            ((Function2) c0k0).invoke(obj, this.A02);
            c4mf = new C4MF(0, c0k0, obj, this.A00);
        }
        return new C2K7(c4mf);
    }

    @Override // p000X.InterfaceC883549s
    public boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        return !C2HV.A02(obj, obj2);
    }
}
