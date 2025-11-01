package p000X;

import com.google.common.collect.BoundType;
import com.google.common.collect.DescendingMultiset;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.PNz */
/* loaded from: classes10.dex */
public final class C51925PNz<E> extends DescendingMultiset<E> implements InterfaceC56189Rxn {
    public transient Comparator A00;
    public transient NavigableSet A01;
    public transient Set A02;
    public final /* synthetic */ AbstractC51922PNe A03;

    public C51925PNz(final AbstractC51922PNe this$0) {
        this.A03 = this$0;
    }

    public /* bridge */ /* synthetic */ Object A01() {
        return this.A03;
    }

    public /* bridge */ /* synthetic */ Collection A02() {
        return this.A03;
    }

    @Override // p000X.InterfaceC56189Rxn
    public InterfaceC56189Rxn ANr() {
        return this.A03;
    }

    @Override // p000X.InterfaceC56189Rxn
    /* renamed from: AQH */
    public NavigableSet AQI() {
        NavigableSet navigableSet = this.A01;
        if (navigableSet != null) {
            return navigableSet;
        }
        POX pox = new POX();
        pox.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = pox;
        return pox;
    }

    @Override // p000X.InterfaceC56189Rxn
    public QRh AUr() {
        return this.A03.Bd2();
    }

    @Override // p000X.InterfaceC56189Rxn
    public InterfaceC56189Rxn BS7(BoundType toElement, Object boundType) {
        return this.A03.DEZ(toElement, boundType).ANr();
    }

    @Override // p000X.InterfaceC56189Rxn
    public QRh Bd2() {
        return this.A03.AUr();
    }

    @Override // p000X.InterfaceC56189Rxn
    public QRh Chb() {
        return this.A03.Chc();
    }

    @Override // p000X.InterfaceC56189Rxn
    public QRh Chc() {
        return this.A03.Chb();
    }

    @Override // p000X.InterfaceC56189Rxn
    public InterfaceC56189Rxn DDi(BoundType fromElement, BoundType fromBoundType, Object toElement, Object toBoundType) {
        return this.A03.DDi(fromBoundType, fromElement, toBoundType, toElement).ANr();
    }

    @Override // p000X.InterfaceC56189Rxn
    public InterfaceC56189Rxn DEZ(BoundType fromElement, Object boundType) {
        return this.A03.BS7(fromElement, boundType).ANr();
    }

    @Override // p000X.InterfaceC56189Rxn, p000X.InterfaceC165577oE
    public Comparator comparator() {
        Comparator comparator = this.A00;
        if (comparator != null) {
            return comparator;
        }
        AbstractC40221pF abstractC40221pFA03 = AbstractC40221pF.A00(this.A03.comparator).A03();
        this.A00 = abstractC40221pFA03;
        return abstractC40221pFA03;
    }

    @Override // p000X.InterfaceC56189Rxn
    public Set entrySet() {
        Set set = this.A02;
        if (set != null) {
            return set;
        }
        POZ poz = new POZ(this);
        this.A02 = poz;
        return poz;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return QTY.A00(this.A03.ANr());
    }

    public Object[] toArray(Object[] array) {
        return C1AF.A01(this, array);
    }

    public String toString() {
        return entrySet().toString();
    }

    public C51925PNz() {
    }

    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
