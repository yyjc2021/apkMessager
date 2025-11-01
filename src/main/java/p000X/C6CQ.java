package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6CQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6CQ extends C0JW {
    public static final AnonymousClass289 A03;
    public final long A00;
    public final Long A01;
    public final String A02;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A03 = new AnonymousClass289(C6CQ.class, null);
    }

    @NeverInline
    public C6CQ(Long l, String str, long j) {
        C24750yX.A0G(str, 2);
        this.A00 = j;
        this.A02 = str;
        this.A01 = l;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6CQ) {
                C6CQ c6cq = (C6CQ) obj;
                if (this.A00 != c6cq.A00 || !C24750yX.areEqual(this.A02, c6cq.A02) || !C24750yX.areEqual(this.A01, c6cq.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A02, C18O.A00(this.A00) * 31) + AnonymousClass001.A00(this.A01);
    }
}
