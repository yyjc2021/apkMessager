package com.facebook.messaging.navigation.home.drawer.fragment;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC22360AkL;
import p000X.AbstractC269016z;
import p000X.EIV;

/* loaded from: classes6.dex */
public final class HomeDrawerSwipeStateController$DrawerSwipeAction extends Enum implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ HomeDrawerSwipeStateController$DrawerSwipeAction[] A01;
    public static final HomeDrawerSwipeStateController$DrawerSwipeAction A02;
    public static final HomeDrawerSwipeStateController$DrawerSwipeAction A03;
    public static final Parcelable.Creator CREATOR;

    static {
        HomeDrawerSwipeStateController$DrawerSwipeAction homeDrawerSwipeStateController$DrawerSwipeAction = new HomeDrawerSwipeStateController$DrawerSwipeAction("OPEN", 0);
        A03 = homeDrawerSwipeStateController$DrawerSwipeAction;
        HomeDrawerSwipeStateController$DrawerSwipeAction homeDrawerSwipeStateController$DrawerSwipeAction2 = new HomeDrawerSwipeStateController$DrawerSwipeAction("CLOSE", 1);
        A02 = homeDrawerSwipeStateController$DrawerSwipeAction2;
        HomeDrawerSwipeStateController$DrawerSwipeAction[] homeDrawerSwipeStateController$DrawerSwipeActionArr = {homeDrawerSwipeStateController$DrawerSwipeAction, homeDrawerSwipeStateController$DrawerSwipeAction2};
        A01 = homeDrawerSwipeStateController$DrawerSwipeActionArr;
        A00 = AbstractC269016z.A00(homeDrawerSwipeStateController$DrawerSwipeActionArr);
        CREATOR = new EIV(39);
    }

    public HomeDrawerSwipeStateController$DrawerSwipeAction(String str, int i) {
        super(str, i);
    }

    public static HomeDrawerSwipeStateController$DrawerSwipeAction valueOf(String str) {
        return (HomeDrawerSwipeStateController$DrawerSwipeAction) Enum.valueOf(HomeDrawerSwipeStateController$DrawerSwipeAction.class, str);
    }

    public static HomeDrawerSwipeStateController$DrawerSwipeAction[] values() {
        return (HomeDrawerSwipeStateController$DrawerSwipeAction[]) A01.clone();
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
