package com.facebook.contacts.graphql;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.user.model.AlohaProxyUser;
import com.facebook.user.model.AlohaUser;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC165597oP;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18Q;
import p000X.C9EE;
import p000X.ECJ;

/* loaded from: classes11.dex */
public class ContactDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public ContactDeserializer() {
        this.A00 = Contact.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:232:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (ContactDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -2116228008:
                        if (str.equals("montageThreadFBID")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mMontageThreadFBID");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1928740726:
                        if (str.equals("contactRelationshipStatus")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mContactRelationshipStatus");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1900339207:
                        if (str.equals("unifiedStoriesConnectionType")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mUnifiedStoriesConnectionType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1861867136:
                        if (str.equals("mentionsMessengerSharingScore")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mMentionsMessengerSharingScore");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1725817197:
                        if (str.equals("isFavoriteMessengerContact")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mIsFavoriteMessengerContact");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1675940105:
                        if (str.equals("phatRank")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mPhatRank");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1426114776:
                        if (str.equals("isViewerManagingParent")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mIsViewerManagingParent");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1421682026:
                        if (str.equals("cityName")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mCityName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1418870907:
                        if (str.equals("nameEntries")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(Contact.class.getDeclaredField("mNameEntries"), C9EE.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1372712713:
                        if (str.equals("isPartial")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mIsPartial");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1301799420:
                        if (str.equals("isAlohaProxyConfirmed")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mIsAlohaProxyConfirmed");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1271352164:
                        if (str.equals("hugePictureUrl")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mHugePictureUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -993261898:
                        if (str.equals("isMemorialized")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mIsMemorialized");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -989040443:
                        if (str.equals("phones")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(Contact.class.getDeclaredField("mPhones"), ContactPhone.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -903080153:
                        if (str.equals("favoriteColor")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mFavoriteColor");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -869571842:
                        if (str.equals("isMessageIgnoredByViewer")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mIsMessageIgnoredByViewer");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -757279116:
                        if (str.equals("hugePictureSize")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mHugePictureSize");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -749294041:
                        if (str.equals(AbstractC165597oP.A00(424))) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mAvatarAnimationContactOnlineUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -721112972:
                        if (str.equals("isMessengerUser")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mIsMessengerUser");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -671125174:
                        if (str.equals("workUserInfo")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mWorkUserInfo");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -647880379:
                        if (str.equals("isIgBusinessAccount")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mIsIgBusinessAccount");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -548705924:
                        if (str.equals("alohaProxyUserOwners")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(Contact.class.getDeclaredField("mAlohaProxyUserOwners"), AlohaUser.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -491708992:
                        if (str.equals("messengerInvitePriority")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mMessengerInvitePriority");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -449204713:
                        if (str.equals("canMessage")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mCanMessage");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -420336979:
                        if (str.equals(C18M.A00(1436))) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mIsPseudoBlockedByViewer");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -411130533:
                        if (str.equals("contactId")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mContactId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -294254117:
                        if (str.equals("withTaggingRank")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mWithTaggingRank");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -265713450:
                        if (str.equals("username")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mUsername");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -66701599:
                        if (str.equals("accountClaimStatus")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mAccountClaimStatus");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -29772510:
                        if (str.equals("communicationRank")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mCommunicationRank");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3373707:
                        if (str.equals("name")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 23107126:
                        if (str.equals("canViewerSendMoney")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mCanViewerSendMoney");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 40900474:
                        if (str.equals("contactType")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mContactProfileType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 177265696:
                        if (str.equals("profileFbid")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mProfileFbid");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 295369720:
                        if (str.equals("smallPictureUrl")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mSmallPictureUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 445279022:
                        if (str.equals("alohaProxyUsersOwned")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(Contact.class.getDeclaredField("mAlohaProxyUsersOwned"), AlohaProxyUser.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 500508653:
                        if (str.equals("addedTime")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mAddedTimeInMS");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 538267942:
                        if (str.equals(C18M.A00(2077))) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mRestrictionType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 566459032:
                        if (str.equals("smallPictureSize")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mSmallPictureSize");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 588174851:
                        if (str.equals("birthdayMonth")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mBirthdayMonth");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 684663563:
                        if (str.equals("phoneticName")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mPhoneticName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 748713645:
                        if (str.equals("isBroadcastRecipientHoldout")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mIsBroadcastRecipientHoldout");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 855833077:
                        if (str.equals("messengerInstallTime")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mMessengerInstallTimeInMS");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 944273875:
                        if (str.equals("viewerIGFollowStatus")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mViewerIGFollowStatus");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 944633533:
                        if (str.equals(AbstractC165597oP.A00(425))) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mAvatarPreviewUri");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 956835278:
                        if (str.equals("graphApiWriteId")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mGraphApiWriteId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 969677486:
                        if (str.equals("mutualFriendsCount")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mMutualFriendsCount");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1013965312:
                        if (str.equals("isMobilePushable")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mIsMobilePushable");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1055671149:
                        if (str.equals(AbstractC165597oP.A00(648))) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mNicknameForViewer");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1077174587:
                        if (str.equals(AbstractC165597oP.A00(646))) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mNeoUserStatusSetting");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1081003544:
                        if (str.equals("isMessageBlockedByViewer")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mIsMessageBlockedByViewer");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1134061112:
                        if (str.equals("isManagingParentApprovedUser")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mIsManagingParentApprovedUser");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1174413590:
                        if (str.equals(AbstractC165597oP.A00(571))) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mIsGroupXacCallingEligible");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1263204017:
                        if (str.equals("lastFetchTime")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mLastFetchTime");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1326447116:
                        if (str.equals(AbstractC165597oP.A00(570))) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mIsAvatarPublicAndUsableByViewer");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1347637133:
                        if (str.equals("nameSearchTokens")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(Contact.class.getDeclaredField("mNameSearchTokens"), String.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1715132012:
                        if (str.equals("friendshipStatus")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mFriendshipStatus");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1730187613:
                        if (str.equals(AbstractC165597oP.A00(608))) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mMessageCapabilities");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1787287636:
                        if (str.equals("avatarId")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mAvatarId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1907103615:
                        if (str.equals("reachability_status_type")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mReachabilityStatusType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2003608169:
                        if (str.equals("isIgCreatorAccount")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mIsIgCreatorAccount");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2006057137:
                        if (str.equals("bigPictureUrl")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mBigPictureUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2011773919:
                        if (str.equals("birthdayDay")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mBirthdayDay");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2058161407:
                        if (str.equals("bigPictureSize")) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mBigPictureSize");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2096208501:
                        if (str.equals(AbstractC165597oP.A00(609))) {
                            fbJsonFieldA0B = C18Q.A0A(Contact.class, "mMessageCapabilities2");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
