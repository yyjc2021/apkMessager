package com.facebook.messaging.communitymessaging.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC269016z;
import p000X.C22441Alg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class MemberRequestApprovalSetting implements Parcelable {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ MemberRequestApprovalSetting[] A02;
    public static final MemberRequestApprovalSetting A03;
    public static final MemberRequestApprovalSetting A04;
    public static final Parcelable.Creator CREATOR;
    public final int value;

    static {
        MemberRequestApprovalSetting memberRequestApprovalSetting = new MemberRequestApprovalSetting("MEMBERS_CAN_APPROVE", 0, 0);
        A03 = memberRequestApprovalSetting;
        MemberRequestApprovalSetting memberRequestApprovalSetting2 = new MemberRequestApprovalSetting("ONLY_ADMODS_CAN_APPROVE", 1, 1);
        A04 = memberRequestApprovalSetting2;
        MemberRequestApprovalSetting[] memberRequestApprovalSettingArr = {memberRequestApprovalSetting, memberRequestApprovalSetting2};
        A02 = memberRequestApprovalSettingArr;
        A01 = AbstractC269016z.A00(memberRequestApprovalSettingArr);
        CREATOR = C22441Alg.A01(41);
        MemberRequestApprovalSetting[] memberRequestApprovalSettingArrValues = values();
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC22361AkM.A01(memberRequestApprovalSettingArrValues.length));
        for (MemberRequestApprovalSetting memberRequestApprovalSetting3 : memberRequestApprovalSettingArrValues) {
            linkedHashMapA0s.put(Integer.valueOf(memberRequestApprovalSetting3.value), memberRequestApprovalSetting3);
        }
        A00 = linkedHashMapA0s;
    }

    public MemberRequestApprovalSetting(String str, int i, int i2) {
        this.value = i2;
    }

    public static MemberRequestApprovalSetting valueOf(String str) {
        return (MemberRequestApprovalSetting) Enum.valueOf(MemberRequestApprovalSetting.class, str);
    }

    public static MemberRequestApprovalSetting[] values() {
        return (MemberRequestApprovalSetting[]) A02.clone();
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
