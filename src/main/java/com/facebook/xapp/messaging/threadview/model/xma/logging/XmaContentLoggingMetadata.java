package com.facebook.xapp.messaging.threadview.model.xma.logging;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C36455HTq;
import p000X.C9DD;
import p000X.InterfaceC118405he;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class XmaContentLoggingMetadata extends C0JW implements Parcelable, InterfaceC118405he {
    public static final Parcelable.Creator CREATOR = new C36455HTq(83);
    public C9DD A00;

    @NeverInline
    public XmaContentLoggingMetadata(C9DD c9dd) {
        this.A00 = c9dd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof XmaContentLoggingMetadata) && C24750yX.areEqual(this.A00, ((XmaContentLoggingMetadata) obj).A00));
    }

    public int hashCode() {
        C9DD c9dd = this.A00;
        if (c9dd == null) {
            return 0;
        }
        return c9dd.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C9DD c9dd = this.A00;
        C24750yX.A0K(c9dd, "null cannot be cast to non-null type com.facebook.graphql.minimal.model.MinimalFragmentModel");
        parcel.writeString(c9dd.A01.toString());
    }
}
