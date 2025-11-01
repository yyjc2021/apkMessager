package p000X;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RXK implements Iterator {
    public int A00 = -1;
    public Iterator A01;
    public boolean A02;
    public final /* synthetic */ C55225Rcp A03;

    public RXK(final C55225Rcp this$0) {
        this.A03 = this$0;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i = this.A00 + 1;
        C55225Rcp c55225Rcp = this.A03;
        if (i >= c55225Rcp.A00.size()) {
            if (c55225Rcp.A01.isEmpty()) {
                return false;
            }
            Iterator itA12 = this.A01;
            if (itA12 == null) {
                itA12 = AnonymousClass001.A12(c55225Rcp.A01);
                this.A01 = itA12;
            }
            if (!itA12.hasNext()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        this.A02 = true;
        int i = this.A00 + 1;
        this.A00 = i;
        C55225Rcp c55225Rcp = this.A03;
        if (i < c55225Rcp.A00.size()) {
            return c55225Rcp.A00.get(this.A00);
        }
        Iterator itA12 = this.A01;
        if (itA12 == null) {
            itA12 = AnonymousClass001.A12(c55225Rcp.A01);
            this.A01 = itA12;
        }
        return itA12.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.A02) {
            throw AnonymousClass001.A0P("remove() was called before next()");
        }
        this.A02 = false;
        C55225Rcp c55225Rcp = this.A03;
        C55225Rcp.A03(c55225Rcp);
        if (this.A00 < c55225Rcp.A00.size()) {
            int i = this.A00;
            this.A00 = i - 1;
            C55225Rcp.A01(c55225Rcp, i);
        } else {
            Iterator itA12 = this.A01;
            if (itA12 == null) {
                itA12 = AnonymousClass001.A12(c55225Rcp.A01);
                this.A01 = itA12;
            }
            itA12.remove();
        }
    }
}
