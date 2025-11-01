package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C51248OoS;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class FetchRecentStickersResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51248OoS(11);
    public ImmutableList A00;

    public FetchRecentStickersResult(List list) {
        ImmutableList immutableListCopyOf;
        this.A00 = (list == null || (immutableListCopyOf = ImmutableList.copyOf((Collection) list)) == null) ? C18N.A0c() : immutableListCopyOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeList(this.A00);
    }
}
