package com.facebook.presence.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C44888LAh;

/* loaded from: classes6.dex */
public final class NotePromptPaginationInfo extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44888LAh(97);
    public String A00;
    public boolean A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NotePromptPaginationInfo) {
                NotePromptPaginationInfo notePromptPaginationInfo = (NotePromptPaginationInfo) obj;
                if (!C24750yX.areEqual(this.A00, notePromptPaginationInfo.A00) || this.A01 != notePromptPaginationInfo.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(C18P.A05(this.A00) * 31, this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
