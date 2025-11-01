package p000X;

import com.google.android.gms.common.data.DataHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import redex.C$StoreFenceHelper;

/* renamed from: X.OGh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50199OGh implements Iterator {
    public int A00;
    public InterfaceC50860OfW A01;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        InterfaceC50860OfW interfaceC50860OfW = this.A01;
        int i = this.A00;
        C46491M8f c46491M8f = (C46491M8f) interfaceC50860OfW;
        C46491M8f.A00(c46491M8f);
        return i < ECF.A06(c46491M8f.A01);
    }

    @Override // java.util.Iterator
    public Object next() {
        int iA01;
        if (!hasNext()) {
            throw new NoSuchElementException(AbstractC10760Rg.A0V("Cannot advance the iterator beyond ", this.A00));
        }
        InterfaceC50860OfW interfaceC50860OfW = this.A01;
        int i = this.A00 + 1;
        this.A00 = i;
        C46491M8f c46491M8f = (C46491M8f) interfaceC50860OfW;
        C46491M8f.A00(c46491M8f);
        if (i >= 0) {
            ArrayList arrayList = c46491M8f.A01;
            if (i < arrayList.size()) {
                int iA012 = AnonymousClass001.A01(arrayList.get(i));
                int iA013 = 0;
                ArrayList arrayList2 = c46491M8f.A01;
                if (i != arrayList2.size()) {
                    if (i == ECF.A06(arrayList2)) {
                        DataHolder dataHolder = ((AbstractC49887O2o) c46491M8f).A00;
                        C1ZW.A02(dataHolder);
                        iA01 = dataHolder.A00;
                    } else {
                        iA01 = AnonymousClass001.A01(arrayList2.get(i + 1));
                    }
                    iA013 = iA01 - AnonymousClass001.A01(arrayList2.get(i));
                    if (iA013 == 1) {
                        ArrayList arrayList3 = c46491M8f.A01;
                        if (i >= arrayList3.size()) {
                            throw AbstractC10760Rg.A05("Position ", " is out of bounds for this buffer", i);
                        }
                        int iA014 = AnonymousClass001.A01(arrayList3.get(i));
                        DataHolder dataHolder2 = ((AbstractC49887O2o) c46491M8f).A00;
                        C1ZW.A02(dataHolder2);
                        dataHolder2.A01(iA014);
                        iA013 = 1;
                    }
                }
                M8g m8g = new M8g(((AbstractC49887O2o) c46491M8f).A00, iA012);
                m8g.A00 = iA013;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return m8g;
            }
        }
        throw AbstractC10760Rg.A05("Position ", " is out of bounds for this buffer", i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw AnonymousClass001.A0q("Cannot remove elements from a DataBufferIterator");
    }
}
