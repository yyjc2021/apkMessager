package com.facebook.messaging.montage.viewer.reaction;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.UserKey;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class MontageMessageReactionViewModel extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(21);
    public final int A00;
    public final int A01;
    public final Rect A02;
    public final UserKey A03;
    public final String A04;

    public MontageMessageReactionViewModel(Rect rect, UserKey userKey, String str, int i, int i2) {
        C18P.A1I(userKey, str);
        this.A03 = userKey;
        this.A04 = str;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = rect;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageMessageReactionViewModel) {
                MontageMessageReactionViewModel montageMessageReactionViewModel = (MontageMessageReactionViewModel) obj;
                if (!C24750yX.areEqual(this.A03, montageMessageReactionViewModel.A03) || !C24750yX.areEqual(this.A04, montageMessageReactionViewModel.A04) || this.A00 != montageMessageReactionViewModel.A00 || this.A01 != montageMessageReactionViewModel.A01 || !C24750yX.areEqual(this.A02, montageMessageReactionViewModel.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass001.A04(this.A04, C18N.A06(this.A03)) + this.A00) * 31) + this.A01) * 31) + AnonymousClass001.A00(this.A02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeParcelable(this.A02, i);
    }
}
