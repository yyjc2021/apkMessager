package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.2x2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65032x2 implements InterfaceC88814Cc {

    /* renamed from: $t */
    public final int f286$t;
    public final Object A00;

    public C65032x2(Object obj, int i) {
        this.f286$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC88814Cc
    public /* bridge */ /* synthetic */ void CBv(Object obj) {
        int i = this.f286$t;
        C24750yX.A0G(obj, 0);
        Object obj2 = this.A00;
        if (i != 0) {
            ((Function1) obj2).invoke(obj);
        } else {
            ((AbstractC62992t9) obj2).set(obj);
        }
    }
}
