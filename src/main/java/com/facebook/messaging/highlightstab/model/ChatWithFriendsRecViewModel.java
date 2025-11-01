package com.facebook.messaging.highlightstab.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22364AkP;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.ELt;
import p000X.EnumC51172Oe;

/* loaded from: classes7.dex */
public final class ChatWithFriendsRecViewModel extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(40);
    public int A00;
    public int A01;
    public long A02;
    public HighlightsFeedContent A03;
    public EnumC51172Oe A04;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ChatWithFriendsRecViewModel) {
                ChatWithFriendsRecViewModel chatWithFriendsRecViewModel = (ChatWithFriendsRecViewModel) obj;
                if (!C24750yX.areEqual(this.A03, chatWithFriendsRecViewModel.A03) || this.A02 != chatWithFriendsRecViewModel.A02 || this.A00 != chatWithFriendsRecViewModel.A00 || this.A01 != chatWithFriendsRecViewModel.A01 || this.A04 != chatWithFriendsRecViewModel.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A04, (((AbstractC22364AkP.A00(this.A02, C18N.A06(this.A03)) + this.A00) * 31) + this.A01) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        this.A03.writeToParcel(parcel, i);
        parcel.writeLong(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        C18N.A1D(parcel, this.A04);
    }
}
