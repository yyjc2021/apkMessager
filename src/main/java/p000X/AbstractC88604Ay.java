package p000X;

import com.google.common.base.Absent;
import com.google.common.base.Function;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Iterator;

/* renamed from: X.4Ay */
/* loaded from: classes3.dex */
public abstract class AbstractC88604Ay implements Iterable {
    public final Optional A00;

    public AbstractC88604Ay(Iterable iterable) {
        this.A00 = Optional.m407of(iterable);
    }

    public static C101594ob A00(final Iterable inputs) {
        if (inputs != null) {
            return new AbstractC88604Ay() { // from class: X.4ob
                public final /* synthetic */ Iterable A00;

                public C101594ob(final Iterable inputs2) {
                    val$inputs = inputs2;
                }

                @Override // java.lang.Iterable
                public Iterator iterator() {
                    C62842ss c62842ss = new C62842ss(new C187488rs(13), val$inputs.iterator(), 0);
                    C101604oc c101604oc = new C101604oc();
                    c101604oc.A01 = C101614od.A01;
                    c101604oc.A02 = c62842ss;
                    return c101604oc;
                }
            };
        }
        Preconditions.checkNotNull(inputs2);
        throw C0RU.createAndThrow();
    }

    public static AbstractC88604Ay A01(final Iterable iterable) {
        return iterable instanceof AbstractC88604Ay ? (AbstractC88604Ay) iterable : new C4NR(iterable, iterable);
    }

    public static C4NR A02(Iterable a, Iterable b) {
        Iterable[] iterableArr = {a, b};
        int i = 0;
        do {
            Iterable iterable = iterableArr[i];
            if (iterable == null) {
                Preconditions.checkNotNull(iterable);
                throw C0RU.createAndThrow();
            }
            i++;
        } while (i < 2);
        return new C4NR(iterableArr);
    }

    public final AbstractC88604Ay A03(Function function) {
        return A01(AbstractC53412Zr.A01(function, (Iterable) this.A00.mo10or(this)));
    }

    public final AbstractC88604Ay A04(Predicate predicate) {
        return A01(AbstractC53412Zr.A00(predicate, (Iterable) this.A00.mo10or(this)));
    }

    public final ImmutableList A05() {
        return ImmutableList.copyOf((Iterable) this.A00.mo10or(this));
    }

    public final ImmutableSet A06() {
        return ImmutableSet.A02((Iterable) this.A00.mo10or(this));
    }

    public String toString() {
        return AbstractC53412Zr.A0A((Iterable) this.A00.mo10or(this));
    }

    public AbstractC88604Ay() {
        this.A00 = Absent.INSTANCE;
    }
}
