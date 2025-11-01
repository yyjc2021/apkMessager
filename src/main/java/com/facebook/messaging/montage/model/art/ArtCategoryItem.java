package com.facebook.messaging.montage.model.art;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class ArtCategoryItem extends BaseItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(88);
    public ImmutableList A00;

    @Override // com.facebook.messaging.montage.model.art.BaseItem
    public long A01() {
        String str = this.A09;
        if (str == null) {
            return 0L;
        }
        return Long.parseLong(str);
    }

    @Override // com.facebook.messaging.montage.model.art.BaseItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeList(this.A00);
    }
}
