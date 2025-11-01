package p000X;

import com.google.common.base.Predicate;
import java.util.Iterator;

/* renamed from: X.2su, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62862su extends C47C {

    /* renamed from: $t */
    public final int f206$t;
    public final Object A00;
    public final Object A01;

    public C62862su(C27N c27n, int i) {
        this.f206$t = i;
        this.A01 = c27n;
        this.A00 = c27n.A00.iterator();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.C47C
    public Object A01() {
        Object next;
        Object next2;
        switch (this.f206$t) {
            case 0:
                do {
                    Iterator it = (Iterator) this.A01;
                    if (!it.hasNext()) {
                        super.A00 = C0RG.A0C;
                        return null;
                    }
                    next2 = it.next();
                } while (!((Predicate) this.A00).apply(next2));
                return next2;
            case 1:
                do {
                    Iterator it2 = (Iterator) this.A00;
                    if (!it2.hasNext()) {
                        super.A00 = C0RG.A0C;
                        return null;
                    }
                    next = it2.next();
                } while (((C27N) this.A01).A01.contains(next));
                return next;
            default:
                return null;
        }
    }

    public C62862su(final Predicate val$unfiltered, final Iterator val$retainIfTrue) {
        this.f206$t = 0;
        this.A01 = val$retainIfTrue;
        this.A00 = val$unfiltered;
    }
}
