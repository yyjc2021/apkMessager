package p000X;

/* loaded from: classes11.dex */
public final class SSG extends AbstractC57056Sd3 {
    public int A00;
    public long A01;

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC57056Sd3) {
                SSG ssg = (SSG) ((AbstractC57056Sd3) obj);
                if (this.A00 != ssg.A00 || this.A01 != ssg.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i = this.A00 ^ 1000003;
        long j = this.A01;
        return (i * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        int i = this.A00;
        long j = this.A01;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EventRecord{eventType=");
        sbA0k.append(i);
        sbA0k.append(", eventTimestamp=");
        sbA0k.append(j);
        return C18O.A0n(sbA0k);
    }
}
