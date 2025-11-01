package p000X;

import java.util.RandomAccess;

/* renamed from: X.0nb */
/* loaded from: classes.dex */
public final class C19160nb<E> extends AbstractC19080nT<E> implements RandomAccess {
    public int A00;
    public int A01;
    public AbstractC19080nT A02;

    @Override // p000X.AbstractC18270lw
    public int A08() {
        return this.A00;
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public Object get(int i) {
        AbstractC18550mR.A00(i, this.A00);
        return this.A02.get(this.A01 + i);
    }
}
