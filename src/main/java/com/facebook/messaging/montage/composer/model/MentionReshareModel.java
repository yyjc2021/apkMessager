package com.facebook.messaging.montage.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.montage.model.MontageUser;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EDQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class MentionReshareModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EDQ(64);
    public float A00 = 1.0f;
    public MontageUser A01;
    public String A02;

    public MentionReshareModel(MontageUser montageUser, String str) {
        this.A01 = montageUser;
        C2N6.A07(str, "storyId");
        this.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MentionReshareModel) {
                MentionReshareModel mentionReshareModel = (MentionReshareModel) obj;
                if (!C24750yX.areEqual(this.A01, mentionReshareModel.A01) || this.A00 != mentionReshareModel.A00 || !C24750yX.areEqual(this.A02, mentionReshareModel.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, (C2N6.A03(this.A01) * 31) + Float.floatToIntBits(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        this.A01.writeToParcel(parcel, i);
        parcel.writeFloat(this.A00);
        parcel.writeString(this.A02);
    }
}
