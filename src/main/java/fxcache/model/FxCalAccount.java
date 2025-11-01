package fxcache.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22360AkL;
import p000X.AbstractC44809L6o;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes7.dex */
public final class FxCalAccount implements Parcelable {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public FxCalAccount(String str, String str2, String str3, String str4, String str5) {
        C24750yX.A0G(str, 1);
        this.A04 = str;
        this.A00 = str2;
        this.A02 = str3;
        this.A03 = str4;
        this.A01 = str5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FxCalAccount) {
                FxCalAccount fxCalAccount = (FxCalAccount) obj;
                if (!C24750yX.areEqual(this.A04, fxCalAccount.A04) || !C24750yX.areEqual(this.A00, fxCalAccount.A00) || !C24750yX.areEqual(this.A02, fxCalAccount.A02) || !C24750yX.areEqual(this.A03, fxCalAccount.A03) || !C24750yX.areEqual(this.A01, fxCalAccount.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AbstractC93734aB.A03(this.A04) + C18P.A05(this.A00)) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A03)) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FxCalAccount(accountType=");
        sbA0k.append(this.A04);
        sbA0k.append(", name=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC22351AkC.A00(16));
        sbA0k.append(this.A02);
        sbA0k.append(", username=");
        sbA0k.append(this.A03);
        sbA0k.append(AbstractC44809L6o.A00(78));
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A00);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A01);
    }

    public FxCalAccount() {
        this("", "", "", "", "");
    }
}
