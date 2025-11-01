package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.6M2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6M2 {
    public static final C6M2 A03 = new C6M2(new C6M3[0]);
    public int A00;
    public final int A01;
    public final ImmutableList A02;

    /* JADX WARN: Multi-variable type inference failed */
    public C6M2(C6M3... c6m3Arr) {
        this.A02 = ImmutableList.copyOf(c6m3Arr);
        this.A01 = c6m3Arr.length;
        int i = 0;
        while (true) {
            ImmutableList immutableList = this.A02;
            if (i >= immutableList.size()) {
                return;
            }
            for (int i2 = i + 1; i2 < immutableList.size(); i2++) {
                if (immutableList.get(i).equals(immutableList.get(i2))) {
                    AbstractC116545dq.A05("TrackGroupArray", "", AnonymousClass001.A0L("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i++;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C6M2 c6m2 = (C6M2) obj;
                if (this.A01 != c6m2.A01 || !this.A02.equals(c6m2.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.A00;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.A02.hashCode();
        this.A00 = iHashCode;
        return iHashCode;
    }

    public String toString() {
        return this.A02.toString();
    }
}
