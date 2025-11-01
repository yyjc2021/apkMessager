package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.73R, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C73R extends C0JW implements InterfaceC876546f {
    public static final AnonymousClass289 A01;
    public final List A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C73R.class, null);
    }

    @NeverInline
    public C73R(List list) {
        this.A00 = list;
        if (list.isEmpty()) {
            throw AbstractC93744aC.A0V();
        }
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C73R) && C24750yX.areEqual(this.A00, ((C73R) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
