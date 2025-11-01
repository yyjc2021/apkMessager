package p000X;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes8.dex */
public final class KF3 implements E8X {

    /* renamed from: $t */
    public final int f2408$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public KF3(Object obj, Object obj2, String str, int i) {
        this.f2408$t = i;
        this.A02 = str;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.E8X
    public final void Buc() {
        C10E c10eA05;
        Object obj;
        int i = this.f2408$t;
        Intent intentA0D = AbstractC93734aB.A0D(C0C4.A04(this.A02));
        if (i != 0) {
            c10eA05 = AbstractC36435HSq.A10(((C38949Ict) this.A00).A01).A02();
            obj = this.A01;
        } else {
            c10eA05 = ((C06I) C273418w.A0D(((C38951Icv) this.A01).A03)).A05();
            obj = this.A00;
        }
        c10eA05.A0B((Context) obj, intentA0D);
    }
}
