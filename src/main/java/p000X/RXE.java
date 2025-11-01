package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RXE implements Iterator {
    public Collection A00;
    public final Iterator A01;
    public final /* synthetic */ C55223Rcn A02;

    public RXE(C55223Rcn c55223Rcn) {
        this.A02 = c55223Rcn;
        this.A01 = AnonymousClass001.A12(c55223Rcn.A02);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.A01.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entryA13 = AnonymousClass001.A13(this.A01);
        this.A00 = (Collection) entryA13.getValue();
        C55223Rcn c55223Rcn = this.A02;
        Object key = entryA13.getKey();
        List listA00 = c55223Rcn.A03.A00(key, (Collection) entryA13.getValue());
        PMZ pmz = new PMZ();
        pmz.zza = key;
        pmz.zzb = listA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pmz;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!AnonymousClass001.A1S(this.A00)) {
            throw AnonymousClass001.A0P("no calls to next() since the last call to remove()");
        }
        this.A01.remove();
        this.A02.A03.A00 -= this.A00.size();
        this.A00.clear();
        this.A00 = null;
    }
}
