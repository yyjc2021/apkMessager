package com.facebook.contacts.graphql;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.common.util.TriState;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.user.model.AlohaProxyUser;
import com.facebook.user.model.AlohaUser;
import com.facebook.user.model.Name;
import com.facebook.user.model.NeoUserStatusSetting;
import com.facebook.user.model.WorkUserInfo;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C176728My;
import p000X.C186178pZ;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CS;
import p000X.C26W;
import p000X.C2LF;
import p000X.C51T;
import p000X.C8Mz;
import p000X.C8N0;
import p000X.C8N1;
import p000X.C9EE;
import p000X.EnumC121675o9;
import p000X.EnumC198399Yu;
import p000X.EnumC56758SUs;
import p000X.InterfaceC39491no;
import p000X.NQ3;

@AutoGenJsonSerializer
@JsonDeserialize(using = ContactDeserializer.class)
@JsonSerialize(using = ContactSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes5.dex */
public class Contact implements Parcelable, InterfaceC39491no {
    public static final Parcelable.Creator CREATOR = new C186178pZ(1);

    @JsonProperty("accountClaimStatus")
    public final EnumC56758SUs mAccountClaimStatus;

    @JsonProperty("addedTime")
    public final long mAddedTimeInMS;

    @JsonProperty("alohaProxyUserOwners")
    public final ImmutableList<AlohaUser> mAlohaProxyUserOwners;

    @JsonProperty("alohaProxyUsersOwned")
    public final ImmutableList<AlohaProxyUser> mAlohaProxyUsersOwned;

    @JsonProperty("avatarAnimationContactOnlineUrl")
    public final String mAvatarAnimationContactOnlineUrl;

    @JsonProperty("avatarId")
    public final String mAvatarId;

    @JsonProperty("avatarPreviewUri")
    public final String mAvatarPreviewUri;

    @JsonProperty("bigPictureSize")
    public final int mBigPictureSize;

    @JsonProperty("bigPictureUrl")
    public final String mBigPictureUrl;

    @JsonProperty("birthdayDay")
    public final int mBirthdayDay;

    @JsonProperty("birthdayMonth")
    public final int mBirthdayMonth;

    @JsonProperty("canMessage")
    public final boolean mCanMessage;

    @JsonProperty("canViewerSendMoney")
    public final boolean mCanViewerSendMoney;

    @JsonProperty("cityName")
    public final String mCityName;

    @JsonProperty("communicationRank")
    public final float mCommunicationRank;

    @JsonProperty("contactId")
    public final String mContactId;

    @JsonProperty("contactType")
    public final C26W mContactProfileType;

    @JsonProperty("contactRelationshipStatus")
    public final C8N0 mContactRelationshipStatus;

    @JsonProperty("favoriteColor")
    public final String mFavoriteColor;

    @JsonProperty("friendshipStatus")
    public final EnumC121675o9 mFriendshipStatus;

    @JsonProperty("graphApiWriteId")
    public final String mGraphApiWriteId;

    @JsonProperty("hugePictureSize")
    public final int mHugePictureSize;

    @JsonProperty("hugePictureUrl")
    public final String mHugePictureUrl;

    @JsonProperty("isAlohaProxyConfirmed")
    public final boolean mIsAlohaProxyConfirmed;

    @JsonProperty("isAvatarPublicAndUsableByViewer")
    public final boolean mIsAvatarPublicAndUsableByViewer;

    @JsonProperty("isBroadcastRecipientHoldout")
    public final boolean mIsBroadcastRecipientHoldout;

    @JsonProperty("isFavoriteMessengerContact")
    public final boolean mIsFavoriteMessengerContact;

    @JsonProperty("isGroupXacCallingEligible")
    public final boolean mIsGroupXacCallingEligible;

    @JsonProperty("isIgBusinessAccount")
    public final boolean mIsIgBusinessAccount;

    @JsonProperty("isIgCreatorAccount")
    public final boolean mIsIgCreatorAccount;

    @JsonProperty("isManagingParentApprovedUser")
    public final boolean mIsManagingParentApprovedUser;

    @JsonProperty("isMemorialized")
    public final boolean mIsMemorialized;

    @JsonProperty("isMessageBlockedByViewer")
    public final boolean mIsMessageBlockedByViewer;

    @JsonProperty("isMessageIgnoredByViewer")
    public final boolean mIsMessageIgnoredByViewer;

    @JsonProperty("isMessengerUser")
    public final boolean mIsMessengerUser;

    @JsonProperty("isMobilePushable")
    public final TriState mIsMobilePushable;

    @JsonProperty("isPartial")
    public final boolean mIsPartial;

    @JsonProperty("isPseudoBlockedByViewer")
    public final boolean mIsPseudoBlockedByViewer;

    @JsonProperty("isViewerManagingParent")
    public final boolean mIsViewerManagingParent;

    @JsonProperty("lastFetchTime")
    public final long mLastFetchTime;

    @JsonProperty("mentionsMessengerSharingScore")
    public final float mMentionsMessengerSharingScore;

    @JsonProperty("messageCapabilities")
    public final int mMessageCapabilities;

    @JsonProperty("messageCapabilities2")
    public final long mMessageCapabilities2;

    @JsonProperty("messengerInstallTime")
    public final long mMessengerInstallTimeInMS;

    @JsonProperty("messengerInvitePriority")
    public final float mMessengerInvitePriority;

    @JsonProperty("montageThreadFBID")
    public final long mMontageThreadFBID;

    @JsonProperty("mutualFriendsCount")
    public final int mMutualFriendsCount;

    @JsonProperty("name")
    public final Name mName;

    @JsonProperty("nameEntries")
    public final ImmutableList<C9EE> mNameEntries;

    @JsonProperty("nameSearchTokens")
    public final ImmutableList<String> mNameSearchTokens;

    @JsonProperty("neoUserStatusSetting")
    public final NeoUserStatusSetting mNeoUserStatusSetting;

    @JsonProperty("nicknameForViewer")
    public final String mNicknameForViewer;

    @JsonProperty("phatRank")
    public final float mPhatRank;

    @JsonProperty("phones")
    public final ImmutableList<ContactPhone> mPhones;

    @JsonProperty("phoneticName")
    public final Name mPhoneticName;

    @JsonProperty("profileFbid")
    public final String mProfileFbid;

    @JsonProperty("reachability_status_type")
    public final C8N1 mReachabilityStatusType;

    @JsonProperty("restrictionType")
    public final C1CS mRestrictionType;

    @JsonProperty("smallPictureSize")
    public final int mSmallPictureSize;

    @JsonProperty("smallPictureUrl")
    public final String mSmallPictureUrl;

    @JsonProperty("unifiedStoriesConnectionType")
    public final EnumC198399Yu mUnifiedStoriesConnectionType;

    @JsonProperty("username")
    public final String mUsername;

    @JsonProperty("viewerIGFollowStatus")
    public final C8Mz mViewerIGFollowStatus;

    @JsonProperty("withTaggingRank")
    public final float mWithTaggingRank;

    @JsonProperty("workUserInfo")
    public final WorkUserInfo mWorkUserInfo;

    public Contact(Parcel parcel) {
        C8Mz c8MzValueOf;
        this.mContactId = parcel.readString();
        this.mProfileFbid = parcel.readString();
        this.mGraphApiWriteId = parcel.readString();
        this.mName = (Name) C18O.A07(parcel, Name.class);
        this.mPhoneticName = (Name) C18O.A07(parcel, Name.class);
        this.mSmallPictureUrl = parcel.readString();
        this.mBigPictureUrl = parcel.readString();
        this.mHugePictureUrl = parcel.readString();
        this.mSmallPictureSize = parcel.readInt();
        this.mBigPictureSize = parcel.readInt();
        this.mHugePictureSize = parcel.readInt();
        this.mCommunicationRank = parcel.readFloat();
        this.mWithTaggingRank = parcel.readFloat();
        this.mPhones = ImmutableList.copyOf((Collection) C18O.A0p(parcel, ContactPhone.class));
        this.mIsMessageBlockedByViewer = C51T.A0L(parcel);
        this.mCanMessage = C51T.A0L(parcel);
        this.mIsMobilePushable = (TriState) Enum.valueOf(TriState.class, parcel.readString());
        this.mIsMessengerUser = C51T.A0L(parcel);
        this.mMessengerInstallTimeInMS = parcel.readLong();
        this.mIsMemorialized = C51T.A0L(parcel);
        this.mIsBroadcastRecipientHoldout = C51T.A0L(parcel);
        this.mContactRelationshipStatus = (C8N0) EnumHelper.A00(parcel.readString(), C8N0.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        this.mFriendshipStatus = (EnumC121675o9) parcel.readSerializable();
        this.mMutualFriendsCount = parcel.readInt();
        this.mContactProfileType = (C26W) Enum.valueOf(C26W.class, parcel.readString());
        this.mNameEntries = ImmutableList.copyOf((Collection) NQ3.A05(parcel));
        this.mNameSearchTokens = ImmutableList.copyOf((Collection) C18O.A0p(parcel, String.class));
        this.mAddedTimeInMS = parcel.readLong();
        this.mBirthdayMonth = parcel.readInt();
        this.mBirthdayDay = parcel.readInt();
        this.mCityName = parcel.readString();
        this.mIsPartial = C51T.A0L(parcel);
        this.mLastFetchTime = parcel.readLong();
        this.mMontageThreadFBID = parcel.readLong();
        this.mPhatRank = parcel.readFloat();
        this.mUsername = parcel.readString();
        this.mMessengerInvitePriority = parcel.readFloat();
        this.mCanViewerSendMoney = C51T.A0L(parcel);
        String string = parcel.readString();
        if (string == null) {
            c8MzValueOf = C8Mz.NOT_FOLLOWING;
        } else {
            try {
                c8MzValueOf = C8Mz.valueOf(string);
            } catch (IllegalArgumentException unused) {
                c8MzValueOf = C8Mz.NOT_FOLLOWING;
            }
        }
        this.mViewerIGFollowStatus = c8MzValueOf;
        this.mIsAlohaProxyConfirmed = C51T.A0L(parcel);
        this.mAlohaProxyUserOwners = ImmutableList.copyOf((Collection) C18O.A0p(parcel, AlohaUser.class));
        this.mAlohaProxyUsersOwned = ImmutableList.copyOf((Collection) C18O.A0p(parcel, AlohaProxyUser.class));
        this.mIsMessageIgnoredByViewer = C51T.A0L(parcel);
        this.mAccountClaimStatus = (EnumC56758SUs) C51T.A06(parcel, EnumC56758SUs.class);
        this.mFavoriteColor = parcel.readString();
        this.mWorkUserInfo = (WorkUserInfo) C18O.A07(parcel, WorkUserInfo.class);
        this.mIsIgCreatorAccount = C51T.A0L(parcel);
        this.mIsIgBusinessAccount = C51T.A0L(parcel);
        this.mIsViewerManagingParent = C51T.A0L(parcel);
        this.mUnifiedStoriesConnectionType = (EnumC198399Yu) EnumHelper.A00(parcel.readString(), EnumC198399Yu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        this.mIsManagingParentApprovedUser = C51T.A0L(parcel);
        this.mAvatarId = parcel.readString();
        this.mIsAvatarPublicAndUsableByViewer = C51T.A0L(parcel);
        this.mAvatarPreviewUri = parcel.readString();
        this.mIsFavoriteMessengerContact = C51T.A0L(parcel);
        this.mNicknameForViewer = parcel.readString();
        this.mNeoUserStatusSetting = (NeoUserStatusSetting) C18O.A07(parcel, NeoUserStatusSetting.class);
        this.mIsPseudoBlockedByViewer = C51T.A0L(parcel);
        this.mReachabilityStatusType = (C8N1) EnumHelper.A00(parcel.readString(), C8N1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        this.mRestrictionType = C2LF.A00(C51T.A07(parcel));
        this.mMessageCapabilities = parcel.readInt();
        this.mMessageCapabilities2 = parcel.readLong();
        this.mIsGroupXacCallingEligible = C51T.A0L(parcel);
        this.mMentionsMessengerSharingScore = parcel.readFloat();
        this.mAvatarAnimationContactOnlineUrl = parcel.readString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.InterfaceC39491no
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public void Ci1() {
        Name name = this.mName;
        if (name == null) {
            Preconditions.checkNotNull(name);
            throw C0RU.createAndThrow();
        }
        if (this.mCanMessage) {
            Preconditions.checkNotNull(this.mProfileFbid, "if contact.canMessage, fbid cannot be null");
        }
        if (this.mProfileFbid == null) {
            Preconditions.checkArgument(C18O.A1W(this.mContactProfileType, C26W.A0H), "If contact has not fbid its profile type must be UNMATCHED");
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.mName);
        sbA0k.append(" (phonetic name: ");
        sbA0k.append(this.mPhoneticName);
        sbA0k.append(") <contactId:");
        sbA0k.append(this.mContactId);
        sbA0k.append("> <profileFbid:");
        sbA0k.append(this.mProfileFbid);
        sbA0k.append("> <commRank:");
        sbA0k.append(this.mCommunicationRank);
        sbA0k.append("> <canMessage:");
        sbA0k.append(this.mCanMessage);
        sbA0k.append("> <isMemorialized:");
        sbA0k.append(this.mIsMemorialized);
        sbA0k.append("><contactType:");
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
        NQ3.A0A(parcel, this.mNameEntries);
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
        parcel.writeInt(this.mIsAlohaProxyConfirmed ? 1 : 0);
        parcel.writeList(this.mAlohaProxyUserOwners);
        parcel.writeList(this.mAlohaProxyUsersOwned);
        parcel.writeInt(this.mIsMessageIgnoredByViewer ? 1 : 0);
        C51T.A0F(parcel, this.mAccountClaimStatus);
        parcel.writeString(this.mFavoriteColor);
        parcel.writeParcelable(this.mWorkUserInfo, i);
        parcel.writeInt(this.mIsIgCreatorAccount ? 1 : 0);
        parcel.writeInt(this.mIsIgBusinessAccount ? 1 : 0);
        parcel.writeInt(this.mIsViewerManagingParent ? 1 : 0);
        EnumC198399Yu enumC198399Yu = this.mUnifiedStoriesConnectionType;
        if (enumC198399Yu == null) {
            enumC198399Yu = EnumC198399Yu.UNKNOWN;
        }
        C18N.A1D(parcel, enumC198399Yu);
        parcel.writeInt(this.mIsManagingParentApprovedUser ? 1 : 0);
        parcel.writeString(this.mAvatarId);
        parcel.writeInt(this.mIsAvatarPublicAndUsableByViewer ? 1 : 0);
        parcel.writeString(this.mAvatarPreviewUri);
        parcel.writeInt(this.mIsFavoriteMessengerContact ? 1 : 0);
        parcel.writeString(this.mNicknameForViewer);
        parcel.writeParcelable(this.mNeoUserStatusSetting, i);
        parcel.writeInt(this.mIsPseudoBlockedByViewer ? 1 : 0);
        C18N.A1D(parcel, this.mReachabilityStatusType);
        C51T.A0G(parcel, this.mRestrictionType.dbValue);
        parcel.writeInt(this.mMessageCapabilities);
        parcel.writeLong(this.mMessageCapabilities2);
        parcel.writeInt(this.mIsGroupXacCallingEligible ? 1 : 0);
        parcel.writeFloat(this.mMentionsMessengerSharingScore);
        parcel.writeString(this.mAvatarAnimationContactOnlineUrl);
    }

    public Contact(C176728My c176728My) {
        this.mContactId = c176728My.A0a;
        this.mProfileFbid = c176728My.A0n;
        this.mGraphApiWriteId = c176728My.A0d;
        Name name = c176728My.A0P;
        this.mName = name == null ? new Name(c176728My.A0c, c176728My.A0f, c176728My.A0b) : name;
        this.mPhoneticName = c176728My.A0Q;
        this.mSmallPictureUrl = c176728My.A0o;
        this.mBigPictureUrl = c176728My.A0Z;
        this.mHugePictureUrl = c176728My.A0e;
        this.mSmallPictureSize = c176728My.A0B;
        this.mBigPictureSize = c176728My.A05;
        this.mHugePictureSize = c176728My.A06;
        this.mCommunicationRank = c176728My.A00;
        this.mWithTaggingRank = c176728My.A04;
        this.mPhones = c176728My.A0Y;
        this.mIsMessageBlockedByViewer = c176728My.A0r;
        this.mCanMessage = c176728My.A0p;
        this.mIsMobilePushable = c176728My.A0M;
        this.mIsMessengerUser = c176728My.A0t;
        this.mMessengerInstallTimeInMS = c176728My.A0G;
        this.mIsMemorialized = c176728My.A0q;
        this.mIsBroadcastRecipientHoldout = c176728My.A0y;
        this.mContactRelationshipStatus = c176728My.A0I;
        this.mFriendshipStatus = c176728My.A0J;
        this.mMutualFriendsCount = c176728My.A0A;
        C26W c26w = c176728My.A0O;
        this.mContactProfileType = c26w == null ? C26W.A0H : c26w;
        this.mNameEntries = c176728My.A0W;
        this.mNameSearchTokens = c176728My.A0X;
        this.mAddedTimeInMS = c176728My.A0C;
        this.mBirthdayDay = c176728My.A07;
        this.mBirthdayMonth = c176728My.A08;
        this.mCityName = c176728My.A0j;
        this.mIsPartial = c176728My.A14;
        this.mLastFetchTime = c176728My.A0D;
        this.mMontageThreadFBID = c176728My.A0F;
        this.mPhatRank = c176728My.A03;
        this.mUsername = c176728My.A0m;
        this.mMessengerInvitePriority = c176728My.A02;
        this.mCanViewerSendMoney = c176728My.A0v;
        this.mViewerIGFollowStatus = c176728My.A0N;
        this.mIsAlohaProxyConfirmed = c176728My.A0w;
        this.mAlohaProxyUserOwners = c176728My.A0U;
        this.mAlohaProxyUsersOwned = c176728My.A0V;
        this.mIsMessageIgnoredByViewer = c176728My.A0s;
        this.mAccountClaimStatus = c176728My.A0H;
        this.mFavoriteColor = c176728My.A0k;
        this.mWorkUserInfo = c176728My.A0S;
        this.mIsIgCreatorAccount = c176728My.A12;
        this.mIsIgBusinessAccount = c176728My.A11;
        this.mIsViewerManagingParent = c176728My.A15;
        this.mUnifiedStoriesConnectionType = c176728My.A0L;
        this.mIsManagingParentApprovedUser = c176728My.A13;
        this.mAvatarId = c176728My.A0h;
        this.mIsAvatarPublicAndUsableByViewer = c176728My.A0x;
        this.mAvatarPreviewUri = c176728My.A0i;
        this.mIsFavoriteMessengerContact = c176728My.A0z;
        this.mNicknameForViewer = c176728My.A0l;
        this.mNeoUserStatusSetting = c176728My.A0R;
        this.mIsPseudoBlockedByViewer = c176728My.A0u;
        this.mReachabilityStatusType = c176728My.A0K;
        this.mRestrictionType = c176728My.A0T;
        this.mMessageCapabilities = c176728My.A09;
        this.mMessageCapabilities2 = c176728My.A0E;
        this.mIsGroupXacCallingEligible = c176728My.A10;
        this.mMentionsMessengerSharingScore = c176728My.A01;
        this.mAvatarAnimationContactOnlineUrl = c176728My.A0g;
        Ci1();
    }

    public Contact() {
        this.mContactId = null;
        this.mProfileFbid = null;
        this.mGraphApiWriteId = null;
        this.mName = null;
        this.mPhoneticName = null;
        this.mSmallPictureUrl = null;
        this.mBigPictureUrl = null;
        this.mHugePictureUrl = null;
        this.mSmallPictureSize = -1;
        this.mBigPictureSize = -1;
        this.mHugePictureSize = -1;
        this.mCommunicationRank = 0.0f;
        this.mWithTaggingRank = 0.0f;
        this.mPhones = null;
        this.mIsMessageBlockedByViewer = false;
        this.mCanMessage = false;
        this.mIsMobilePushable = null;
        this.mIsMessengerUser = false;
        this.mMessengerInstallTimeInMS = 0L;
        this.mIsMemorialized = false;
        this.mIsBroadcastRecipientHoldout = false;
        this.mContactRelationshipStatus = C8N0.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        this.mFriendshipStatus = null;
        this.mMutualFriendsCount = 0;
        this.mContactProfileType = C26W.A0H;
        this.mNameEntries = null;
        this.mNameSearchTokens = null;
        this.mAddedTimeInMS = 0L;
        this.mBirthdayMonth = 0;
        this.mBirthdayDay = 0;
        this.mCityName = null;
        this.mIsPartial = false;
        this.mLastFetchTime = 0L;
        this.mMontageThreadFBID = 0L;
        this.mPhatRank = 0.0f;
        this.mUsername = null;
        this.mMessengerInvitePriority = 0.0f;
        this.mCanViewerSendMoney = false;
        this.mViewerIGFollowStatus = C8Mz.NOT_FOLLOWING;
        this.mIsAlohaProxyConfirmed = false;
        this.mAlohaProxyUserOwners = ImmutableList.m410of();
        this.mAlohaProxyUsersOwned = ImmutableList.m410of();
        this.mIsMessageIgnoredByViewer = false;
        this.mAccountClaimStatus = EnumC56758SUs.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        this.mFavoriteColor = null;
        this.mWorkUserInfo = null;
        this.mIsIgCreatorAccount = false;
        this.mIsIgBusinessAccount = false;
        this.mIsViewerManagingParent = false;
        this.mUnifiedStoriesConnectionType = EnumC198399Yu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        this.mIsManagingParentApprovedUser = false;
        this.mAvatarId = null;
        this.mIsAvatarPublicAndUsableByViewer = false;
        this.mAvatarPreviewUri = null;
        this.mIsFavoriteMessengerContact = false;
        this.mNicknameForViewer = null;
        this.mNeoUserStatusSetting = null;
        this.mIsPseudoBlockedByViewer = false;
        this.mReachabilityStatusType = C8N1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        this.mRestrictionType = C1CS.A05;
        this.mMessageCapabilities = 0;
        this.mMessageCapabilities2 = 0L;
        this.mIsGroupXacCallingEligible = false;
        this.mMentionsMessengerSharingScore = 0.0f;
        this.mAvatarAnimationContactOnlineUrl = null;
    }
}
