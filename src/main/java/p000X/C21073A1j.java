package p000X;

import com.facebook.contacts.graphql.Contact;
import com.facebook.contacts.graphql.ContactPhone;
import com.facebook.omnistore.Collection;
import com.facebook.user.model.AlohaProxyUser;
import com.facebook.user.model.AlohaUser;
import com.facebook.user.model.Name;
import com.facebook.user.model.NeoUserStatusSetting;
import com.facebook.user.model.NeoUserStatusTag;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;

/* renamed from: X.A1j */
/* loaded from: classes5.dex */
public final class C21073A1j {
    public C176568Mi A00;
    public C0M4 A01;

    public static int A00(C1EN c1en, int i) {
        c1en.A08(1);
        c1en.A0A(0, i);
        return c1en.A02();
    }

    public static int A01(C1EN c1en, String str) {
        if (str == null) {
            return 0;
        }
        return c1en.A04(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:185:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(Contact contact) {
        String strA00;
        int iA00;
        int i;
        int iA02;
        EnumC121675o9 enumC121675o9;
        int iA03;
        int iA022;
        int iA023;
        String string;
        int iA032;
        int iA024;
        byte b;
        byte b2;
        int iOrdinal;
        Preconditions.checkNotNull(contact.mProfileFbid, "Cannot save contact without an FBID");
        C1EN c1en = new C1EN(512);
        int iA01 = A01(c1en, contact.mContactId);
        int iA012 = A01(c1en, contact.mGraphApiWriteId);
        String str = contact.mProfileFbid;
        if (str == null) {
            iA023 = 0;
        } else {
            int iA04 = c1en.A04(str);
            C26W c26w = contact.mContactProfileType;
            C3DG c3dg = C3DG.$redex_init_class;
            int iOrdinal2 = c26w.ordinal();
            if (iOrdinal2 == 0) {
                strA00 = "User";
            } else if (iOrdinal2 == 2) {
                strA00 = "Page";
            } else if (iOrdinal2 == 5) {
                strA00 = C18M.A00(143);
            } else if (iOrdinal2 != 6) {
                iA00 = 0;
                i = contact.mBirthdayMonth;
                int i2 = contact.mBirthdayDay;
                if (i != 0 || i2 == 0) {
                    iA02 = 0;
                } else {
                    c1en.A08(2);
                    c1en.A0C(1, i, 0);
                    c1en.A0C(0, i2, 0);
                    iA02 = c1en.A02();
                }
                String str2 = contact.mCityName;
                int iA002 = str2 != null ? 0 : A00(c1en, c1en.A04(str2));
                float f = contact.mCommunicationRank;
                float f2 = contact.mWithTaggingRank;
                boolean z = contact.mCanMessage;
                boolean zAsBoolean = contact.mIsMobilePushable.asBoolean(false);
                boolean z2 = contact.mIsMessengerUser;
                long jA07 = AbstractC93734aB.A07(contact.mMessengerInstallTimeInMS);
                boolean z3 = contact.mIsMemorialized;
                enumC121675o9 = contact.mFriendshipStatus;
                if (enumC121675o9 == null) {
                    int iOrdinal3 = enumC121675o9.ordinal();
                    byte b3 = 1;
                    if (iOrdinal3 != 2) {
                        b3 = 2;
                        if (iOrdinal3 != 1) {
                            b3 = 3;
                            if (iOrdinal3 != 4) {
                                b3 = 4;
                                if (iOrdinal3 != 5) {
                                    b3 = 5;
                                    if (iOrdinal3 != 3) {
                                        b3 = 0;
                                    }
                                }
                            }
                        }
                    }
                    ImmutableList<String> immutableList = contact.mNameSearchTokens;
                    if (immutableList == null) {
                        iA03 = 0;
                    } else {
                        int size = immutableList.size();
                        int[] iArr = new int[size];
                        for (int i3 = 0; i3 < size; i3++) {
                            iArr[i3] = A01(c1en, C18N.A0w(immutableList, i3));
                        }
                        c1en.A0D(4, size, 4);
                        while (true) {
                            size--;
                            if (size < 0) {
                                break;
                            } else {
                                c1en.A06(iArr[size]);
                            }
                        }
                        iA03 = c1en.A03();
                    }
                    boolean z4 = contact.mIsPartial;
                    float f3 = contact.mPhatRank;
                    int iA013 = A01(c1en, contact.mUsername);
                    boolean z5 = contact.mIsBroadcastRecipientHoldout;
                    boolean z6 = contact.mIsAlohaProxyConfirmed;
                    ImmutableList<AlohaUser> immutableList2 = contact.mAlohaProxyUserOwners;
                    int size2 = immutableList2.size();
                    int[] iArr2 = new int[size2];
                    for (int i4 = 0; i4 < size2; i4++) {
                        AlohaUser alohaUser = immutableList2.get(i4);
                        int iA014 = A01(c1en, alohaUser.fbId);
                        int iA003 = A6M.A00(alohaUser.name, c1en);
                        c1en.A08(2);
                        c1en.A0A(1, iA003);
                        c1en.A0A(0, iA014);
                        iArr2[i4] = A00(c1en, c1en.A02());
                    }
                    c1en.A0D(4, size2, 4);
                    for (int i5 = size2 - 1; i5 >= 0; i5--) {
                        c1en.A06(iArr2[i5]);
                    }
                    int iA004 = A00(c1en, c1en.A03());
                    float f4 = contact.mMessengerInvitePriority;
                    boolean z7 = contact.mIsMessageBlockedByViewer;
                    long j = contact.mMontageThreadFBID;
                    int iA042 = (j == 0 || (string = Long.toString(j)) == null) ? 0 : c1en.A04(string);
                    boolean z8 = contact.mIsMessageIgnoredByViewer;
                    int iA015 = A01(c1en, contact.mFavoriteColor);
                    c1en.A08(1);
                    int iA025 = c1en.A02();
                    ImmutableList immutableListM410of = ImmutableList.m410of();
                    int size3 = immutableListM410of.size();
                    int[] iArr3 = new int[size3];
                    for (int i6 = 0; i6 < immutableListM410of.size(); i6++) {
                        iArr3[i6] = A01(c1en, C18N.A0w(immutableListM410of, i6));
                    }
                    c1en.A0D(4, size3, 4);
                    for (int i7 = size3 - 1; i7 >= 0; i7--) {
                        c1en.A06(iArr3[i7]);
                    }
                    int iA005 = A00(c1en, c1en.A03());
                    ImmutableList immutableListM410of2 = ImmutableList.m410of();
                    int size4 = immutableListM410of2.size();
                    int[] iArr4 = new int[size4];
                    for (int i8 = 0; i8 < immutableListM410of2.size(); i8++) {
                        iArr4[i8] = A01(c1en, C18N.A0w(immutableListM410of2, i8));
                    }
                    c1en.A0D(4, size4, 4);
                    for (int i9 = size4 - 1; i9 >= 0; i9--) {
                        c1en.A06(iArr4[i9]);
                    }
                    int iA006 = A00(c1en, c1en.A03());
                    boolean z9 = contact.mIsViewerManagingParent;
                    boolean z10 = contact.mIsManagingParentApprovedUser;
                    ImmutableList<AlohaProxyUser> immutableList3 = contact.mAlohaProxyUsersOwned;
                    int size5 = immutableList3.size();
                    int[] iArr5 = new int[size5];
                    for (int i10 = 0; i10 < size5; i10++) {
                        AlohaProxyUser alohaProxyUser = immutableList3.get(i10);
                        int iA016 = A01(c1en, alohaProxyUser.fbId);
                        int iA017 = A01(c1en, alohaProxyUser.alohaUserName);
                        int iA007 = A6M.A00(new Name(alohaProxyUser.alohaUserName), c1en);
                        c1en.A08(3);
                        c1en.A0A(2, iA007);
                        c1en.A0A(1, iA017);
                        c1en.A0A(0, iA016);
                        iArr5[i10] = c1en.A02();
                    }
                    c1en.A0D(4, size5, 4);
                    for (int i11 = size5 - 1; i11 >= 0; i11--) {
                        c1en.A06(iArr5[i11]);
                    }
                    int iA008 = A00(c1en, c1en.A03());
                    NeoUserStatusSetting neoUserStatusSetting = contact.mNeoUserStatusSetting;
                    int iA026 = 0;
                    if (neoUserStatusSetting == null) {
                        iA022 = 0;
                    } else {
                        NeoUserStatusTag neoUserStatusTag = neoUserStatusSetting.neoUserStatusTag;
                        if (neoUserStatusTag != null) {
                            int iA018 = A01(c1en, neoUserStatusTag.f3829id);
                            int iA019 = A01(c1en, neoUserStatusTag.emoji);
                            c1en.A08(2);
                            c1en.A0A(1, iA019);
                            c1en.A0A(0, iA018);
                            iA026 = c1en.A02();
                        }
                        int i12 = neoUserStatusSetting.expirationTime;
                        int i13 = neoUserStatusSetting.updateTime;
                        c1en.A08(3);
                        c1en.A0C(2, i13, 0);
                        c1en.A0C(1, i12, 0);
                        c1en.A0A(0, iA026);
                        iA022 = c1en.A02();
                    }
                    boolean zA1W = C18O.A1W(contact.mViewerIGFollowStatus, C8Mz.FOLLOWING);
                    int iA0110 = A01(c1en, contact.mNicknameForViewer);
                    boolean z11 = contact.mIsPseudoBlockedByViewer;
                    int i14 = contact.mMutualFriendsCount;
                    c1en.A08(1);
                    c1en.A0C(0, i14, 0);
                    int iA027 = c1en.A02();
                    int iA0111 = A01(c1en, contact.mUsername);
                    boolean z12 = contact.mIsIgCreatorAccount;
                    boolean z13 = contact.mIsIgBusinessAccount;
                    byte b4 = contact.mReachabilityStatusType.ordinal() != 24 ? (byte) 0 : (byte) 1;
                    int i15 = contact.mMessageCapabilities;
                    int iA0112 = A01(c1en, Long.toString(contact.mMessageCapabilities2));
                    boolean z14 = contact.mIsGroupXacCallingEligible;
                    float f5 = contact.mMentionsMessengerSharingScore;
                    c1en.A08(49);
                    c1en.A0G(jA07, 9);
                    c1en.A05(f5, 48);
                    c1en.A0A(46, iA0112);
                    c1en.A0C(45, i15, 0);
                    c1en.A0A(40, iA0111);
                    c1en.A0A(39, iA027);
                    c1en.A0A(37, iA0110);
                    c1en.A0A(35, iA022);
                    c1en.A0A(34, iA008);
                    c1en.A0A(31, iA006);
                    c1en.A0A(30, iA005);
                    c1en.A0A(29, iA025);
                    c1en.A0A(28, iA015);
                    c1en.A0A(24, iA042);
                    c1en.A05(f4, 22);
                    c1en.A0A(21, iA004);
                    c1en.A0A(17, iA013);
                    c1en.A05(f3, 16);
                    c1en.A0A(14, iA03);
                    c1en.A05(f2, 5);
                    c1en.A05(f, 4);
                    c1en.A0A(3, iA002);
                    c1en.A0A(2, iA02);
                    c1en.A0A(1, iA00);
                    c1en.A0A(0, iA04);
                    c1en.A0E(47, z14);
                    c1en.A09(44, b4);
                    c1en.A0E(42, z13);
                    c1en.A0E(41, z12);
                    c1en.A0E(38, z11);
                    c1en.A0E(36, zA1W);
                    c1en.A0E(33, z10);
                    c1en.A0E(32, z9);
                    c1en.A0E(27, z8);
                    c1en.A0E(23, z7);
                    c1en.A0E(20, z6);
                    c1en.A0E(18, z5);
                    c1en.A0E(15, z4);
                    c1en.A09(12, b3);
                    c1en.A0E(10, z3);
                    c1en.A0E(8, z2);
                    c1en.A0E(7, zAsBoolean);
                    c1en.A0E(6, z);
                    iA023 = c1en.A02();
                }
            } else {
                strA00 = C18M.A00(137);
            }
            iA00 = A00(c1en, c1en.A04(strA00));
            i = contact.mBirthdayMonth;
            int i22 = contact.mBirthdayDay;
            if (i != 0) {
                iA02 = 0;
                String str22 = contact.mCityName;
                if (str22 != null) {
                }
                float f6 = contact.mCommunicationRank;
                float f22 = contact.mWithTaggingRank;
                boolean z15 = contact.mCanMessage;
                boolean zAsBoolean2 = contact.mIsMobilePushable.asBoolean(false);
                boolean z22 = contact.mIsMessengerUser;
                long jA072 = AbstractC93734aB.A07(contact.mMessengerInstallTimeInMS);
                boolean z32 = contact.mIsMemorialized;
                enumC121675o9 = contact.mFriendshipStatus;
                if (enumC121675o9 == null) {
                }
            }
        }
        int iA009 = A6M.A00(contact.mName, c1en);
        int iA0010 = A6M.A00(contact.mPhoneticName, c1en);
        ImmutableList<ContactPhone> immutableList4 = contact.mPhones;
        int size6 = immutableList4.size();
        int[] iArr6 = new int[size6];
        for (int i16 = 0; i16 < size6; i16++) {
            ContactPhone contactPhone = immutableList4.get(i16);
            boolean z16 = contactPhone.mIsVerified;
            int iA0113 = A01(c1en, contactPhone.mId);
            int iA0114 = A01(c1en, contactPhone.mLabel);
            int iA0115 = A01(c1en, contactPhone.mDisplayNumber);
            int iA0116 = A01(c1en, contactPhone.mUniversalNumber);
            c1en.A08(2);
            c1en.A0A(1, iA0116);
            c1en.A0A(0, iA0115);
            int iA028 = c1en.A02();
            c1en.A08(4);
            c1en.A0A(3, iA028);
            c1en.A0A(1, iA0114);
            c1en.A0A(0, iA0113);
            int iA029 = c1en.A02();
            c1en.A08(2);
            c1en.A0A(1, iA029);
            c1en.A0E(0, z16);
            iArr6[i16] = c1en.A02();
        }
        c1en.A0D(4, size6, 4);
        for (int i17 = size6 - 1; i17 >= 0; i17--) {
            c1en.A06(iArr6[i17]);
        }
        int iA033 = c1en.A03();
        ImmutableList<C9EE> immutableList5 = contact.mNameEntries;
        if (immutableList5 == null) {
            iA032 = 0;
        } else {
            int size7 = immutableList5.size();
            int[] iArr7 = new int[size7];
            for (int i18 = 0; i18 < size7; i18++) {
                HT4 ht4A0J = C18N.A0J(AbstractC165607oQ.A0G(immutableList5, i18), C58462jc.class, -193853315, -1067737532);
                if (ht4A0J == null) {
                    iA024 = 0;
                } else {
                    HT4 ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, 111972721, -1025386077);
                    int iA0011 = ht4A0J2 == null ? 0 : A00(c1en, A01(c1en, ht4A0J2.A0k()));
                    c1en.A08(4);
                    c1en.A0A(2, iA0011);
                    iA024 = c1en.A02();
                }
                c1en.A08(2);
                c1en.A0A(1, iA024);
                iArr7[i18] = c1en.A02();
            }
            c1en.A0D(4, size7, 4);
            for (int i19 = size7 - 1; i19 >= 0; i19--) {
                c1en.A06(iArr7[i19]);
            }
            iA032 = c1en.A03();
        }
        long jA073 = AbstractC93734aB.A07(contact.mAddedTimeInMS);
        int iA0117 = A6M.A01(c1en, contact.mSmallPictureUrl, contact.mSmallPictureSize);
        int iA0118 = A6M.A01(c1en, contact.mBigPictureUrl, contact.mBigPictureSize);
        int iA0119 = A6M.A01(c1en, contact.mHugePictureUrl, contact.mHugePictureSize);
        boolean z17 = contact.mCanViewerSendMoney;
        boolean z18 = contact.mIsMemorialized;
        EnumC198399Yu enumC198399Yu = contact.mUnifiedStoriesConnectionType;
        if (enumC198399Yu != null) {
            C3DG c3dg2 = C3DG.$redex_init_class;
            int iOrdinal4 = enumC198399Yu.ordinal();
            b = 2;
            if (iOrdinal4 != 2) {
                if (iOrdinal4 != 3) {
                    b = 3;
                    if (iOrdinal4 != 1) {
                        b = 0;
                    }
                } else {
                    b = 1;
                }
            }
        }
        boolean z19 = contact.mIsFavoriteMessengerContact;
        C8Mz c8Mz = contact.mViewerIGFollowStatus;
        C3DG c3dg3 = C3DG.$redex_init_class;
        byte b5 = c8Mz.ordinal() != 1 ? (byte) 2 : (byte) 1;
        int iOrdinal5 = contact.mContactRelationshipStatus.ordinal();
        byte b6 = 1;
        if (iOrdinal5 != 1) {
            b2 = 2;
            if (iOrdinal5 == 3) {
            }
            iOrdinal = contact.mRestrictionType.ordinal();
            byte b7 = 1;
            if (iOrdinal != 1) {
                b7 = 2;
                if (iOrdinal != 2) {
                    b7 = 3;
                    if (iOrdinal != 3) {
                        b7 = 0;
                    }
                }
            }
            boolean z20 = contact.mIsGroupXacCallingEligible;
            float f7 = contact.mMentionsMessengerSharingScore;
            c1en.A08(23);
            c1en.A0G(jA073, 8);
            c1en.A05(f7, 22);
            c1en.A0A(11, iA0119);
            c1en.A0A(10, iA0118);
            c1en.A0A(9, iA0117);
            c1en.A0A(7, iA032);
            c1en.A0A(5, iA033);
            c1en.A0A(4, iA0010);
            c1en.A0A(3, iA009);
            c1en.A0A(2, iA023);
            c1en.A0A(1, iA012);
            c1en.A0A(0, iA01);
            c1en.A0E(21, z20);
            c1en.A09(20, b7);
            c1en.A09(19, b2);
            c1en.A09(18, b5);
            c1en.A0E(17, z19);
            c1en.A09(16, b);
            c1en.A0E(13, z18);
            c1en.A0E(12, z17);
            c1en.A07(c1en.A02());
            ByteBuffer byteBuffer = c1en.A06;
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            Collection collectionA00 = ((C59722nQ) this.A01.get()).A00("save_contact");
            String str3 = contact.mProfileFbid;
            collectionA00.saveObject(str3, str3, bArr);
        }
        b6 = 0;
        b2 = b6;
        iOrdinal = contact.mRestrictionType.ordinal();
        byte b72 = 1;
        if (iOrdinal != 1) {
        }
        boolean z202 = contact.mIsGroupXacCallingEligible;
        float f72 = contact.mMentionsMessengerSharingScore;
        c1en.A08(23);
        c1en.A0G(jA073, 8);
        c1en.A05(f72, 22);
        c1en.A0A(11, iA0119);
        c1en.A0A(10, iA0118);
        c1en.A0A(9, iA0117);
        c1en.A0A(7, iA032);
        c1en.A0A(5, iA033);
        c1en.A0A(4, iA0010);
        c1en.A0A(3, iA009);
        c1en.A0A(2, iA023);
        c1en.A0A(1, iA012);
        c1en.A0A(0, iA01);
        c1en.A0E(21, z202);
        c1en.A09(20, b72);
        c1en.A09(19, b2);
        c1en.A09(18, b5);
        c1en.A0E(17, z19);
        c1en.A09(16, b);
        c1en.A0E(13, z18);
        c1en.A0E(12, z17);
        c1en.A07(c1en.A02());
        ByteBuffer byteBuffer2 = c1en.A06;
        byte[] bArr2 = new byte[byteBuffer2.remaining()];
        byteBuffer2.get(bArr2);
        Collection collectionA002 = ((C59722nQ) this.A01.get()).A00("save_contact");
        String str32 = contact.mProfileFbid;
        collectionA002.saveObject(str32, str32, bArr2);
    }
}
