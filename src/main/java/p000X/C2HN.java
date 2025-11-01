package p000X;

import android.os.BadParcelableException;
import android.os.Parcel;

/* renamed from: X.2HN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2HN {
    public static final ClassLoader A00 = C2HN.class.getClassLoader();

    public static void A00(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(AbstractC10760Rg.A0V(AbstractC44809L6o.A00(257), iDataAvail));
        }
    }
}
