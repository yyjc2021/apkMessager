package p000X;

/* renamed from: X.0If */
/* loaded from: classes.dex */
public final class C09040If extends AbstractC14600ds {
    public int bleOpportunisticScanCount;
    public long bleOpportunisticScanDurationMs;
    public int bleScanCount;
    public long bleScanDurationMs;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C09040If c09040If = (C09040If) obj;
                if (this.bleScanCount != c09040If.bleScanCount || this.bleScanDurationMs != c09040If.bleScanDurationMs || this.bleOpportunisticScanCount != c09040If.bleOpportunisticScanCount || this.bleOpportunisticScanDurationMs != c09040If.bleOpportunisticScanDurationMs) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        long j;
        C09040If c09040If = (C09040If) abstractC14600ds;
        C09040If c09040If2 = (C09040If) abstractC14600ds2;
        if (c09040If2 == null) {
            c09040If2 = new C09040If();
        }
        if (c09040If == null) {
            c09040If2.bleScanCount = this.bleScanCount;
            c09040If2.bleScanDurationMs = this.bleScanDurationMs;
            c09040If2.bleOpportunisticScanCount = this.bleOpportunisticScanCount;
            j = this.bleOpportunisticScanDurationMs;
        } else {
            c09040If2.bleScanCount = this.bleScanCount - c09040If.bleScanCount;
            c09040If2.bleScanDurationMs = this.bleScanDurationMs - c09040If.bleScanDurationMs;
            c09040If2.bleOpportunisticScanCount = this.bleOpportunisticScanCount - c09040If.bleOpportunisticScanCount;
            j = this.bleOpportunisticScanDurationMs - c09040If.bleOpportunisticScanDurationMs;
        }
        c09040If2.bleOpportunisticScanDurationMs = j;
        return c09040If2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        long j;
        C09040If c09040If = (C09040If) abstractC14600ds;
        C09040If c09040If2 = (C09040If) abstractC14600ds2;
        if (c09040If2 == null) {
            c09040If2 = new C09040If();
        }
        if (c09040If == null) {
            c09040If2.bleScanCount = this.bleScanCount;
            c09040If2.bleScanDurationMs = this.bleScanDurationMs;
            c09040If2.bleOpportunisticScanCount = this.bleOpportunisticScanCount;
            j = this.bleOpportunisticScanDurationMs;
        } else {
            c09040If2.bleScanCount = this.bleScanCount + c09040If.bleScanCount;
            c09040If2.bleScanDurationMs = this.bleScanDurationMs + c09040If.bleScanDurationMs;
            c09040If2.bleOpportunisticScanCount = this.bleOpportunisticScanCount + c09040If.bleOpportunisticScanCount;
            j = this.bleOpportunisticScanDurationMs + c09040If.bleOpportunisticScanDurationMs;
        }
        c09040If2.bleOpportunisticScanDurationMs = j;
        return c09040If2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ void A0A(AbstractC14600ds abstractC14600ds) {
        C09040If c09040If = (C09040If) abstractC14600ds;
        this.bleScanCount = c09040If.bleScanCount;
        this.bleScanDurationMs = c09040If.bleScanDurationMs;
        this.bleOpportunisticScanCount = c09040If.bleOpportunisticScanCount;
        this.bleOpportunisticScanDurationMs = c09040If.bleOpportunisticScanDurationMs;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.bleOpportunisticScanDurationMs, (AnonymousClass002.A01(this.bleScanDurationMs, this.bleScanCount * 31) + this.bleOpportunisticScanCount) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BluetoothMetrics{bleScanCount=");
        sbA0k.append(this.bleScanCount);
        sbA0k.append(", bleScanDurationMs=");
        sbA0k.append(this.bleScanDurationMs);
        sbA0k.append(", bleOpportunisticScanCount=");
        sbA0k.append(this.bleOpportunisticScanCount);
        sbA0k.append(", bleOpportunisticScanDurationMs=");
        return AnonymousClass002.A09(sbA0k, this.bleOpportunisticScanDurationMs);
    }
}
