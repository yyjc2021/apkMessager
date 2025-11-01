package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8qV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186718qV extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f455$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186718qV(int i, Object obj, Object obj2, boolean z) {
        super(0);
        this.f455$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f455$t == 0) {
            return new C28497Dbn((List) this.A00, this.A02, ((C149256xQ) ((C186848qi) this.A01).A07).A0P);
        }
        return new C86L(C165847oo.A00, ((C140626hx) this.A01).Af7(), (InterfaceC22135AgL) ((C0K4) this.A00).getValue(), this.A02);
    }
}
