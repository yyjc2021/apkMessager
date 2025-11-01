package p000X;

import androidx.collection.MutableOrderedSetWrapper$iterator$1$iterator$1;
import androidx.collection.MutableSetWrapper$iterator$1$iterator$1;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RXW implements Iterator, C0SI {

    /* renamed from: $t */
    public final int f3213$t;
    public int A00;
    public final Object A01;
    public final Object A02;

    public RXW(C51395OsR c51395OsR) {
        this.f3213$t = 0;
        this.A02 = c51395OsR;
        this.A00 = -1;
        this.A01 = C0KN.A0E(new MutableOrderedSetWrapper$iterator$1$iterator$1(c51395OsR, this, null));
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return 2 - this.f3213$t != 0 ? ((Iterator) this.A01).hasNext() : this.A00 < ((String[]) this.A01).length;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (2 - this.f3213$t != 0) {
            return ((Iterator) this.A01).next();
        }
        int i = this.A00;
        this.A00 = i + 1;
        return new C55020RXh((Object[]) this.A02, (String[]) this.A01, i);
    }

    @Override // java.util.Iterator
    public void remove() {
        int i;
        switch (this.f3213$t) {
            case 0:
                int i2 = this.A00;
                i = -1;
                if (i2 != -1) {
                    ((C51395OsR) this.A02).A00.A07(i2);
                    break;
                } else {
                    return;
                }
            case 1:
                int i3 = this.A00;
                i = -1;
                if (i3 != -1) {
                    ((C56377S3w) this.A02).A00.A07(i3);
                    break;
                } else {
                    return;
                }
            default:
                throw AnonymousClass002.A0B();
        }
        this.A00 = i;
    }

    public RXW(Object[] objArr, String[] strArr) {
        this.f3213$t = 2;
        this.A01 = strArr;
        this.A02 = objArr;
    }

    public RXW(C56377S3w c56377S3w) {
        this.f3213$t = 1;
        this.A02 = c56377S3w;
        this.A00 = -1;
        this.A01 = C0KN.A0E(new MutableSetWrapper$iterator$1$iterator$1(c56377S3w, this, null));
    }
}
