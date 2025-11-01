package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.BoundType;
import com.google.common.collect.GeneralRange;
import com.google.common.collect.TreeMultiset;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RXH implements Iterator {

    /* renamed from: $t */
    public final int f3209$t;
    public Object A00;
    public Object A01;
    public final Object A02;

    public RXH(TreeMultiset treeMultiset, int i) {
        C54077Qnw c54077QnwA04;
        C54077Qnw c54077QnwA05;
        this.f3209$t = i;
        this.A02 = treeMultiset;
        C54077Qnw c54077Qnw = (C54077Qnw) treeMultiset.A02.A00;
        C54077Qnw c54077Qnw2 = null;
        if (i == 0) {
            if (c54077Qnw != null) {
                GeneralRange generalRange = treeMultiset.A00;
                if (generalRange.hasLowerBound) {
                    Object obj = generalRange.lowerEndpoint;
                    c54077QnwA04 = C54077Qnw.A04(c54077Qnw, obj, treeMultiset.comparator);
                    if (c54077QnwA04 != null) {
                        if (generalRange.lowerBoundType == BoundType.OPEN && treeMultiset.comparator.compare(obj, c54077QnwA04.A08) == 0) {
                        }
                        if (c54077QnwA04 != treeMultiset.A01 && generalRange.A01(c54077QnwA04.A08)) {
                            c54077Qnw2 = c54077QnwA04;
                        }
                    }
                } else {
                    c54077QnwA04 = treeMultiset.A01;
                }
                c54077QnwA04 = c54077QnwA04.A07;
                c54077QnwA04.getClass();
                if (c54077QnwA04 != treeMultiset.A01) {
                    c54077Qnw2 = c54077QnwA04;
                }
            }
            this.A00 = c54077Qnw2;
            return;
        }
        if (c54077Qnw != null) {
            GeneralRange generalRange2 = treeMultiset.A00;
            if (generalRange2.hasUpperBound) {
                Object obj2 = generalRange2.upperEndpoint;
                c54077QnwA05 = C54077Qnw.A05(c54077Qnw, obj2, treeMultiset.comparator);
                if (c54077QnwA05 != null) {
                    if (generalRange2.upperBoundType == BoundType.OPEN && treeMultiset.comparator.compare(obj2, c54077QnwA05.A08) == 0) {
                    }
                    if (c54077QnwA05 != treeMultiset.A01 && generalRange2.A01(c54077QnwA05.A08)) {
                        c54077Qnw2 = c54077QnwA05;
                    }
                }
            } else {
                c54077QnwA05 = treeMultiset.A01;
            }
            c54077QnwA05 = c54077QnwA05.A05;
            c54077QnwA05.getClass();
            if (c54077QnwA05 != treeMultiset.A01) {
                c54077Qnw2 = c54077QnwA05;
            }
        }
        this.A00 = c54077Qnw2;
        this.A01 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002c A[RETURN] */
    @Override // java.util.Iterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean hasNext() {
        boolean zA02;
        int i = this.f3209$t;
        C54077Qnw c54077Qnw = (C54077Qnw) this.A00;
        if (i != 0) {
            if (c54077Qnw != null) {
                zA02 = ((TreeMultiset) this.A02).A00.A03(c54077Qnw.A08);
                if (zA02) {
                    return true;
                }
                this.A00 = null;
            }
        } else if (c54077Qnw != null) {
            zA02 = ((TreeMultiset) this.A02).A00.A02(c54077Qnw.A08);
            if (zA02) {
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        POV pov;
        C54077Qnw c54077Qnw;
        int i = this.f3209$t;
        boolean zHasNext = hasNext();
        if (i != 0) {
            if (!zHasNext) {
                throw AnonymousClass001.A14();
            }
            this.A00.getClass();
            TreeMultiset treeMultiset = (TreeMultiset) this.A02;
            C54077Qnw c54077Qnw2 = (C54077Qnw) this.A00;
            pov = new POV(c54077Qnw2, treeMultiset);
            this.A01 = pov;
            C54077Qnw c54077Qnw3 = c54077Qnw2.A05;
            c54077Qnw3.getClass();
            if (c54077Qnw3 != treeMultiset.A01) {
                c54077Qnw = ((C54077Qnw) this.A00).A05;
                c54077Qnw.getClass();
            }
            c54077Qnw = null;
        } else {
            if (!zHasNext) {
                throw AnonymousClass001.A14();
            }
            TreeMultiset treeMultiset2 = (TreeMultiset) this.A02;
            C54077Qnw c54077Qnw4 = (C54077Qnw) this.A00;
            c54077Qnw4.getClass();
            pov = new POV(c54077Qnw4, treeMultiset2);
            this.A01 = pov;
            C54077Qnw c54077Qnw5 = ((C54077Qnw) this.A00).A07;
            c54077Qnw5.getClass();
            if (c54077Qnw5 != treeMultiset2.A01) {
                c54077Qnw = ((C54077Qnw) this.A00).A07;
                c54077Qnw.getClass();
            }
            c54077Qnw = null;
        }
        this.A00 = c54077Qnw;
        return pov;
    }

    @Override // java.util.Iterator
    public void remove() {
        Preconditions.checkState(AnonymousClass001.A1S(this.A01), "no calls to next() since the last call to remove()");
        ((AbstractC51025Oij) this.A02).A05(((QRh) this.A01).A01());
        this.A01 = null;
    }
}
