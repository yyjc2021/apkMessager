package com.facebook.messaging.communitymessaging.events.extension.eventrsvp.viewdata.uimodel;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.CLH;

/* loaded from: classes6.dex */
public final class EventRsvpState extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(24);
    public final CLH A00;
    public final CLH A01;
    public final String A02;

    public EventRsvpState(CLH clh, CLH clh2, String str) {
        C18P.A1I(str, clh);
        this.A02 = str;
        this.A00 = clh;
        this.A01 = clh2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EventRsvpState) {
                EventRsvpState eventRsvpState = (EventRsvpState) obj;
                if (!C24750yX.areEqual(this.A02, eventRsvpState.A02) || this.A00 != eventRsvpState.A00 || this.A01 != eventRsvpState.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A00, AbstractC93734aB.A03(this.A02)) + AnonymousClass001.A00(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        C18N.A1D(parcel, this.A00);
        CLH clh = this.A01;
        if (clh == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, clh);
        }
    }
}
