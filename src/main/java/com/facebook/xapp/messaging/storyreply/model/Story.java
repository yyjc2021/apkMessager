package com.facebook.xapp.messaging.storyreply.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import p000X.AbstractC22360AkL;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes8.dex */
public final class Story extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(59);
    public Photo A00;
    public Long A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Story) {
                Story story = (Story) obj;
                if (!C24750yX.areEqual(this.A04, story.A04) || !C24750yX.areEqual(this.A05, story.A05) || this.A06 != story.A06 || !C24750yX.areEqual(this.A02, story.A02) || !C24750yX.areEqual(this.A00, story.A00) || !C24750yX.areEqual(this.A01, story.A01) || !C24750yX.areEqual(this.A03, story.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AbstractC56782gY.A01(AnonymousClass001.A04(this.A05, AbstractC93734aB.A03(this.A04)), this.A06) + C18P.A05(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A04(this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeString(this.A02);
        parcel.writeParcelable(this.A00, i);
        Long l = this.A01;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            AbstractC22360AkL.A10(parcel, l);
        }
        parcel.writeString(this.A03);
    }
}
