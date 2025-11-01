package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.8q7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186488q7 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f431$t;
    public int A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186488q7(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z, boolean z2) {
        super(2, interfaceC09350Kg);
        this.f431$t = i;
        this.A02 = obj;
        this.A04 = z;
        this.A03 = z2;
        this.A01 = obj2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i = this.f431$t;
        return new C186488q7(this.A02, this.A01, interfaceC09350Kg, i != 0 ? 1 : 0, this.A04, this.A03);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C186488q7) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0046 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C79B c79b;
        boolean z;
        boolean z2;
        Function1 function1;
        InterfaceC09350Kg interfaceC09350Kg;
        int i;
        int i2 = this.f431$t;
        C0AY c0ay = C0AY.A02;
        int i3 = this.A00;
        if (i2 != 0) {
            if (i3 == 0) {
                if (obj instanceof C0AK) {
                    C0AX.A01(obj);
                }
                c79b = (C79B) this.A02;
                z = this.A04;
                z2 = this.A03;
                interfaceC09350Kg = null;
                function1 = (Function1) this.A01;
                i = 3;
                C44821L7c c44821L7c = new C44821L7c(c79b, interfaceC09350Kg, function1, i, z2, z);
                this.A00 = 1;
                Object objA06 = c79b.A06(this, c44821L7c, z);
                return objA06 != c0ay ? c0ay : objA06;
            }
            C0AX.A01(obj);
            return obj;
        }
        if (i3 == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            c79b = (C79B) this.A02;
            z = this.A04;
            z2 = this.A03;
            function1 = (Function1) this.A01;
            interfaceC09350Kg = null;
            i = 0;
            C44821L7c c44821L7c2 = new C44821L7c(c79b, interfaceC09350Kg, function1, i, z2, z);
            this.A00 = 1;
            Object objA062 = c79b.A06(this, c44821L7c2, z);
            if (objA062 != c0ay) {
            }
        }
        C0AX.A01(obj);
        return obj;
    }
}
