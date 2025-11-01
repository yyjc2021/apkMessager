package com.facebook.presence.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.User;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C44839L7x;

/* loaded from: classes2.dex */
public final class NoteWithUserInfo extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(0);
    public final Note A00;
    public final User A01;

    public NoteWithUserInfo(Note note, User user) {
        C18P.A1I(note, user);
        this.A00 = note;
        this.A01 = user;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NoteWithUserInfo) {
                NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) obj;
                if (!C24750yX.areEqual(this.A00, noteWithUserInfo.A00) || !C24750yX.areEqual(this.A01, noteWithUserInfo.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        this.A00.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A01, i);
    }
}
