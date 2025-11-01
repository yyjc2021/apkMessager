package com.facebookpay.logging;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC22364AkP;
import p000X.AbstractC36434HSp;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class LoggingContext implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(21);
    public long A00;
    public LoggingPolicy A01;
    public String A02;
    public Set A03;
    public Set A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LoggingContext) {
                LoggingContext loggingContext = (LoggingContext) obj;
                if (!C24750yX.areEqual(this.A02, loggingContext.A02) || this.A00 != loggingContext.A00 || !C24750yX.areEqual(this.A01, loggingContext.A01) || !C24750yX.areEqual(this.A03, loggingContext.A03) || !C24750yX.areEqual(this.A04, loggingContext.A04) || this.A05 != loggingContext.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A03, (AbstractC22364AkP.A00(this.A00, AbstractC93734aB.A03(this.A02)) + AnonymousClass001.A00(this.A01)) * 31)), this.A05);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LoggingContext(sessionId=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC36434HSp.A00(165));
        sbA0k.append(this.A00);
        sbA0k.append(", loggingPolicy=");
        sbA0k.append(this.A01);
        sbA0k.append(", eventSuppressionPolicy=");
        sbA0k.append(this.A03);
        sbA0k.append(", payloadFieldSuppressionPolicy=");
        sbA0k.append(this.A04);
        sbA0k.append(", disableLogging=");
        return AbstractC36440HSv.A0i(sbA0k, this.A05);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeLong(this.A00);
        LoggingPolicy loggingPolicy = this.A01;
        if (loggingPolicy == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            loggingPolicy.writeToParcel(parcel, i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
        Iterator itA0v2 = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v2.hasNext()) {
            C18O.A0z(parcel, itA0v2);
        }
        parcel.writeInt(this.A05 ? 1 : 0);
    }
}
