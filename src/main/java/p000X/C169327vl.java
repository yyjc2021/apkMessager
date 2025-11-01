package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.contextualmessage.model.ContextualMessageEntity;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.7vl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169327vl extends C0JW {
    public static final AnonymousClass289 A02;
    public final ContextualMessageEntity A00;
    public final boolean A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(C169327vl.class, null);
    }

    public C169327vl(ContextualMessageEntity contextualMessageEntity, boolean z) {
        this.A00 = contextualMessageEntity;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C169327vl) {
                C169327vl c169327vl = (C169327vl) obj;
                if (!C24750yX.areEqual(this.A00, c169327vl.A00) || this.A01 != c169327vl.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(C18N.A06(this.A00), this.A01);
    }
}
