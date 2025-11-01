package com.facebook.messaging.montage.forked.model.viewer;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class StoryviewerReply implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(67);
    public long A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StoryviewerReply) {
                StoryviewerReply storyviewerReply = (StoryviewerReply) obj;
                if (!C24750yX.areEqual(this.A01, storyviewerReply.A01) || this.A00 != storyviewerReply.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A03(this.A01), this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeLong(this.A00);
    }
}
