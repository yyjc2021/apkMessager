package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import p000X.AbstractC29311Iu;
import p000X.AbstractC51922PNe;
import p000X.AbstractC53954Qjm;
import p000X.C1TD;
import p000X.C52743Psd;
import p000X.C53523QMk;
import p000X.C54077Qnw;
import p000X.InterfaceC56189Rxn;
import p000X.L76;
import p000X.QTY;
import p000X.RXH;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class TreeMultiset<E> extends AbstractC51922PNe<E> implements Serializable {
    public static final long serialVersionUID = 1;
    public transient GeneralRange A00;
    public transient C54077Qnw A01;
    public transient C53523QMk A02;

    public abstract class Aggregate extends Enum {
        public static final Aggregate A01 = new Aggregate() { // from class: com.google.common.collect.TreeMultiset.Aggregate.1
        };
        public static final Aggregate A00 = new Aggregate() { // from class: com.google.common.collect.TreeMultiset.Aggregate.2
        };

        /* renamed from: com.google.common.collect.TreeMultiset$Aggregate$1 */
        public enum C04161 extends Aggregate {
        }

        /* renamed from: com.google.common.collect.TreeMultiset$Aggregate$2 */
        public enum C04172 extends Aggregate {
        }

        public Aggregate(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        public long A00(C54077Qnw root) {
            if (this instanceof C04172) {
                if (root != null) {
                    return root.A00;
                }
                return 0L;
            }
            if (root != null) {
                return root.A03;
            }
            return 0L;
        }
    }

    public static long A00(Aggregate aggregate, C54077Qnw c54077Qnw, TreeMultiset treeMultiset) {
        long jA00;
        long jA002;
        if (c54077Qnw == null) {
            return 0L;
        }
        Comparator comparator = treeMultiset.comparator;
        GeneralRange generalRange = treeMultiset.A00;
        int iCompare = comparator.compare(generalRange.upperEndpoint, c54077Qnw.A08);
        if (iCompare > 0) {
            return A00(aggregate, c54077Qnw.A06, treeMultiset);
        }
        if (iCompare == 0) {
            int iOrdinal = generalRange.upperBoundType.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    return aggregate.A00(c54077Qnw.A06);
                }
                throw new AssertionError();
            }
            jA00 = aggregate instanceof Aggregate.C04172 ? 1 : c54077Qnw.A01;
            jA002 = aggregate.A00(c54077Qnw.A06);
        } else {
            jA00 = aggregate.A00(c54077Qnw.A06) + (aggregate instanceof Aggregate.C04172 ? 1 : c54077Qnw.A01);
            jA002 = A00(aggregate, c54077Qnw.A04, treeMultiset);
        }
        return jA00 + jA002;
    }

    public static long A01(Aggregate aggregate, C54077Qnw c54077Qnw, TreeMultiset treeMultiset) {
        long jA00;
        long jA01;
        if (c54077Qnw == null) {
            return 0L;
        }
        Comparator comparator = treeMultiset.comparator;
        GeneralRange generalRange = treeMultiset.A00;
        int iCompare = comparator.compare(generalRange.lowerEndpoint, c54077Qnw.A08);
        if (iCompare < 0) {
            return A01(aggregate, c54077Qnw.A04, treeMultiset);
        }
        if (iCompare == 0) {
            int iOrdinal = generalRange.lowerBoundType.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    return aggregate.A00(c54077Qnw.A04);
                }
                throw new AssertionError();
            }
            jA00 = aggregate instanceof Aggregate.C04172 ? 1 : c54077Qnw.A01;
            jA01 = aggregate.A00(c54077Qnw.A04);
        } else {
            jA00 = aggregate.A00(c54077Qnw.A04) + (aggregate instanceof Aggregate.C04172 ? 1 : c54077Qnw.A01);
            jA01 = A01(aggregate, c54077Qnw.A06, treeMultiset);
        }
        return jA00 + jA01;
    }

    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Object object = stream.readObject();
        object.getClass();
        Comparator comparator = (Comparator) object;
        AbstractC53954Qjm.A00(AbstractC51922PNe.class, "comparator").A00(this, comparator);
        C52743Psd c52743PsdA00 = AbstractC53954Qjm.A00(TreeMultiset.class, "range");
        BoundType boundType = BoundType.OPEN;
        c52743PsdA00.A00(this, new GeneralRange(boundType, boundType, null, null, comparator, false, false));
        AbstractC53954Qjm.A00(TreeMultiset.class, "rootReference").A00(this, new C53523QMk());
        C54077Qnw c54077Qnw = new C54077Qnw();
        AbstractC53954Qjm.A00(TreeMultiset.class, "header").A00(this, c54077Qnw);
        c54077Qnw.A07 = c54077Qnw;
        c54077Qnw.A05 = c54077Qnw;
        int i = stream.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            A06(stream.readObject(), stream.readInt());
        }
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(AQI().comparator());
        AbstractC53954Qjm.A03(this, stream);
    }

    @Override // p000X.InterfaceC83833ut
    public int AIk(Object element) {
        try {
            C54077Qnw c54077Qnw = (C54077Qnw) this.A02.A00;
            if (this.A00.A01(element) && c54077Qnw != null) {
                return c54077Qnw.A08(element, this.comparator);
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // p000X.InterfaceC56189Rxn
    public InterfaceC56189Rxn BS7(BoundType upperBound, Object boundType) {
        C53523QMk c53523QMk = this.A02;
        GeneralRange generalRangeA00 = this.A00.A00(new GeneralRange(BoundType.OPEN, upperBound, null, boundType, this.comparator, false, true));
        C54077Qnw c54077Qnw = this.A01;
        Comparator comparator = generalRangeA00.comparator;
        TreeMultiset treeMultiset = new TreeMultiset();
        Preconditions.checkNotNull(comparator);
        treeMultiset.comparator = comparator;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        treeMultiset.A02 = c53523QMk;
        treeMultiset.A00 = generalRangeA00;
        treeMultiset.A01 = c54077Qnw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return treeMultiset;
    }

    @Override // p000X.AbstractC51025Oij, p000X.InterfaceC83833ut
    public int Cnu(Object element, int occurrences) {
        L76.A00(occurrences, "occurrences");
        if (occurrences == 0) {
            return AIk(element);
        }
        C53523QMk c53523QMk = this.A02;
        C54077Qnw c54077Qnw = (C54077Qnw) c53523QMk.A00;
        int[] iArr = new int[1];
        try {
            if (this.A00.A01(element) && c54077Qnw != null) {
                c53523QMk.A00(c54077Qnw, c54077Qnw.A0B(element, this.comparator, iArr, occurrences));
                return iArr[0];
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // p000X.AbstractC51025Oij, p000X.InterfaceC83833ut
    public boolean Cxu(int i, Object obj) {
        L76.A00(i, "oldCount");
        Preconditions.checkArgument(this.A00.A01(obj));
        C53523QMk c53523QMk = this.A02;
        C54077Qnw c54077Qnw = (C54077Qnw) c53523QMk.A00;
        if (c54077Qnw != null) {
            int[] iArr = new int[1];
            c53523QMk.A00(c54077Qnw, c54077Qnw.A0C(obj, this.comparator, iArr, i));
            if (iArr[0] == i) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC56189Rxn
    public InterfaceC56189Rxn DEZ(BoundType lowerBound, Object boundType) {
        C53523QMk c53523QMk = this.A02;
        GeneralRange generalRangeA00 = this.A00.A00(new GeneralRange(lowerBound, BoundType.OPEN, boundType, null, this.comparator, true, false));
        C54077Qnw c54077Qnw = this.A01;
        Comparator comparator = generalRangeA00.comparator;
        TreeMultiset treeMultiset = new TreeMultiset();
        Preconditions.checkNotNull(comparator);
        treeMultiset.comparator = comparator;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        treeMultiset.A02 = c53523QMk;
        treeMultiset.A00 = generalRangeA00;
        treeMultiset.A01 = c54077Qnw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return treeMultiset;
    }

    @Override // p000X.AbstractC51025Oij, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        GeneralRange generalRange = this.A00;
        if (generalRange.hasLowerBound || generalRange.hasUpperBound) {
            AbstractC29311Iu.A03(new RXH(this, 0));
            return;
        }
        C54077Qnw c54077Qnw = this.A01;
        C54077Qnw c54077Qnw2 = c54077Qnw.A07;
        c54077Qnw2.getClass();
        while (true) {
            C54077Qnw c54077Qnw3 = c54077Qnw2;
            if (c54077Qnw2 == c54077Qnw) {
                c54077Qnw.A07 = c54077Qnw;
                c54077Qnw.A05 = c54077Qnw;
                this.A02.A00 = null;
                return;
            } else {
                c54077Qnw2 = c54077Qnw2.A07;
                c54077Qnw2.getClass();
                c54077Qnw3.A01 = 0;
                c54077Qnw3.A04 = null;
                c54077Qnw3.A06 = null;
                c54077Qnw3.A05 = null;
                c54077Qnw3.A07 = null;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, p000X.InterfaceC83833ut
    public Iterator iterator() {
        return QTY.A00(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, p000X.InterfaceC83833ut
    public int size() {
        Aggregate aggregate = Aggregate.A01;
        C54077Qnw c54077Qnw = (C54077Qnw) this.A02.A00;
        long jA00 = aggregate.A00(c54077Qnw);
        GeneralRange generalRange = this.A00;
        if (generalRange.hasLowerBound) {
            jA00 -= A01(aggregate, c54077Qnw, this);
        }
        if (generalRange.hasUpperBound) {
            jA00 -= A00(aggregate, c54077Qnw, this);
        }
        return C1TD.A01(jA00);
    }
}
