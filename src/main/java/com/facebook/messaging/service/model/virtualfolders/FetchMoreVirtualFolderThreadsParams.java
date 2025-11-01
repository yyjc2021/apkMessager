package com.facebook.messaging.service.model.virtualfolders;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.EnumC57382hd;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class FetchMoreVirtualFolderThreadsParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(32);
    public int A00;
    public long A01;
    public EnumC57382hd A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FetchMoreVirtualFolderThreadsParams) {
                FetchMoreVirtualFolderThreadsParams fetchMoreVirtualFolderThreadsParams = (FetchMoreVirtualFolderThreadsParams) obj;
                if (this.A01 != fetchMoreVirtualFolderThreadsParams.A01 || this.A00 != fetchMoreVirtualFolderThreadsParams.A00 || this.A02 != fetchMoreVirtualFolderThreadsParams.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = ((C18O.A00(this.A01) + 31) * 31) + this.A00;
        return (iA00 * 31) + AbstractC165647oU.A08(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FetchMoreVirtualFolderThreadsParams{endTimeMs=");
        sbA0k.append(this.A01);
        sbA0k.append(", maxToFetch=");
        sbA0k.append(this.A00);
        sbA0k.append(", virtualFolderName=");
        return AbstractC165637oT.A0v(this.A02, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A01);
        parcel.writeInt(this.A00);
        AbstractC93734aB.A1J(parcel, this.A02);
    }
}
