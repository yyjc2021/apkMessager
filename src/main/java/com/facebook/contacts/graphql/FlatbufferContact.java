package com.facebook.contacts.graphql;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.common.util.TriState;
import com.facebook.user.model.AlohaProxyUser;
import com.facebook.user.model.AlohaUser;
import com.facebook.user.model.Name;
import com.facebook.user.model.WorkUserInfo;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165597oP;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18O;
import p000X.C26W;
import p000X.C51T;
import p000X.C8Mz;
import p000X.C8N0;
import p000X.C8N1;
import p000X.ELK;
import p000X.EnumC121675o9;
import p000X.EnumC198399Yu;
import p000X.EnumC56758SUs;
import p000X.FN6;
import p000X.InterfaceC39491no;

@AutoGenJsonSerializer
@JsonDeserialize(using = FlatbufferContactDeserializer.class)
@JsonSerialize(using = FlatbufferContactSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes11.dex */
public class FlatbufferContact implements Parcelable, InterfaceC39491no {

    @JsonProperty("contactId")
    public final String mContactId = null;

    @JsonProperty("profileFbid")
    public final String mProfileFbid = null;

    @JsonProperty("graphApiWriteId")
    public final String mGraphApiWriteId = null;

    @JsonProperty("name")
    public final Name mName = null;

    @JsonProperty("phoneticName")
    public final Name mPhoneticName = null;

    @JsonProperty("smallPictureUrl")
    public final String mSmallPictureUrl = null;

    @JsonProperty("bigPictureUrl")
    public final String mBigPictureUrl = null;

    @JsonProperty("hugePictureUrl")
    public final String mHugePictureUrl = null;

    @JsonProperty("smallPictureSize")
    public final int mSmallPictureSize = -1;

    @JsonProperty("bigPictureSize")
    public final int mBigPictureSize = -1;

    @JsonProperty("hugePictureSize")
    public final int mHugePictureSize = -1;

    @JsonProperty("communicationRank")
    public final float mCommunicationRank = 0.0f;

    @JsonProperty("withTaggingRank")
    public final float mWithTaggingRank = 0.0f;

    @JsonProperty("phones")
    public final ImmutableList<ContactPhone> mPhones = null;

    @JsonProperty("isMessageBlockedByViewer")
    public final boolean mIsMessageBlockedByViewer = false;

    @JsonProperty("canMessage")
    public final boolean mCanMessage = false;

    @JsonProperty("isMobilePushable")
    public final TriState mIsMobilePushable = null;

    @JsonProperty("isMessengerUser")
    public final boolean mIsMessengerUser = false;

    @JsonProperty("messengerInstallTime")
    public final long mMessengerInstallTimeInMS = 0;

    @JsonProperty("isMemorialized")
    public final boolean mIsMemorialized = false;

    @JsonProperty("isBroadcastRecipientHoldout")
    public final boolean mIsBroadcastRecipientHoldout = false;

    @JsonProperty("contactRelationshipStatus")
    public final C8N0 mContactRelationshipStatus = C8N0.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;

    @JsonProperty("friendshipStatus")
    public final EnumC121675o9 mFriendshipStatus = null;

    @JsonProperty("mutualFriendsCount")
    public final int mMutualFriendsCount = 0;

    @JsonProperty("contactType")
    public final C26W mContactProfileType = C26W.A0H;

    @JsonProperty("nameSearchTokens")
    public final ImmutableList<String> mNameSearchTokens = null;

    @JsonProperty("addedTime")
    public final long mAddedTimeInMS = 0;

    @JsonProperty("birthdayMonth")
    public final int mBirthdayMonth = 0;

    @JsonProperty("birthdayDay")
    public final int mBirthdayDay = 0;

    @JsonProperty("cityName")
    public final String mCityName = null;

    @JsonProperty("isPartial")
    public final boolean mIsPartial = false;

    @JsonProperty("lastFetchTime")
    public final long mLastFetchTime = 0;

    @JsonProperty("montageThreadFBID")
    public final long mMontageThreadFBID = 0;

    @JsonProperty("phatRank")
    public final float mPhatRank = 0.0f;

    @JsonProperty("username")
    public final String mUsername = null;

    @JsonProperty("messengerInvitePriority")
    public final float mMessengerInvitePriority = 0.0f;

    @JsonProperty("canViewerSendMoney")
    public final boolean mCanViewerSendMoney = false;

    @JsonProperty("viewerIGFollowStatus")
    public final C8Mz mViewerIGFollowStatus = C8Mz.NOT_FOLLOWING;

    @JsonProperty("isIgCreatorAccount")
    public final boolean mIsIgCreatorAccount = false;

    @JsonProperty("isIgBusinessAccount")
    public final boolean mIsIgBusinessAccount = false;

    @JsonProperty("contactCreationSource")
    public final FN6 mAddSource = FN6.A01;

    @JsonProperty("isAlohaProxyConfirmed")
    public final boolean mIsAlohaProxyConfirmed = false;

    @JsonProperty("alohaProxyUserOwners")
    public final ImmutableList<AlohaUser> mAlohaProxyUserOwners = ImmutableList.m410of();

    @JsonProperty("alohaProxyUsersOwned")
    public final ImmutableList<AlohaProxyUser> mAlohaProxyUsersOwned = ImmutableList.m410of();

    @JsonProperty("isMessageIgnoredByViewer")
    public final boolean mIsMessageIgnoredByViewer = false;

    @JsonProperty("accountClaimStatus")
    public final EnumC56758SUs mAccountClaimStatus = EnumC56758SUs.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;

    @JsonProperty("favoriteColor")
    public final String mFavoriteColor = null;

    @JsonProperty("workUserInfo")
    public final WorkUserInfo mWorkUserInfo = null;

    @JsonProperty("isViewerManagingParent")
    public final boolean mIsViewerManagingParent = false;

    @JsonProperty("unifiedStoriesConnectionType")
    public final EnumC198399Yu mUnifiedStoriesConnectionType = EnumC198399Yu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;

    @JsonProperty("isManagingParentApprovedUser")
    public final boolean mIsManagingParentApprovedUser = false;

    @JsonProperty("isFavoriteMessengerContact")
    public final boolean mIsFavoriteMessengerContact = false;

    @JsonProperty("isInteropEligible")
    public final boolean mIsInteropEligible = false;

    @JsonProperty("reachability_status_type")
    public final C8N1 mReachabilityStatusType = C8N1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;

    @JsonProperty("restriction_type")
    public final ELK mRestrictionType = ELK.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;

    @JsonProperty("mentionsMessengerSharingScore")
    public final float mMentionsMessengerSharingScore = 0.0f;

    @Override // p000X.InterfaceC39491no
    public /* bridge */ /* synthetic */ void Ci1() {
        Preconditions.checkNotNull(this.mName);
        if (this.mCanMessage) {
            Preconditions.checkNotNull(this.mProfileFbid, AbstractC165597oP.A00(560));
        }
        if (this.mProfileFbid == null) {
            Preconditions.checkArgument(C18O.A1W(this.mContactProfileType, C26W.A0H), AbstractC165597oP.A00(346));
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.mName);
        sbA0k.append(AbstractC165597oP.A00(235));
        sbA0k.append(this.mPhoneticName);
        sbA0k.append(AbstractC165597oP.A00(242));
        sbA0k.append(this.mContactId);
        sbA0k.append(AbstractC165597oP.A00(273));
        sbA0k.append(this.mProfileFbid);
        sbA0k.append(AbstractC165597oP.A00(271));
        sbA0k.append(this.mCommunicationRank);
        sbA0k.append(AbstractC165597oP.A00(270));
        sbA0k.append(this.mCanMessage);
        sbA0k.append(AbstractC165597oP.A00(272));
        sbA0k.append(this.mIsMemorialized);
        sbA0k.append(AbstractC165597oP.A00(274));
        sbA0k.append(this.mContactProfileType);
        return AnonymousClass001.A0e(">", sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mContactId);
        parcel.writeString(this.mProfileFbid);
        parcel.writeString(this.mGraphApiWriteId);
        parcel.writeParcelable(this.mName, i);
        parcel.writeParcelable(this.mPhoneticName, i);
        parcel.writeString(this.mSmallPictureUrl);
        parcel.writeString(this.mBigPictureUrl);
        parcel.writeString(this.mHugePictureUrl);
        parcel.writeInt(this.mSmallPictureSize);
        parcel.writeInt(this.mBigPictureSize);
        parcel.writeInt(this.mHugePictureSize);
        parcel.writeFloat(this.mCommunicationRank);
        parcel.writeFloat(this.mWithTaggingRank);
        parcel.writeList(this.mPhones);
        parcel.writeInt(this.mIsMessageBlockedByViewer ? 1 : 0);
        parcel.writeInt(this.mCanMessage ? 1 : 0);
        parcel.writeString(this.mIsMobilePushable.toString());
        parcel.writeInt(this.mIsMessengerUser ? 1 : 0);
        parcel.writeLong(this.mMessengerInstallTimeInMS);
        parcel.writeInt(this.mIsMemorialized ? 1 : 0);
        parcel.writeInt(this.mIsBroadcastRecipientHoldout ? 1 : 0);
        C18N.A1D(parcel, this.mContactRelationshipStatus);
        parcel.writeSerializable(this.mFriendshipStatus);
        parcel.writeInt(this.mMutualFriendsCount);
        parcel.writeString(this.mContactProfileType.toString());
        parcel.writeList(this.mNameSearchTokens);
        parcel.writeLong(this.mAddedTimeInMS);
        parcel.writeInt(this.mBirthdayMonth);
        parcel.writeInt(this.mBirthdayDay);
        parcel.writeString(this.mCityName);
        parcel.writeInt(this.mIsPartial ? 1 : 0);
        parcel.writeLong(this.mLastFetchTime);
        parcel.writeLong(this.mMontageThreadFBID);
        parcel.writeFloat(this.mPhatRank);
        parcel.writeString(this.mUsername);
        parcel.writeFloat(this.mMessengerInvitePriority);
        parcel.writeInt(this.mCanViewerSendMoney ? 1 : 0);
        C18N.A1D(parcel, this.mViewerIGFollowStatus);
        parcel.writeInt(this.mIsIgCreatorAccount ? 1 : 0);
        parcel.writeInt(this.mIsIgBusinessAccount ? 1 : 0);
        C18N.A1D(parcel, this.mAddSource);
        parcel.writeInt(this.mIsAlohaProxyConfirmed ? 1 : 0);
        parcel.writeList(this.mAlohaProxyUserOwners);
        parcel.writeList(this.mAlohaProxyUsersOwned);
        parcel.writeInt(this.mIsMessageIgnoredByViewer ? 1 : 0);
        C51T.A0F(parcel, this.mAccountClaimStatus);
        parcel.writeString(this.mFavoriteColor);
        parcel.writeParcelable(this.mWorkUserInfo, i);
        parcel.writeInt(this.mIsViewerManagingParent ? 1 : 0);
        EnumC198399Yu enumC198399Yu = this.mUnifiedStoriesConnectionType;
        if (enumC198399Yu == null) {
            enumC198399Yu = EnumC198399Yu.UNKNOWN;
        }
        C18N.A1D(parcel, enumC198399Yu);
        parcel.writeInt(this.mIsManagingParentApprovedUser ? 1 : 0);
        parcel.writeInt(this.mIsFavoriteMessengerContact ? 1 : 0);
        parcel.writeInt(this.mIsInteropEligible ? 1 : 0);
        C18N.A1D(parcel, this.mReachabilityStatusType);
        C18N.A1D(parcel, this.mRestrictionType);
        parcel.writeFloat(this.mMentionsMessengerSharingScore);
    }
}
