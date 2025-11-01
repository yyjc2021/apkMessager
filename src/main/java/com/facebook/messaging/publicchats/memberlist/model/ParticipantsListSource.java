package com.facebook.messaging.publicchats.memberlist.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC22360AkL;
import p000X.AbstractC269016z;
import p000X.EGL;

/* loaded from: classes6.dex */
public final class ParticipantsListSource extends Enum implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ ParticipantsListSource[] A01;
    public static final ParticipantsListSource A02;
    public static final ParticipantsListSource A03;
    public static final Parcelable.Creator CREATOR;
    public final int value;

    static {
        ParticipantsListSource participantsListSource = new ParticipantsListSource("MEMBER_LIST", 0, 0);
        A03 = participantsListSource;
        ParticipantsListSource participantsListSource2 = new ParticipantsListSource("ADMIN_LIST", 1, 1);
        A02 = participantsListSource2;
        ParticipantsListSource[] participantsListSourceArr = {participantsListSource, participantsListSource2};
        A01 = participantsListSourceArr;
        A00 = AbstractC269016z.A00(participantsListSourceArr);
        CREATOR = new EGL(31);
    }

    public ParticipantsListSource(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static ParticipantsListSource valueOf(String str) {
        return (ParticipantsListSource) Enum.valueOf(ParticipantsListSource.class, str);
    }

    public static ParticipantsListSource[] values() {
        return (ParticipantsListSource[]) A01.clone();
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
