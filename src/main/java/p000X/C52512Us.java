package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;

/* renamed from: X.2Us, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C52512Us extends C0JW implements C4BY {
    public static final AnonymousClass289 A02;
    public final List A00;
    public final List A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(C52512Us.class, null);
    }

    public C52512Us(List list, List list2) {
        this.A01 = list;
        this.A00 = list2;
        if (list.isEmpty()) {
            if (list2 == null || list2.isEmpty()) {
                throw AnonymousClass001.A0P("userKeys and pictureUrls cannot both be empty");
            }
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52512Us) {
                C52512Us c52512Us = (C52512Us) obj;
                if (!C24750yX.areEqual(this.A01, c52512Us.A01) || !C24750yX.areEqual(this.A00, c52512Us.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = AnonymousClass001.A00(this.A01) * 31;
        List list = this.A00;
        return iA00 + (list != null ? list.hashCode() : 0);
    }
}
