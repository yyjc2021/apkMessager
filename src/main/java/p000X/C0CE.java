package p000X;

import android.util.SparseArray;

/* renamed from: X.0CE */
/* loaded from: classes.dex */
public final class C0CE extends AbstractC14600ds {
    public static final C0CF A00 = new C0CF();
    public boolean isAttributionEnabled;
    public final SparseArray sensorConsumption;
    public final C0CF total;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C0CE c0ce = (C0CE) obj;
                if (this.isAttributionEnabled != c0ce.isAttributionEnabled || !this.total.equals(c0ce.total) || !AbstractC14690e1.A01(this.sensorConsumption, c0ce.sensorConsumption)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0CE c0ce = (C0CE) abstractC14600ds;
        C0CE c0ce2 = (C0CE) abstractC14600ds2;
        if (c0ce2 == null) {
            c0ce2 = new C0CE(this.isAttributionEnabled);
        }
        if (c0ce == null) {
            c0ce2.A0A(this);
        } else {
            this.total.A08(c0ce.total, c0ce2.total);
            if (c0ce2.isAttributionEnabled) {
                A00(this.sensorConsumption, c0ce.sensorConsumption, c0ce2.sensorConsumption, -1);
                return c0ce2;
            }
        }
        return c0ce2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0CE c0ce = (C0CE) abstractC14600ds;
        C0CE c0ce2 = (C0CE) abstractC14600ds2;
        if (c0ce2 == null) {
            c0ce2 = new C0CE(this.isAttributionEnabled);
        }
        if (c0ce == null) {
            c0ce2.A0A(this);
        } else {
            this.total.A09(c0ce.total, c0ce2.total);
            if (c0ce2.isAttributionEnabled) {
                A00(this.sensorConsumption, c0ce.sensorConsumption, c0ce2.sensorConsumption, 1);
                return c0ce2;
            }
        }
        return c0ce2;
    }

    @Override // p000X.AbstractC14600ds
    /* renamed from: A0B */
    public void A0A(C0CE c0ce) {
        this.total.A0A(c0ce.total);
        if (this.isAttributionEnabled && c0ce.isAttributionEnabled) {
            this.sensorConsumption.clear();
            SparseArray sparseArray = c0ce.sensorConsumption;
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                SparseArray sparseArray2 = this.sensorConsumption;
                int iKeyAt = sparseArray.keyAt(i);
                sparseArray = c0ce.sensorConsumption;
                sparseArray2.put(iKeyAt, sparseArray.valueAt(i));
            }
        }
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.total, (this.isAttributionEnabled ? 1 : 0) * 31) + this.sensorConsumption.hashCode();
    }

    public C0CE(boolean z) {
        this.total = new C0CF();
        this.sensorConsumption = new SparseArray();
        this.isAttributionEnabled = z;
    }

    public static void A00(SparseArray sparseArray, SparseArray sparseArray2, SparseArray sparseArray3, int i) {
        sparseArray3.clear();
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            int iKeyAt = sparseArray.keyAt(i2);
            AbstractC14600ds abstractC14600ds = (AbstractC14600ds) sparseArray.valueAt(i2);
            C0CF c0cf = A00;
            AbstractC14600ds abstractC14600ds2 = (AbstractC14600ds) sparseArray2.get(iKeyAt, c0cf);
            AbstractC14600ds abstractC14600dsA09 = i > 0 ? abstractC14600ds.A09(abstractC14600ds2, null) : abstractC14600ds.A08(abstractC14600ds2, null);
            if (!c0cf.equals(abstractC14600dsA09)) {
                sparseArray3.put(iKeyAt, abstractC14600dsA09);
            }
        }
        int size2 = sparseArray2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            int iKeyAt2 = sparseArray2.keyAt(i3);
            if (sparseArray.get(iKeyAt2) == null) {
                C0CF c0cf2 = A00;
                AbstractC14600ds abstractC14600ds3 = (AbstractC14600ds) sparseArray2.valueAt(i3);
                AbstractC14600ds abstractC14600dsA092 = i > 0 ? c0cf2.A09(abstractC14600ds3, null) : c0cf2.A08(abstractC14600ds3, null);
                if (!c0cf2.equals(abstractC14600dsA092)) {
                    sparseArray3.put(iKeyAt2, abstractC14600dsA092);
                }
            }
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SensorMetrics{isAttributionEnabled=");
        sbA0k.append(this.isAttributionEnabled);
        sbA0k.append(", total=");
        sbA0k.append(this.total);
        sbA0k.append(", sensorConsumption=");
        sbA0k.append(this.sensorConsumption);
        return AnonymousClass001.A0f(sbA0k);
    }

    public C0CE() {
        this(false);
    }
}
