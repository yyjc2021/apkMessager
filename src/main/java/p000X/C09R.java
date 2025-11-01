package p000X;

import java.util.Iterator;

/* renamed from: X.09R, reason: invalid class name */
/* loaded from: classes.dex */
public final class C09R implements Iterator, C0SI {
    public int A00 = -1;
    public Object A01;
    public final Iterator A02;
    public final /* synthetic */ C09Q A03;

    public C09R(C09Q c09q) {
        this.A03 = c09q;
        this.A02 = c09q.A01.iterator();
    }

    private final void A00() {
        int i;
        while (true) {
            Iterator it = this.A02;
            if (!it.hasNext()) {
                i = 0;
                break;
            }
            Object next = it.next();
            C09Q c09q = this.A03;
            if (((Boolean) c09q.A00.invoke(next)).booleanValue() == c09q.A02) {
                this.A01 = next;
                i = 1;
                break;
            }
        }
        this.A00 = i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.A00 == -1) {
            A00();
        }
        return this.A00 == 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.A00 == -1) {
            A00();
        }
        if (this.A00 == 0) {
            throw AnonymousClass001.A14();
        }
        Object obj = this.A01;
        this.A01 = null;
        this.A00 = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
