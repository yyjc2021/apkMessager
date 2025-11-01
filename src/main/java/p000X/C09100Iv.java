package p000X;

/* renamed from: X.0Iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C09100Iv extends AbstractC14600ds {
    public long blkIoTicks;
    public long cancelledWriteBytes;
    public long majorFaults;
    public long rcharBytes;
    public long readBytes;
    public long syscrCount;
    public long syscwCount;
    public long wcharBytes;
    public long writeBytes;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C09100Iv c09100Iv = (C09100Iv) obj;
                if (c09100Iv.rcharBytes != this.rcharBytes || c09100Iv.wcharBytes != this.wcharBytes || c09100Iv.syscrCount != this.syscrCount || c09100Iv.syscwCount != this.syscwCount || c09100Iv.readBytes != this.readBytes || c09100Iv.writeBytes != this.writeBytes || c09100Iv.cancelledWriteBytes != this.cancelledWriteBytes || c09100Iv.majorFaults != this.majorFaults || c09100Iv.blkIoTicks != this.blkIoTicks) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.AbstractC14600ds
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public void A0A(C09100Iv c09100Iv) {
        this.rcharBytes = c09100Iv.rcharBytes;
        this.wcharBytes = c09100Iv.wcharBytes;
        this.syscrCount = c09100Iv.syscrCount;
        this.syscwCount = c09100Iv.syscwCount;
        this.readBytes = c09100Iv.readBytes;
        this.writeBytes = c09100Iv.writeBytes;
        this.cancelledWriteBytes = c09100Iv.cancelledWriteBytes;
        this.majorFaults = c09100Iv.majorFaults;
        this.blkIoTicks = c09100Iv.blkIoTicks;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C09100Iv c09100Iv = (C09100Iv) abstractC14600ds;
        C09100Iv c09100Iv2 = (C09100Iv) abstractC14600ds2;
        if (c09100Iv2 == null) {
            c09100Iv2 = new C09100Iv();
        }
        if (c09100Iv == null) {
            c09100Iv2.A0A(this);
            return c09100Iv2;
        }
        c09100Iv2.rcharBytes = this.rcharBytes - c09100Iv.rcharBytes;
        c09100Iv2.wcharBytes = this.wcharBytes - c09100Iv.wcharBytes;
        c09100Iv2.syscrCount = this.syscrCount - c09100Iv.syscrCount;
        c09100Iv2.syscwCount = this.syscwCount - c09100Iv.syscwCount;
        c09100Iv2.readBytes = this.readBytes - c09100Iv.readBytes;
        c09100Iv2.writeBytes = this.writeBytes - c09100Iv.writeBytes;
        c09100Iv2.cancelledWriteBytes = this.cancelledWriteBytes - c09100Iv.cancelledWriteBytes;
        c09100Iv2.majorFaults = this.majorFaults - c09100Iv.majorFaults;
        c09100Iv2.blkIoTicks = this.blkIoTicks - c09100Iv.blkIoTicks;
        return c09100Iv2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C09100Iv c09100Iv = (C09100Iv) abstractC14600ds;
        C09100Iv c09100Iv2 = (C09100Iv) abstractC14600ds2;
        if (c09100Iv2 == null) {
            c09100Iv2 = new C09100Iv();
        }
        if (c09100Iv == null) {
            c09100Iv2.A0A(this);
            return c09100Iv2;
        }
        c09100Iv2.rcharBytes = this.rcharBytes + c09100Iv.rcharBytes;
        c09100Iv2.wcharBytes = this.wcharBytes + c09100Iv.wcharBytes;
        c09100Iv2.syscrCount = this.syscrCount + c09100Iv.syscrCount;
        c09100Iv2.syscwCount = this.syscwCount + c09100Iv.syscwCount;
        c09100Iv2.readBytes = this.readBytes + c09100Iv.readBytes;
        c09100Iv2.writeBytes = this.writeBytes + c09100Iv.writeBytes;
        c09100Iv2.cancelledWriteBytes = this.cancelledWriteBytes + c09100Iv.cancelledWriteBytes;
        c09100Iv2.majorFaults = this.majorFaults + c09100Iv.majorFaults;
        c09100Iv2.blkIoTicks = this.blkIoTicks + c09100Iv.blkIoTicks;
        return c09100Iv2;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.blkIoTicks, AnonymousClass002.A01(this.majorFaults, AnonymousClass002.A01(this.cancelledWriteBytes, AnonymousClass002.A01(this.writeBytes, AnonymousClass002.A01(this.readBytes, AnonymousClass002.A01(this.syscwCount, AnonymousClass002.A01(this.syscrCount, AnonymousClass002.A01(this.wcharBytes, AnonymousClass002.A00(this.rcharBytes)))))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DiskMetrics{rcharBytes=");
        sbA0k.append(this.rcharBytes);
        sbA0k.append(", wcharBytes=");
        sbA0k.append(this.wcharBytes);
        sbA0k.append(", syscrCount=");
        sbA0k.append(this.syscrCount);
        sbA0k.append(", syscwCount=");
        sbA0k.append(this.syscwCount);
        sbA0k.append(", readBytes=");
        sbA0k.append(this.readBytes);
        sbA0k.append(", writeBytes=");
        sbA0k.append(this.writeBytes);
        sbA0k.append(", cancelledWriteBytes=");
        sbA0k.append(this.cancelledWriteBytes);
        sbA0k.append(", majorFaults=");
        sbA0k.append(this.majorFaults);
        sbA0k.append(", blkIoTicks=");
        sbA0k.append(this.blkIoTicks);
        return AnonymousClass001.A0e("}", sbA0k);
    }
}
