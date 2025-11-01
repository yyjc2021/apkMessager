package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6Ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130966Ea extends C0JW {
    public static final AnonymousClass289 A01;
    public final C130476Cb A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C130966Ea.class, null);
    }

    public C130966Ea(C130476Cb c130476Cb) {
        this.A00 = c130476Cb;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C130966Ea) && C24750yX.areEqual(this.A00, ((C130966Ea) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
