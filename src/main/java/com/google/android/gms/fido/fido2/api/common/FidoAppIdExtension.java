package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class FidoAppIdExtension extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(18);
    public String A00;

    public boolean equals(Object obj) {
        if (obj instanceof FidoAppIdExtension) {
            return this.A00.equals(((FidoAppIdExtension) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC44811L6q.A01(this.A00);
    }

    public final String toString() {
        return AbstractC10760Rg.A0k("FidoAppIdExtension{appid='", this.A00, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC44812L6r.A1K(parcel, this.A00, AbstractC44811L6q.A00(parcel));
    }
}
