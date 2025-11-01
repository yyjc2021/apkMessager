package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class AddMembersParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(79);
    public ThreadKey A00;
    public ImmutableList A01;
    public boolean A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            AddMembersParams addMembersParams = (AddMembersParams) obj;
            if (this.A02 != addMembersParams.A02 || !this.A00.equals(addMembersParams.A00)) {
                return false;
            }
            ImmutableList immutableList = this.A01;
            ImmutableList immutableList2 = addMembersParams.A01;
            if (immutableList != null) {
                return immutableList.equals(immutableList2);
            }
            if (immutableList2 != null) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return ((C18N.A06(this.A00) + AnonymousClass001.A03(this.A01)) * 31) + (this.A02 ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeList(this.A01);
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
