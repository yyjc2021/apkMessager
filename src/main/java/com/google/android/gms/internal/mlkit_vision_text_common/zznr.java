package com.google.android.gms.internal.mlkit_vision_text_common;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zznr extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(30);
    public Rect A00;
    public String A01;
    public String A02;
    public List A03;
    public List A04;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, this.A01, 1);
        AbstractC48712Cu.A09(parcel, this.A00, 2, i);
        AbstractC48712Cu.A0C(parcel, this.A03, 3);
        AbstractC48712Cu.A0A(parcel, this.A02, 4);
        AbstractC48712Cu.A0C(parcel, this.A04, 5);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
