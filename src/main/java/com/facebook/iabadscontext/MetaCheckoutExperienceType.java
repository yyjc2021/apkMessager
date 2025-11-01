package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC22360AkL;
import p000X.AbstractC269016z;
import p000X.C54144QqG;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class MetaCheckoutExperienceType implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MetaCheckoutExperienceType[] A01;
    public static final MetaCheckoutExperienceType A02;
    public static final MetaCheckoutExperienceType A03;
    public static final Parcelable.Creator CREATOR;

    static {
        MetaCheckoutExperienceType metaCheckoutExperienceType = new MetaCheckoutExperienceType("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A03 = metaCheckoutExperienceType;
        MetaCheckoutExperienceType metaCheckoutExperienceType2 = new MetaCheckoutExperienceType("BAU_WEB_CHECKOUT", 1);
        A02 = metaCheckoutExperienceType2;
        MetaCheckoutExperienceType[] metaCheckoutExperienceTypeArr = {metaCheckoutExperienceType, metaCheckoutExperienceType2, new MetaCheckoutExperienceType("ONSITE_SHOPIFY_SDK_CHECKOUT", 2)};
        A01 = metaCheckoutExperienceTypeArr;
        A00 = AbstractC269016z.A00(metaCheckoutExperienceTypeArr);
        CREATOR = C54144QqG.A02(22);
    }

    public MetaCheckoutExperienceType(String str, int i) {
    }

    public static MetaCheckoutExperienceType valueOf(String str) {
        return (MetaCheckoutExperienceType) Enum.valueOf(MetaCheckoutExperienceType.class, str);
    }

    public static MetaCheckoutExperienceType[] values() {
        return (MetaCheckoutExperienceType[]) A01.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC22360AkL.A0z(parcel, this);
    }
}
