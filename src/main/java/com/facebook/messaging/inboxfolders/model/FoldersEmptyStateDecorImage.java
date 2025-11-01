package com.facebook.messaging.inboxfolders.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.ELt;

/* loaded from: classes6.dex */
public final class FoldersEmptyStateDecorImage implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(53);
    public int A00;
    public int A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FoldersEmptyStateDecorImage) {
                FoldersEmptyStateDecorImage foldersEmptyStateDecorImage = (FoldersEmptyStateDecorImage) obj;
                if (this.A00 != foldersEmptyStateDecorImage.A00 || this.A01 != foldersEmptyStateDecorImage.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.A00 + 31) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
