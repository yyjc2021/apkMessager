package p000X;

import com.facebook.base.activity.DeliverOnNewIntentWhenFinishing;
import com.google.common.base.Preconditions;
import com.google.common.collect.ArrayTable;
import com.google.common.collect.StandardTable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Jnr */
/* loaded from: classes8.dex */
public abstract class AbstractC41802Jnr {
    public transient Set A00;

    public static Object[] A00(ArrayTable arrayTable, int i, int i2) {
        Preconditions.checkElementIndex(i, arrayTable.rowList.size());
        Preconditions.checkElementIndex(i2, arrayTable.columnList.size());
        return arrayTable.array[i];
    }

    public int A01() {
        if (!(this instanceof StandardTable)) {
            ArrayTable arrayTable = (ArrayTable) this;
            return arrayTable.rowList.size() * arrayTable.columnList.size();
        }
        Iterator itA0u = C18O.A0u(((StandardTable) this).backingMap);
        int size = 0;
        while (itA0u.hasNext()) {
            size += ((Map) itA0u.next()).size();
        }
        return size;
    }

    public Object A02(Object rowKey, Object columnKey) {
        Map map = (Map) AnonymousClass272.A03(rowKey, A04());
        if (map == null) {
            return null;
        }
        try {
            return map.get(DeliverOnNewIntentWhenFinishing.class);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    public Object A03(Object rowKey, Object columnKey, Object value) {
        if (this instanceof StandardTable) {
            StandardTable standardTable = (StandardTable) this;
            Preconditions.checkNotNull(rowKey);
            Preconditions.checkNotNull(columnKey);
            Preconditions.checkNotNull(value);
            Map mapA12 = C18N.A12(rowKey, standardTable.backingMap);
            if (mapA12 == null) {
                mapA12 = (Map) standardTable.factory.get();
                standardTable.backingMap.put(rowKey, mapA12);
            }
            return mapA12.put(columnKey, value);
        }
        ArrayTable arrayTable = (ArrayTable) this;
        Preconditions.checkNotNull(rowKey);
        Preconditions.checkNotNull(columnKey);
        Number number = (Number) arrayTable.rowKeyToIndex.get(rowKey);
        Preconditions.checkArgument(AnonymousClass001.A1S(number), "Row %s not in %s", rowKey, arrayTable.rowList);
        Number number2 = (Number) arrayTable.columnKeyToIndex.get(columnKey);
        Preconditions.checkArgument(number2 != null, "Column %s not in %s", columnKey, arrayTable.columnList);
        int iIntValue = number.intValue();
        int iIntValue2 = number2.intValue();
        Object[] objArrA00 = A00(arrayTable, iIntValue, iIntValue2);
        Object obj = objArrA00[iIntValue2];
        objArrA00[iIntValue2] = value;
        return obj;
    }

    public Map A04() {
        if (this instanceof StandardTable) {
            StandardTable standardTable = (StandardTable) this;
            Map map = standardTable.A00;
            if (map != null) {
                return map;
            }
            C39334InF c39334InF = new C39334InF(standardTable);
            standardTable.A00 = c39334InF;
            return c39334InF;
        }
        ArrayTable arrayTable = (ArrayTable) this;
        C39331InB c39331InB = arrayTable.A00;
        if (c39331InB != null) {
            return c39331InB;
        }
        C39331InB c39331InB2 = new C39331InB(arrayTable);
        arrayTable.A00 = c39331InB2;
        return c39331InB2;
    }

    public boolean A05() {
        if (this instanceof StandardTable) {
            return ((StandardTable) this).backingMap.isEmpty();
        }
        ArrayTable arrayTable = (ArrayTable) this;
        return arrayTable.rowList.isEmpty() || arrayTable.columnList.isEmpty();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC41802Jnr)) {
            return false;
        }
        AbstractC41802Jnr abstractC41802Jnr = (AbstractC41802Jnr) obj;
        Set c43281KcB = this.A00;
        if (c43281KcB == null) {
            c43281KcB = new C43281KcB(this);
            this.A00 = c43281KcB;
        }
        Set c43281KcB2 = abstractC41802Jnr.A00;
        if (c43281KcB2 == null) {
            c43281KcB2 = new C43281KcB(abstractC41802Jnr);
            abstractC41802Jnr.A00 = c43281KcB2;
        }
        return c43281KcB.equals(c43281KcB2);
    }

    public int hashCode() {
        Set c43281KcB = this.A00;
        if (c43281KcB == null) {
            c43281KcB = new C43281KcB(this);
            this.A00 = c43281KcB;
        }
        return c43281KcB.hashCode();
    }

    public String toString() {
        return A04().toString();
    }
}
