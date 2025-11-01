package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Pa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10290Pa implements Iterator, C0SI {
    public Iterator A00;
    public final List A01 = new ArrayList();
    public final Function1 A02;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        Object next = this.A00.next();
        Iterator it = (Iterator) this.A02.invoke(next);
        if (it == null || !it.hasNext()) {
            while (!this.A00.hasNext()) {
                List list = this.A01;
                if (list.isEmpty()) {
                    break;
                }
                this.A00 = (Iterator) AbstractC12100Xa.A0W(list);
                AbstractC11850Vz.A03(list);
            }
        } else {
            this.A01.add(this.A00);
            this.A00 = it;
        }
        return next;
    }

    public C10290Pa(Iterator it, Function1 function1) {
        this.A02 = function1;
        this.A00 = it;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
