package com.facebookpay.logging;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class LoggingPolicy implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(22);
    public String A00;
    public ArrayList A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LoggingPolicy) {
                LoggingPolicy loggingPolicy = (LoggingPolicy) obj;
                if (!C24750yX.areEqual(this.A00, loggingPolicy.A00) || !C24750yX.areEqual(this.A01, loggingPolicy.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AbstractC93734aB.A03(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LoggingPolicy(loggingPolicyProduct=");
        sbA0k.append(this.A00);
        sbA0k.append(", clientSuppressionPolicy=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        Iterator itA0q = AbstractC44815L6u.A0q(parcel, this.A01);
        while (itA0q.hasNext()) {
            ((ClientSuppressionPolicy) itA0q.next()).writeToParcel(parcel, i);
        }
    }
}
