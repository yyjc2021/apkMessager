package com.facebook.messaging.communitymessaging.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.C03S;
import p000X.C186178pZ;
import p000X.C18N;
import p000X.C24750yX;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class CommunityNewBadgeStatus implements Parcelable {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ CommunityNewBadgeStatus[] A02;
    public static final CommunityNewBadgeStatus A03;
    public static final CommunityNewBadgeStatus A04;
    public static final Parcelable.Creator CREATOR;
    public final int value;

    static {
        CommunityNewBadgeStatus communityNewBadgeStatus = new CommunityNewBadgeStatus("NO_BADGE", 0, 0);
        A03 = communityNewBadgeStatus;
        CommunityNewBadgeStatus communityNewBadgeStatus2 = new CommunityNewBadgeStatus("SHOW_BADGE", 1, 1);
        A04 = communityNewBadgeStatus2;
        CommunityNewBadgeStatus[] communityNewBadgeStatusArr = {communityNewBadgeStatus, communityNewBadgeStatus2, new CommunityNewBadgeStatus("BADGE_DISMISSED", 2, 2)};
        A02 = communityNewBadgeStatusArr;
        A01 = AbstractC269016z.A00(communityNewBadgeStatusArr);
        CREATOR = new C186178pZ(19);
        CommunityNewBadgeStatus[] communityNewBadgeStatusArrValues = values();
        int iA00 = C03S.A00(communityNewBadgeStatusArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00 < 16 ? 16 : iA00);
        for (CommunityNewBadgeStatus communityNewBadgeStatus3 : communityNewBadgeStatusArrValues) {
            linkedHashMap.put(Integer.valueOf(communityNewBadgeStatus3.value), communityNewBadgeStatus3);
        }
        A00 = linkedHashMap;
    }

    public CommunityNewBadgeStatus(String str, int i, int i2) {
        this.value = i2;
    }

    public static CommunityNewBadgeStatus valueOf(String str) {
        return (CommunityNewBadgeStatus) Enum.valueOf(CommunityNewBadgeStatus.class, str);
    }

    public static CommunityNewBadgeStatus[] values() {
        return (CommunityNewBadgeStatus[]) A02.clone();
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
