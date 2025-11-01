package p000X;

import android.os.Parcel;
import android.view.accessibility.AccessibilityNodeInfo;
import com.facebook.privacy.e2ee.KeyPairVersion;

/* loaded from: classes11.dex */
public abstract class TIJ {
    public static Long A00(AccessibilityNodeInfo accessibilityNodeInfo, boolean z) {
        long jLongValue;
        Parcel parcelObtain = Parcel.obtain();
        accessibilityNodeInfo.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        long j = parcelObtain.readLong();
        if (A01(j, 0)) {
            parcelObtain.readInt();
        }
        if (A01(j, 1)) {
            parcelObtain.readLong();
        }
        if (A01(j, 2)) {
            parcelObtain.readInt();
        }
        if (A01(j, 3)) {
            parcelObtain.readLong();
        }
        if (A01(j, 4)) {
            parcelObtain.readLong();
        }
        if (A01(j, 5)) {
            parcelObtain.readLong();
        }
        Long lA0a = A01(j, 6) ? C18O.A0a(parcelObtain) : null;
        Long lA0a2 = A01(j, 7) ? C18O.A0a(parcelObtain) : null;
        if (z) {
            if (lA0a == null) {
                return null;
            }
            jLongValue = lA0a.longValue();
        } else {
            if (lA0a2 == null) {
                return null;
            }
            jLongValue = lA0a2.longValue();
        }
        return Long.valueOf(jLongValue & KeyPairVersion.UINT32MAX);
    }

    public static boolean A01(long j, int i) {
        return (j & (1 << i)) != 0;
    }
}
