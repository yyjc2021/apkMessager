package com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC22360AkL;
import p000X.AbstractC269016z;
import p000X.C22441Alg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class ChannelCreationRequestStatus implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ ChannelCreationRequestStatus[] A01;
    public static final ChannelCreationRequestStatus A02;
    public static final ChannelCreationRequestStatus A03;
    public static final ChannelCreationRequestStatus A04;
    public static final ChannelCreationRequestStatus A05;
    public static final Parcelable.Creator CREATOR;

    static {
        ChannelCreationRequestStatus channelCreationRequestStatus = new ChannelCreationRequestStatus("NOT_STARTED", 0);
        A04 = channelCreationRequestStatus;
        ChannelCreationRequestStatus channelCreationRequestStatus2 = new ChannelCreationRequestStatus("IN_PROGRESS", 1);
        A03 = channelCreationRequestStatus2;
        ChannelCreationRequestStatus channelCreationRequestStatus3 = new ChannelCreationRequestStatus("SUCCESSFUL", 2);
        A05 = channelCreationRequestStatus3;
        ChannelCreationRequestStatus channelCreationRequestStatus4 = new ChannelCreationRequestStatus("FAILURE", 3);
        A02 = channelCreationRequestStatus4;
        ChannelCreationRequestStatus[] channelCreationRequestStatusArr = {channelCreationRequestStatus, channelCreationRequestStatus2, channelCreationRequestStatus3, channelCreationRequestStatus4};
        A01 = channelCreationRequestStatusArr;
        A00 = AbstractC269016z.A00(channelCreationRequestStatusArr);
        CREATOR = C22441Alg.A01(7);
    }

    public ChannelCreationRequestStatus(String str, int i) {
    }

    public static ChannelCreationRequestStatus valueOf(String str) {
        return (ChannelCreationRequestStatus) Enum.valueOf(ChannelCreationRequestStatus.class, str);
    }

    public static ChannelCreationRequestStatus[] values() {
        return (ChannelCreationRequestStatus[]) A01.clone();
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
