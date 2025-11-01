package com.facebook.messaging.communitymessaging.memberlist.extradata;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC22360AkL;
import p000X.AbstractC269016z;
import p000X.C22441Alg;

/* loaded from: classes6.dex */
public final class RequestToJoinVersion extends Enum implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ RequestToJoinVersion[] A01;
    public static final RequestToJoinVersion A02;
    public static final RequestToJoinVersion A03;
    public static final RequestToJoinVersion A04;
    public static final Parcelable.Creator CREATOR;

    static {
        RequestToJoinVersion requestToJoinVersion = new RequestToJoinVersion("THREAD_SETTINGS", 0);
        A04 = requestToJoinVersion;
        RequestToJoinVersion requestToJoinVersion2 = new RequestToJoinVersion("ADMIN_HOME_CHAT_LIST", 1);
        A02 = requestToJoinVersion2;
        RequestToJoinVersion requestToJoinVersion3 = new RequestToJoinVersion("ADMIN_HOME_SINGLE_CHAT", 2);
        A03 = requestToJoinVersion3;
        RequestToJoinVersion[] requestToJoinVersionArr = {requestToJoinVersion, requestToJoinVersion2, requestToJoinVersion3};
        A01 = requestToJoinVersionArr;
        A00 = AbstractC269016z.A00(requestToJoinVersionArr);
        CREATOR = C22441Alg.A01(30);
    }

    public RequestToJoinVersion(String str, int i) {
        super(str, i);
    }

    public static RequestToJoinVersion valueOf(String str) {
        return (RequestToJoinVersion) Enum.valueOf(RequestToJoinVersion.class, str);
    }

    public static RequestToJoinVersion[] values() {
        return (RequestToJoinVersion[]) A01.clone();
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
