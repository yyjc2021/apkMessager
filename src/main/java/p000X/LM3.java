package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class LM3 extends C4NQ {
    public int A00;
    public Function1 A01;

    @Override // p000X.C4NQ
    public int A00(int i) {
        Object objInvoke = this.A01.invoke(Integer.valueOf(i));
        if (C24750yX.areEqual(objInvoke, LVC.A00)) {
            return 1;
        }
        if (C24750yX.areEqual(objInvoke, LVB.A00)) {
            return this.A00;
        }
        throw C18N.A16();
    }
}
