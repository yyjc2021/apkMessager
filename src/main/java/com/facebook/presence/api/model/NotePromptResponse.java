package com.facebook.presence.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.User;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C44888LAh;

/* loaded from: classes6.dex */
public final class NotePromptResponse extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44888LAh(98);
    public final long A00;
    public final long A01;
    public final NotePrompt A02;
    public final User A03;
    public final String A04;

    public NotePromptResponse(NotePrompt notePrompt, User user, String str, long j, long j2) {
        C18O.A1N(user, 2, notePrompt);
        this.A01 = j;
        this.A03 = user;
        this.A04 = str;
        this.A00 = j2;
        this.A02 = notePrompt;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NotePromptResponse) {
                NotePromptResponse notePromptResponse = (NotePromptResponse) obj;
                if (this.A01 != notePromptResponse.A01 || !C24750yX.areEqual(this.A03, notePromptResponse.A03) || !C24750yX.areEqual(this.A04, notePromptResponse.A04) || this.A00 != notePromptResponse.A00 || !C24750yX.areEqual(this.A02, notePromptResponse.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass002.A01(this.A00, (AnonymousClass002.A03(this.A03, AnonymousClass002.A00(this.A01)) + C18P.A05(this.A04)) * 31));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A01);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A04);
        parcel.writeLong(this.A00);
        this.A02.writeToParcel(parcel, i);
    }
}
