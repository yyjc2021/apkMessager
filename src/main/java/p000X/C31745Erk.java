package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.Erk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31745Erk extends C0JW {
    public static final AnonymousClass289 A01;
    public FLD A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C31745Erk.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C31745Erk) && this.A00 == ((C31745Erk) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
