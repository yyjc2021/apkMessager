package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.datepicker.CalendarConstraints;
import java.util.List;
import p000X.C42709KIg;
import p000X.C42710KIh;
import p000X.InterfaceC44478KxK;
import p000X.NRw;

/* loaded from: classes8.dex */
public final class CompositeDateValidator implements CalendarConstraints.DateValidator {
    public InterfaceC44478KxK A00;
    public List A01;
    public static final InterfaceC44478KxK A03 = new C42709KIg();
    public static final InterfaceC44478KxK A02 = new C42710KIh();
    public static final Parcelable.Creator CREATOR = new NRw(84);

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    public boolean BcR(long j) {
        return this.A00.BcS(this.A01, j);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CompositeDateValidator) {
                CompositeDateValidator compositeDateValidator = (CompositeDateValidator) obj;
                if (!this.A01.equals(compositeDateValidator.A01) || this.A00.As9() != compositeDateValidator.A00.As9()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.A01.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.A01);
        parcel.writeInt(this.A00.As9());
    }
}
