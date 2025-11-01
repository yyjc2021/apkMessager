package p000X;

/* renamed from: X.0Ix, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Ix extends AbstractC14600ds {
    public long coarseTimeMs;
    public long fineTimeMs;
    public boolean isAttributionEnabled;
    public long mediumTimeMs;
    public final C0SJ tagLocationDetails;
    public long wifiScanCount;

    public boolean equals(Object obj) {
        int size;
        boolean zEquals;
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C0Ix c0Ix = (C0Ix) obj;
                if (this.isAttributionEnabled == c0Ix.isAttributionEnabled && this.fineTimeMs == c0Ix.fineTimeMs && this.mediumTimeMs == c0Ix.mediumTimeMs && this.coarseTimeMs == c0Ix.coarseTimeMs && this.wifiScanCount == c0Ix.wifiScanCount && (size = this.tagLocationDetails.size()) == c0Ix.tagLocationDetails.size()) {
                    for (int i = 0; i < size; i++) {
                        Object objA04 = this.tagLocationDetails.A04(i);
                        Object objA06 = this.tagLocationDetails.A06(i);
                        Object obj2 = c0Ix.tagLocationDetails.get(objA04);
                        if (objA06 != null) {
                            zEquals = objA06.equals(obj2);
                        } else if (obj2 == null) {
                            zEquals = c0Ix.tagLocationDetails.containsKey(objA04);
                        }
                        if (zEquals) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        long j;
        C0Ix c0Ix = (C0Ix) abstractC14600ds;
        C0Ix c0Ix2 = (C0Ix) abstractC14600ds2;
        if (c0Ix2 == null) {
            c0Ix2 = new C0Ix(this.isAttributionEnabled);
        }
        if (c0Ix == null) {
            c0Ix2.A0A(this);
        } else {
            c0Ix2.wifiScanCount = this.wifiScanCount - c0Ix.wifiScanCount;
            c0Ix2.fineTimeMs = this.fineTimeMs - c0Ix.fineTimeMs;
            c0Ix2.coarseTimeMs = this.coarseTimeMs - c0Ix.coarseTimeMs;
            c0Ix2.mediumTimeMs = this.mediumTimeMs - c0Ix.mediumTimeMs;
            if (c0Ix2.isAttributionEnabled) {
                int size = this.tagLocationDetails.size();
                for (int i = 0; i < size; i++) {
                    Object objA04 = this.tagLocationDetails.A04(i);
                    C14810eD c14810eD = (C14810eD) c0Ix.tagLocationDetails.get(objA04);
                    Object objA06 = this.tagLocationDetails.A06(i);
                    AnonymousClass066.A00(objA06);
                    C14810eD c14810eD2 = (C14810eD) objA06;
                    C14810eD c14810eD3 = new C14810eD();
                    long j2 = c14810eD2.A00;
                    if (c14810eD == null) {
                        c14810eD3.A00 = j2;
                        c14810eD3.A02 = c14810eD2.A02;
                        j = c14810eD2.A01;
                    } else {
                        c14810eD3.A00 = j2 - c14810eD.A00;
                        c14810eD3.A02 = c14810eD2.A02 - c14810eD.A02;
                        j = c14810eD2.A01 - c14810eD.A01;
                    }
                    c14810eD3.A01 = j;
                    c0Ix2.tagLocationDetails.put(objA04, c14810eD3);
                }
            }
        }
        return c0Ix2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        long j;
        C0Ix c0Ix = (C0Ix) abstractC14600ds;
        C0Ix c0Ix2 = (C0Ix) abstractC14600ds2;
        if (c0Ix2 == null) {
            c0Ix2 = new C0Ix(this.isAttributionEnabled);
        }
        if (c0Ix == null) {
            c0Ix2.A0A(this);
        } else {
            c0Ix2.wifiScanCount = this.wifiScanCount + c0Ix.wifiScanCount;
            c0Ix2.fineTimeMs = this.fineTimeMs + c0Ix.fineTimeMs;
            c0Ix2.coarseTimeMs = this.coarseTimeMs + c0Ix.coarseTimeMs;
            c0Ix2.mediumTimeMs = this.mediumTimeMs + c0Ix.mediumTimeMs;
            if (c0Ix2.isAttributionEnabled) {
                int size = this.tagLocationDetails.size();
                for (int i = 0; i < size; i++) {
                    Object objA04 = this.tagLocationDetails.A04(i);
                    C14810eD c14810eD = (C14810eD) c0Ix.tagLocationDetails.get(objA04);
                    C0SJ c0sj = c0Ix2.tagLocationDetails;
                    Object objA06 = this.tagLocationDetails.A06(i);
                    AnonymousClass066.A00(objA06);
                    C14810eD c14810eD2 = (C14810eD) objA06;
                    C14810eD c14810eD3 = new C14810eD();
                    long j2 = c14810eD2.A00;
                    if (c14810eD == null) {
                        c14810eD3.A00 = j2;
                        c14810eD3.A02 = c14810eD2.A02;
                        j = c14810eD2.A01;
                    } else {
                        c14810eD3.A00 = j2 + c14810eD.A00;
                        c14810eD3.A02 = c14810eD2.A02 + c14810eD.A02;
                        j = c14810eD2.A01 + c14810eD.A01;
                    }
                    c14810eD3.A01 = j;
                    c0sj.put(objA04, c14810eD3);
                }
                int size2 = c0Ix.tagLocationDetails.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Object objA042 = c0Ix.tagLocationDetails.A04(i2);
                    if (this.tagLocationDetails.get(objA042) == null) {
                        c0Ix2.tagLocationDetails.put(objA042, c0Ix.tagLocationDetails.A06(i2));
                    }
                }
            }
        }
        return c0Ix2;
    }

    @Override // p000X.AbstractC14600ds
    /* renamed from: A0B, reason: merged with bridge method [inline-methods] */
    public void A0A(C0Ix c0Ix) {
        this.wifiScanCount = c0Ix.wifiScanCount;
        this.fineTimeMs = c0Ix.fineTimeMs;
        this.mediumTimeMs = c0Ix.mediumTimeMs;
        this.coarseTimeMs = c0Ix.coarseTimeMs;
        if (c0Ix.isAttributionEnabled && this.isAttributionEnabled) {
            int size = this.tagLocationDetails.size();
            for (int i = 0; i < size; i++) {
                boolean zContainsKey = c0Ix.tagLocationDetails.containsKey(this.tagLocationDetails.A04(i));
                C0SJ c0sj = this.tagLocationDetails;
                if (zContainsKey) {
                    Object objA06 = c0sj.A06(i);
                    AnonymousClass066.A00(objA06);
                    C14810eD c14810eD = (C14810eD) objA06;
                    C14810eD c14810eD2 = (C14810eD) c0Ix.tagLocationDetails.A06(i);
                    c14810eD.A00 = c14810eD2.A00;
                    c14810eD.A02 = c14810eD2.A02;
                    c14810eD.A01 = c14810eD2.A01;
                } else {
                    c0sj.A05(i);
                }
            }
            int size2 = c0Ix.tagLocationDetails.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object objA04 = c0Ix.tagLocationDetails.A04(i2);
                C14810eD c14810eD3 = (C14810eD) c0Ix.tagLocationDetails.A06(i2);
                if (!this.tagLocationDetails.containsKey(objA04)) {
                    C0SJ c0sj2 = this.tagLocationDetails;
                    C14810eD c14810eD4 = new C14810eD();
                    c14810eD4.A00 = c14810eD3.A00;
                    c14810eD4.A02 = c14810eD3.A02;
                    c14810eD4.A01 = c14810eD3.A01;
                    c0sj2.put(objA04, c14810eD4);
                }
            }
        }
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.fineTimeMs, AnonymousClass002.A01(this.mediumTimeMs, AnonymousClass002.A01(this.coarseTimeMs, AnonymousClass002.A01(this.wifiScanCount, ((this.tagLocationDetails.hashCode() * 31) + (this.isAttributionEnabled ? 1 : 0)) * 31))));
    }

    public C0Ix(boolean z) {
        this.tagLocationDetails = new C0SJ(0);
        this.isAttributionEnabled = z;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LocationMetrics{wifiScanCount=");
        sbA0k.append(this.wifiScanCount);
        sbA0k.append(", isAttributionEnabled=");
        sbA0k.append(this.isAttributionEnabled);
        sbA0k.append(", tagLocationDetails=");
        sbA0k.append(this.tagLocationDetails);
        sbA0k.append(", fineTimeMs=");
        sbA0k.append(this.fineTimeMs);
        sbA0k.append(", mediumTimeMs=");
        sbA0k.append(this.mediumTimeMs);
        sbA0k.append(", coarseTimeMs=");
        return AnonymousClass002.A09(sbA0k, this.coarseTimeMs);
    }

    public C0Ix() {
        this(true);
    }
}
