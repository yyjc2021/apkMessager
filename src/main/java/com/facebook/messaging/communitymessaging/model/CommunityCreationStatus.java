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
import p000X.C18N;
import p000X.C22441Alg;

/* loaded from: classes6.dex */
public final class CommunityCreationStatus extends Enum implements Parcelable {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ CommunityCreationStatus[] A02;
    public static final CommunityCreationStatus A03;
    public static final CommunityCreationStatus A04;
    public static final CommunityCreationStatus A05;
    public static final CommunityCreationStatus A06;
    public static final Parcelable.Creator CREATOR;
    public final int status;

    static {
        CommunityCreationStatus communityCreationStatus = new CommunityCreationStatus("PENDING", 0, 0);
        A05 = communityCreationStatus;
        CommunityCreationStatus communityCreationStatus2 = new CommunityCreationStatus("SUCCESS", 1, 1);
        A06 = communityCreationStatus2;
        CommunityCreationStatus communityCreationStatus3 = new CommunityCreationStatus("FAILURE", 2, 2);
        A03 = communityCreationStatus3;
        CommunityCreationStatus communityCreationStatus4 = new CommunityCreationStatus("NOT_STARTED", 3, 3);
        A04 = communityCreationStatus4;
        CommunityCreationStatus[] communityCreationStatusArr = {communityCreationStatus, communityCreationStatus2, communityCreationStatus3, communityCreationStatus4};
        A02 = communityCreationStatusArr;
        A01 = AbstractC269016z.A00(communityCreationStatusArr);
        CREATOR = C22441Alg.A01(33);
        CommunityCreationStatus[] communityCreationStatusArrValues = values();
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC22361AkM.A01(communityCreationStatusArrValues.length));
        for (CommunityCreationStatus communityCreationStatus5 : communityCreationStatusArrValues) {
            C18N.A1M(communityCreationStatus5, linkedHashMapA0s, communityCreationStatus5.status);
        }
        A00 = linkedHashMapA0s;
    }

    public CommunityCreationStatus(String str, int i, int i2) {
        super(str, i);
        this.status = i2;
    }

    public static CommunityCreationStatus valueOf(String str) {
        return (CommunityCreationStatus) Enum.valueOf(CommunityCreationStatus.class, str);
    }

    public static CommunityCreationStatus[] values() {
        return (CommunityCreationStatus[]) A02.clone();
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
