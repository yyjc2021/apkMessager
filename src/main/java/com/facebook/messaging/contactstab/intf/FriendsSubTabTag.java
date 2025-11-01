package com.facebook.messaging.contactstab.intf;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.orca.R;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93734aB;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes7.dex */
public final class FriendsSubTabTag extends Enum implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FriendsSubTabTag[] A01;
    public static final FriendsSubTabTag A02;
    public static final FriendsSubTabTag A03;
    public static final FriendsSubTabTag A04;
    public static final FriendsSubTabTag A05;
    public static final FriendsSubTabTag A06;
    public static final Parcelable.Creator CREATOR;
    public int nameResId;
    public int viewId;

    static {
        FriendsSubTabTag friendsSubTabTag = new FriendsSubTabTag("STORIES", 0, 2132022953, R.id._name_removed__res_0x7f0b090b);
        A06 = friendsSubTabTag;
        FriendsSubTabTag friendsSubTabTag2 = new FriendsSubTabTag("ACTIVE", 1, 2132022938, R.id._name_removed__res_0x7f0b0907);
        A02 = friendsSubTabTag2;
        FriendsSubTabTag friendsSubTabTag3 = new FriendsSubTabTag("CONTACTS", 2, 2132022942, R.id._name_removed__res_0x7f0b0908);
        A03 = friendsSubTabTag3;
        FriendsSubTabTag friendsSubTabTag4 = new FriendsSubTabTag("HIGHLIGHTS", 3, 2132023546, R.id._name_removed__res_0x7f0b09e1);
        A04 = friendsSubTabTag4;
        FriendsSubTabTag friendsSubTabTag5 = new FriendsSubTabTag("SEE_ALL_ACTIVE", 4, 2132032739, R.id._name_removed__res_0x7f0b1406);
        A05 = friendsSubTabTag5;
        FriendsSubTabTag[] friendsSubTabTagArr = {friendsSubTabTag, friendsSubTabTag2, friendsSubTabTag3, friendsSubTabTag4, friendsSubTabTag5};
        A01 = friendsSubTabTagArr;
        A00 = AbstractC269016z.A00(friendsSubTabTagArr);
        CREATOR = new C22441Alg(73);
    }

    public FriendsSubTabTag(String str, int i, int i2, int i3) {
        super(str, i);
        this.nameResId = i2;
        this.viewId = i3;
    }

    public static FriendsSubTabTag valueOf(String str) {
        return (FriendsSubTabTag) Enum.valueOf(FriendsSubTabTag.class, str);
    }

    public static FriendsSubTabTag[] values() {
        return (FriendsSubTabTag[]) A01.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        AbstractC93734aB.A1J(parcel, this);
        parcel.writeInt(this.nameResId);
        parcel.writeInt(this.viewId);
    }
}
