package com.facebook.messaging.service.model.communitymessaging;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;
import com.facebook.messaging.communitymessaging.model.MessengerJoinRequestApprovalSetting;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC22351AkC;
import p000X.AbstractC36434HSp;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECK;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class CommunityMessagingThreadSummarySaveParams implements Parcelable {
    public static volatile MessengerApprovalMode A0H;
    public static volatile MessengerJoinRequestApprovalSetting A0I;
    public static final Parcelable.Creator CREATOR = GUZ.A01(31);
    public CommunityChannelPrivacyType A00;
    public MessengerApprovalMode A01;
    public ThreadSummary A03;
    public ImmutableList A04;
    public Integer A06;
    public Long A07;
    public Long A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public Set A0G;
    public MessengerJoinRequestApprovalSetting A02 = null;
    public ImmutableList A05 = null;
    public String A0F = "";

    public CommunityMessagingThreadSummarySaveParams(CommunityChannelPrivacyType communityChannelPrivacyType, MessengerApprovalMode messengerApprovalMode, ThreadSummary threadSummary, ImmutableList immutableList, Integer num, Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6, Set set) {
        this.A01 = messengerApprovalMode;
        this.A07 = l;
        this.A09 = str;
        this.A00 = communityChannelPrivacyType;
        this.A08 = l2;
        this.A0A = str2;
        this.A0B = str3;
        this.A04 = immutableList;
        this.A0C = str4;
        this.A0D = str5;
        this.A0E = str6;
        this.A06 = num;
        this.A03 = threadSummary;
        this.A0G = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public MessengerApprovalMode A00() {
        if (this.A0G.contains("approvalMode")) {
            return this.A01;
        }
        if (A0H == null) {
            synchronized (this) {
                if (A0H == null) {
                    A0H = MessengerApprovalMode.A04;
                }
            }
        }
        return A0H;
    }

    public MessengerJoinRequestApprovalSetting A01() {
        if (this.A0G.contains("joinRequestApprovalSetting")) {
            return this.A02;
        }
        if (A0I == null) {
            synchronized (this) {
                if (A0I == null) {
                    A0I = MessengerJoinRequestApprovalSetting.A04;
                }
            }
        }
        return A0I;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityMessagingThreadSummarySaveParams) {
                CommunityMessagingThreadSummarySaveParams communityMessagingThreadSummarySaveParams = (CommunityMessagingThreadSummarySaveParams) obj;
                if (A00() != communityMessagingThreadSummarySaveParams.A00() || !C24750yX.areEqual(this.A07, communityMessagingThreadSummarySaveParams.A07) || !C24750yX.areEqual(this.A09, communityMessagingThreadSummarySaveParams.A09) || this.A00 != communityMessagingThreadSummarySaveParams.A00 || !C24750yX.areEqual(this.A08, communityMessagingThreadSummarySaveParams.A08) || !C24750yX.areEqual(this.A0A, communityMessagingThreadSummarySaveParams.A0A) || !C24750yX.areEqual(this.A0B, communityMessagingThreadSummarySaveParams.A0B) || !C24750yX.areEqual(this.A04, communityMessagingThreadSummarySaveParams.A04) || !C24750yX.areEqual(this.A0C, communityMessagingThreadSummarySaveParams.A0C) || A01() != communityMessagingThreadSummarySaveParams.A01() || !C24750yX.areEqual(this.A05, communityMessagingThreadSummarySaveParams.A05) || !C24750yX.areEqual(this.A0D, communityMessagingThreadSummarySaveParams.A0D) || !C24750yX.areEqual(this.A0E, communityMessagingThreadSummarySaveParams.A0E) || this.A06 != communityMessagingThreadSummarySaveParams.A06 || !C24750yX.areEqual(this.A0F, communityMessagingThreadSummarySaveParams.A0F) || !C24750yX.areEqual(this.A03, communityMessagingThreadSummarySaveParams.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A05, (C2N6.A04(this.A0C, C2N6.A04(this.A04, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A08, (C2N6.A04(this.A09, C2N6.A04(this.A07, AbstractC165647oU.A08(A00()) + 31)) * 31) + AbstractC165647oU.A08(this.A00)))))) * 31) + AbstractC165647oU.A08(A01()))));
        Integer num = this.A06;
        return C2N6.A04(this.A03, C2N6.A04(this.A0F, (iA04 * 31) + (num != null ? num.intValue() : -1)));
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CommunityMessagingThreadSummarySaveParams{approvalMode=");
        sbA0k.append(A00());
        sbA0k.append(", channelCategoryId=");
        sbA0k.append(this.A07);
        sbA0k.append(", channelCreationEntryPoint=");
        sbA0k.append(this.A09);
        sbA0k.append(", communityChannelPrivacyType=");
        sbA0k.append(this.A00);
        sbA0k.append(", communityId=");
        sbA0k.append(this.A08);
        sbA0k.append(AbstractC36434HSp.A00(27));
        sbA0k.append(this.A0A);
        sbA0k.append(", emoji=");
        sbA0k.append(this.A0B);
        sbA0k.append(", gradient=");
        sbA0k.append(this.A04);
        sbA0k.append(", groupId=");
        sbA0k.append(this.A0C);
        sbA0k.append(", joinRequestApprovalSetting=");
        sbA0k.append(A01());
        sbA0k.append(", multiSelectedTemplateIdList=");
        sbA0k.append(this.A05);
        sbA0k.append(", name=");
        sbA0k.append(this.A0D);
        sbA0k.append(AbstractC22351AkC.A00(210));
        sbA0k.append(this.A0E);
        sbA0k.append(", saveType=");
        Integer num = this.A06;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "EDIT_CHANNEL";
                    break;
                case 2:
                    str = "SUGGEST_CHANNEL";
                    break;
                case 3:
                    str = "MEMBER_CREATE_CHANNEL";
                    break;
                default:
                    str = "CREATE_CHANNEL";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sbA0k.append(str);
        sbA0k.append(", threadId=");
        sbA0k.append(this.A0F);
        sbA0k.append(", threadSummary=");
        return AbstractC165637oT.A0v(this.A03, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A01);
        C18P.A0z(parcel, this.A07);
        C18P.A10(parcel, this.A09);
        C18P.A0x(parcel, this.A00);
        C18P.A0z(parcel, this.A08);
        C18P.A10(parcel, this.A0A);
        C18P.A10(parcel, this.A0B);
        ImmutableList immutableList = this.A04;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        parcel.writeString(this.A0C);
        C18P.A0x(parcel, this.A02);
        ImmutableList immutableList2 = this.A05;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                C18O.A0z(parcel, c4ggA162);
            }
        }
        C18P.A10(parcel, this.A0D);
        C18P.A10(parcel, this.A0E);
        C18P.A0y(parcel, this.A06);
        parcel.writeString(this.A0F);
        ThreadSummary threadSummary = this.A03;
        if (threadSummary == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadSummary.writeToParcel(parcel, i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0G);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
