package com.facebook.presence.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C44888LAh;

/* loaded from: classes6.dex */
public final class NotePromptResponseQueryResult extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44888LAh(99);
    public NotePromptPaginationInfo A00;
    public List A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NotePromptResponseQueryResult) {
                NotePromptResponseQueryResult notePromptResponseQueryResult = (NotePromptResponseQueryResult) obj;
                if (!C24750yX.areEqual(this.A01, notePromptResponseQueryResult.A01) || !C24750yX.areEqual(this.A00, notePromptResponseQueryResult.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass001.A00(this.A01) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        List list = this.A01;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            Iterator itA12 = AbstractC22359AkK.A12(parcel, list);
            while (itA12.hasNext()) {
                ((NotePromptResponse) itA12.next()).writeToParcel(parcel, i);
            }
        }
        this.A00.writeToParcel(parcel, i);
    }
}
