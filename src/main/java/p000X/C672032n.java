package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.ArrayList;

/* renamed from: X.32n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C672032n extends C0JW {
    public static final AnonymousClass289 A02;
    public ArrayList A00;
    public ArrayList A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(C672032n.class, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C672032n) {
                C672032n c672032n = (C672032n) obj;
                if (!C24750yX.areEqual(this.A00, c672032n.A00) || !C24750yX.areEqual(this.A01, c672032n.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }
}
