package com.facebook.messaging.highlightstab.loader;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes6.dex */
public final class HighlightsTabFeedLoaderState extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(39);
    public final Boolean A00;
    public final Integer A01;

    public HighlightsTabFeedLoaderState(Boolean bool, Integer num) {
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A00 = bool;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof HighlightsTabFeedLoaderState) {
                HighlightsTabFeedLoaderState highlightsTabFeedLoaderState = (HighlightsTabFeedLoaderState) obj;
                if (this.A01 != highlightsTabFeedLoaderState.A01 || !C24750yX.areEqual(this.A00, highlightsTabFeedLoaderState.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iIntValue = this.A01.intValue();
        return (AbstractC22353AkE.A04(1 != iIntValue ? "LOADING" : "LOADED", iIntValue) * 31) + AnonymousClass001.A00(this.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBooleanValue;
        C24750yX.A0G(parcel, 0);
        parcel.writeString(1 - this.A01.intValue() != 0 ? "LOADING" : "LOADED");
        Boolean bool = this.A00;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            parcel.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        parcel.writeInt(iBooleanValue);
    }
}
