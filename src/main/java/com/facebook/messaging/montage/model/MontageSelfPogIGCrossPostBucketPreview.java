package com.facebook.messaging.montage.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.User;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class MontageSelfPogIGCrossPostBucketPreview extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(85);
    public final IGCrossPostEligibleContent A00;
    public final User A01;

    public MontageSelfPogIGCrossPostBucketPreview(IGCrossPostEligibleContent iGCrossPostEligibleContent, User user) {
        C24750yX.A0G(user, 1);
        this.A01 = user;
        this.A00 = iGCrossPostEligibleContent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageSelfPogIGCrossPostBucketPreview) {
                MontageSelfPogIGCrossPostBucketPreview montageSelfPogIGCrossPostBucketPreview = (MontageSelfPogIGCrossPostBucketPreview) obj;
                if (!C24750yX.areEqual(this.A01, montageSelfPogIGCrossPostBucketPreview.A01) || !C24750yX.areEqual(this.A00, montageSelfPogIGCrossPostBucketPreview.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + AnonymousClass001.A00(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A01, i);
        IGCrossPostEligibleContent iGCrossPostEligibleContent = this.A00;
        if (iGCrossPostEligibleContent == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            iGCrossPostEligibleContent.writeToParcel(parcel, i);
        }
    }
}
