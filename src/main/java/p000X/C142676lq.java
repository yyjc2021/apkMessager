package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6lq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142676lq extends C0JW {
    public static final AnonymousClass289 A01;
    public EnumC142686lr A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C142676lq.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C142676lq) && this.A00 == ((C142676lq) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
