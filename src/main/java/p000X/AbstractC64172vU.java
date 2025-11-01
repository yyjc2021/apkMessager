package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.MapMakerInternalMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: X.2vU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC64172vU implements Iterator {
    public int A00;
    public int A01 = -1;
    public InterfaceC461320w A02;
    public MapMakerInternalMap.Segment A03;
    public C94874cM A04;
    public C94874cM A05;
    public AtomicReferenceArray A06;
    public final /* synthetic */ MapMakerInternalMap A07;

    public AbstractC64172vU(final MapMakerInternalMap this$0) {
        this.A07 = this$0;
        this.A00 = this$0.A06.length - 1;
        A00(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x003a, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(AbstractC64172vU abstractC64172vU) {
        MapMakerInternalMap.Segment segment;
        abstractC64172vU.A05 = null;
        InterfaceC461320w interfaceC461320w = abstractC64172vU.A02;
        if (interfaceC461320w != null) {
            while (true) {
                InterfaceC461320w interfaceC461320wB1t = interfaceC461320w.B1t();
                abstractC64172vU.A02 = interfaceC461320wB1t;
                if (interfaceC461320wB1t == null) {
                    break;
                } else if (abstractC64172vU.A01(interfaceC461320wB1t)) {
                    return;
                } else {
                    interfaceC461320w = abstractC64172vU.A02;
                }
            }
        }
        while (true) {
            int i = abstractC64172vU.A01;
            if (i >= 0) {
                AtomicReferenceArray atomicReferenceArray = abstractC64172vU.A06;
                abstractC64172vU.A01 = i - 1;
                InterfaceC461320w interfaceC461320w2 = (InterfaceC461320w) atomicReferenceArray.get(i);
                abstractC64172vU.A02 = interfaceC461320w2;
                if (interfaceC461320w2 == null) {
                    continue;
                } else {
                    if (abstractC64172vU.A01(interfaceC461320w2)) {
                        return;
                    }
                    InterfaceC461320w interfaceC461320w3 = abstractC64172vU.A02;
                    if (interfaceC461320w3 != null) {
                        while (true) {
                            InterfaceC461320w interfaceC461320wB1t2 = interfaceC461320w3.B1t();
                            abstractC64172vU.A02 = interfaceC461320wB1t2;
                            if (interfaceC461320wB1t2 != null) {
                                if (abstractC64172vU.A01(interfaceC461320wB1t2)) {
                                    return;
                                } else {
                                    interfaceC461320w3 = abstractC64172vU.A02;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
            } else {
                do {
                    int i2 = abstractC64172vU.A00;
                    if (i2 < 0) {
                        return;
                    }
                    MapMakerInternalMap.Segment[] segmentArr = abstractC64172vU.A07.A06;
                    abstractC64172vU.A00 = i2 - 1;
                    segment = segmentArr[i2];
                    abstractC64172vU.A03 = segment;
                } while (segment.count == 0);
                abstractC64172vU.A06 = abstractC64172vU.A03.table;
                abstractC64172vU.A01 = r0.length() - 1;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.4cM] */
    private boolean A01(InterfaceC461320w entry) {
        final Object value;
        try {
            final Object key = entry.getKey();
            final MapMakerInternalMap mapMakerInternalMap = this.A07;
            if (entry.getKey() == null || (value = entry.getValue()) == null) {
                this.A03.A07();
                return false;
            }
            this.A05 = new AbstractC882449f(key, value) { // from class: X.4cM
                public Object A00;
                public final Object A01;

                {
                    this.A01 = key;
                    this.A00 = value;
                }

                @Override // p000X.AbstractC882449f, java.util.Map.Entry
                public boolean equals(Object object) {
                    if (!(object instanceof Map.Entry)) {
                        return false;
                    }
                    Map.Entry entry2 = (Map.Entry) object;
                    return this.A01.equals(entry2.getKey()) && this.A00.equals(entry2.getValue());
                }

                @Override // p000X.AbstractC882449f, java.util.Map.Entry
                public Object getKey() {
                    return this.A01;
                }

                @Override // p000X.AbstractC882449f, java.util.Map.Entry
                public Object getValue() {
                    return this.A00;
                }

                @Override // p000X.AbstractC882449f, java.util.Map.Entry
                public int hashCode() {
                    return this.A01.hashCode() ^ this.A00.hashCode();
                }

                @Override // p000X.AbstractC882449f, java.util.Map.Entry
                public Object setValue(Object newValue) {
                    V vPut = this.A02.put(this.A01, newValue);
                    this.A00 = newValue;
                    return vPut;
                }
            };
            this.A03.A07();
            return true;
        } catch (Throwable th) {
            this.A03.A07();
            throw th;
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A05 != null;
    }

    @Override // java.util.Iterator
    public Object next() {
        boolean z = this instanceof C37k;
        C94874cM c94874cM = this.A05;
        if (z) {
            if (c94874cM == null) {
                throw AnonymousClass001.A14();
            }
            this.A04 = c94874cM;
            A00(this);
            return getValue();
        }
        if (c94874cM == null) {
            throw AnonymousClass001.A14();
        }
        this.A04 = c94874cM;
        A00(this);
        return this.A04;
    }

    @Override // java.util.Iterator
    public void remove() {
        Preconditions.checkState(AnonymousClass001.A1S(this.A04), AbstractC50862Ofx.A00(0));
        this.A07.remove(getKey());
        this.A04 = null;
    }
}
