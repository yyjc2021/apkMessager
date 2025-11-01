package com.meta.metaai.messaging.peoplesummary.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.InterfaceC44394Kvx;

/* loaded from: classes8.dex */
public final class PeopleSummaryParams implements Parcelable, InterfaceC44394Kvx {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(72);
    public long A00;
    public Integer A01;
    public String A02;

    @Override // p000X.InterfaceC44394Kvx
    public Integer Azy() {
        return this.A01;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PeopleSummaryParams) {
                PeopleSummaryParams peopleSummaryParams = (PeopleSummaryParams) obj;
                if (!C24750yX.areEqual(this.A02, peopleSummaryParams.A02) || this.A00 != peopleSummaryParams.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A02) + C18O.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PeopleSummaryParams(contactId=");
        sbA0k.append(this.A02);
        sbA0k.append(", previousTimestampInSec=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeLong(this.A00);
    }
}
