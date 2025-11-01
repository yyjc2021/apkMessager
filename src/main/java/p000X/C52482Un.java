package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.2Un */
/* loaded from: classes2.dex */
public final class C52482Un extends C0JW implements C4BY {
    public static final AnonymousClass289 A03;
    public final boolean A00;
    public final boolean A01;
    public final boolean A02;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A03 = new AnonymousClass289(C52482Un.class, null);
    }

    public C52482Un(boolean z, boolean z2, boolean z3) {
        this.A02 = z;
        this.A00 = z2;
        this.A01 = z3;
        if (!z && !z2 && !z3) {
            throw AnonymousClass001.A0P("Invalid metadata if nothing was muted.");
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52482Un) {
                C52482Un c52482Un = (C52482Un) obj;
                if (this.A02 != c52482Un.A02 || this.A00 != c52482Un.A00 || this.A01 != c52482Un.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AbstractC56782gY.A02(this.A02) * 31, this.A00) + AbstractC56782gY.A02(this.A01);
    }

    public C52482Un() {
        this(false, false, false);
        throw C0RU.createAndThrow();
    }
}
