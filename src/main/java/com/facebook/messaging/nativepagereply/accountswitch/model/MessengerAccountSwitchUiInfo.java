package com.facebook.messaging.nativepagereply.accountswitch.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECF;
import p000X.EIV;
import p000X.EnumC32451FKt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MessengerAccountSwitchUiInfo implements Parcelable {
    public static volatile EnumC32451FKt A06;
    public static final Parcelable.Creator CREATOR = EIV.A00(29);
    public EnumC32451FKt A00;
    public String A01 = null;
    public String A02;
    public String A03;
    public String A04;
    public Set A05;

    public MessengerAccountSwitchUiInfo(EnumC32451FKt enumC32451FKt, String str, String str2, String str3, Set set) {
        ECF.A1X(str);
        this.A02 = str;
        this.A03 = str2;
        this.A00 = enumC32451FKt;
        C2N6.A07(str3, "userId");
        this.A04 = str3;
        this.A05 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public EnumC32451FKt A00() {
        if (this.A05.contains("targetAccountType")) {
            return this.A00;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = EnumC32451FKt.A05;
                }
            }
        }
        return A06;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessengerAccountSwitchUiInfo) {
                MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo = (MessengerAccountSwitchUiInfo) obj;
                if (!C24750yX.areEqual(this.A01, messengerAccountSwitchUiInfo.A01) || !C24750yX.areEqual(this.A02, messengerAccountSwitchUiInfo.A02) || !C24750yX.areEqual(this.A03, messengerAccountSwitchUiInfo.A03) || A00() != messengerAccountSwitchUiInfo.A00() || !C24750yX.areEqual(this.A04, messengerAccountSwitchUiInfo.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, (C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01))) * 31) + AbstractC165647oU.A08(A00()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        parcel.writeString(this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A0x(parcel, this.A00);
        parcel.writeString(this.A04);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
