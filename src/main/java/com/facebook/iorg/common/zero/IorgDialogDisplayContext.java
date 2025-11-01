package com.facebook.iorg.common.zero;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC50865Og0;
import p000X.AbstractC93734aB;

/* loaded from: classes11.dex */
public enum IorgDialogDisplayContext implements Parcelable {
    IORG_APP,
    EXTERNAL_REQUEST,
    /* JADX INFO: Fake field, exist only in values array */
    FROM_BACKGROUND;

    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(15);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC93734aB.A1J(parcel, this);
    }
}
