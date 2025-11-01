package com.facebook.messaging.model.threads;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C3Ds;
import p000X.C51T;
import p000X.C61592qo;
import p000X.EnumC50912Mu;

/* loaded from: classes2.dex */
public final class JoinableInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(38);
    public final Uri A00;
    public final Uri A01;
    public final GroupApprovalInfo A02;
    public final EnumC50912Mu A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;

    public JoinableInfo(Uri uri, Uri uri2, GroupApprovalInfo groupApprovalInfo, EnumC50912Mu enumC50912Mu, String str, boolean z, boolean z2) {
        this.A00 = uri;
        this.A01 = uri2;
        this.A06 = z2;
        this.A05 = z;
        this.A03 = enumC50912Mu;
        this.A02 = groupApprovalInfo;
        this.A04 = str;
    }

    public JoinableInfo(Parcel parcel) {
        this.A00 = (Uri) C18O.A07(parcel, Uri.class);
        this.A01 = (Uri) C18O.A07(parcel, Uri.class);
        this.A06 = C51T.A0L(parcel);
        this.A05 = C51T.A0L(parcel);
        this.A03 = C3Ds.A00(parcel.readInt());
        Parcelable parcelableA07 = C18O.A07(parcel, GroupApprovalInfo.class);
        if (parcelableA07 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A02 = (GroupApprovalInfo) parcelableA07;
        this.A04 = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                JoinableInfo joinableInfo = (JoinableInfo) obj;
                if (this.A06 != joinableInfo.A06 || this.A05 != joinableInfo.A05 || !C24750yX.areEqual(this.A00, joinableInfo.A00) || !C24750yX.areEqual(this.A01, joinableInfo.A01) || this.A03 != joinableInfo.A03 || !C24750yX.areEqual(this.A02, joinableInfo.A02) || !C24750yX.areEqual(this.A04, joinableInfo.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00, this.A01, Boolean.valueOf(this.A06), Boolean.valueOf(this.A05), this.A03, this.A02, this.A04});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A03.dbValue);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A04);
    }
}
