package p000X;

import com.google.common.base.Objects;
import com.google.common.collect.LinkedHashMultimap;
import java.util.Arrays;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.OjE */
/* loaded from: classes10.dex */
public final class C51052OjE<K, V> extends C4HQ<V> implements InterfaceC55883Rre<K, V> {
    public LinkedHashMultimap.ValueEntry[] A04;
    public final Object A05;
    public final /* synthetic */ LinkedHashMultimap A06;
    public int A01 = 0;
    public int A00 = 0;
    public InterfaceC55883Rre A02 = this;
    public InterfaceC55883Rre A03 = this;

    public C51052OjE(final LinkedHashMultimap this$0, Object key, int expectedValues) {
        this.A06 = this$0;
        this.A05 = key;
        this.A04 = new LinkedHashMultimap.ValueEntry[C1AH.A00(expectedValues)];
    }

    @Override // p000X.InterfaceC55883Rre
    public InterfaceC55883Rre BGt() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55883Rre
    public void D3H(InterfaceC55883Rre entry) {
        this.A03 = entry;
    }

    @Override // p000X.InterfaceC55883Rre
    public void D52(InterfaceC55883Rre entry) {
        this.A02 = entry;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.Rre] */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.Rre] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int iA02 = C1AH.A02(obj);
        int length = (r1.length - 1) & iA02;
        LinkedHashMultimap.ValueEntry valueEntry = this.A04[length];
        for (LinkedHashMultimap.ValueEntry valueEntry2 = valueEntry; valueEntry2 != null; valueEntry2 = valueEntry2.nextInValueBucket) {
            if (valueEntry2.smearedValueHash == iA02 && Objects.equal(valueEntry2.getValue(), obj)) {
                return false;
            }
        }
        LinkedHashMultimap.ValueEntry valueEntry3 = new LinkedHashMultimap.ValueEntry(this.A05, obj);
        valueEntry3.smearedValueHash = iA02;
        valueEntry3.nextInValueBucket = valueEntry;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC55883Rre interfaceC55883Rre = this.A03;
        interfaceC55883Rre.D52(valueEntry3);
        valueEntry3.D3H(interfaceC55883Rre);
        valueEntry3.successorInValueSet = this;
        this.A03 = valueEntry3;
        LinkedHashMultimap linkedHashMultimap = this.A06;
        LinkedHashMultimap.ValueEntry valueEntry4 = linkedHashMultimap.A01.predecessorInMultimap;
        valueEntry4.getClass();
        valueEntry4.successorInMultimap = valueEntry3;
        valueEntry3.predecessorInMultimap = valueEntry4;
        LinkedHashMultimap.ValueEntry valueEntry5 = linkedHashMultimap.A01;
        valueEntry3.successorInMultimap = valueEntry5;
        valueEntry5.predecessorInMultimap = valueEntry3;
        LinkedHashMultimap.ValueEntry[] valueEntryArr = this.A04;
        valueEntryArr[length] = valueEntry3;
        int i = this.A01 + 1;
        this.A01 = i;
        this.A00++;
        int length2 = valueEntryArr.length;
        if (i <= 1.0d * length2 || length2 >= 1073741824) {
            return true;
        }
        int i2 = length2 * 2;
        LinkedHashMultimap.ValueEntry[] valueEntryArr2 = new LinkedHashMultimap.ValueEntry[i2];
        this.A04 = valueEntryArr2;
        int i3 = i2 - 1;
        for (C51052OjE<K, V> c51052OjEBGt = this.A02; c51052OjEBGt != this; c51052OjEBGt = c51052OjEBGt.BGt()) {
            LinkedHashMultimap.ValueEntry valueEntry6 = (LinkedHashMultimap.ValueEntry) c51052OjEBGt;
            int i4 = valueEntry6.smearedValueHash & i3;
            valueEntry6.nextInValueBucket = valueEntryArr2[i4];
            valueEntryArr2[i4] = valueEntry6;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        Arrays.fill(this.A04, (Object) null);
        this.A01 = 0;
        for (InterfaceC55883Rre interfaceC55883RreBGt = this.A02; interfaceC55883RreBGt != this; interfaceC55883RreBGt = interfaceC55883RreBGt.BGt()) {
            LinkedHashMultimap.ValueEntry valueEntry = (LinkedHashMultimap.ValueEntry) interfaceC55883RreBGt;
            LinkedHashMultimap.ValueEntry valueEntry2 = valueEntry.predecessorInMultimap;
            valueEntry2.getClass();
            LinkedHashMultimap.ValueEntry valueEntry3 = valueEntry.successorInMultimap;
            valueEntry3.getClass();
            valueEntry2.successorInMultimap = valueEntry3;
            valueEntry3.predecessorInMultimap = valueEntry2;
        }
        this.A02 = this;
        this.A03 = this;
        this.A00++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        int iA02 = C1AH.A02(o);
        for (LinkedHashMultimap.ValueEntry valueEntry = this.A04[(r1.length - 1) & iA02]; valueEntry != null; valueEntry = valueEntry.nextInValueBucket) {
            if (valueEntry.smearedValueHash == iA02 && Objects.equal(valueEntry.getValue(), o)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new C51053OjF(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        int iA02 = C1AH.A02(o);
        int length = (r1.length - 1) & iA02;
        LinkedHashMultimap.ValueEntry valueEntry = null;
        for (LinkedHashMultimap.ValueEntry valueEntry2 = this.A04[length]; valueEntry2 != null; valueEntry2 = valueEntry2.nextInValueBucket) {
            if (valueEntry2.smearedValueHash == iA02 && Objects.equal(valueEntry2.getValue(), o)) {
                if (valueEntry == null) {
                    this.A04[length] = valueEntry2.nextInValueBucket;
                } else {
                    valueEntry.nextInValueBucket = valueEntry2.nextInValueBucket;
                }
                InterfaceC55883Rre interfaceC55883RreA00 = valueEntry2.A00();
                InterfaceC55883Rre interfaceC55883Rre = valueEntry2.successorInValueSet;
                interfaceC55883Rre.getClass();
                interfaceC55883RreA00.D52(interfaceC55883Rre);
                interfaceC55883Rre.D3H(interfaceC55883RreA00);
                LinkedHashMultimap.ValueEntry valueEntry3 = valueEntry2.predecessorInMultimap;
                valueEntry3.getClass();
                LinkedHashMultimap.ValueEntry valueEntry4 = valueEntry2.successorInMultimap;
                valueEntry4.getClass();
                valueEntry3.successorInMultimap = valueEntry4;
                valueEntry4.predecessorInMultimap = valueEntry3;
                this.A01--;
                this.A00++;
                return true;
            }
            valueEntry = valueEntry2;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.A01;
    }
}
