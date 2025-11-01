package p000X;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* renamed from: X.37S, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C37S extends C37O implements C4IN, Serializable {
    public static final long serialVersionUID = 1;
    public transient C4IN A00;

    private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
        in.defaultReadObject();
        this.A00 = A03().A01(this.loader);
    }

    private Object readResolve() {
        return this.A00;
    }

    @Override // p000X.C4IN
    public Object BLi(Object key) {
        return this.A00.BLi(key);
    }

    @Override // p000X.C4IN
    public void Clq(Object key) {
        this.A00.Clq(key);
    }

    @Override // p000X.C4IN, com.google.common.base.Function
    public Object apply(Object key) {
        return this.A00.apply(key);
    }

    @Override // p000X.C4IN
    public Object get(Object key) {
        return this.A00.get(key);
    }
}
