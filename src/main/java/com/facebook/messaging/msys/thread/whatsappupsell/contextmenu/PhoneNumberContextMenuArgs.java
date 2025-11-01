package com.facebook.messaging.msys.thread.whatsappupsell.contextmenu;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class PhoneNumberContextMenuArgs extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(28);
    public ThreadKey A00;
    public String A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PhoneNumberContextMenuArgs) {
                PhoneNumberContextMenuArgs phoneNumberContextMenuArgs = (PhoneNumberContextMenuArgs) obj;
                if (!C24750yX.areEqual(this.A01, phoneNumberContextMenuArgs.A01) || !C24750yX.areEqual(this.A00, phoneNumberContextMenuArgs.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A03(this.A01));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, i);
    }
}
