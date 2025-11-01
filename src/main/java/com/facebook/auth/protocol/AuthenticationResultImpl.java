package com.facebook.auth.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.common.util.TriState;
import com.google.common.base.Preconditions;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93734aB;
import p000X.L85;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class AuthenticationResultImpl implements AuthenticationResult {
    public static final Parcelable.Creator CREATOR = L85.A00(32);
    public FacebookCredentials A00;
    public TriState A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public AuthenticationResultImpl(FacebookCredentials facebookCredentials, TriState triState, Integer num, String str, String str2, String str3, String str4, String str5) {
        Preconditions.checkNotNull(str);
        this.A05 = str;
        this.A00 = facebookCredentials;
        this.A04 = str2;
        this.A03 = str3;
        this.A01 = triState == null ? TriState.UNSET : triState;
        this.A06 = str4;
        this.A07 = str5;
        this.A02 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A05);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A01.getDbValue());
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        AbstractC44814L6t.A16(parcel, this.A02);
    }

    public AuthenticationResultImpl(FacebookCredentials facebookCredentials, TriState triState, String str, String str2, String str3, String str4) {
        this(facebookCredentials, triState, AbstractC93734aB.A10(), str, str2, null, str3, str4);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
