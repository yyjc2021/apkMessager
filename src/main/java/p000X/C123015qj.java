package p000X;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.5qj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C123015qj implements Iterator {
    public Collection A00;
    public final Iterator A01;
    public final /* synthetic */ C5LF A02;

    public C123015qj(final C5LF this$1) {
        this.A02 = this$1;
        this.A01 = this$1.A00.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A01.hasNext();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.A01.next();
        this.A00 = (Collection) entry.getValue();
        return this.A02.A04(entry);
    }

    @Override // java.util.Iterator
    public void remove() {
        Preconditions.checkState(AnonymousClass001.A1S(this.A00), AbstractC50862Ofx.A00(0));
        this.A01.remove();
        this.A02.A01.A00 -= this.A00.size();
        this.A00.clear();
        this.A00 = null;
    }
}
