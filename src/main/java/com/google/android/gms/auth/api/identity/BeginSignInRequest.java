package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC48712Cu;
import p000X.AbstractC57752iI;
import p000X.AbstractC93744aC;
import p000X.AbstractC94814cG;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C1ZW;
import p000X.C48761NRv;

@Deprecated
/* loaded from: classes9.dex */
public final class BeginSignInRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(46);
    public final int A00;
    public final GoogleIdTokenRequestOptions A01;
    public final PasskeyJsonRequestOptions A02;
    public final PasskeysRequestOptions A03;
    public final PasswordRequestOptions A04;
    public final String A05;
    public final boolean A06;
    public final boolean A07;

    @Deprecated
    public final class GoogleIdTokenRequestOptions extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = C48761NRv.A01(49);
        public final String A00;
        public final String A01;
        public final String A02;
        public final List A03;
        public final boolean A04;
        public final boolean A05;
        public final boolean A06;

        public GoogleIdTokenRequestOptions(String str, String str2, String str3, List list, boolean z, boolean z2, boolean z3) {
            boolean z4 = true;
            if (z2 && z3) {
                z4 = false;
            }
            if (!z4) {
                C1ZW.A08(z4, "filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.");
                throw C0RU.createAndThrow();
            }
            this.A04 = z;
            if (z) {
                C1ZW.A03(str, "serverClientId must be provided if Google ID tokens are requested");
            }
            this.A00 = str;
            this.A01 = str2;
            this.A05 = z2;
            ArrayList arrayListA0v = null;
            if (list != null && !list.isEmpty()) {
                arrayListA0v = AnonymousClass001.A0v(list);
                Collections.sort(arrayListA0v);
            }
            this.A03 = arrayListA0v;
            this.A02 = str3;
            this.A06 = z3;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof GoogleIdTokenRequestOptions)) {
                return false;
            }
            GoogleIdTokenRequestOptions googleIdTokenRequestOptions = (GoogleIdTokenRequestOptions) obj;
            return this.A04 == googleIdTokenRequestOptions.A04 && AbstractC94814cG.A01(this.A00, googleIdTokenRequestOptions.A00) && AbstractC94814cG.A01(this.A01, googleIdTokenRequestOptions.A01) && this.A05 == googleIdTokenRequestOptions.A05 && AbstractC94814cG.A01(this.A02, googleIdTokenRequestOptions.A02) && AbstractC94814cG.A01(this.A03, googleIdTokenRequestOptions.A03) && this.A06 == googleIdTokenRequestOptions.A06;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{Boolean.valueOf(this.A04), this.A00, this.A01, Boolean.valueOf(this.A05), this.A02, this.A03, Boolean.valueOf(this.A06)});
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int iA00 = AbstractC44811L6q.A00(parcel);
            AbstractC48712Cu.A08(parcel, 1, this.A04);
            AbstractC48712Cu.A0A(parcel, this.A00, 2);
            AbstractC48712Cu.A0A(parcel, this.A01, 3);
            AbstractC48712Cu.A08(parcel, 4, this.A05);
            AbstractC48712Cu.A0A(parcel, this.A02, 5);
            List list = this.A03;
            if (list != null) {
                AbstractC48712Cu.A0B(parcel, list, 6);
            }
            AbstractC48712Cu.A08(parcel, 7, this.A06);
            AbstractC48712Cu.A05(parcel, iA00);
        }
    }

    @Deprecated
    public final class PasskeyJsonRequestOptions extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = C48761NRv.A01(50);
        public final String A00;
        public final boolean A01;

        public PasskeyJsonRequestOptions(boolean z, String str) {
            if (z && str == null) {
                C1ZW.A02(str);
                throw C0RU.createAndThrow();
            }
            this.A01 = z;
            this.A00 = str;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof PasskeyJsonRequestOptions) {
                    PasskeyJsonRequestOptions passkeyJsonRequestOptions = (PasskeyJsonRequestOptions) obj;
                    if (this.A01 != passkeyJsonRequestOptions.A01 || !AbstractC94814cG.A01(this.A00, passkeyJsonRequestOptions.A00)) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            return AbstractC93744aC.A03(Boolean.valueOf(this.A01), this.A00);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int iA00 = AbstractC44811L6q.A00(parcel);
            AbstractC48712Cu.A08(parcel, 1, this.A01);
            AbstractC44812L6r.A1K(parcel, this.A00, iA00);
        }
    }

    @Deprecated
    public final class PasskeysRequestOptions extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = C48761NRv.A01(51);
        public final String A00;
        public final boolean A01;
        public final byte[] A02;

        public PasskeysRequestOptions(String str, byte[] bArr, boolean z) {
            if (z) {
                C1ZW.A02(bArr);
                C1ZW.A02(str);
            }
            this.A01 = z;
            this.A02 = bArr;
            this.A00 = str;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof PasskeysRequestOptions) {
                    PasskeysRequestOptions passkeysRequestOptions = (PasskeysRequestOptions) obj;
                    if (this.A01 != passkeysRequestOptions.A01 || !Arrays.equals(this.A02, passkeysRequestOptions.A02) || !AbstractC57752iI.A00(this.A00, passkeysRequestOptions.A00)) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (AbstractC93744aC.A03(Boolean.valueOf(this.A01), this.A00) * 31) + Arrays.hashCode(this.A02);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int iA00 = AbstractC44811L6q.A00(parcel);
            AbstractC48712Cu.A08(parcel, 1, this.A01);
            byte[] bArr = this.A02;
            if (bArr != null) {
                AbstractC48712Cu.A0D(parcel, bArr, 2);
            }
            AbstractC48712Cu.A0A(parcel, this.A00, 3);
            AbstractC48712Cu.A05(parcel, iA00);
        }
    }

    @Deprecated
    public final class PasswordRequestOptions extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = C48761NRv.A01(52);
        public final boolean A00;

        public PasswordRequestOptions(boolean z) {
            this.A00 = z;
        }

        public boolean equals(Object obj) {
            return (obj instanceof PasswordRequestOptions) && this.A00 == ((PasswordRequestOptions) obj).A00;
        }

        public int hashCode() {
            return AbstractC44811L6q.A01(Boolean.valueOf(this.A00));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int iA00 = AbstractC44811L6q.A00(parcel);
            AbstractC48712Cu.A08(parcel, 1, this.A00);
            AbstractC48712Cu.A05(parcel, iA00);
        }
    }

    public BeginSignInRequest(GoogleIdTokenRequestOptions googleIdTokenRequestOptions, PasskeyJsonRequestOptions passkeyJsonRequestOptions, PasskeysRequestOptions passkeysRequestOptions, PasswordRequestOptions passwordRequestOptions, String str, int i, boolean z, boolean z2) {
        if (passwordRequestOptions != null) {
            this.A04 = passwordRequestOptions;
            if (googleIdTokenRequestOptions != null) {
                this.A01 = googleIdTokenRequestOptions;
                this.A05 = str;
                this.A06 = z;
                this.A00 = i;
                this.A03 = passkeysRequestOptions == null ? new PasskeysRequestOptions(null, null, false) : passkeysRequestOptions;
                this.A02 = passkeyJsonRequestOptions == null ? new PasskeyJsonRequestOptions(false, null) : passkeyJsonRequestOptions;
                this.A07 = z2;
                return;
            }
            C1ZW.A02(googleIdTokenRequestOptions);
        } else {
            C1ZW.A02(passwordRequestOptions);
        }
        throw C0RU.createAndThrow();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BeginSignInRequest)) {
            return false;
        }
        BeginSignInRequest beginSignInRequest = (BeginSignInRequest) obj;
        return AbstractC94814cG.A01(this.A04, beginSignInRequest.A04) && AbstractC94814cG.A01(this.A01, beginSignInRequest.A01) && AbstractC94814cG.A01(this.A03, beginSignInRequest.A03) && AbstractC94814cG.A01(this.A02, beginSignInRequest.A02) && AbstractC94814cG.A01(this.A05, beginSignInRequest.A05) && this.A06 == beginSignInRequest.A06 && this.A00 == beginSignInRequest.A00 && this.A07 == beginSignInRequest.A07;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A04, this.A01, this.A03, this.A02, this.A05, Boolean.valueOf(this.A06), Integer.valueOf(this.A00), Boolean.valueOf(this.A07)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A09(parcel, this.A04, 1, i);
        AbstractC48712Cu.A09(parcel, this.A01, 2, i);
        AbstractC48712Cu.A0A(parcel, this.A05, 3);
        AbstractC48712Cu.A08(parcel, 4, this.A06);
        AbstractC48712Cu.A06(parcel, 5, this.A00);
        AbstractC48712Cu.A09(parcel, this.A03, 6, i);
        AbstractC48712Cu.A09(parcel, this.A02, 7, i);
        AbstractC48712Cu.A08(parcel, 8, this.A07);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
