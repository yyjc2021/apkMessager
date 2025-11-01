package com.facebook.messaging.rtc.meetups.speakeasy.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.google.common.collect.ImmutableList;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECF;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class CallLinkModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(62);
    public int A00;
    public long A01;
    public long A02;
    public RankingLoggingItem A03;
    public JoinableVideoChatAvailabilitySettings A04;
    public SpeakeasyRoomOptionsModel A05;
    public ImmutableList A06;
    public ImmutableList A07;
    public Long A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;

    public CallLinkModel(JoinableVideoChatAvailabilitySettings joinableVideoChatAvailabilitySettings, SpeakeasyRoomOptionsModel speakeasyRoomOptionsModel, ImmutableList immutableList, ImmutableList immutableList2, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A00 = i;
        C2N6.A07(immutableList, "activeParticipants");
        this.A06 = immutableList;
        this.A01 = j;
        this.A09 = str;
        this.A02 = j2;
        ECF.A1W(str2);
        this.A0A = str2;
        C2N6.A07(immutableList2, "interestedParticipants");
        this.A07 = immutableList2;
        this.A0K = z;
        this.A0L = z2;
        this.A0M = z3;
        this.A0N = z4;
        this.A0O = z5;
        this.A04 = joinableVideoChatAvailabilitySettings;
        this.A08 = l;
        this.A0B = str3;
        C2N6.A07(str4, "linkCreatorId");
        this.A0C = str4;
        C2N6.A07(str5, "linkCreatorName");
        this.A0D = str5;
        this.A0E = str6;
        this.A0F = str7;
        this.A0G = str8;
        this.A0H = str9;
        ECF.A1X(str10);
        this.A0I = str10;
        this.A03 = null;
        this.A05 = speakeasyRoomOptionsModel;
        C2N6.A07(str11, "shareableLinkUrl");
        this.A0J = str11;
        this.A0P = z6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CallLinkModel) {
                CallLinkModel callLinkModel = (CallLinkModel) obj;
                if (this.A00 != callLinkModel.A00 || !C24750yX.areEqual(this.A06, callLinkModel.A06) || this.A01 != callLinkModel.A01 || !C24750yX.areEqual(this.A09, callLinkModel.A09) || this.A02 != callLinkModel.A02 || !C24750yX.areEqual(this.A0A, callLinkModel.A0A) || !C24750yX.areEqual(this.A07, callLinkModel.A07) || this.A0K != callLinkModel.A0K || this.A0L != callLinkModel.A0L || this.A0M != callLinkModel.A0M || this.A0N != callLinkModel.A0N || this.A0O != callLinkModel.A0O || !C24750yX.areEqual(this.A04, callLinkModel.A04) || !C24750yX.areEqual(this.A08, callLinkModel.A08) || !C24750yX.areEqual(this.A0B, callLinkModel.A0B) || !C24750yX.areEqual(this.A0C, callLinkModel.A0C) || !C24750yX.areEqual(this.A0D, callLinkModel.A0D) || !C24750yX.areEqual(this.A0E, callLinkModel.A0E) || !C24750yX.areEqual(this.A0F, callLinkModel.A0F) || !C24750yX.areEqual(this.A0G, callLinkModel.A0G) || !C24750yX.areEqual(this.A0H, callLinkModel.A0H) || !C24750yX.areEqual(this.A0I, callLinkModel.A0I) || !C24750yX.areEqual(this.A03, callLinkModel.A03) || !C24750yX.areEqual(this.A05, callLinkModel.A05) || !C24750yX.areEqual(this.A0J, callLinkModel.A0J) || this.A0P != callLinkModel.A0P) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A0J, C2N6.A04(this.A05, C2N6.A04(this.A03, C2N6.A04(this.A0I, C2N6.A04(this.A0H, C2N6.A04(this.A0G, C2N6.A04(this.A0F, C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A08, C2N6.A04(this.A04, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A07, C2N6.A04(this.A0A, C2N6.A01(C2N6.A04(this.A09, C2N6.A01(C2N6.A04(this.A06, this.A00 + 31), this.A01)), this.A02))), this.A0K), this.A0L), this.A0M), this.A0N), this.A0O)))))))))))))), this.A0P);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A06);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((CallLinkParticipant) c4ggA0a.next(), i);
        }
        parcel.writeLong(this.A01);
        C18P.A10(parcel, this.A09);
        parcel.writeLong(this.A02);
        parcel.writeString(this.A0A);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A07);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((CallLinkParticipant) c4ggA0a2.next(), i);
        }
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeInt(this.A0O ? 1 : 0);
        C18P.A0w(parcel, this.A04, i);
        C18P.A0z(parcel, this.A08);
        C18P.A10(parcel, this.A0B);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0E);
        C18P.A10(parcel, this.A0F);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0I);
        RankingLoggingItem rankingLoggingItem = this.A03;
        if (rankingLoggingItem == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            rankingLoggingItem.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A05, i);
        parcel.writeString(this.A0J);
        parcel.writeInt(this.A0P ? 1 : 0);
    }
}
