package com.facebook.messaging.groups.members.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01925;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EmptyStateDecorImage implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(38);
    public int A00 = C01892.member_requests_empty_state_decor_image_dark;
    public int A01 = C01892.member_requests_empty_state_decor_image_light;
    public int A02 = C01925.member_requests_empty_state_decor_image_placeholder_dark;
    public int A03 = C01925.member_requests_empty_state_decor_image_placeholder_light;

    public EmptyStateDecorImage() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EmptyStateDecorImage) {
                EmptyStateDecorImage emptyStateDecorImage = (EmptyStateDecorImage) obj;
                if (this.A00 != emptyStateDecorImage.A00 || this.A01 != emptyStateDecorImage.A01 || this.A02 != emptyStateDecorImage.A02 || this.A03 != emptyStateDecorImage.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((this.A00 + 31) * 31) + this.A01) * 31) + this.A02) * 31) + this.A03;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
    }
}
