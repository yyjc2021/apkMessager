package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wearable.Channel;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AbstractC93734aB;
import p000X.AbstractC94814cG;
import p000X.AnonymousClass001;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zzbu extends AbstractSafeParcelable implements Parcelable, Channel {
    public static final Parcelable.Creator CREATOR = NRw.A01(73);
    public String A00;
    public String A01;
    public String A02;

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof zzbu) {
                zzbu zzbuVar = (zzbu) obj;
                if (!this.A00.equals(zzbuVar.A00) || !AbstractC94814cG.A01(zzbuVar.A01, this.A01) || !AbstractC94814cG.A01(zzbuVar.A02, this.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }

    public final String toString() {
        String str = this.A00;
        int i = 0;
        for (char c : str.toCharArray()) {
            i += c;
        }
        String strTrim = str.trim();
        int length = strTrim.length();
        if (length > 25) {
            String strSubstring = strTrim.substring(0, 10);
            String strSubstring2 = strTrim.substring(length - 10, length);
            StringBuilder sbA0n = AnonymousClass001.A0n(strSubstring);
            sbA0n.append("...");
            sbA0n.append(strSubstring2);
            sbA0n.append("::");
            strTrim = AbstractC93734aB.A1A(sbA0n, i);
        }
        return AbstractC10760Rg.A15("Channel{token=", strTrim, ", nodeId=", this.A01, ", path=", this.A02, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, this.A00, 2);
        AbstractC48712Cu.A0A(parcel, this.A01, 3);
        AbstractC48712Cu.A0A(parcel, this.A02, 4);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
