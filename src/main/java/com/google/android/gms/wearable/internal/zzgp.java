package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zzgp extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(77);
    public int A00;
    public String A01;
    public String A02;
    public byte[] A03;

    public final String toString() {
        int i = this.A00;
        String str = this.A01;
        byte[] bArr = this.A03;
        String string = (bArr == null ? StrictModeDI.empty : Integer.valueOf(bArr.length)).toString();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MessageEventParcelable[");
        sbA0k.append(i);
        sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sbA0k.append(str);
        sbA0k.append(AnonymousClass000.A00(159));
        sbA0k.append(string);
        return AnonymousClass001.A0e("]", sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A06(parcel, 2, this.A00);
        AbstractC48712Cu.A0A(parcel, this.A01, 3);
        AbstractC48712Cu.A0D(parcel, this.A03, 4);
        AbstractC48712Cu.A0A(parcel, this.A02, 5);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
