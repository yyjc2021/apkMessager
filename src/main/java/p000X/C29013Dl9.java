package p000X;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dl9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29013Dl9 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1433$t;
    public int A00;
    public final int A01;
    public final int A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29013Dl9(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i, int i2, int i3) {
        super(2, interfaceC09350Kg);
        this.f1433$t = i3;
        this.A03 = obj;
        this.A01 = i;
        this.A02 = i2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2 = this.f1433$t;
        Object obj2 = this.A03;
        int i3 = this.A01;
        int i4 = this.A02;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 6;
                break;
            case 7:
                i = 7;
                break;
            default:
                i = 8;
                break;
        }
        return new C29013Dl9(obj2, interfaceC09350Kg, i3, i4, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29013Dl9) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        int i;
        InterfaceC17500kW interfaceC17500kW;
        Function2 c29024Dlm;
        int i2;
        Fragment fragment;
        Lifecycle.State state;
        int i3;
        int i4;
        InterfaceC09350Kg interfaceC09350Kg;
        int i5;
        C29013Dl9 c29013Dl9;
        Object objA00;
        switch (this.f1433$t) {
            case 0:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                LazyListState lazyListState = (LazyListState) this.A03;
                int i6 = this.A01;
                int i7 = this.A02;
                TRp tRp = lazyListState.A09;
                if (tRp.A03.Atu() != i6 || tRp.A04.Atu() != i7) {
                    TS9 ts9 = lazyListState.A0C;
                    TS9.A01(ts9);
                    ts9.A00 = null;
                }
                TRp.A00(tRp, i6, i7);
                tRp.A00 = null;
                InterfaceC60090U7k interfaceC60090U7k = lazyListState.A02;
                if (interfaceC60090U7k != null) {
                    interfaceC60090U7k.AVO();
                }
                return C0Es.A00;
            case 1:
                c0ay = C0AY.A02;
                i = 1;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5S b5s = (B5S) this.A03;
                    interfaceC17500kW = AbstractC22353AkE.A0Z(b5s.A09).A0N;
                    c29024Dlm = new C29024Dlm(b5s, null, this.A01, this.A02, 0);
                    this.A00 = i;
                    objA00 = C0B1.A00(this, c29024Dlm, interfaceC17500kW);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 2:
                c0ay = C0AY.A02;
                i2 = 1;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    fragment = (Fragment) this.A03;
                    state = Lifecycle.State.CREATED;
                    c29013Dl9 = new C29013Dl9(fragment, null, this.A01, this.A02, 1);
                    this.A00 = i2;
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29013Dl9, this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                i = 1;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5H b5h = (B5H) this.A03;
                    interfaceC17500kW = AbstractC22353AkE.A0Z(b5h.A07).A0c;
                    c29024Dlm = new C29017DlM(b5h, null, this.A01, this.A02, 0);
                    this.A00 = i;
                    objA00 = C0B1.A00(this, c29024Dlm, interfaceC17500kW);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 4:
                c0ay = C0AY.A02;
                i2 = 1;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    fragment = (Fragment) this.A03;
                    state = Lifecycle.State.CREATED;
                    i3 = this.A01;
                    i4 = this.A02;
                    interfaceC09350Kg = null;
                    i5 = 3;
                    c29013Dl9 = new C29013Dl9(fragment, interfaceC09350Kg, i3, i4, i5);
                    this.A00 = i2;
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29013Dl9, this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 5:
                c0ay = C0AY.A02;
                i = 1;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5I b5i = (B5I) this.A03;
                    interfaceC17500kW = AbstractC22353AkE.A0Z(b5i.A07).A0d;
                    c29024Dlm = new C29017DlM(b5i, null, this.A01, this.A02, 1);
                    this.A00 = i;
                    objA00 = C0B1.A00(this, c29024Dlm, interfaceC17500kW);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 6:
                c0ay = C0AY.A02;
                i2 = 1;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    fragment = (Fragment) this.A03;
                    state = Lifecycle.State.CREATED;
                    i3 = this.A01;
                    i4 = this.A02;
                    interfaceC09350Kg = null;
                    i5 = 5;
                    c29013Dl9 = new C29013Dl9(fragment, interfaceC09350Kg, i3, i4, i5);
                    this.A00 = i2;
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29013Dl9, this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 7:
                c0ay = C0AY.A02;
                i = 1;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5J b5j = (B5J) this.A03;
                    interfaceC17500kW = AbstractC22353AkE.A0Z(b5j.A08).A0K;
                    c29024Dlm = new C29024Dlm(b5j, null, this.A01, this.A02, 1);
                    this.A00 = i;
                    objA00 = C0B1.A00(this, c29024Dlm, interfaceC17500kW);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            default:
                c0ay = C0AY.A02;
                i2 = 1;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    fragment = (Fragment) this.A03;
                    state = Lifecycle.State.CREATED;
                    i3 = this.A01;
                    i4 = this.A02;
                    interfaceC09350Kg = null;
                    i5 = 7;
                    c29013Dl9 = new C29013Dl9(fragment, interfaceC09350Kg, i3, i4, i5);
                    this.A00 = i2;
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29013Dl9, this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
        }
    }
}
