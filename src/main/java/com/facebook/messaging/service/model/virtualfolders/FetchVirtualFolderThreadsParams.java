package com.facebook.messaging.service.model.virtualfolders;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.EnumC57382hd;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class FetchVirtualFolderThreadsParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(33);
    public int A00;
    public EnumC57382hd A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FetchVirtualFolderThreadsParams) {
                FetchVirtualFolderThreadsParams fetchVirtualFolderThreadsParams = (FetchVirtualFolderThreadsParams) obj;
                if (this.A00 != fetchVirtualFolderThreadsParams.A00 || this.A01 != fetchVirtualFolderThreadsParams.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.A00 + 31;
        return (i * 31) + AbstractC165647oU.A08(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FetchVirtualFolderThreadsParams{maxToFetch=");
        sbA0k.append(this.A00);
        sbA0k.append(", virtualFolderName=");
        return AbstractC165637oT.A0v(this.A01, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        AbstractC93734aB.A1J(parcel, this.A01);
    }
}
