package com.facebook.messaging.accountswitch.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C4M6;

/* loaded from: classes3.dex */
public final class MessengerAccountType extends Enum implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MessengerAccountType[] A01;
    public static final MessengerAccountType A02;
    public static final MessengerAccountType A03;
    public static final MessengerAccountType A04;
    public static final MessengerAccountType A05;
    public static final MessengerAccountType A06;
    public static final MessengerAccountType A07;
    public static final MessengerAccountType A08;
    public static final MessengerAccountType A09;
    public static final MessengerAccountType A0A;
    public static final MessengerAccountType A0B;
    public static final Parcelable.Creator CREATOR;
    public final int value;

    static {
        MessengerAccountType messengerAccountType = new MessengerAccountType(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, 0);
        A0A = messengerAccountType;
        MessengerAccountType messengerAccountType2 = new MessengerAccountType("FB_USER", 1, 1);
        A03 = messengerAccountType2;
        MessengerAccountType messengerAccountType3 = new MessengerAccountType("PAGE", 2, 2);
        A07 = messengerAccountType3;
        MessengerAccountType messengerAccountType4 = new MessengerAccountType("ADDITIONAL_PROFILE_PLUS", 3, 3);
        A02 = messengerAccountType4;
        MessengerAccountType messengerAccountType5 = new MessengerAccountType("SINGLE_OWNER_ADDITIONAL_PROFILE", 4, 4);
        A08 = messengerAccountType5;
        MessengerAccountType messengerAccountType6 = new MessengerAccountType("IG_USER", 5, 5);
        A05 = messengerAccountType6;
        MessengerAccountType messengerAccountType7 = new MessengerAccountType("WORKPLACE", 6, 6);
        A0B = messengerAccountType7;
        MessengerAccountType messengerAccountType8 = new MessengerAccountType("HORIZON", 7, 7);
        A04 = messengerAccountType8;
        MessengerAccountType messengerAccountType9 = new MessengerAccountType("MSPLIT", 8, 8);
        A06 = messengerAccountType9;
        MessengerAccountType messengerAccountType10 = new MessengerAccountType("SPECTRA", 9, 9);
        A09 = messengerAccountType10;
        MessengerAccountType[] messengerAccountTypeArr = {messengerAccountType, messengerAccountType2, messengerAccountType3, messengerAccountType4, messengerAccountType5, messengerAccountType6, messengerAccountType7, messengerAccountType8, messengerAccountType9, messengerAccountType10};
        A01 = messengerAccountTypeArr;
        A00 = AbstractC269016z.A00(messengerAccountTypeArr);
        CREATOR = new C4M6(3);
    }

    public MessengerAccountType(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static MessengerAccountType valueOf(String str) {
        return (MessengerAccountType) Enum.valueOf(MessengerAccountType.class, str);
    }

    public static MessengerAccountType[] values() {
        return (MessengerAccountType[]) A01.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18N.A1D(parcel, this);
    }
}
