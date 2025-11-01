package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.LinkedHashMultimap;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* renamed from: X.OjF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51053OjF implements Iterator {
    public int A00;
    public LinkedHashMultimap.ValueEntry A01;
    public InterfaceC55883Rre A02;
    public final /* synthetic */ C51052OjE A03;

    public C51053OjF(final C51052OjE this$1) {
        this.A03 = this$1;
        this.A02 = this$1.A02;
        this.A00 = this$1.A00;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        C51052OjE c51052OjE = this.A03;
        if (c51052OjE.A00 == this.A00) {
            return this.A02 != c51052OjE;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        LinkedHashMultimap.ValueEntry valueEntry = (LinkedHashMultimap.ValueEntry) this.A02;
        Object value = valueEntry.getValue();
        this.A01 = valueEntry;
        InterfaceC55883Rre interfaceC55883Rre = valueEntry.successorInValueSet;
        interfaceC55883Rre.getClass();
        this.A02 = interfaceC55883Rre;
        return value;
    }

    @Override // java.util.Iterator
    public void remove() {
        C51052OjE c51052OjE = this.A03;
        if (c51052OjE.A00 != this.A00) {
            throw new ConcurrentModificationException();
        }
        Preconditions.checkState(AnonymousClass001.A1S(this.A01), "no calls to next() since the last call to remove()");
        c51052OjE.remove(this.A01.getValue());
        this.A00 = c51052OjE.A00;
        this.A01 = null;
    }
}
