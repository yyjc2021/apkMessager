package com.facebook.messaging.rtc.meetups.speakeasy.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECJ;
import p000X.ECK;
import p000X.ECL;
import p000X.EGL;
import p000X.FOP;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class SpeakeasyShareSheetModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(66);
    public FOP A00;
    public InboxTrackableItem A01;
    public CallLinkModel A02;
    public SpeakeasyTopicModel A03;
    public User A04;
    public ImmutableList A05;
    public ImmutableList A06;
    public ImmutableMap A07;
    public Integer A08;
    public Long A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;

    public SpeakeasyShareSheetModel(FOP fop, InboxTrackableItem inboxTrackableItem, CallLinkModel callLinkModel, SpeakeasyTopicModel speakeasyTopicModel, User user, ImmutableList immutableList, ImmutableList immutableList2, ImmutableMap immutableMap, Integer num, Long l, String str, String str2, String str3, String str4, boolean z, boolean z2) {
        C2N6.A07(fop, "actionsSource");
        this.A00 = fop;
        C2N6.A07(num, "audiencePickerOption");
        this.A08 = num;
        C2N6.A07(str, "broadcastFlowEntryPoint");
        this.A0A = str;
        this.A02 = callLinkModel;
        C2N6.A07(str2, "creationMode");
        this.A0B = str2;
        this.A01 = inboxTrackableItem;
        this.A05 = immutableList;
        this.A0E = z;
        this.A0F = z2;
        C2N6.A07(str3, "linkUrl");
        this.A0C = str3;
        C2N6.A07(user, "loggedInUser");
        this.A04 = user;
        C2N6.A07(str4, "roomId");
        this.A0D = str4;
        C2N6.A07(immutableMap, "roomsInvitedNotJoinedUserActionsMap");
        this.A07 = immutableMap;
        this.A09 = l;
        C2N6.A07(speakeasyTopicModel, "topic");
        this.A03 = speakeasyTopicModel;
        this.A06 = immutableList2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SpeakeasyShareSheetModel) {
                SpeakeasyShareSheetModel speakeasyShareSheetModel = (SpeakeasyShareSheetModel) obj;
                if (this.A00 != speakeasyShareSheetModel.A00 || this.A08 != speakeasyShareSheetModel.A08 || !C24750yX.areEqual(this.A0A, speakeasyShareSheetModel.A0A) || !C24750yX.areEqual(this.A02, speakeasyShareSheetModel.A02) || !C24750yX.areEqual(this.A0B, speakeasyShareSheetModel.A0B) || !C24750yX.areEqual(this.A01, speakeasyShareSheetModel.A01) || !C24750yX.areEqual(this.A05, speakeasyShareSheetModel.A05) || this.A0E != speakeasyShareSheetModel.A0E || this.A0F != speakeasyShareSheetModel.A0F || !C24750yX.areEqual(this.A0C, speakeasyShareSheetModel.A0C) || !C24750yX.areEqual(this.A04, speakeasyShareSheetModel.A04) || !C24750yX.areEqual(this.A0D, speakeasyShareSheetModel.A0D) || !C24750yX.areEqual(this.A07, speakeasyShareSheetModel.A07) || !C24750yX.areEqual(this.A09, speakeasyShareSheetModel.A09) || !C24750yX.areEqual(this.A03, speakeasyShareSheetModel.A03) || !C24750yX.areEqual(this.A06, speakeasyShareSheetModel.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA08 = AbstractC165647oU.A08(this.A00) + 31;
        Integer num = this.A08;
        return C2N6.A04(this.A06, C2N6.A04(this.A03, C2N6.A04(this.A09, C2N6.A04(this.A07, C2N6.A04(this.A0D, C2N6.A04(this.A04, C2N6.A04(this.A0C, C2N6.A02(C2N6.A02(C2N6.A04(this.A05, C2N6.A04(this.A01, C2N6.A04(this.A0B, C2N6.A04(this.A02, C2N6.A04(this.A0A, (iA08 * 31) + (num != null ? num.intValue() : -1)))))), this.A0E), this.A0F))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC93734aB.A1J(parcel, this.A00);
        parcel.writeInt(this.A08.intValue());
        parcel.writeString(this.A0A);
        C18P.A0w(parcel, this.A02, i);
        parcel.writeString(this.A0B);
        InboxTrackableItem inboxTrackableItem = this.A01;
        if (inboxTrackableItem == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inboxTrackableItem.writeToParcel(parcel, i);
        }
        ImmutableList immutableList = this.A05;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((CallLinkParticipant) c4ggA16.next(), i);
            }
        }
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeString(this.A0C);
        parcel.writeParcelable(this.A04, i);
        parcel.writeString(this.A0D);
        C4GG c4ggA0Y = ECJ.A0Y(parcel, this.A07);
        while (c4ggA0Y.hasNext()) {
            parcel.writeInt(AnonymousClass001.A01(ECL.A0B(parcel, c4ggA0Y)));
        }
        C18P.A0z(parcel, this.A09);
        parcel.writeParcelable(this.A03, i);
        ImmutableList immutableList2 = this.A06;
        if (immutableList2 == null) {
            parcel.writeInt(0);
            return;
        }
        C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
        while (c4ggA162.hasNext()) {
            C18O.A0z(parcel, c4ggA162);
        }
    }
}
