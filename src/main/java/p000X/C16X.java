package p000X;

import java.util.Iterator;

/* renamed from: X.16X, reason: invalid class name */
/* loaded from: classes.dex */
public final class C16X implements Iterable, C0SI {
    public final /* synthetic */ Object[] A00;

    public C16X(Object[] objArr) {
        this.A00 = objArr;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return C09T.A00(this.A00);
    }
}
