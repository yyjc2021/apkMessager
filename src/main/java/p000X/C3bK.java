package p000X;

import android.os.Parcel;

/* renamed from: X.3bK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3bK extends RuntimeException {
    public C3bK(Parcel parcel, String str) {
        super(AbstractC10760Rg.A0r(str, " Parcel: pos=", " size=", parcel.dataPosition(), parcel.dataSize()));
    }
}
