package p000X;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.2sk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62762sk implements InterfaceC883549s {

    /* renamed from: $t */
    public final int f196$t;
    public final Object A00;

    public C62762sk(Object obj, int i) {
        this.f196$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC883549s
    public C2K7 ABU(C49442Fu c49442Fu, Object obj, Object obj2) {
        Object objInvoke;
        if (this.f196$t != 0) {
            C24750yX.A0G(c49442Fu, 0);
            C24750yX.A0G(obj, 1);
            objInvoke = ((Function3) this.A00).invoke(c49442Fu, obj, obj2);
        } else {
            C24750yX.A0G(c49442Fu, 1);
            C24750yX.A0G(obj, 1);
            objInvoke = ((Function2) this.A00).invoke(c49442Fu, obj);
        }
        return (C2K7) objInvoke;
    }

    @Override // p000X.InterfaceC883549s
    public boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        return this.f196$t != 0 ? (C2HV.A02(obj3, obj4) && C2HV.A02(obj, obj2)) ? false : true : !C2HV.A02(obj, obj2);
    }
}
