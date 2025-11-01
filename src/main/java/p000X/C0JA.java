package p000X;

/* renamed from: X.0JA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0JA extends AbstractC14600ds {
    public long javaHeapAllocatedKb;
    public long javaHeapMaxSizeKb;
    public long nativeHeapAllocatedKb;
    public long nativeHeapSizeKb;
    public long sequenceNumber;
    public long vmRssKb;
    public long vmSizeKb;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C0JA c0ja = (C0JA) obj;
                if (this.javaHeapMaxSizeKb != c0ja.javaHeapMaxSizeKb || this.javaHeapAllocatedKb != c0ja.javaHeapAllocatedKb || this.nativeHeapSizeKb != c0ja.nativeHeapSizeKb || this.nativeHeapAllocatedKb != c0ja.nativeHeapAllocatedKb || this.vmSizeKb != c0ja.vmSizeKb || this.vmRssKb != c0ja.vmRssKb) {
                }
            }
            return false;
        }
        return true;
    }

    public static void A00(C0JA c0ja, C0JA c0ja2) {
        c0ja2.javaHeapMaxSizeKb = c0ja.javaHeapMaxSizeKb;
        c0ja2.javaHeapAllocatedKb = c0ja.javaHeapAllocatedKb;
        c0ja2.nativeHeapSizeKb = c0ja.nativeHeapSizeKb;
        c0ja2.nativeHeapAllocatedKb = c0ja.nativeHeapAllocatedKb;
        c0ja2.vmSizeKb = c0ja.vmSizeKb;
        c0ja2.vmRssKb = c0ja.vmRssKb;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0JA c0ja = (C0JA) abstractC14600ds;
        C0JA c0ja2 = (C0JA) abstractC14600ds2;
        if (c0ja2 == null) {
            c0ja2 = new C0JA();
        }
        if (c0ja == null) {
            A00(this, c0ja2);
            return c0ja2;
        }
        if (this.sequenceNumber >= c0ja.sequenceNumber) {
            c0ja = this;
        }
        c0ja2.sequenceNumber = c0ja.sequenceNumber;
        A00(c0ja, c0ja2);
        return c0ja2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0JA c0ja = (C0JA) abstractC14600ds;
        C0JA c0ja2 = (C0JA) abstractC14600ds2;
        if (c0ja2 == null) {
            c0ja2 = new C0JA();
        }
        if (c0ja == null) {
            A00(this, c0ja2);
            return c0ja2;
        }
        if (this.sequenceNumber > c0ja.sequenceNumber) {
            c0ja = this;
        }
        c0ja2.sequenceNumber = c0ja.sequenceNumber;
        A00(c0ja, c0ja2);
        return c0ja2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ void A0A(AbstractC14600ds abstractC14600ds) {
        C0JA c0ja = (C0JA) abstractC14600ds;
        C24750yX.A0G(c0ja, 0);
        A00(c0ja, this);
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.vmRssKb, AnonymousClass002.A01(this.vmSizeKb, AnonymousClass002.A01(this.nativeHeapAllocatedKb, AnonymousClass002.A01(this.nativeHeapSizeKb, AnonymousClass002.A01(this.javaHeapAllocatedKb, AnonymousClass002.A00(this.javaHeapMaxSizeKb))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MemoryMetrics{javaHeapMaxSizeKb=");
        sbA0k.append(this.javaHeapMaxSizeKb);
        sbA0k.append(", javaHeapAllocatedKb=");
        sbA0k.append(this.javaHeapAllocatedKb);
        sbA0k.append(", nativeHeapSizeKb=");
        sbA0k.append(this.nativeHeapSizeKb);
        sbA0k.append(", nativeHeapAllocatedKb=");
        sbA0k.append(this.nativeHeapAllocatedKb);
        sbA0k.append(", vmSizeKb=");
        sbA0k.append(this.vmSizeKb);
        sbA0k.append(", vmRssKb=");
        return AnonymousClass002.A09(sbA0k, this.vmRssKb);
    }
}
