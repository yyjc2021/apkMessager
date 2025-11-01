package com.facebook.messaging.highlightstab.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.Serializable;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C47R;
import p000X.ELt;
import p000X.HHI;

@Serializable
/* loaded from: classes7.dex */
public final class HighlightsReactionContent extends C0JW implements Parcelable {
    public int A00;
    public long A01;
    public long A02;
    public String A03;
    public boolean A04;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = ELt.A00(47);

    public final class Companion {
        public final C47R serializer() {
            return HHI.A00;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof HighlightsReactionContent) {
                HighlightsReactionContent highlightsReactionContent = (HighlightsReactionContent) obj;
                if (!C24750yX.areEqual(this.A03, highlightsReactionContent.A03) || this.A04 != highlightsReactionContent.A04 || this.A02 != highlightsReactionContent.A02 || this.A00 != highlightsReactionContent.A00 || this.A01 != highlightsReactionContent.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = (AnonymousClass002.A01(this.A02, AbstractC56782gY.A01(AbstractC93734aB.A03(this.A03), this.A04)) + this.A00) * 31;
        long j = this.A01;
        return iA01 + ((int) (j ^ (j >>> 32)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeLong(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A01);
    }
}
