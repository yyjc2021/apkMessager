package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.K9b, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42477K9b implements C4JQ {

    /* renamed from: $t */
    public final int f2378$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C42477K9b(int i, Object obj, Object obj2, Object obj3) {
        this.f2378$t = i;
        this.A02 = obj;
        this.A01 = obj3;
        this.A00 = obj2;
    }

    @Override // p000X.C4JQ
    public final void CdD(C45441zC c45441zC) {
        if (this.f2378$t != 0) {
            AbstractC42311tU.A00();
            ((Function2) ((C0K0) this.A02)).invoke(this.A00, ((C45441zC) this.A01).A00);
            return;
        }
        C45441zC c45441zC2 = (C45441zC) this.A02;
        C22518Amw c22518Amw = (C22518Amw) this.A01;
        c45441zC2.A00(((Function1) c22518Amw.A00).invoke(((C45441zC) this.A00).A00));
    }
}
