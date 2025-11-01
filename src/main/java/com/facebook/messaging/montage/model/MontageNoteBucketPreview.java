package com.facebook.messaging.montage.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.EDQ;
import p000X.EnumC51172Oe;

/* loaded from: classes4.dex */
public final class MontageNoteBucketPreview extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EDQ(84);
    public final Note A00;
    public final User A01;
    public final EnumC51172Oe A02;
    public final boolean A03;

    public MontageNoteBucketPreview(Note note, User user, EnumC51172Oe enumC51172Oe, boolean z) {
        C24750yX.A0G(note, 1);
        C24750yX.A0G(user, 2);
        C24750yX.A0G(enumC51172Oe, 3);
        this.A00 = note;
        this.A01 = user;
        this.A02 = enumC51172Oe;
        this.A03 = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageNoteBucketPreview) {
                MontageNoteBucketPreview montageNoteBucketPreview = (MontageNoteBucketPreview) obj;
                if (!C24750yX.areEqual(this.A00, montageNoteBucketPreview.A00) || !C24750yX.areEqual(this.A01, montageNoteBucketPreview.A01) || this.A02 != montageNoteBucketPreview.A02 || this.A03 != montageNoteBucketPreview.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, C18N.A06(this.A00))), this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
        C18N.A1D(parcel, this.A02);
        parcel.writeInt(this.A03 ? 1 : 0);
    }
}
