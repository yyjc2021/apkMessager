package com.facebook.messaging.integrity.frx.p050ui.nav;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FRXNavState implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(75);
    public ArrayList A00 = AnonymousClass001.A0t();

    public FRXNavState() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof FRXNavState) {
            return C24750yX.areEqual(this.A00, ((FRXNavState) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeTypedList(this.A00);
    }
}
