package com.facebook.messaging.groups.members.component.seeall;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.UserKey;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2MG;
import p000X.ELt;

/* loaded from: classes6.dex */
public final class GroupMemberSeeAllRowItem extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(37);
    public Uri A00;
    public C2MG A01;
    public UserKey A02;
    public Integer A03;
    public String A04;
    public String A05;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GroupMemberSeeAllRowItem) {
                GroupMemberSeeAllRowItem groupMemberSeeAllRowItem = (GroupMemberSeeAllRowItem) obj;
                if (!C24750yX.areEqual(this.A04, groupMemberSeeAllRowItem.A04) || !C24750yX.areEqual(this.A05, groupMemberSeeAllRowItem.A05) || !C24750yX.areEqual(this.A00, groupMemberSeeAllRowItem.A00) || !C24750yX.areEqual(this.A02, groupMemberSeeAllRowItem.A02) || !C24750yX.areEqual(this.A03, groupMemberSeeAllRowItem.A03) || this.A01 != groupMemberSeeAllRowItem.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A00, AnonymousClass001.A04(this.A05, AbstractC93734aB.A03(this.A04)))) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A02, i);
        C18P.A0y(parcel, this.A03);
        C2MG c2mg = this.A01;
        if (c2mg == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, c2mg);
        }
    }
}
