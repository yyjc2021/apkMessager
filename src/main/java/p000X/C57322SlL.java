package p000X;

import com.google.common.base.MoreObjects;

/* renamed from: X.SlL, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57322SlL {
    public long A00;
    public long A01;
    public long A02;
    public C0C8 A03;
    public String A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C57322SlL c57322SlL = (C57322SlL) obj;
                if (!this.A04.equals(c57322SlL.A04) || this.A03 != c57322SlL.A03 || this.A00 != c57322SlL.A00 || this.A01 != c57322SlL.A01 || this.A05 != c57322SlL.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("mUserId", this.A04);
        stringHelper.add("mConnectionState", this.A03);
        stringHelper.add("mServiceGeneratedMs", this.A02);
        stringHelper.add("mLastConnectionMs", this.A00);
        stringHelper.add("mLastDisconnectMs", this.A01);
        stringHelper.add("mClockSkewDetected", this.A05);
        return stringHelper.toString();
    }
}
