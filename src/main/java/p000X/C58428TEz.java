package p000X;

/* renamed from: X.TEz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58428TEz {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;

    public C58428TEz(long j, long j2, long j3, long j4) {
        this.A01 = j2;
        this.A00 = j3;
        if (j > 0) {
            this.A03 = j;
            this.A02 = (j * 8000000) / j3;
        } else {
            if (j4 > 0) {
                this.A03 = (j3 * j4) / 8000000;
            } else {
                this.A03 = j;
            }
            this.A02 = j4;
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SegmentInfo -> size: ");
        sbA0k.append(this.A03);
        sbA0k.append(", duration: ");
        sbA0k.append(this.A00);
        sbA0k.append(", bitrate: ");
        return AbstractC50863Ofy.A0u(sbA0k, this.A02);
    }
}
