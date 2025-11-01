package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.2Fj */
/* loaded from: classes2.dex */
public final class C49332Fj extends C89744Gn implements C44F, C4AQ {
    public final Function1 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C49332Fj(Function1 function1) {
        super(new C1GF(null, null), C1GE.A02, null, -1);
        C24750yX.A0G(function1, 3);
        this.A00 = function1;
        super.A00.A01 = this;
    }

    @Override // p000X.C89744Gn
    public Object A00(Object obj) {
        C24750yX.A0G(obj, 0);
        return this.A00.invoke(obj);
    }

    @Override // p000X.C89744Gn
    /* renamed from: A01 */
    public boolean isEquivalentTo(C89744Gn c89744Gn) {
        if (this == c89744Gn) {
            return true;
        }
        if (c89744Gn == null || !C24750yX.areEqual(getClass(), c89744Gn.getClass())) {
            return false;
        }
        return C24750yX.areEqual(this.A00, ((C49332Fj) c89744Gn).A00);
    }

    @Override // p000X.C44F
    public Object AOy(C89744Gn c89744Gn, Object obj) {
        C24750yX.A0G(obj, 1);
        return this.A00.invoke(obj);
    }

    @Override // p000X.C4AQ
    public C44F Amq() {
        return this;
    }
}
