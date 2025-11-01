package com.facebook.inspiration.bottomtray.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Enums;
import java.util.Locale;
import p000X.AbstractC44810L6p;
import p000X.C24750yX;
import p000X.C54144QqG;
import p000X.Pj9;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class BottomTrayInspirationActionReason implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(36);
    public String A00;

    public BottomTrayInspirationActionReason(Pj9 pj9) {
        String str = pj9.mValue;
        C24750yX.A0C(str);
        Locale locale = Locale.US;
        C24750yX.A0D(locale);
        this.A00 = AbstractC44810L6p.A0u(locale, str);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final Pj9 A00() {
        String str = this.A00;
        return Enums.getIfPresent(Pj9.class, str).isPresent() ? Pj9.valueOf(str) : Pj9.A0P;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
    }
}
