package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;

/* renamed from: X.Erl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31746Erl extends C0JW {
    public static final AnonymousClass289 A01;
    public List A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C31746Erl.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C31746Erl) && C24750yX.areEqual(this.A00, ((C31746Erl) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
