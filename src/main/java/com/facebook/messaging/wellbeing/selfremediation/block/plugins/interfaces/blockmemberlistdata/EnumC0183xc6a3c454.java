package com.facebook.messaging.wellbeing.selfremediation.block.plugins.interfaces.blockmemberlistdata;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC22360AkL;
import p000X.AbstractC269016z;
import p000X.GUZ;

/* renamed from: com.facebook.messaging.wellbeing.selfremediation.block.plugins.interfaces.blockmemberlistdata.BlockGroupMembersDataProviderInterfaceSpec$BlockMembersDataOverride */
/* loaded from: classes7.dex */
public final class EnumC0183xc6a3c454 extends Enum implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC0183xc6a3c454[] A01;
    public static final EnumC0183xc6a3c454 A02;
    public static final EnumC0183xc6a3c454 A03;
    public static final Parcelable.Creator CREATOR;

    static {
        EnumC0183xc6a3c454 enumC0183xc6a3c454 = new EnumC0183xc6a3c454("FORCE_SOCIAL_CHANNEL_LAZY_LOAD", 0);
        A02 = enumC0183xc6a3c454;
        EnumC0183xc6a3c454 enumC0183xc6a3c4542 = new EnumC0183xc6a3c454("NONE", 1);
        A03 = enumC0183xc6a3c4542;
        EnumC0183xc6a3c454[] enumC0183xc6a3c454Arr = {enumC0183xc6a3c454, enumC0183xc6a3c4542};
        A01 = enumC0183xc6a3c454Arr;
        A00 = AbstractC269016z.A00(enumC0183xc6a3c454Arr);
        CREATOR = GUZ.A01(97);
    }

    public EnumC0183xc6a3c454(String str, int i) {
        super(str, i);
    }

    public static EnumC0183xc6a3c454 valueOf(String str) {
        return (EnumC0183xc6a3c454) Enum.valueOf(EnumC0183xc6a3c454.class, str);
    }

    public static EnumC0183xc6a3c454[] values() {
        return (EnumC0183xc6a3c454[]) A01.clone();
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
