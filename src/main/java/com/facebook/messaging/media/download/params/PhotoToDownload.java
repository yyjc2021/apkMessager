package com.facebook.messaging.media.download.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes5.dex */
public final class PhotoToDownload extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(86);
    public final ThreadKey A00;
    public final Boolean A01;
    public final String A02;
    public final String A03;

    public PhotoToDownload(ThreadKey threadKey, Boolean bool, String str, String str2) {
        this.A03 = str;
        this.A02 = str2;
        this.A00 = threadKey;
        this.A01 = bool;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PhotoToDownload) {
                PhotoToDownload photoToDownload = (PhotoToDownload) obj;
                if (!C24750yX.areEqual(this.A03, photoToDownload.A03) || !C24750yX.areEqual(this.A02, photoToDownload.A02) || !C24750yX.areEqual(this.A00, photoToDownload.A00) || !C24750yX.areEqual(this.A01, photoToDownload.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((C18P.A05(this.A03) * 31) + C18P.A05(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBooleanValue;
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeParcelable(this.A00, i);
        Boolean bool = this.A01;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            parcel.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        parcel.writeInt(iBooleanValue);
    }
}
