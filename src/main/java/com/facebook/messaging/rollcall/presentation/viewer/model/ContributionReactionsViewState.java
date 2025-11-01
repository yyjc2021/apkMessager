package com.facebook.messaging.rollcall.presentation.viewer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableMultimap;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ContributionReactionsViewState extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(49);
    public ImmutableMultimap A00;
    public String A01 = null;

    public ContributionReactionsViewState(ImmutableMultimap immutableMultimap) {
        this.A00 = immutableMultimap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ContributionReactionsViewState) {
                ContributionReactionsViewState contributionReactionsViewState = (ContributionReactionsViewState) obj;
                if (!C24750yX.areEqual(this.A00, contributionReactionsViewState.A00) || !C24750yX.areEqual(this.A01, contributionReactionsViewState.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A00) + C18P.A05(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeSerializable(this.A00);
        parcel.writeString(this.A01);
    }
}
