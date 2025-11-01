package com.facebook.xapp.messaging.threadview.model.highlightstab;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22364AkP;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C36455HTq;
import p000X.InterfaceC161617hP;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HighlightsTabBirthdayReplyMetadata extends C0JW implements Parcelable, InterfaceC161617hP {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(69);
    public Integer A00 = null;

    public HighlightsTabBirthdayReplyMetadata() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof HighlightsTabBirthdayReplyMetadata) && C24750yX.areEqual(this.A00, ((HighlightsTabBirthdayReplyMetadata) obj).A00));
    }

    public int hashCode() {
        Integer num = this.A00;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(AbstractC22364AkP.A01(parcel, this.A00));
    }
}
