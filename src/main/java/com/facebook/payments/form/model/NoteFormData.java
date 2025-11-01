package com.facebook.payments.form.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class NoteFormData implements Parcelable, PaymentsFormData {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(11);
    public FormFieldAttributes A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof NoteFormData) && C24750yX.areEqual(this.A00, ((NoteFormData) obj).A00));
    }

    public int hashCode() {
        return C2N6.A03(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
    }
}
