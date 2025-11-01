package p000X;

import com.google.common.base.MoreObjects;

/* renamed from: X.1YJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1YJ {
    public long A04 = -1;
    public long A02 = -1;
    public int A00 = -1;
    public long A03 = -1;
    public EnumC32091Xz A05 = EnumC32091Xz.A05;
    public int A01 = -1;

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("lastUpdateTimestampMs", this.A04);
        stringHelper.add("lastFullUpdateTimestampMs", this.A02);
        stringHelper.add("lastFullUpdateSize", this.A00);
        stringHelper.add("lastMqttDisconnect", this.A03);
        stringHelper.add("lastPresenceFullListDownloadState", this.A05);
        stringHelper.add("numUsersOnline", this.A01);
        return C24750yX.A03(stringHelper);
    }
}
