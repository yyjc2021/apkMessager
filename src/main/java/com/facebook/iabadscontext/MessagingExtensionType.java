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
public final class MessagingExtensionType implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MessagingExtensionType[] A01;
    public static final MessagingExtensionType A02;
    public static final MessagingExtensionType A03;
    public static final Parcelable.Creator CREATOR;

    static {
        MessagingExtensionType messagingExtensionType = new MessagingExtensionType("WHATSAPP", 0);
        A03 = messagingExtensionType;
        MessagingExtensionType messagingExtensionType2 = new MessagingExtensionType("MESSENGER", 1);
        A02 = messagingExtensionType2;
        MessagingExtensionType[] messagingExtensionTypeArr = {messagingExtensionType, messagingExtensionType2, new MessagingExtensionType("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 2)};
        A01 = messagingExtensionTypeArr;
        A00 = AbstractC269016z.A00(messagingExtensionTypeArr);
        CREATOR = C54144QqG.A02(21);
    }

    public MessagingExtensionType(String str, int i) {
    }

    public static MessagingExtensionType valueOf(String str) {
        return (MessagingExtensionType) Enum.valueOf(MessagingExtensionType.class, str);
    }

    public static MessagingExtensionType[] values() {
        return (MessagingExtensionType[]) A01.clone();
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
