package com.facebook.messaging.model.messages;

import android.os.Parcel;
import com.google.common.base.Objects;
import java.util.Arrays;
import p000X.C34471GUa;
import p000X.InterfaceC36415HRq;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ConfirmFriendRequestInfoProperties extends GenericAdminMessageExtensibleData {
    public static final InterfaceC36415HRq CREATOR = new C34471GUa(0);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;

    public ConfirmFriendRequestInfoProperties() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                ConfirmFriendRequestInfoProperties confirmFriendRequestInfoProperties = (ConfirmFriendRequestInfoProperties) obj;
                if (!Objects.equal(this.A00, confirmFriendRequestInfoProperties.A00) || !Objects.equal(this.A01, confirmFriendRequestInfoProperties.A01) || !Objects.equal(this.A02, confirmFriendRequestInfoProperties.A02) || !Objects.equal(this.A09, confirmFriendRequestInfoProperties.A09) || !Objects.equal(this.A06, confirmFriendRequestInfoProperties.A06) || !Objects.equal(this.A07, confirmFriendRequestInfoProperties.A07) || !Objects.equal(this.A08, confirmFriendRequestInfoProperties.A08) || !Objects.equal(this.A05, confirmFriendRequestInfoProperties.A05) || !Objects.equal(this.A04, confirmFriendRequestInfoProperties.A04) || !Objects.equal(this.A03, confirmFriendRequestInfoProperties.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.A00, this.A01, this.A02, this.A09, this.A06, this.A07, this.A08, this.A05, this.A04, this.A03});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        String str = this.A02;
        if (str == null) {
            str = null;
        }
        parcel.writeString(str);
        parcel.writeString(this.A09);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
    }
}
