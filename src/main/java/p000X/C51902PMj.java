package p000X;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: X.PMj, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51902PMj extends AbstractC55215Rcf implements InterfaceC56202Ry3, RandomAccess {

    @Deprecated
    public static final InterfaceC56202Ry3 A01;
    public static final C51902PMj A02;
    public final List A00;

    static {
        C51902PMj c51902PMj = new C51902PMj(false);
        A02 = c51902PMj;
        A01 = c51902PMj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51902PMj(int i) {
        super(true);
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        this.A00 = arrayListA0u;
    }

    public static String A00(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof RKT ? ((RKT) obj).A08(Qlj.A03) : Qlj.A02((byte[]) obj);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: A04, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        String strA02;
        boolean zA03;
        List list = this.A00;
        Object obj = list.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof RKT) {
            RKT rkt = (RKT) obj;
            strA02 = rkt.A08(Qlj.A03);
            zA03 = rkt.A0B();
        } else {
            byte[] bArr = (byte[]) obj;
            strA02 = Qlj.A02(bArr);
            zA03 = AbstractC54026QmW.A03(bArr);
        }
        if (!zA03) {
            return strA02;
        }
        list.set(i, strA02);
        return strA02;
    }

    @Override // p000X.InterfaceC56207RyB
    public final /* bridge */ /* synthetic */ InterfaceC56207RyB DO2(int i) {
        if (i < size()) {
            throw AbstractC50863Ofy.A0f();
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        arrayListA0u.addAll(this.A00);
        return new C51902PMj(arrayListA0u);
    }

    @Override // p000X.InterfaceC56202Ry3
    public final InterfaceC56202Ry3 DO8() {
        return DNw() ? new C55216Rcg(this) : this;
    }

    @Override // p000X.InterfaceC56202Ry3
    public final Object DOG(int i) {
        return this.A00.get(i);
    }

    @Override // p000X.InterfaceC56202Ry3
    public final List DOQ() {
        return Collections.unmodifiableList(this.A00);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        A03();
        this.A00.add(i, obj);
        ((AbstractList) this).modCount++;
    }

    @Override // p000X.AbstractC55215Rcf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // p000X.AbstractC55215Rcf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        A03();
        this.A00.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        A03();
        Object objRemove = this.A00.remove(i);
        ((AbstractList) this).modCount++;
        return A00(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        A03();
        return A00(this.A00.set(i, obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A00.size();
    }

    public C51902PMj(boolean z) {
        super(false);
        this.A00 = Collections.emptyList();
    }

    @Override // p000X.AbstractC55215Rcf, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        A03();
        if (collection instanceof InterfaceC56202Ry3) {
            collection = ((InterfaceC56202Ry3) collection).DOQ();
        }
        boolean zAddAll = this.A00.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    public C51902PMj(ArrayList arrayList) {
        super(true);
        this.A00 = arrayList;
    }

    public C51902PMj() {
        this(10);
    }
}
