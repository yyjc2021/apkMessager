package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.BoundType;
import com.google.common.collect.Multisets$ImmutableEntry;
import com.google.common.collect.NaturalOrdering;
import com.google.common.collect.TreeMultiset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.PNe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51922PNe<E> extends AbstractC51025Oij<E> implements InterfaceC56189Rxn<E> {
    public transient InterfaceC56189Rxn A00;
    public Comparator comparator;

    public AbstractC51922PNe() {
        NaturalOrdering naturalOrdering = NaturalOrdering.A02;
        Preconditions.checkNotNull(naturalOrdering);
        this.comparator = naturalOrdering;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC56189Rxn
    public InterfaceC56189Rxn ANr() {
        InterfaceC56189Rxn interfaceC56189Rxn = this.A00;
        if (interfaceC56189Rxn != null) {
            return interfaceC56189Rxn;
        }
        C51925PNz c51925PNz = new C51925PNz(this);
        this.A00 = c51925PNz;
        return c51925PNz;
    }

    @Override // p000X.AbstractC51025Oij, p000X.InterfaceC83833ut
    /* renamed from: AQH */
    public NavigableSet AQI() {
        return (NavigableSet) super.AQI();
    }

    @Override // p000X.InterfaceC56189Rxn
    public QRh AUr() {
        Iterator itA04 = A04();
        if (itA04.hasNext()) {
            return (QRh) itA04.next();
        }
        return null;
    }

    @Override // p000X.InterfaceC56189Rxn
    public QRh Bd2() {
        RXH rxh = new RXH((TreeMultiset) this, 1);
        if (rxh.hasNext()) {
            return (QRh) rxh.next();
        }
        return null;
    }

    @Override // p000X.InterfaceC56189Rxn
    public QRh Chb() {
        Iterator itA04 = A04();
        if (!itA04.hasNext()) {
            return null;
        }
        QRh qRh = (QRh) itA04.next();
        Multisets$ImmutableEntry multisets$ImmutableEntry = new Multisets$ImmutableEntry(qRh.A01(), qRh.A00());
        itA04.remove();
        return multisets$ImmutableEntry;
    }

    @Override // p000X.InterfaceC56189Rxn
    public QRh Chc() {
        RXH rxh = new RXH((TreeMultiset) this, 1);
        if (!rxh.hasNext()) {
            return null;
        }
        QRh qRh = (QRh) rxh.next();
        Multisets$ImmutableEntry multisets$ImmutableEntry = new Multisets$ImmutableEntry(qRh.A01(), qRh.A00());
        rxh.remove();
        return multisets$ImmutableEntry;
    }

    @Override // p000X.InterfaceC56189Rxn
    public InterfaceC56189Rxn DDi(BoundType fromElement, BoundType fromBoundType, Object toElement, Object toBoundType) {
        Preconditions.checkNotNull(fromElement);
        Preconditions.checkNotNull(fromBoundType);
        return DEZ(fromElement, toElement).BS7(fromBoundType, toBoundType);
    }

    @Override // p000X.InterfaceC56189Rxn, p000X.InterfaceC165577oE
    public Comparator comparator() {
        return this.comparator;
    }
}
