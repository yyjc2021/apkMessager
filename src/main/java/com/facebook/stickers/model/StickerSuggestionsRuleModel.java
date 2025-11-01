package com.facebook.stickers.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import p000X.AbstractC36437HSs;
import p000X.C24750yX;
import p000X.C51248OoS;

/* loaded from: classes10.dex */
public final class StickerSuggestionsRuleModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(7);
    public ImmutableList A00;
    public ImmutableList A01;
    public String A02;

    public StickerSuggestionsRuleModel(String str, List list, List list2) {
        this.A02 = str;
        this.A01 = list2 == null ? ImmutableList.m410of() : ImmutableList.copyOf((Collection) list2);
        this.A00 = list == null ? ImmutableList.m410of() : ImmutableList.copyOf((Collection) list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof StickerSuggestionsRuleModel)) {
                StickerSuggestionsRuleModel stickerSuggestionsRuleModel = (StickerSuggestionsRuleModel) obj;
                if (!C24750yX.areEqual(this.A02, stickerSuggestionsRuleModel.A02) || !C24750yX.areEqual(this.A01, stickerSuggestionsRuleModel.A01) || !C24750yX.areEqual(this.A00, stickerSuggestionsRuleModel.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(this.A02, this.A01, this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeValue(this.A02);
        parcel.writeList(this.A01);
        parcel.writeList(this.A00);
    }
}
