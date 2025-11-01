package p000X;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.smartcapture.resources.stringoverride.bloks.BloksStringOverrideFactory;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.NRq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48758NRq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        HashMap mapA0n = AbstractC44815L6u.A0n(parcel);
        int i = Build.VERSION.SDK_INT;
        ClassLoader classLoader = HashMap.class.getClassLoader();
        if (i >= 33) {
            parcel.readMap(mapA0n, classLoader, String.class, String.class);
        } else {
            parcel.readMap(mapA0n, classLoader);
        }
        BloksStringOverrideFactory bloksStringOverrideFactory = new BloksStringOverrideFactory();
        bloksStringOverrideFactory.A00 = mapA0n;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (AnonymousClass085.A00) {
        }
        return bloksStringOverrideFactory;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        return new BloksStringOverrideFactory[i];
    }
}
