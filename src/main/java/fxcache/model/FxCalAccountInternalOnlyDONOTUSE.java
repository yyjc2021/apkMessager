package fxcache.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.Serializable;
import p000X.AbstractC22351AkC;
import p000X.AbstractC44809L6o;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2WN;
import p000X.C47R;
import p000X.ECE;

@Serializable
/* loaded from: classes2.dex */
public final class FxCalAccountInternalOnlyDONOTUSE implements Parcelable {
    public static final Companion Companion = new Companion();
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public final class Companion {
        public final C47R serializer() {
            return C2WN.A00;
        }
    }

    public FxCalAccountInternalOnlyDONOTUSE(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.A00 = str;
        this.A02 = str2;
        this.A01 = str3;
        this.A03 = str4;
        this.A05 = str5;
        this.A06 = str6;
        this.A04 = str7;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FxCalAccountInternalOnlyDONOTUSE) {
                FxCalAccountInternalOnlyDONOTUSE fxCalAccountInternalOnlyDONOTUSE = (FxCalAccountInternalOnlyDONOTUSE) obj;
                if (!C24750yX.areEqual(this.A00, fxCalAccountInternalOnlyDONOTUSE.A00) || !C24750yX.areEqual(this.A02, fxCalAccountInternalOnlyDONOTUSE.A02) || !C24750yX.areEqual(this.A01, fxCalAccountInternalOnlyDONOTUSE.A01) || !C24750yX.areEqual(this.A03, fxCalAccountInternalOnlyDONOTUSE.A03) || !C24750yX.areEqual(this.A05, fxCalAccountInternalOnlyDONOTUSE.A05) || !C24750yX.areEqual(this.A06, fxCalAccountInternalOnlyDONOTUSE.A06) || !C24750yX.areEqual(this.A04, fxCalAccountInternalOnlyDONOTUSE.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (((((AnonymousClass001.A04(this.A01, ((this.A00.hashCode() * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A06)) * 31;
        String str = this.A04;
        return iA04 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FxCalAccountInternalOnlyDONOTUSE(accountId=");
        sbA0k.append(this.A00);
        sbA0k.append(", instagramId=");
        sbA0k.append(this.A02);
        sbA0k.append(", accountType=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC93724aA.A00(105));
        sbA0k.append(this.A03);
        sbA0k.append(AbstractC22351AkC.A00(16));
        sbA0k.append(this.A05);
        sbA0k.append(ECE.A00(21));
        sbA0k.append(this.A06);
        sbA0k.append(AbstractC44809L6o.A00(78));
        sbA0k.append(this.A04);
        return C18P.A0o(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A04);
    }

    public FxCalAccountInternalOnlyDONOTUSE() {
        this("", "", "", "", "", "", "");
    }
}
