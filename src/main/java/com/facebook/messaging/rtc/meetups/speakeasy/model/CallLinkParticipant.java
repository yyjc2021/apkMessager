package com.facebook.messaging.rtc.meetups.speakeasy.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECF;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class CallLinkParticipant implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(63);
    public String A00;
    public String A01;
    public String A02;

    public CallLinkParticipant(String str, String str2, String str3) {
        this.A00 = str;
        ECF.A1X(str2);
        this.A01 = str2;
        this.A02 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CallLinkParticipant) {
                CallLinkParticipant callLinkParticipant = (CallLinkParticipant) obj;
                if (!C24750yX.areEqual(this.A00, callLinkParticipant.A00) || !C24750yX.areEqual(this.A01, callLinkParticipant.A01) || !C24750yX.areEqual(this.A02, callLinkParticipant.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        parcel.writeString(this.A01);
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
