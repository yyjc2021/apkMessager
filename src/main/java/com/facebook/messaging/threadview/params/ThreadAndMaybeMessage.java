package com.facebook.messaging.threadview.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class ThreadAndMaybeMessage extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(84);
    public final ThreadKey A00;
    public final String A01;

    public ThreadAndMaybeMessage(ThreadKey threadKey, String str) {
        C24750yX.A0G(threadKey, 1);
        this.A00 = threadKey;
        this.A01 = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadAndMaybeMessage) {
                ThreadAndMaybeMessage threadAndMaybeMessage = (ThreadAndMaybeMessage) obj;
                if (!C24750yX.areEqual(this.A00, threadAndMaybeMessage.A00) || !C24750yX.areEqual(this.A01, threadAndMaybeMessage.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A00) + C18P.A05(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A01);
    }
}
