package com.facebook.messaging.reels.unreadviewer.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class SenderInfo extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(43);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SenderInfo) {
                SenderInfo senderInfo = (SenderInfo) obj;
                if (!C24750yX.areEqual(this.A00, senderInfo.A00) || !C24750yX.areEqual(this.A01, senderInfo.A01) || !C24750yX.areEqual(this.A03, senderInfo.A03) || !C24750yX.areEqual(this.A02, senderInfo.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A03, (AbstractC93734aB.A03(this.A00) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
    }
}
