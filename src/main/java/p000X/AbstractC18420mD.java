package p000X;

import java.util.Iterator;

/* renamed from: X.0mD */
/* loaded from: classes.dex */
public abstract class AbstractC18420mD implements Iterator, C0SI {
    public int A00;
    public Object A01;

    public abstract void A00();

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i = this.A00;
        if (i == 0) {
            this.A00 = 3;
            A00();
            if (this.A00 == 1) {
                return true;
            }
        } else {
            if (i == 1) {
                return true;
            }
            if (i != 2) {
                throw AnonymousClass001.A0L("hasNext called when the iterator is in the FAILED state.");
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0011, code lost:
    
        if (r4.A00 == 1) goto L20;
     */
    @Override // java.util.Iterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object next() {
        int i = this.A00;
        if (i != 1) {
            if (i != 2) {
                this.A00 = 3;
                A00();
            }
            throw AnonymousClass001.A14();
        }
        this.A00 = 0;
        return this.A01;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
