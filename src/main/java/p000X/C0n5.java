package p000X;

import java.util.ListIterator;

/* renamed from: X.0n5 */
/* loaded from: classes.dex */
public final class C0n5 extends C07680Bv implements ListIterator, C0SI {
    public final /* synthetic */ AbstractC19080nT A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0n5(AbstractC19080nT abstractC19080nT, int i) {
        super(abstractC19080nT);
        this.A00 = abstractC19080nT;
        AbstractC18550mR.A01(i, abstractC19080nT.size());
        super.A00 = i;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return super.A00 > 0;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return super.A00;
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return super.A00 - 1;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw AnonymousClass001.A14();
        }
        AbstractC19080nT abstractC19080nT = this.A00;
        int i = super.A00 - 1;
        super.A00 = i;
        return abstractC19080nT.get(i);
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw AnonymousClass002.A0B();
    }
}
