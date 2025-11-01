package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.2Ux, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2Ux extends C0JW implements C4BY {
    public static final AnonymousClass289 A03;
    public final CharSequence A00;
    public final boolean A01;
    public final boolean A02;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A03 = new AnonymousClass289(C2Ux.class, null);
    }

    public C2Ux(CharSequence charSequence, boolean z, boolean z2) {
        this.A00 = charSequence;
        this.A01 = z;
        this.A02 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2Ux) {
                C2Ux c2Ux = (C2Ux) obj;
                if (!C24750yX.areEqual(this.A00, c2Ux.A00) || this.A01 != c2Ux.A01 || this.A02 != c2Ux.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(C18N.A06(this.A00), this.A01) + AbstractC56782gY.A02(this.A02);
    }
}
