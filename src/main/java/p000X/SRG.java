package p000X;

/* loaded from: classes11.dex */
public final class SRG extends T88 {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof T88) {
                SRG srg = (SRG) ((T88) obj);
                if (this.A04 != srg.A04 || this.A01 != srg.A01 || this.A00 != srg.A00 || this.A03 != srg.A03 || this.A02 != srg.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((1000003 ^ ((int) this.A04)) * 1000003) ^ this.A01) * 1000003) ^ this.A00) * 1000003) ^ ((int) this.A03)) * 1000003) ^ this.A02;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EventStoreConfig{maxStorageSizeInBytes=");
        sbA0k.append(this.A04);
        sbA0k.append(", loadBatchSize=");
        sbA0k.append(this.A01);
        sbA0k.append(", criticalSectionEnterTimeoutMs=");
        sbA0k.append(this.A00);
        sbA0k.append(", eventCleanUpAge=");
        sbA0k.append(this.A03);
        sbA0k.append(", maxBlobByteSizePerRow=");
        sbA0k.append(this.A02);
        return C18O.A0n(sbA0k);
    }
}
