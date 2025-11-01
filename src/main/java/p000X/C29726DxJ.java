package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.DxJ */
/* loaded from: classes6.dex */
public final class C29726DxJ extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1536$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29726DxJ(int i, int i2, Object obj, Object obj2, boolean z) {
        super(1);
        this.f1536$t = i2;
        this.A02 = obj;
        this.A00 = i;
        this.A03 = z;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0046  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        E8Q e8q;
        int i;
        if (this.f1536$t != 0) {
            IO6 io6 = (IO6) this.A02;
            io6.A06.A03((C22641Ap3) this.A01, this.A00, this.A03, io6.A07.A1T());
        } else {
            C25012Bp3 c25012Bp3 = (C25012Bp3) this.A02;
            int i2 = this.A00;
            boolean z = this.A03;
            C2JG c2jg = (C2JG) this.A01;
            float f = C25012Bp3.A05;
            int iIntValue = c25012Bp3.A02.intValue();
            if (iIntValue != 1) {
                i = iIntValue == 2 ? 11 : 10;
                e8q = c25012Bp3.A00;
                if (e8q != null) {
                    e8q.CAI(i2, !z);
                }
            }
            c2jg.A05(new C22397Akx(i2, i));
            e8q = c25012Bp3.A00;
            if (e8q != null) {
            }
        }
        return C0Es.A00;
    }
}
