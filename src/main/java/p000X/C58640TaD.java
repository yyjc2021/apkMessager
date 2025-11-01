package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.TaD, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58640TaD implements UCC {
    public UCC A00;
    public UCC A01;

    @Override // p000X.UCC
    public boolean A8A(Function1 function1) {
        return this.A01.A8A(function1) && this.A00.A8A(function1);
    }

    @Override // p000X.UCC
    public Object AVB(Object obj, Function2 function2) {
        return this.A00.AVB(this.A01.AVB(obj, function2), function2);
    }

    @Override // p000X.UCC
    public /* synthetic */ UCC DEr(UCC ucc) {
        return AbstractC57382SmM.A00(this, ucc);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C58640TaD)) {
            return false;
        }
        C58640TaD c58640TaD = (C58640TaD) obj;
        return C24750yX.areEqual(this.A01, c58640TaD.A01) && C24750yX.areEqual(this.A00, c58640TaD.A00);
    }

    public int hashCode() {
        return this.A01.hashCode() + C18N.A06(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0O((String) AVB("", U4D.A00), '[', ']');
    }
}
