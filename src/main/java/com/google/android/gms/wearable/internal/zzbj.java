package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.NRw;
import p000X.OYI;

/* loaded from: classes9.dex */
public final class zzbj extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(72);
    public int A00;
    public int A01;
    public int A02;
    public zzbu A03;

    public final void A00(OYI oyi) {
        int i = this.A00;
        if (i == 1) {
            oyi.Bu7(this.A03);
            return;
        }
        if (i == 2) {
            oyi.Bu5(this.A03);
            return;
        }
        if (i == 3) {
            oyi.C9Z(this.A03);
        } else if (i != 4) {
            Log.w("ChannelEventParcelable", AbstractC10760Rg.A0V(C18M.A00(312), i));
        } else {
            oyi.CIs(this.A03);
        }
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.A03);
        int i = this.A00;
        String string = i != 1 ? i != 2 ? i != 3 ? i != 4 ? Integer.toString(i) : "OUTPUT_CLOSED" : "INPUT_CLOSED" : C18M.A00(275) : "CHANNEL_OPENED";
        int i2 = this.A01;
        String string2 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? Integer.toString(i2) : "CLOSE_REASON_LOCAL_CLOSE" : "CLOSE_REASON_REMOTE_CLOSE" : "CLOSE_REASON_DISCONNECTED" : "CLOSE_REASON_NORMAL";
        int i3 = this.A02;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ChannelEventParcelable[, channel=");
        sbA0k.append(strValueOf);
        sbA0k.append(", type=");
        sbA0k.append(string);
        sbA0k.append(", closeReason=");
        sbA0k.append(string2);
        sbA0k.append(", appErrorCode=");
        sbA0k.append(i3);
        return AnonymousClass001.A0e("]", sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A09(parcel, this.A03, 2, i);
        AbstractC48712Cu.A06(parcel, 3, this.A00);
        AbstractC48712Cu.A06(parcel, 4, this.A01);
        AbstractC48712Cu.A06(parcel, 5, this.A02);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
