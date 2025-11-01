package com.facebook.rtc.fragments.statusbar;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C185108nB;
import p000X.C186178pZ;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.InterfaceC21880Abz;

/* loaded from: classes5.dex */
public final class CallStatusBarViewState implements Parcelable, InterfaceC21880Abz {
    public static final Parcelable.Creator CREATOR = new C186178pZ(86);
    public final int A00;
    public final String A01;
    public final String A02;
    public final boolean A03;
    public final boolean A04;

    public CallStatusBarViewState(Parcel parcel) {
        getClass().getClassLoader();
        if (parcel.readInt() == 0) {
            this.A01 = null;
        } else {
            this.A01 = parcel.readString();
        }
        this.A00 = parcel.readInt();
        this.A03 = AnonymousClass001.A1P(parcel.readInt(), 1);
        this.A04 = parcel.readInt() == 1;
        this.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CallStatusBarViewState) {
                CallStatusBarViewState callStatusBarViewState = (CallStatusBarViewState) obj;
                if (!C24750yX.areEqual(this.A01, callStatusBarViewState.A01) || this.A00 != callStatusBarViewState.A00 || this.A03 != callStatusBarViewState.A03 || this.A04 != callStatusBarViewState.A04 || !C24750yX.areEqual(this.A02, callStatusBarViewState.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A02(C2N6.A02((C2N6.A03(this.A01) * 31) + this.A00, this.A03), this.A04));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallStatusBarViewState{callStateText=");
        sbA0k.append(this.A01);
        sbA0k.append(", inCallState=");
        sbA0k.append(this.A00);
        sbA0k.append(", isVideoOn=");
        sbA0k.append(this.A03);
        sbA0k.append(", isVisible=");
        sbA0k.append(this.A04);
        sbA0k.append(", text=");
        return AbstractC165647oU.A0b(this.A02, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }

    public CallStatusBarViewState(C185108nB c185108nB) {
        this.A01 = c185108nB.A01;
        this.A00 = c185108nB.A00;
        this.A03 = c185108nB.A03;
        this.A04 = c185108nB.A04;
        this.A02 = c185108nB.A02;
    }
}
