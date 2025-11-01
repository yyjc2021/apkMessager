package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.forker.Process;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC48712Cu;
import p000X.AbstractC93744aC;
import p000X.C18M;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zzcj extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(75);
    public int A00;
    public String A01;

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (this != obj) {
            if (obj instanceof zzcj) {
                zzcj zzcjVar = (zzcj) obj;
                if (this.A00 != zzcjVar.A00 || ((str = this.A01) != (str2 = zzcjVar.A01) && (str == null || !str.equals(str2)))) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return AbstractC93744aC.A03(Integer.valueOf(this.A00), this.A01);
    }

    public final String toString() {
        String strA00;
        int i = this.A00;
        switch (i) {
            case -9:
                strA00 = "Migration was cancelled";
                break;
            case -8:
                strA00 = "Another migration is already in progress";
                break;
            case -7:
                strA00 = "Connect message malformed";
                break;
            case -6:
                strA00 = "Migration status mismatch between watch and phone";
                break;
            case Process.SD_STDOUT /* -5 */:
                strA00 = "Phone switching feature disabled";
                break;
            case Process.SD_PIPE /* -4 */:
                strA00 = "Did not receive connect msg";
                break;
            case Process.SD_BLACK_HOLE /* -3 */:
                strA00 = "No bluetooth connection";
                break;
            case -2:
                strA00 = "Accounts mismatch";
                break;
            case -1:
                strA00 = "Unknown failure";
                break;
            case 0:
                strA00 = C18M.A00(278);
                break;
            case 1:
                strA00 = "Connection handshake in progress";
                break;
            case 2:
                strA00 = "Connection handshake complete";
                break;
            case 3:
                strA00 = "Sync with old node suspended";
                break;
            case 4:
                strA00 = "Control plane transport connected";
                break;
            case 5:
                strA00 = "Accounts Matched";
                break;
            case 6:
                strA00 = "Association to watch terminated";
                break;
            default:
                strA00 = AbstractC10760Rg.A0V("Unrecognized state value: ", i);
                break;
        }
        return String.format("ConnectionStateEvent: address: %s, state: %s", this.A01, strA00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A06(parcel, 1, this.A00);
        AbstractC44812L6r.A1K(parcel, this.A01, iA00);
    }
}
