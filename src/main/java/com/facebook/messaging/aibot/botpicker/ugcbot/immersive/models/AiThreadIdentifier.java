package com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC22360AkL;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.HVy;

/* loaded from: classes6.dex */
public final class AiThreadIdentifier extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(31);
    public final ThreadKey A00;
    public final Long A01;

    public AiThreadIdentifier(ThreadKey threadKey, Long l) {
        C24750yX.A0G(threadKey, 1);
        this.A00 = threadKey;
        this.A01 = l;
    }

    public final boolean A00() {
        return this.A00.A14() && this.A01 != null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AiThreadIdentifier) {
                AiThreadIdentifier aiThreadIdentifier = (AiThreadIdentifier) obj;
                if (!C24750yX.areEqual(this.A00, aiThreadIdentifier.A00) || !C24750yX.areEqual(this.A01, aiThreadIdentifier.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A00) + AnonymousClass001.A00(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        Long l = this.A01;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            AbstractC22360AkL.A10(parcel, l);
        }
    }
}
