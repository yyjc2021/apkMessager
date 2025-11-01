package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.BVo */
/* loaded from: classes6.dex */
public final class C23973BVo extends C0JW implements InterfaceC30046E6j {
    public static final AnonymousClass289 A01;
    public int A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C23973BVo.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C23973BVo) && this.A00 == ((C23973BVo) obj).A00);
    }

    public int hashCode() {
        return this.A00;
    }
}
