package com.facebook.xapp.messaging.emoji.service;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.p116ui.emoji.model.Emoji;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p000X.C186168pY;
import p000X.C18O;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class FetchRecentEmojiResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186168pY(15);
    public final ImmutableList A00;

    public FetchRecentEmojiResult(Parcel parcel) {
        ArrayList arrayListA0p = C18O.A0p(parcel, Emoji.class);
        C24750yX.A0K(arrayListA0p, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.ui.emoji.model.Emoji>");
        this.A00 = ImmutableList.copyOf((Collection) arrayListA0p);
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

    public FetchRecentEmojiResult(List list) {
        C24750yX.A0G(list, 1);
        this.A00 = ImmutableList.copyOf((Collection) list);
    }
}
