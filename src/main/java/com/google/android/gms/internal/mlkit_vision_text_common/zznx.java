package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zznx extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(33);
    public String A00;
    public List A01;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, this.A00, 1);
        AbstractC48712Cu.A0C(parcel, this.A01, 2);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
