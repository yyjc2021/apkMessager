package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSortedSet;
import com.google.common.collect.RegularImmutableSortedSet;
import java.util.Comparator;

/* renamed from: X.37e */
/* loaded from: classes2.dex */
public final class C678337e extends C1F6 {
    public final Comparator A00;

    public C678337e(Comparator comparator) {
        Preconditions.checkNotNull(comparator);
        this.A00 = comparator;
    }

    @Override // p000X.C1F6
    public /* bridge */ /* synthetic */ void A08(Object element) {
        super.A08(element);
    }

    @Override // p000X.C1F6
    public /* bridge */ /* synthetic */ void A09(Object[] elements) {
        super.A09(elements);
    }

    @Override // p000X.C1F6, p000X.C1C4
    /* renamed from: A0A */
    public RegularImmutableSortedSet build() {
        RegularImmutableSortedSet regularImmutableSortedSetA0D = ImmutableSortedSet.A0D(this.A00, this.A02, ((AbstractC63002tA) this).A00);
        ((AbstractC63002tA) this).A00 = regularImmutableSortedSetA0D.size();
        ((AbstractC63002tA) this).A01 = true;
        return regularImmutableSortedSetA0D;
    }

    public void A0B(Object element) {
        super.A08(element);
    }

    public void A0C(Object... elements) {
        super.A09(elements);
    }

    @Override // p000X.C1F6, p000X.AbstractC63002tA, p000X.C1C4
    public /* bridge */ /* synthetic */ C1C4 add(Object element) {
        super.A08(element);
        return this;
    }

    @Override // p000X.C1F6, p000X.AbstractC63002tA, p000X.C1C4
    public /* bridge */ /* synthetic */ C1C4 add(Object[] elements) {
        super.A09(elements);
        return this;
    }

    @Override // p000X.C1F6, p000X.AbstractC63002tA, p000X.C1C4
    public /* bridge */ /* synthetic */ AbstractC63002tA add(Object element) {
        super.A08(element);
        return this;
    }
}
