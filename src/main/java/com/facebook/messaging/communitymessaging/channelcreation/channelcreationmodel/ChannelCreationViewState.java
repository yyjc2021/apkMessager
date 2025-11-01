package com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.dextricks.Constants;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;
import java.util.List;
import p000X.AbstractC165617oR;
import p000X.AbstractC22360AkL;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class ChannelCreationViewState extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(8);
    public final ChannelCreationRequestStatus A00;
    public final CommunityChannelPrivacyType A01;
    public final MessengerApprovalMode A02;
    public final Long A03;
    public final Long A04;
    public final Long A05;
    public final Long A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final List A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;

    public ChannelCreationViewState(ChannelCreationRequestStatus channelCreationRequestStatus, CommunityChannelPrivacyType communityChannelPrivacyType, MessengerApprovalMode messengerApprovalMode, Long l, Long l2, Long l3, Long l4, String str, String str2, String str3, String str4, String str5, String str6, List list, boolean z, boolean z2, boolean z3, boolean z4) {
        C18P.A1I(str, communityChannelPrivacyType);
        AbstractC165617oR.A1V(str2, 5, list);
        AbstractC165617oR.A1X(messengerApprovalMode, 14, channelCreationRequestStatus);
        this.A0B = str;
        this.A01 = communityChannelPrivacyType;
        this.A0G = z;
        this.A0E = z2;
        this.A0C = str2;
        this.A07 = str3;
        this.A09 = str4;
        this.A04 = l;
        this.A03 = l2;
        this.A08 = str5;
        this.A0D = list;
        this.A0H = z3;
        this.A0F = z4;
        this.A02 = messengerApprovalMode;
        this.A00 = channelCreationRequestStatus;
        this.A05 = l3;
        this.A06 = l4;
        this.A0A = str6;
    }

    public static /* synthetic */ ChannelCreationViewState A01(ChannelCreationRequestStatus channelCreationRequestStatus, ChannelCreationViewState channelCreationViewState, CommunityChannelPrivacyType communityChannelPrivacyType, MessengerApprovalMode messengerApprovalMode, Long l, Long l2, Long l3, Long l4, String str, String str2, String str3, String str4, String str5, String str6, List list, int i, boolean z, boolean z2) {
        String str7 = str6;
        Long l5 = l4;
        Long l6 = l3;
        String str8 = str;
        CommunityChannelPrivacyType communityChannelPrivacyType2 = communityChannelPrivacyType;
        boolean z3 = z;
        MessengerApprovalMode messengerApprovalMode2 = messengerApprovalMode;
        String str9 = str2;
        String str10 = str3;
        String str11 = str4;
        Long l7 = l;
        boolean z4 = z2;
        Long l8 = l2;
        String str12 = str5;
        List list2 = list;
        ChannelCreationRequestStatus channelCreationRequestStatus2 = channelCreationRequestStatus;
        if ((i & 1) != 0) {
            str8 = channelCreationViewState.A0B;
        }
        if ((i & 2) != 0) {
            communityChannelPrivacyType2 = channelCreationViewState.A01;
        }
        boolean z5 = channelCreationViewState.A0G;
        if ((i & 8) != 0) {
            z3 = channelCreationViewState.A0E;
        }
        if ((i & 16) != 0) {
            str9 = channelCreationViewState.A0C;
        }
        if ((i & 32) != 0) {
            str10 = channelCreationViewState.A07;
        }
        if ((i & 64) != 0) {
            str11 = channelCreationViewState.A09;
        }
        if ((i & 128) != 0) {
            l7 = channelCreationViewState.A04;
        }
        if ((i & 256) != 0) {
            l8 = channelCreationViewState.A03;
        }
        if ((i & 512) != 0) {
            str12 = channelCreationViewState.A08;
        }
        if ((i & 1024) != 0) {
            list2 = channelCreationViewState.A0D;
        }
        boolean z6 = channelCreationViewState.A0H;
        if ((i & 4096) != 0) {
            z4 = channelCreationViewState.A0F;
        }
        if ((i & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
            messengerApprovalMode2 = channelCreationViewState.A02;
        }
        if ((i & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
            channelCreationRequestStatus2 = channelCreationViewState.A00;
        }
        if ((i & Constants.LOAD_RESULT_PGO) != 0) {
            l6 = channelCreationViewState.A05;
        }
        if ((i & 65536) != 0) {
            l5 = channelCreationViewState.A06;
        }
        if ((i & 131072) != 0) {
            str7 = channelCreationViewState.A0A;
        }
        C24750yX.A0I(str8, communityChannelPrivacyType2);
        AbstractC93744aC.A1L(str9, 4, list2);
        AbstractC22360AkL.A1R(messengerApprovalMode2, channelCreationRequestStatus2);
        String str13 = str10;
        Long l9 = l6;
        Long l10 = l5;
        return new ChannelCreationViewState(channelCreationRequestStatus2, communityChannelPrivacyType2, messengerApprovalMode2, l7, l8, l9, l10, str8, str9, str13, str11, str12, str7, list2, z5, z3, z6, z4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ChannelCreationViewState) {
                ChannelCreationViewState channelCreationViewState = (ChannelCreationViewState) obj;
                if (!C24750yX.areEqual(this.A0B, channelCreationViewState.A0B) || this.A01 != channelCreationViewState.A01 || this.A0G != channelCreationViewState.A0G || this.A0E != channelCreationViewState.A0E || !C24750yX.areEqual(this.A0C, channelCreationViewState.A0C) || !C24750yX.areEqual(this.A07, channelCreationViewState.A07) || !C24750yX.areEqual(this.A09, channelCreationViewState.A09) || !C24750yX.areEqual(this.A04, channelCreationViewState.A04) || !C24750yX.areEqual(this.A03, channelCreationViewState.A03) || !C24750yX.areEqual(this.A08, channelCreationViewState.A08) || !C24750yX.areEqual(this.A0D, channelCreationViewState.A0D) || this.A0H != channelCreationViewState.A0H || this.A0F != channelCreationViewState.A0F || this.A02 != channelCreationViewState.A02 || this.A00 != channelCreationViewState.A00 || !C24750yX.areEqual(this.A05, channelCreationViewState.A05) || !C24750yX.areEqual(this.A06, channelCreationViewState.A06) || !C24750yX.areEqual(this.A0A, channelCreationViewState.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A02, AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A0D, (((((((((AnonymousClass001.A04(this.A0C, AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A0B)), this.A0G), this.A0E)) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A09)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A08)) * 31), this.A0H), this.A0F))) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AbstractC93734aB.A04(this.A0A);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0B);
        C18N.A1D(parcel, this.A01);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A07);
        parcel.writeString(this.A09);
        C18P.A0z(parcel, this.A04);
        C18P.A0z(parcel, this.A03);
        parcel.writeString(this.A08);
        parcel.writeStringList(this.A0D);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeParcelable(this.A02, i);
        this.A00.writeToParcel(parcel, i);
        C18P.A0z(parcel, this.A05);
        C18P.A0z(parcel, this.A06);
        parcel.writeString(this.A0A);
    }
}
