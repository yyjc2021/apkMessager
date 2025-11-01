package p000X;

/* renamed from: X.0dx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14650dx extends AbstractC14600ds {
    public final C0SJ mMetricsMap = new C0SJ(0);
    public final C0SJ mMetricsValid = new C0SJ(0);

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C14650dx c14650dx = (C14650dx) obj;
                if (!AbstractC14690e1.A02(this.mMetricsValid, c14650dx.mMetricsValid) || !AbstractC14690e1.A02(this.mMetricsMap, c14650dx.mMetricsMap)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        boolean z;
        C14650dx c14650dx = (C14650dx) abstractC14600ds;
        C14650dx c14650dx2 = (C14650dx) abstractC14600ds2;
        if (c14650dx2 == null) {
            throw AnonymousClass001.A0L("CompositeMetrics doesn't support nullable results");
        }
        if (c14650dx == null) {
            c14650dx2.A0A(this);
        } else {
            int size = this.mMetricsMap.size();
            for (int i = 0; i < size; i++) {
                Class cls = (Class) this.mMetricsMap.A04(i);
                if (A0G(cls) && c14650dx.A0G(cls)) {
                    z = true;
                    AbstractC14600ds abstractC14600dsA0B = c14650dx2.A0B(cls);
                    if (abstractC14600dsA0B != null) {
                        A0B(cls).A08(c14650dx.A0B(cls), abstractC14600dsA0B);
                    }
                } else {
                    z = false;
                }
                c14650dx2.A0F(cls, z);
            }
        }
        return c14650dx2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C14650dx c14650dx = (C14650dx) abstractC14600ds2;
        A0D((C14650dx) abstractC14600ds, c14650dx);
        return c14650dx;
    }

    public AbstractC14600ds A0B(Class cls) {
        return (AbstractC14600ds) cls.cast(this.mMetricsMap.get(cls));
    }

    @Override // p000X.AbstractC14600ds
    /* renamed from: A0C, reason: merged with bridge method [inline-methods] */
    public void A0A(C14650dx c14650dx) {
        int size = this.mMetricsMap.size();
        for (int i = 0; i < size; i++) {
            Class cls = (Class) this.mMetricsMap.A04(i);
            AbstractC14600ds abstractC14600dsA0B = c14650dx.A0B(cls);
            if (abstractC14600dsA0B != null) {
                A0B(cls).A0A(abstractC14600dsA0B);
                A0F(cls, c14650dx.A0G(cls));
            } else {
                A0F(cls, false);
            }
        }
    }

    public void A0D(C14650dx c14650dx, C14650dx c14650dx2) {
        boolean z;
        AbstractC14600ds abstractC14600dsA0B;
        AbstractC14600ds abstractC14600dsA0B2;
        if (c14650dx2 == null) {
            throw AnonymousClass001.A0L("CompositeMetrics doesn't support nullable results");
        }
        if (c14650dx == null) {
            c14650dx2.A0A(this);
            return;
        }
        int size = this.mMetricsMap.size();
        for (int i = 0; i < size; i++) {
            Class cls = (Class) this.mMetricsMap.A04(i);
            if (A0G(cls) && c14650dx.A0G(cls)) {
                AbstractC14600ds abstractC14600dsA0B3 = c14650dx2.A0B(cls);
                if (abstractC14600dsA0B3 != null) {
                    A0B(cls).A09(c14650dx.A0B(cls), abstractC14600dsA0B3);
                }
            } else {
                if (A0G(cls)) {
                    abstractC14600dsA0B = c14650dx2.A0B(cls);
                    abstractC14600dsA0B2 = A0B(cls);
                } else if (c14650dx.A0G(cls)) {
                    abstractC14600dsA0B = c14650dx2.A0B(cls);
                    abstractC14600dsA0B2 = c14650dx.A0B(cls);
                } else {
                    z = false;
                    c14650dx2.A0F(cls, z);
                }
                abstractC14600dsA0B.A0A(abstractC14600dsA0B2);
            }
            z = true;
            c14650dx2.A0F(cls, z);
        }
    }

    public void A0E(AbstractC14600ds abstractC14600ds, Class cls) {
        this.mMetricsMap.put(cls, abstractC14600ds);
        this.mMetricsValid.put(cls, Boolean.FALSE);
    }

    public void A0F(Class cls, boolean z) {
        this.mMetricsValid.put(cls, z ? Boolean.TRUE : Boolean.FALSE);
    }

    public boolean A0G(Class cls) {
        Boolean bool = (Boolean) this.mMetricsValid.get(cls);
        return bool != null && bool.booleanValue();
    }

    public int hashCode() {
        return (this.mMetricsMap.hashCode() * 31) + this.mMetricsValid.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Composite Metrics{\n");
        int size = this.mMetricsMap.size();
        for (int i = 0; i < size; i++) {
            sbA0k.append(this.mMetricsMap.A06(i));
            sbA0k.append(A0G((Class) this.mMetricsMap.A04(i)) ? " [valid]" : " [invalid]");
            sbA0k.append('\n');
        }
        return AnonymousClass001.A0e("}", sbA0k);
    }
}
