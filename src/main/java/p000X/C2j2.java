package p000X;

import com.google.common.base.MoreObjects;

/* renamed from: X.2j2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2j2 {
    public final long A00;
    public final long A01;
    public final long A02;
    public final C0C8 A03;
    public final boolean A04;

    public C2j2(C0C8 c0c8, long j, long j2, long j3) {
        this.A03 = c0c8;
        this.A02 = j;
        this.A00 = j2;
        this.A01 = j3;
        this.A04 = false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C2j2 c2j2 = (C2j2) obj;
                if (this.A03 != c2j2.A03 || this.A00 != c2j2.A00 || this.A01 != c2j2.A01 || this.A04 != c2j2.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("mConnectionState", this.A03);
        stringHelper.add("mServiceGeneratedMs", this.A02);
        stringHelper.add("mLastConnectionMs", this.A00);
        stringHelper.add("mLastDisconnectMs", this.A01);
        stringHelper.add("mClockSkewDetected", this.A04);
        return stringHelper.toString();
    }

    public C2j2(C0C8 c0c8, long j, long j2, long j3, boolean z) {
        this.A03 = c0c8;
        this.A02 = j;
        this.A00 = j2;
        this.A01 = j3;
        this.A04 = z;
    }
}
