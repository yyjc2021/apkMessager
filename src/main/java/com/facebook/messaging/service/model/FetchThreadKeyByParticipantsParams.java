package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableSet;
import java.util.Comparator;
import p000X.C2P5;
import p000X.C2U3;
import p000X.C36129HFt;
import p000X.C51T;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class FetchThreadKeyByParticipantsParams implements Parcelable {
    public static final Comparator A07 = new C36129HFt(5);
    public static final Parcelable.Creator CREATOR = GUZ.A01(3);
    public UserKey A00;
    public Predicate A01;
    public Predicate A02;
    public ImmutableSet A03;
    public ImmutableSet A04;
    public boolean A05;
    public boolean A06;

    public static boolean A00(ThreadSummary threadSummary, FetchThreadKeyByParticipantsParams fetchThreadKeyByParticipantsParams) {
        if (threadSummary.B3R() == C2U3.A03 || !threadSummary.A2W) {
            return false;
        }
        return (!C2P5.A09(threadSummary) || fetchThreadKeyByParticipantsParams.A06) && threadSummary.A0i.A19() == fetchThreadKeyByParticipantsParams.A05;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        C51T.A0K(parcel, this.A03);
        C51T.A0K(parcel, this.A04);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
    }
}
