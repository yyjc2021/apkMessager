package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import p000X.AbstractC93744aC;
import p000X.C24750yX;
import p000X.C51248OoS;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class FetchStickerSuggestionsRuleModelResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(23);
    public ImmutableList A00;
    public ImmutableList A01;

    public FetchStickerSuggestionsRuleModelResult(List list, List list2) {
        this.A01 = list != null ? ImmutableList.copyOf((Collection) list) : ImmutableList.m410of();
        this.A00 = list2 != null ? ImmutableList.copyOf((Collection) list2) : ImmutableList.m410of();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FetchStickerSuggestionsRuleModelResult) {
                FetchStickerSuggestionsRuleModelResult fetchStickerSuggestionsRuleModelResult = (FetchStickerSuggestionsRuleModelResult) obj;
                if (!C24750yX.areEqual(this.A01, fetchStickerSuggestionsRuleModelResult.A01) || !C24750yX.areEqual(this.A00, fetchStickerSuggestionsRuleModelResult.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A01, this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeList(this.A01);
        parcel.writeList(this.A00);
    }
}
