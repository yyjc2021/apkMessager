package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.4MF, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4MF extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f346$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4MF(int i, Object obj, Object obj2, Object obj3) {
        super(0);
        this.f346$t = i;
        this.A02 = obj;
        this.A00 = obj2;
        this.A01 = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        int i = this.f346$t;
        Object obj = this.A02;
        if (i != 0) {
            ((AbstractC24230xQ) obj).A02(this.A00, this.A01);
        } else {
            ((Function2) ((C0K0) obj)).invoke(this.A00, this.A01);
        }
        return C0Es.A00;
    }
}
