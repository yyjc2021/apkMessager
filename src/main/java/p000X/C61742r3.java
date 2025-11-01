package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.2r3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61742r3 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f105$t = 0;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61742r3(C48M c48m, Function2 function2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.A04 = c48m;
        this.A03 = function2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        if (this.f105$t == 0) {
            return new C61742r3((C48M) this.A04, (Function2) this.A03, interfaceC09350Kg, 0);
        }
        C61742r3 c61742r3 = new C61742r3((Lifecycle) this.A01, (Lifecycle.State) this.A04, (Function2) this.A03, interfaceC09350Kg, 1);
        c61742r3.A02 = obj;
        return c61742r3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C61742r3) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws Throwable {
        C48M c48m;
        Object obj2;
        int i = this.f105$t;
        C0AY c0ay = C0AY.A02;
        if (i != 0) {
            int i2 = this.A00;
            if (i2 == 0) {
                C0AX.A01(obj);
                C4D0 c4d0 = (C4D0) this.A02;
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                C42651u4 c42651u4 = ((C42651u4) AbstractC42631u1.A00).A01;
                RepeatOnLifecycleKt$repeatOnLifecycle$3$1 repeatOnLifecycleKt$repeatOnLifecycle$3$1 = new RepeatOnLifecycleKt$repeatOnLifecycle$3$1((Lifecycle) this.A01, (Lifecycle.State) this.A04, c4d0, (Function2) this.A03, null);
                this.A00 = 1;
                if (AbstractC42681u7.A00(this, c42651u4, repeatOnLifecycleKt$repeatOnLifecycle$3$1) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
            return C0Es.A00;
        }
        int i3 = this.A00;
        try {
            if (i3 == 0) {
                C0AX.A01(obj);
                c48m = (C48M) this.A04;
                obj2 = this.A03;
                this.A01 = c48m;
                this.A02 = obj2;
                this.A00 = 1;
                if (c48m.Bej(this) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i3 != 1) {
                    c48m = (C48M) this.A01;
                    try {
                        C0AX.A01(obj);
                        C0Es c0Es = C0Es.A00;
                        c48m.DGa(null);
                        return c0Es;
                    } catch (Throwable th) {
                        th = th;
                        c48m.DGa(null);
                        throw th;
                    }
                }
                obj2 = this.A02;
                c48m = (C48M) this.A01;
                C0AX.A01(obj);
            }
            L74 l74 = new L74((InterfaceC09350Kg) null, obj2, 24);
            this.A01 = c48m;
            this.A02 = null;
            this.A00 = 2;
            if (AbstractC42831uN.A00(this, l74) == c0ay) {
                return c0ay;
            }
            C0Es c0Es2 = C0Es.A00;
            c48m.DGa(null);
            return c0Es2;
        } catch (Throwable th2) {
            th = th2;
            c48m.DGa(null);
            throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61742r3(Lifecycle lifecycle, Lifecycle.State state, Function2 function2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.A01 = lifecycle;
        this.A04 = state;
        this.A03 = function2;
    }
}
