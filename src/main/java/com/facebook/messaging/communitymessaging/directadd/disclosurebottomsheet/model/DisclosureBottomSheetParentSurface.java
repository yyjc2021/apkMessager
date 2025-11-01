package com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC22360AkL;
import p000X.AbstractC269016z;
import p000X.C22441Alg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class DisclosureBottomSheetParentSurface implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ DisclosureBottomSheetParentSurface[] A01;
    public static final DisclosureBottomSheetParentSurface A02;
    public static final DisclosureBottomSheetParentSurface A03;
    public static final Parcelable.Creator CREATOR;

    static {
        DisclosureBottomSheetParentSurface disclosureBottomSheetParentSurface = new DisclosureBottomSheetParentSurface("COMMUNITY", 0);
        A03 = disclosureBottomSheetParentSurface;
        DisclosureBottomSheetParentSurface disclosureBottomSheetParentSurface2 = new DisclosureBottomSheetParentSurface("CHANNEL", 1);
        A02 = disclosureBottomSheetParentSurface2;
        DisclosureBottomSheetParentSurface[] disclosureBottomSheetParentSurfaceArr = {disclosureBottomSheetParentSurface, disclosureBottomSheetParentSurface2};
        A01 = disclosureBottomSheetParentSurfaceArr;
        A00 = AbstractC269016z.A00(disclosureBottomSheetParentSurfaceArr);
        CREATOR = C22441Alg.A01(19);
    }

    public DisclosureBottomSheetParentSurface(String str, int i) {
    }

    public static DisclosureBottomSheetParentSurface valueOf(String str) {
        return (DisclosureBottomSheetParentSurface) Enum.valueOf(DisclosureBottomSheetParentSurface.class, str);
    }

    public static DisclosureBottomSheetParentSurface[] values() {
        return (DisclosureBottomSheetParentSurface[]) A01.clone();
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
