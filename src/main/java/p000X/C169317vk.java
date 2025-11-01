package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;

/* renamed from: X.7vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169317vk extends C0JW {
    public static final AnonymousClass289 A01;
    public final List A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C169317vk.class, null);
    }

    public C169317vk(List list) {
        this.A00 = list;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C169317vk) && C24750yX.areEqual(this.A00, ((C169317vk) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
