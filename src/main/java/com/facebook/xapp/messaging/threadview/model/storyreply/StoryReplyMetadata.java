package com.facebook.xapp.messaging.threadview.model.storyreply;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;
import p000X.InterfaceC118405he;

/* loaded from: classes8.dex */
public final class StoryReplyMetadata extends C0JW implements Parcelable, InterfaceC118405he {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(80);
    public String A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StoryReplyMetadata) {
                StoryReplyMetadata storyReplyMetadata = (StoryReplyMetadata) obj;
                if (!C24750yX.areEqual(this.A01, storyReplyMetadata.A01) || !C24750yX.areEqual(this.A00, storyReplyMetadata.A00) || !C24750yX.areEqual(this.A02, storyReplyMetadata.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C18P.A05(this.A01) * 31) + C18P.A05(this.A00)) * 31) + AbstractC93734aB.A04(this.A02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
        parcel.writeString(this.A02);
    }
}
