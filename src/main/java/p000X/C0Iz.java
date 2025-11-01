package p000X;

/* renamed from: X.0Iz, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Iz extends AbstractC14600ds {
    public long mobileBytesRx;
    public long mobileBytesTx;
    public long wifiBytesRx;
    public long wifiBytesTx;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C0Iz c0Iz = (C0Iz) obj;
                if (this.mobileBytesTx != c0Iz.mobileBytesTx || this.mobileBytesRx != c0Iz.mobileBytesRx || this.wifiBytesTx != c0Iz.wifiBytesTx || this.wifiBytesRx != c0Iz.wifiBytesRx) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0Iz c0Iz = (C0Iz) abstractC14600ds;
        C0Iz c0Iz2 = (C0Iz) abstractC14600ds2;
        if (c0Iz2 == null) {
            c0Iz2 = new C0Iz();
        }
        if (c0Iz == null) {
            c0Iz2.mobileBytesRx = this.mobileBytesRx;
            c0Iz2.mobileBytesTx = this.mobileBytesTx;
            c0Iz2.wifiBytesRx = this.wifiBytesRx;
            c0Iz2.wifiBytesTx = this.wifiBytesTx;
            return c0Iz2;
        }
        c0Iz2.mobileBytesTx = this.mobileBytesTx - c0Iz.mobileBytesTx;
        c0Iz2.mobileBytesRx = this.mobileBytesRx - c0Iz.mobileBytesRx;
        c0Iz2.wifiBytesTx = this.wifiBytesTx - c0Iz.wifiBytesTx;
        c0Iz2.wifiBytesRx = this.wifiBytesRx - c0Iz.wifiBytesRx;
        return c0Iz2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0Iz c0Iz = (C0Iz) abstractC14600ds;
        C0Iz c0Iz2 = (C0Iz) abstractC14600ds2;
        if (c0Iz2 == null) {
            c0Iz2 = new C0Iz();
        }
        if (c0Iz == null) {
            c0Iz2.mobileBytesRx = this.mobileBytesRx;
            c0Iz2.mobileBytesTx = this.mobileBytesTx;
            c0Iz2.wifiBytesRx = this.wifiBytesRx;
            c0Iz2.wifiBytesTx = this.wifiBytesTx;
            return c0Iz2;
        }
        c0Iz2.mobileBytesTx = this.mobileBytesTx + c0Iz.mobileBytesTx;
        c0Iz2.mobileBytesRx = this.mobileBytesRx + c0Iz.mobileBytesRx;
        c0Iz2.wifiBytesTx = this.wifiBytesTx + c0Iz.wifiBytesTx;
        c0Iz2.wifiBytesRx = this.wifiBytesRx + c0Iz.wifiBytesRx;
        return c0Iz2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ void A0A(AbstractC14600ds abstractC14600ds) {
        C0Iz c0Iz = (C0Iz) abstractC14600ds;
        this.mobileBytesRx = c0Iz.mobileBytesRx;
        this.mobileBytesTx = c0Iz.mobileBytesTx;
        this.wifiBytesRx = c0Iz.wifiBytesRx;
        this.wifiBytesTx = c0Iz.wifiBytesTx;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.wifiBytesRx, AnonymousClass002.A01(this.wifiBytesTx, AnonymousClass002.A01(this.mobileBytesRx, AnonymousClass002.A00(this.mobileBytesTx))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NetworkMetrics{mobileBytesTx=");
        sbA0k.append(this.mobileBytesTx);
        sbA0k.append(", mobileBytesRx=");
        sbA0k.append(this.mobileBytesRx);
        sbA0k.append(", wifiBytesTx=");
        sbA0k.append(this.wifiBytesTx);
        sbA0k.append(", wifiBytesRx=");
        return AnonymousClass002.A09(sbA0k, this.wifiBytesRx);
    }
}
