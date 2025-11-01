package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.C18N;
import p000X.C48761NRv;
import p000X.C59376TnG;
import p000X.U75;

@Deprecated
/* loaded from: classes9.dex */
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public int A00;
    public long A01;
    public Uri A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public List A0B;
    public Set A0C;
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(59);
    public static final U75 A0D = C59376TnG.A00;

    public boolean equals(Object obj) {
        if (obj != null) {
            if (obj != this) {
                if (obj instanceof GoogleSignInAccount) {
                    GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
                    if (googleSignInAccount.A08.equals(this.A08)) {
                        HashSet hashSetA0y = C18N.A0y(googleSignInAccount.A0B);
                        hashSetA0y.addAll(googleSignInAccount.A0C);
                        HashSet hashSetA0y2 = C18N.A0y(this.A0B);
                        hashSetA0y2.addAll(this.A0C);
                        if (hashSetA0y.equals(hashSetA0y2)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.A08.hashCode() + 527;
        HashSet hashSetA0y = C18N.A0y(this.A0B);
        hashSetA0y.addAll(this.A0C);
        return (iHashCode * 31) + hashSetA0y.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A06(parcel, 1, this.A00);
        AbstractC48712Cu.A0A(parcel, this.A03, 2);
        AbstractC48712Cu.A0A(parcel, this.A04, 3);
        AbstractC48712Cu.A0A(parcel, this.A05, 4);
        AbstractC48712Cu.A0A(parcel, this.A06, 5);
        AbstractC48712Cu.A09(parcel, this.A02, 6, i);
        AbstractC48712Cu.A0A(parcel, this.A07, 7);
        AbstractC48712Cu.A07(parcel, 8, this.A01);
        AbstractC48712Cu.A0A(parcel, this.A08, 9);
        AbstractC48712Cu.A0C(parcel, this.A0B, 10);
        AbstractC48712Cu.A0A(parcel, this.A09, 11);
        AbstractC48712Cu.A0A(parcel, this.A0A, 12);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
