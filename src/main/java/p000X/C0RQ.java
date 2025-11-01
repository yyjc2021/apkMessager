package p000X;

import java.io.Serializable;

/* renamed from: X.0RQ */
/* loaded from: classes.dex */
public abstract class C0RQ implements C0RP, Serializable {
    public final int arity;

    @Override // p000X.C0RP
    public int getArity() {
        return this.arity;
    }

    public C0RQ(int i) {
        this.arity = i;
    }

    public String toString() {
        String strA00 = C0w5.A00(this);
        C24750yX.A0C(strA00);
        return strA00;
    }
}
