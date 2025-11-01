package p000X;

import java.util.Iterator;

/* renamed from: X.3aX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC74083aX implements Iterator {
    public C47N A00;
    public final /* synthetic */ C38051ko A01;

    public AbstractC74083aX(C47N c47n, C38051ko c38051ko) {
        this.A01 = c38051ko;
        this.A00 = c47n;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00 != null;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        C47N c47n = this.A00;
        this.A00 = this instanceof AnonymousClass378 ? ((C39241nA) c47n).prev : ((C39241nA) c47n).next;
        return c47n;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass001.A0p();
    }
}
