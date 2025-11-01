package p000X;

import com.google.common.base.MoreObjects;

/* loaded from: classes7.dex */
public final class GA1 {
    public int A00 = -1;
    public int A01 = -1;
    public long A02 = -1;

    public String toString() {
        MoreObjects.ToStringHelper toStringHelper = new MoreObjects.ToStringHelper("FolderCountDebugInfo");
        toStringHelper.add("unread", this.A00);
        toStringHelper.add("unseen", this.A01);
        toStringHelper.add("recent_unread", -1);
        toStringHelper.add("updateTimestamp", this.A02);
        return toStringHelper.toString();
    }
}
