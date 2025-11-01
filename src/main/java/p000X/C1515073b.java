package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.73b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1515073b extends C0JW implements InterfaceC876546f {
    public static final AnonymousClass289 A01;
    public final Long A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C1515073b.class, null);
    }

    public C1515073b(Long l) {
        this.A00 = l;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C1515073b) && C24750yX.areEqual(this.A00, ((C1515073b) obj).A00));
    }

    public int hashCode() {
        Long l = this.A00;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }
}
