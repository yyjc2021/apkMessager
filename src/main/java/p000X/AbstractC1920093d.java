package p000X;

import com.facebook.contacts.graphql.Contact;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.base.Preconditions;

/* renamed from: X.93d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC1920093d {
    public static C2LD A00(C8N1 c8n1) {
        if (c8n1 != null) {
            int iOrdinal = c8n1.ordinal();
            if (iOrdinal == 5) {
                return C2LD.A05;
            }
            if (iOrdinal == 24) {
                return C2LD.A0K;
            }
            if (iOrdinal == 9) {
                return C2LD.A09;
            }
        }
        return C2LD.A0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static User A01(Contact contact) {
        Integer num;
        EnumC27841Bf enumC27841Bf;
        String str = contact.mContactProfileType.graphQlParamValue;
        C1CP c1cp = new C1CP();
        c1cp.A0S = contact.mName;
        c1cp.A1O = contact.mUsername;
        c1cp.A0H = contact.mLastFetchTime;
        c1cp.A2A = contact.mIsMessageBlockedByViewer;
        String str2 = contact.mSmallPictureUrl;
        c1cp.A1U = str2;
        c1cp.A0h = (str2 == null || contact.mBigPictureUrl == null || contact.mHugePictureUrl == null) ? null : new PicSquare(new PicSquareUrlWithSize(contact.mSmallPictureSize, str2), new PicSquareUrlWithSize(contact.mBigPictureSize, contact.mBigPictureUrl), new PicSquareUrlWithSize(contact.mHugePictureSize, contact.mHugePictureUrl));
        c1cp.A01 = contact.mCommunicationRank;
        EnumC121675o9 enumC121675o9 = contact.mFriendshipStatus;
        c1cp.A1z = C18O.A1W(enumC121675o9, EnumC121675o9.ARE_FRIENDS);
        c1cp.A0X = ELC.A00(enumC121675o9);
        c1cp.A0A = contact.mMutualFriendsCount;
        c1cp.A0N = contact.mIsMobilePushable;
        c1cp.A1d = contact.mIsMessengerUser;
        c1cp.A0J = contact.mMessengerInstallTimeInMS;
        c1cp.A0C = contact.mAddedTimeInMS;
        int i = contact.mBirthdayMonth;
        int i2 = contact.mBirthdayDay;
        c1cp.A05 = i;
        c1cp.A04 = i2;
        c1cp.A0K = contact.mMontageThreadFBID;
        c1cp.A03(A02(contact.mContactRelationshipStatus));
        C8Mz c8Mz = contact.mViewerIGFollowStatus;
        Integer num2 = (c8Mz == null || c8Mz.ordinal() != 1) ? C0RG.A0C : C0RG.A01;
        Preconditions.checkNotNull(num2);
        c1cp.A0t = num2;
        EnumC198399Yu enumC198399Yu = contact.mUnifiedStoriesConnectionType;
        if (enumC198399Yu == null) {
            num = C0RG.A00;
        } else {
            int iOrdinal = enumC198399Yu.ordinal();
            if (iOrdinal == 3) {
                num = C0RG.A01;
            } else if (iOrdinal == 2) {
                num = C0RG.A0C;
            } else if (iOrdinal == 1) {
                num = C0RG.A0N;
            }
        }
        c1cp.A0s = num;
        c1cp.A29 = contact.mIsMemorialized;
        c1cp.A1W = str;
        c1cp.A1n = contact.mIsAlohaProxyConfirmed;
        c1cp.A0l = contact.mAlohaProxyUserOwners;
        c1cp.A0m = contact.mAlohaProxyUsersOwned;
        c1cp.A2B = contact.mIsMessageIgnoredByViewer;
        c1cp.A1A = contact.mFavoriteColor;
        c1cp.A2N = contact.mIsViewerManagingParent;
        c1cp.A0g = contact.mWorkUserInfo;
        c1cp.A25 = contact.mIsIgCreatorAccount;
        c1cp.A24 = contact.mIsIgBusinessAccount;
        c1cp.A28 = contact.mIsManagingParentApprovedUser;
        c1cp.A11 = contact.mAvatarId;
        c1cp.A1o = contact.mIsAvatarPublicAndUsableByViewer;
        c1cp.A12 = contact.mAvatarPreviewUri;
        c1cp.A1x = contact.mIsFavoriteMessengerContact;
        c1cp.A00(AbstractC65172xI.A00(str));
        c1cp.A0U = contact.mNeoUserStatusSetting;
        c1cp.A1H = contact.mNicknameForViewer;
        c1cp.A26 = false;
        c1cp.A0Z = A00(contact.mReachabilityStatusType);
        c1cp.A0j = contact.mRestrictionType;
        String str3 = contact.mProfileFbid;
        if (str3 != null) {
            enumC27841Bf = EnumC27841Bf.FACEBOOK;
        } else {
            enumC27841Bf = EnumC27841Bf.FACEBOOK_CONTACT;
            str3 = contact.mContactId;
        }
        c1cp.A01(enumC27841Bf, str3);
        return new User(c1cp);
    }

    public static Integer A02(C8N0 c8n0) {
        if (c8n0 != null) {
            int iOrdinal = c8n0.ordinal();
            if (iOrdinal == 1) {
                return C0RG.A01;
            }
            if (iOrdinal == 3) {
                return C0RG.A0C;
            }
            if (iOrdinal == 2) {
                return C0RG.A0N;
            }
        }
        return C0RG.A00;
    }
}
