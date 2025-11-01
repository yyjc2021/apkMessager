package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;

/* renamed from: X.32z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C672832z extends C0JW implements C4BY {
    public static final AnonymousClass289 A01;
    public List A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C672832z.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C672832z) && C24750yX.areEqual(this.A00, ((C672832z) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
