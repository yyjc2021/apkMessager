package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0Ek */
/* loaded from: classes.dex */
public abstract class AbstractC08260Ek {
    public static final Object A01(Parcelable.Creator creator, Parcelable parcelable, Class cls) {
        C24750yX.A0G(creator, 2);
        if (parcelable != null) {
            if (cls.isInstance(parcelable)) {
                return cls.cast(parcelable);
            }
            try {
                OpaqueParcelable opaqueParcelable = parcelable instanceof OpaqueParcelable ? (OpaqueParcelable) parcelable : null;
                if (opaqueParcelable != null) {
                    Parcel parcelObtain = Parcel.obtain();
                    C24750yX.A0C(parcelObtain);
                    try {
                        byte[] bArr = opaqueParcelable.A00;
                        parcelObtain.unmarshall(bArr, 0, bArr.length);
                        parcelObtain.setDataPosition(0);
                        return creator.createFromParcel(parcelObtain);
                    } finally {
                        parcelObtain.recycle();
                    }
                }
            } catch (Exception e) {
                C18960nH.A0Q("ActivityParcelableHacks", e, "Failed to restore, ignoring");
                return null;
            }
        }
        return null;
    }

    @NeverInline
    public static final OpaqueParcelable A00(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        return new OpaqueParcelable(parcelable);
    }
}
