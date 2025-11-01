package androidx.compose.runtime.snapshots;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p000X.AbstractC56224RyX;
import p000X.AbstractC56226RyZ;
import p000X.AbstractC57288SkM;
import p000X.AbstractC59916Tzp;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C04q;
import p000X.C0KQ;
import p000X.C24750yX;
import p000X.C56405S4z;
import p000X.C58575TWf;
import p000X.C59770TxM;
import p000X.C59774TxR;
import p000X.C59821TyD;
import p000X.C59831TyN;
import p000X.C59925Tzy;
import p000X.InterfaceC60213UDv;
import p000X.S5G;
import p000X.S5Y;
import p000X.TUw;
import p000X.TWG;
import p000X.UA8;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SnapshotStateList<T> implements Parcelable, UA8, List<T>, RandomAccess, C0KQ {
    public static final Parcelable.Creator CREATOR = new C58575TWf();
    public AbstractC57288SkM A00;

    public SnapshotStateList(InterfaceC60213UDv interfaceC60213UDv) {
        Snapshot snapshotA00 = TWG.A00();
        long jA04 = snapshotA00.A04();
        S5Y s5y = new S5Y();
        ((AbstractC57288SkM) s5y).A00 = jA04;
        s5y.A02 = interfaceC60213UDv;
        if (!(snapshotA00 instanceof S5G)) {
            S5Y s5y2 = new S5Y();
            ((AbstractC57288SkM) s5y2).A00 = 1L;
            s5y2.A02 = interfaceC60213UDv;
            ((AbstractC57288SkM) s5y).A01 = s5y2;
        }
        this.A00 = s5y;
    }

    public final void A00(int i, int i2) {
        int i3;
        InterfaceC60213UDv interfaceC60213UDv;
        Snapshot snapshotA00;
        boolean zA1E;
        do {
            synchronized (TUw.A00) {
                S5Y s5yA0W = AbstractC56226RyZ.A0W(this);
                i3 = s5yA0W.A00;
                interfaceC60213UDv = s5yA0W.A02;
            }
            C24750yX.A0F(interfaceC60213UDv);
            C59925Tzy c59925TzyACo = interfaceC60213UDv.ACo();
            c59925TzyACo.subList(i, i2).clear();
            InterfaceC60213UDv interfaceC60213UDvA0Q = c59925TzyACo.A0Q();
            if (C24750yX.areEqual(interfaceC60213UDvA0Q, interfaceC60213UDv)) {
                return;
            }
            AbstractC57288SkM abstractC57288SkM = this.A00;
            C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (TWG.A08) {
                snapshotA00 = TWG.A00();
                zA1E = AbstractC56226RyZ.A1E(interfaceC60213UDvA0Q, snapshotA00, this, abstractC57288SkM, i3);
            }
            TWG.A0G(snapshotA00, this);
        } while (!zA1E);
    }

    @Override // p000X.UA8
    public AbstractC57288SkM Aox() {
        return this.A00;
    }

    @Override // p000X.UA8
    public /* synthetic */ AbstractC57288SkM Bk5(AbstractC57288SkM abstractC57288SkM, AbstractC57288SkM abstractC57288SkM2, AbstractC57288SkM abstractC57288SkM3) {
        return null;
    }

    @Override // p000X.UA8
    public void Civ(AbstractC57288SkM abstractC57288SkM) {
        abstractC57288SkM.A01 = this.A00;
        this.A00 = abstractC57288SkM;
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        int i;
        InterfaceC60213UDv interfaceC60213UDv;
        Snapshot snapshotA00;
        boolean zA04;
        do {
            synchronized (TUw.A00) {
                S5Y s5yA0W = AbstractC56226RyZ.A0W(this);
                i = s5yA0W.A00;
                interfaceC60213UDv = s5yA0W.A02;
            }
            C24750yX.A0F(interfaceC60213UDv);
            InterfaceC60213UDv interfaceC60213UDvA4s = interfaceC60213UDv.A4s(obj);
            if (C24750yX.areEqual(interfaceC60213UDvA4s, interfaceC60213UDv)) {
                return false;
            }
            AbstractC57288SkM abstractC57288SkM = this.A00;
            C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (TWG.A08) {
                snapshotA00 = TWG.A00();
                zA04 = TUw.A04(interfaceC60213UDvA4s, (S5Y) TWG.A02(snapshotA00, this, abstractC57288SkM), i, true);
            }
            TWG.A0G(snapshotA00, this);
        } while (!zA04);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0064 A[SYNTHETIC] */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean addAll(Collection collection) {
        int i;
        InterfaceC60213UDv interfaceC60213UDv;
        C59925Tzy c59925TzyACo;
        InterfaceC60213UDv interfaceC60213UDvA0Q;
        Snapshot snapshotA00;
        boolean zA04;
        do {
            synchronized (TUw.A00) {
                S5Y s5yA0W = AbstractC56226RyZ.A0W(this);
                i = s5yA0W.A00;
                interfaceC60213UDv = s5yA0W.A02;
            }
            C24750yX.A0F(interfaceC60213UDv);
            if (interfaceC60213UDv instanceof C56405S4z) {
                C56405S4z c56405S4z = (C56405S4z) interfaceC60213UDv;
                if (AbstractC56224RyX.A0D(collection, c56405S4z.size()) <= 32) {
                    Object[] objArrA1b = AbstractC56224RyX.A1b(c56405S4z.A00, AbstractC56224RyX.A0D(collection, c56405S4z.size()));
                    int size = c56405S4z.size();
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        objArrA1b[size] = it.next();
                        size++;
                    }
                    interfaceC60213UDvA0Q = new C56405S4z(objArrA1b);
                    if (!C24750yX.areEqual(interfaceC60213UDvA0Q, interfaceC60213UDv)) {
                        return false;
                    }
                    AbstractC57288SkM abstractC57288SkM = this.A00;
                    C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
                    synchronized (TWG.A08) {
                        snapshotA00 = TWG.A00();
                        zA04 = TUw.A04(interfaceC60213UDvA0Q, (S5Y) TWG.A02(snapshotA00, this, abstractC57288SkM), i, true);
                    }
                    TWG.A0G(snapshotA00, this);
                } else {
                    c59925TzyACo = c56405S4z.ACo();
                }
            } else {
                c59925TzyACo = interfaceC60213UDv.ACo();
            }
            c59925TzyACo.addAll(collection);
            interfaceC60213UDvA0Q = c59925TzyACo.A0Q();
            if (!C24750yX.areEqual(interfaceC60213UDvA0Q, interfaceC60213UDv)) {
            }
        } while (!zA04);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        Snapshot snapshotA00;
        AbstractC57288SkM abstractC57288SkM = this.A00;
        C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
        synchronized (TWG.A08) {
            snapshotA00 = TWG.A00();
            S5Y s5y = (S5Y) TWG.A02(snapshotA00, this, abstractC57288SkM);
            synchronized (TUw.A00) {
                s5y.A02 = C56405S4z.A01;
                s5y.A00++;
                s5y.A01++;
            }
        }
        TWG.A0G(snapshotA00, this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return TUw.A02(this).A02.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        return TUw.A02(this).A02.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.List
    public Object get(int i) {
        return TUw.A02(this).A02.get(i);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return TUw.A02(this).A02.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return TUw.A02(this).A02.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return TUw.A02(this).A02.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i) {
        C59774TxR c59774TxR = new C59774TxR();
        c59774TxR.A03 = this;
        c59774TxR.A00 = i - 1;
        c59774TxR.A01 = -1;
        c59774TxR.A02 = TUw.A00(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59774TxR;
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        int i;
        InterfaceC60213UDv interfaceC60213UDv;
        Snapshot snapshotA00;
        boolean zA04;
        do {
            synchronized (TUw.A00) {
                S5Y s5yA0W = AbstractC56226RyZ.A0W(this);
                i = s5yA0W.A00;
                interfaceC60213UDv = s5yA0W.A02;
            }
            C24750yX.A0F(interfaceC60213UDv);
            AbstractC59916Tzp abstractC59916Tzp = (AbstractC59916Tzp) interfaceC60213UDv;
            int iIndexOf = abstractC59916Tzp.indexOf(obj);
            InterfaceC60213UDv interfaceC60213UDvCoJ = abstractC59916Tzp;
            if (iIndexOf != -1) {
                interfaceC60213UDvCoJ = abstractC59916Tzp.CoJ(iIndexOf);
            }
            if (C24750yX.areEqual(interfaceC60213UDvCoJ, interfaceC60213UDv)) {
                return false;
            }
            AbstractC57288SkM abstractC57288SkM = this.A00;
            C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (TWG.A08) {
                snapshotA00 = TWG.A00();
                zA04 = TUw.A04(interfaceC60213UDvCoJ, (S5Y) TWG.A02(snapshotA00, this, abstractC57288SkM), i, true);
            }
            TWG.A0G(snapshotA00, this);
        } while (!zA04);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        int i;
        InterfaceC60213UDv interfaceC60213UDv;
        Snapshot snapshotA00;
        boolean zA04;
        do {
            synchronized (TUw.A00) {
                S5Y s5yA0W = AbstractC56226RyZ.A0W(this);
                i = s5yA0W.A00;
                interfaceC60213UDv = s5yA0W.A02;
            }
            C24750yX.A0F(interfaceC60213UDv);
            InterfaceC60213UDv interfaceC60213UDvCoA = interfaceC60213UDv.CoA(C59831TyN.A00(collection, 36));
            if (C24750yX.areEqual(interfaceC60213UDvCoA, interfaceC60213UDv)) {
                return false;
            }
            AbstractC57288SkM abstractC57288SkM = this.A00;
            C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (TWG.A08) {
                snapshotA00 = TWG.A00();
                zA04 = TUw.A04(interfaceC60213UDvCoA, (S5Y) TWG.A02(snapshotA00, this, abstractC57288SkM), i, true);
            }
            TWG.A0G(snapshotA00, this);
        } while (!zA04);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        return TUw.A05(this, C59831TyN.A00(collection, 41));
    }

    @Override // java.util.List
    public Object set(int i, Object obj) {
        int i2;
        InterfaceC60213UDv interfaceC60213UDv;
        Snapshot snapshotA00;
        boolean zA04;
        Object obj2 = get(i);
        do {
            synchronized (TUw.A00) {
                S5Y s5yA0W = AbstractC56226RyZ.A0W(this);
                i2 = s5yA0W.A00;
                interfaceC60213UDv = s5yA0W.A02;
            }
            C24750yX.A0F(interfaceC60213UDv);
            InterfaceC60213UDv interfaceC60213UDvCvq = interfaceC60213UDv.Cvq(obj, i);
            if (C24750yX.areEqual(interfaceC60213UDvCvq, interfaceC60213UDv)) {
                break;
            }
            AbstractC57288SkM abstractC57288SkM = this.A00;
            C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (TWG.A08) {
                snapshotA00 = TWG.A00();
                zA04 = TUw.A04(interfaceC60213UDvCvq, (S5Y) TWG.A02(snapshotA00, this, abstractC57288SkM), i2, false);
            }
            TWG.A0G(snapshotA00, this);
        } while (!zA04);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return TUw.A02(this).A02.size();
    }

    @Override // java.util.List
    public List subList(int i, int i2) {
        if (i < 0 || i > i2 || i2 > size()) {
            throw AnonymousClass001.A0L("fromIndex or toIndex are out of bounds");
        }
        C59770TxM c59770TxM = new C59770TxM();
        c59770TxM.A03 = this;
        c59770TxM.A00 = i;
        c59770TxM.A02 = TUw.A00(this);
        c59770TxM.A01 = i2 - i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59770TxM;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return C04q.A01(this, objArr);
    }

    public String toString() {
        AbstractC57288SkM abstractC57288SkM = this.A00;
        C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        S5Y s5y = (S5Y) TWG.A08(abstractC57288SkM);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SnapshotStateList(value=");
        sbA0k.append(s5y.A02);
        sbA0k.append(")@");
        return AbstractC93734aB.A1A(sbA0k, hashCode());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        InterfaceC60213UDv interfaceC60213UDv = TUw.A02(this).A02;
        int size = interfaceC60213UDv.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeValue(interfaceC60213UDv.get(i2));
        }
    }

    public SnapshotStateList() {
        this(C56405S4z.A01);
    }

    @Override // java.util.List
    public void add(int i, Object obj) {
        int i2;
        InterfaceC60213UDv interfaceC60213UDv;
        Snapshot snapshotA00;
        boolean zA1E;
        do {
            synchronized (TUw.A00) {
                S5Y s5yA0W = AbstractC56226RyZ.A0W(this);
                i2 = s5yA0W.A00;
                interfaceC60213UDv = s5yA0W.A02;
            }
            C24750yX.A0F(interfaceC60213UDv);
            InterfaceC60213UDv interfaceC60213UDvA57 = interfaceC60213UDv.A57(obj, i);
            if (!C24750yX.areEqual(interfaceC60213UDvA57, interfaceC60213UDv)) {
                AbstractC57288SkM abstractC57288SkM = this.A00;
                C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
                synchronized (TWG.A08) {
                    snapshotA00 = TWG.A00();
                    zA1E = AbstractC56226RyZ.A1E(interfaceC60213UDvA57, snapshotA00, this, abstractC57288SkM, i2);
                }
                TWG.A0G(snapshotA00, this);
            } else {
                return;
            }
        } while (!zA1E);
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection collection) {
        return TUw.A05(this, new C59821TyD(i, 1, collection));
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        C59774TxR c59774TxR = new C59774TxR();
        c59774TxR.A03 = this;
        c59774TxR.A00 = -1;
        c59774TxR.A01 = -1;
        c59774TxR.A02 = TUw.A00(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59774TxR;
    }

    @Override // java.util.List
    public final /* bridge */ Object remove(int i) {
        int i2;
        InterfaceC60213UDv interfaceC60213UDv;
        Snapshot snapshotA00;
        boolean zA1E;
        Object obj = get(i);
        do {
            synchronized (TUw.A00) {
                S5Y s5yA0W = AbstractC56226RyZ.A0W(this);
                i2 = s5yA0W.A00;
                interfaceC60213UDv = s5yA0W.A02;
            }
            C24750yX.A0F(interfaceC60213UDv);
            InterfaceC60213UDv interfaceC60213UDvCoJ = interfaceC60213UDv.CoJ(i);
            if (!C24750yX.areEqual(interfaceC60213UDvCoJ, interfaceC60213UDv)) {
                AbstractC57288SkM abstractC57288SkM = this.A00;
                C24750yX.A0K(abstractC57288SkM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
                synchronized (TWG.A08) {
                    snapshotA00 = TWG.A00();
                    zA1E = AbstractC56226RyZ.A1E(interfaceC60213UDvCoJ, snapshotA00, this, abstractC57288SkM, i2);
                }
                TWG.A0G(snapshotA00, this);
            } else {
                return obj;
            }
        } while (!zA1E);
        return obj;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return C04q.A00(this);
    }
}
