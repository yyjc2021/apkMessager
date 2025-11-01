package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BWJ extends C0JW implements C4BY {
    public static final AnonymousClass289 A03;
    public Double A01 = null;
    public Integer A02 = null;
    public Double A00 = null;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A03 = new AnonymousClass289(BWJ.class, null);
    }

    public BWJ() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BWJ) {
                BWJ bwj = (BWJ) obj;
                if (!C24750yX.areEqual(this.A01, bwj.A01) || !C24750yX.areEqual(this.A02, bwj.A02) || !C24750yX.areEqual(this.A00, bwj.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((AnonymousClass001.A00(this.A01) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A00);
    }
}
