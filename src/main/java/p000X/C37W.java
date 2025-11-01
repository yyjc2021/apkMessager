package p000X;

import com.google.common.collect.ConcurrentHashMultiset;
import com.google.common.collect.Multisets$ImmutableEntry;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.37W, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C37W extends C47C {

    /* renamed from: $t */
    public final int f293$t;
    public final Object A00;
    public final Object A01;

    public C37W(final ConcurrentHashMultiset this$0) {
        this.f293$t = 0;
        this.A01 = this$0;
        this.A00 = AnonymousClass001.A12(this$0.A00);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.C47C
    public /* bridge */ /* synthetic */ Object A01() {
        Object next;
        Map.Entry entryA13;
        int i;
        switch (this.f293$t) {
            case 0:
                do {
                    Iterator it = (Iterator) this.A00;
                    if (!it.hasNext()) {
                        super.A00 = C0RG.A0C;
                        return null;
                    }
                    entryA13 = AnonymousClass001.A13(it);
                    i = ((AtomicInteger) entryA13.getValue()).get();
                } while (i == 0);
                return new Multisets$ImmutableEntry(entryA13.getKey(), i);
            case 1:
                do {
                    Iterator it2 = (Iterator) this.A00;
                    if (!it2.hasNext()) {
                        super.A00 = C0RG.A0C;
                        return null;
                    }
                    next = it2.next();
                } while (!((C678737o) this.A01).A01.contains(next));
                return next;
            default:
                return null;
        }
    }

    public C37W(C678737o c678737o, int i) {
        this.f293$t = i;
        this.A01 = c678737o;
        this.A00 = c678737o.A00.iterator();
    }
}
