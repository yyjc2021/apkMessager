package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import redex.C$StoreFenceHelper;

/* renamed from: X.Twk */
/* loaded from: classes11.dex */
public final class C59749Twk implements Collection<C57303Skq>, C0SI {
    public static final C59749Twk A02;
    public int A00;
    public List A01;

    static {
        C17700kr c17700kr = C17700kr.A00;
        C59749Twk c59749Twk = new C59749Twk();
        c59749Twk.A01 = c17700kr;
        c59749Twk.A00 = c17700kr.size();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c59749Twk;
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(C57303Skq c57303Skq) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C57303Skq> collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public void clear() {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C57303Skq) {
            return this.A01.contains(obj);
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.A01.containsAll(collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C59749Twk) && C24750yX.areEqual(this.A01, ((C59749Twk) obj).A01));
    }

    @Override // java.util.Collection
    public int hashCode() {
        return this.A01.hashCode();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.A01.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.A01.iterator();
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super C57303Skq> predicate) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return this.A00;
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return C04q.A01(this, objArr);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LocaleList(localeList=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C04q.A00(this);
    }
}
