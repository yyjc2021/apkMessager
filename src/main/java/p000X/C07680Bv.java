package p000X;

import java.util.Iterator;

/* renamed from: X.0Bv */
/* loaded from: classes.dex */
public class C07680Bv implements Iterator, C0SI {
    public int A00;
    public final /* synthetic */ AbstractC19080nT A01;

    public C07680Bv(AbstractC19080nT abstractC19080nT) {
        this.A01 = abstractC19080nT;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00 < this.A01.size();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        AbstractC19080nT abstractC19080nT = this.A01;
        int i = this.A00;
        this.A00 = i + 1;
        return abstractC19080nT.get(i);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
