package com.facebook.messaging.communitymessaging.model;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C61592qo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class MessengerJoinRequestApprovalSetting implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MessengerJoinRequestApprovalSetting[] A01;
    public static final MessengerJoinRequestApprovalSetting A02;
    public static final MessengerJoinRequestApprovalSetting A03;
    public static final MessengerJoinRequestApprovalSetting A04;
    public static final Parcelable.Creator CREATOR;
    public final int value;

    static {
        MessengerJoinRequestApprovalSetting messengerJoinRequestApprovalSetting = new MessengerJoinRequestApprovalSetting("UNSET", 0, -1);
        A04 = messengerJoinRequestApprovalSetting;
        MessengerJoinRequestApprovalSetting messengerJoinRequestApprovalSetting2 = new MessengerJoinRequestApprovalSetting("ADMIN_AND_MODERATORS_ONLY", 1, 0);
        A02 = messengerJoinRequestApprovalSetting2;
        MessengerJoinRequestApprovalSetting messengerJoinRequestApprovalSetting3 = new MessengerJoinRequestApprovalSetting("ALL_MEMBERS", 2, 1);
        A03 = messengerJoinRequestApprovalSetting3;
        MessengerJoinRequestApprovalSetting[] messengerJoinRequestApprovalSettingArr = {messengerJoinRequestApprovalSetting, messengerJoinRequestApprovalSetting2, messengerJoinRequestApprovalSetting3};
        A01 = messengerJoinRequestApprovalSettingArr;
        A00 = AbstractC269016z.A00(messengerJoinRequestApprovalSettingArr);
        CREATOR = new C61592qo(18);
    }

    public MessengerJoinRequestApprovalSetting(String str, int i, int i2) {
        this.value = i2;
    }

    @NeverInline
    public static MessengerJoinRequestApprovalSetting valueOf(String str) {
        return (MessengerJoinRequestApprovalSetting) Enum.valueOf(MessengerJoinRequestApprovalSetting.class, str);
    }

    public static MessengerJoinRequestApprovalSetting[] values() {
        return (MessengerJoinRequestApprovalSetting[]) A01.clone();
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
