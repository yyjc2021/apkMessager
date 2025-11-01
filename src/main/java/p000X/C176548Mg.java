package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.contacts.graphql.Contact;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.facebook.user.model.Name;
import com.facebook.user.model.WorkUserInfo;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.text.BreakIterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Mg */
/* loaded from: classes5.dex */
public final class C176548Mg {
    public final C103974tc A01;
    public final C103844tP A04;
    public final InterfaceC12750aj A09;
    public final FbUserSession A0A;
    public final PhoneNumberUtil A07 = (PhoneNumberUtil) C272118f.A01(131168);
    public final C0M4 A05 = new C271818c(16463);
    public final C0M4 A06 = new C271818c(16770);
    public final C176558Mh A00 = (C176558Mh) C272118f.A01(66340);
    public final C176568Mi A02 = (C176568Mi) AbstractC272018e.A05(66341);
    public final InterfaceC12750aj A08 = new C187288rW(0);
    public final C472926b A03 = (C472926b) AbstractC272018e.A05(16740);

    public C176548Mg(FbUserSession fbUserSession) {
        this.A0A = fbUserSession;
        this.A01 = (C103974tc) C1C7.A04(fbUserSession, 49192);
        this.A04 = (C103844tP) C1C7.A04(fbUserSession, 49401);
        this.A09 = new C8sZ(fbUserSession, this, 0);
    }

    public static void A00(SQLiteStatement sQLiteStatement, String str, int i) {
        if (str == null) {
            sQLiteStatement.bindNull(i);
        } else {
            sQLiteStatement.bindString(i, str);
        }
    }

    public static void A01(C176548Mg c176548Mg, ImmutableList immutableList, ImmutableList immutableList2) {
        if (immutableList.isEmpty()) {
            return;
        }
        C02M.A07("reindexContactsNames (%d contacts)", Integer.valueOf(immutableList.size()), -1640772651);
        try {
            SQLiteDatabase sQLiteDatabase = c176548Mg.A01.get();
            AbstractC058503g.A01(sQLiteDatabase, -1823060869);
            try {
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG it = immutableList2.iterator();
                C4GG it2 = immutableList.iterator();
                while (it2.hasNext()) {
                    Contact contact = (Contact) it2.next();
                    long jLongValue = ((Long) it.next()).longValue();
                    AAL aal = new AAL();
                    aal.A00 = jLongValue;
                    aal.A01 = ImmutableList.builder();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C176568Mi.A01(contact, aal, c176548Mg.A02);
                    C176568Mi.A00(contact, aal);
                    builder.addAll(aal.A01.build());
                }
                ((C27951Br) c176548Mg.A05.get()).A00();
                C4GG it3 = builder.build().iterator();
                while (it3.hasNext()) {
                    ContentValues contentValues = (ContentValues) it3.next();
                    AbstractC058503g.A00(1967849863);
                    sQLiteDatabase.insertOrThrow("contacts_indexed_data", null, contentValues);
                    AbstractC058503g.A00(1273389563);
                }
                sQLiteDatabase.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabase, 1153850632);
                C02M.A00(-769179696);
            } catch (Throwable th) {
                AbstractC058503g.A03(sQLiteDatabase, -619720457);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(-26678198);
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(EnumC94414bQ enumC94414bQ, ImmutableCollection immutableCollection) {
        boolean z;
        String strA06;
        String strA0T;
        if (immutableCollection.isEmpty()) {
            return;
        }
        C02M.A05("insertContactsIntoDatabase", 1495130434);
        try {
            ((C27951Br) this.A05.get()).A00();
            C103974tc c103974tc = this.A01;
            SQLiteDatabase sQLiteDatabase = c103974tc.get();
            AbstractC058503g.A01(sQLiteDatabase, -1610607697);
            try {
                C4GG it = immutableCollection.iterator();
                while (it.hasNext()) {
                    Contact contact = (Contact) it.next();
                    C02M.A05("insertContactIntoDatabase", -2010294653);
                    try {
                        Preconditions.checkNotNull(contact);
                        if (!contact.mCanMessage) {
                            z = contact.mContactProfileType == C26W.A0C;
                        }
                        SQLiteDatabase sQLiteDatabase2 = c103974tc.get();
                        AbstractC058503g.A01(sQLiteDatabase2, 82358996);
                        try {
                            EnumC94414bQ enumC94414bQ2 = EnumC94414bQ.A06;
                            SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase2.compileStatement(AbstractC10760Rg.A0k("INSERT OR REPLACE INTO contacts (internal_id, contact_id, fbid, first_name, last_name, display_name, small_picture_url, big_picture_url, huge_picture_url, small_picture_size, big_picture_size, huge_picture_size, communication_rank, is_mobile_pushable, is_messenger_user, messenger_install_time_ms, added_time_ms, phonebook_section_key, is_on_viewer_contact_list, type, link_type, is_indexed, data, bday_month, bday_day, is_partial, is_memorialized, is_broadcast_recipient_holdout, messenger_invite_priority, viewer_connection_status, add_source, is_aloha_proxy_confirmed, aloha_proxy_user_owners, is_message_ignored_by_viewer, favorite_color, is_viewer_managing_parent, work_info, is_managing_parent_approved_user, viewer_ig_follow_status, nickname_for_viewer, contact_relationship_status, restriction_type, mentions_messenger_sharing_score, avatar_id, is_avatar_public_and_usable_by_viewer, avatar_preview_uri, last_fetch_time_ms) VALUES ((select internal_id from contacts where contact_id = ?), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,", enumC94414bQ == enumC94414bQ2 ? "?" : "(select last_fetch_time_ms from contacts where contact_id = ?)", ")"));
                            try {
                                sQLiteStatementCompileStatement.bindString(1, contact.mContactId);
                                sQLiteStatementCompileStatement.bindString(2, contact.mContactId);
                                A00(sQLiteStatementCompileStatement, contact.mProfileFbid, 3);
                                A00(sQLiteStatementCompileStatement, contact.mName.firstName, 4);
                                A00(sQLiteStatementCompileStatement, contact.mName.lastName, 5);
                                A00(sQLiteStatementCompileStatement, contact.mName.displayName, 6);
                                A00(sQLiteStatementCompileStatement, contact.mSmallPictureUrl, 7);
                                A00(sQLiteStatementCompileStatement, contact.mBigPictureUrl, 8);
                                A00(sQLiteStatementCompileStatement, contact.mHugePictureUrl, 9);
                                sQLiteStatementCompileStatement.bindLong(10, contact.mSmallPictureSize);
                                sQLiteStatementCompileStatement.bindLong(11, contact.mBigPictureSize);
                                sQLiteStatementCompileStatement.bindLong(12, contact.mHugePictureSize);
                                sQLiteStatementCompileStatement.bindDouble(13, contact.mCommunicationRank);
                                sQLiteStatementCompileStatement.bindLong(14, contact.mIsMobilePushable.getDbValue());
                                sQLiteStatementCompileStatement.bindString(15, String.valueOf(contact.mIsMessengerUser));
                                sQLiteStatementCompileStatement.bindLong(16, contact.mMessengerInstallTimeInMS);
                                sQLiteStatementCompileStatement.bindLong(17, contact.mAddedTimeInMS);
                                Name name = contact.mName;
                                Name name2 = contact.mPhoneticName;
                                String str = null;
                                String strA00 = null;
                                String str2 = null;
                                String strA002 = name.A00();
                                String str3 = name.firstName;
                                String str4 = name.lastName;
                                if (name2 != null) {
                                    strA00 = name2.A00();
                                    str = name2.firstName;
                                    str2 = name2.lastName;
                                }
                                C50242Je c50242Je = (C50242Je) this.A06.get();
                                C1BN.A0B();
                                C50292Jj c50292Jj = new C50292Jj();
                                c50292Jj.A03 = str3;
                                c50292Jj.A01 = str4;
                                c50292Jj.A00 = 0;
                                c50292Jj.A06 = str;
                                c50292Jj.A05 = str2;
                                c50292Jj.A09 = null;
                                c50292Jj.A02 = strA002;
                                boolean zStringIsNullOrEmpty = Platform.stringIsNullOrEmpty(strA00);
                                C0M4 c0m4 = c50242Je.A01;
                                if (zStringIsNullOrEmpty) {
                                    c50292Jj.A00 = ((C50302Jk) c0m4.get()).A04(((C50302Jk) c0m4.get()).A05(strA002));
                                    strA06 = ((C50302Jk) c0m4.get()).A06(c50292Jj);
                                    int i = c50292Jj.A00;
                                    if (i == 3 || i == 2) {
                                        strA06 = c50242Je.A04.A01(strA06, i);
                                    }
                                } else {
                                    c0m4.get();
                                    C50302Jk.A02(strA00);
                                    strA06 = ((C50302Jk) c0m4.get()).A07(c50292Jj);
                                }
                                if (strA06 != null) {
                                    BreakIterator breakIterator = (BreakIterator) c50242Je.A00.get();
                                    AnonymousClass066.A00(breakIterator);
                                    breakIterator.setText(strA06);
                                    int iFirst = breakIterator.first();
                                    int next = breakIterator.next();
                                    if (next != -1) {
                                        strA06 = strA06.substring(iFirst, next);
                                    }
                                }
                                A00(sQLiteStatementCompileStatement, strA06 != null ? c50242Je.A03.A00(strA06) : null, 18);
                                sQLiteStatementCompileStatement.bindString(19, String.valueOf(false));
                                sQLiteStatementCompileStatement.bindLong(20, contact.mContactProfileType.dbValue);
                                int iOrdinal = EnumC32504FMx.A00(contact, (String) this.A09.get()).ordinal();
                                int i2 = 1;
                                if (iOrdinal != 0) {
                                    int i3 = 2;
                                    if (iOrdinal == 1) {
                                        i2 = i3;
                                    } else {
                                        if (iOrdinal != 2) {
                                            i2 = 4;
                                            if (iOrdinal == 4) {
                                                i3 = 5;
                                            }
                                        } else {
                                            i3 = 3;
                                        }
                                        i2 = i3;
                                    }
                                }
                                sQLiteStatementCompileStatement.bindLong(21, i2);
                                sQLiteStatementCompileStatement.bindLong(22, z ? 1L : 0L);
                                C176558Mh c176558Mh = this.A00;
                                C02M.A05("serializeContact", -31776161);
                                try {
                                    String strA0T2 = c176558Mh.A00.A0T(contact);
                                    C02M.A00(1992044511);
                                    A00(sQLiteStatementCompileStatement, strA0T2, 23);
                                    sQLiteStatementCompileStatement.bindLong(24, contact.mBirthdayMonth);
                                    sQLiteStatementCompileStatement.bindLong(25, contact.mBirthdayDay);
                                    sQLiteStatementCompileStatement.bindLong(26, AbstractC93754aD.A07(contact.mIsPartial ? 1 : 0));
                                    sQLiteStatementCompileStatement.bindLong(27, AbstractC93754aD.A07(contact.mIsMemorialized ? 1 : 0));
                                    sQLiteStatementCompileStatement.bindDouble(28, contact.mMessengerInvitePriority);
                                    sQLiteStatementCompileStatement.bindString(29, "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
                                    sQLiteStatementCompileStatement.bindLong(30, AbstractC93754aD.A07(contact.mIsBroadcastRecipientHoldout ? 1 : 0));
                                    sQLiteStatementCompileStatement.bindString(31, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
                                    sQLiteStatementCompileStatement.bindLong(32, AbstractC93754aD.A07(contact.mIsAlohaProxyConfirmed ? 1 : 0));
                                    try {
                                        sQLiteStatementCompileStatement.bindString(33, C37991kY.A00().A0T(contact.mAlohaProxyUserOwners));
                                        sQLiteStatementCompileStatement.bindLong(34, AbstractC93754aD.A07(contact.mIsMessageIgnoredByViewer ? 1 : 0));
                                        A00(sQLiteStatementCompileStatement, contact.mFavoriteColor, 35);
                                        sQLiteStatementCompileStatement.bindLong(36, AbstractC93754aD.A07(contact.mIsViewerManagingParent ? 1 : 0));
                                        WorkUserInfo workUserInfo = contact.mWorkUserInfo;
                                        if (workUserInfo == null) {
                                            strA0T = null;
                                        } else {
                                            try {
                                                strA0T = C37991kY.A00().A0T(workUserInfo);
                                            } catch (IOException e) {
                                                throw new RuntimeException(C18M.A00(310), e);
                                            }
                                        }
                                        A00(sQLiteStatementCompileStatement, strA0T, 37);
                                        sQLiteStatementCompileStatement.bindLong(38, AbstractC93754aD.A07(contact.mIsManagingParentApprovedUser ? 1 : 0));
                                        sQLiteStatementCompileStatement.bindString(39, contact.mViewerIGFollowStatus.name());
                                        A00(sQLiteStatementCompileStatement, contact.mNicknameForViewer, 40);
                                        sQLiteStatementCompileStatement.bindString(41, contact.mContactRelationshipStatus.name());
                                        if (contact.mRestrictionType.dbValue == null) {
                                            sQLiteStatementCompileStatement.bindNull(42);
                                        } else {
                                            sQLiteStatementCompileStatement.bindLong(42, r0.intValue());
                                        }
                                        sQLiteStatementCompileStatement.bindDouble(43, contact.mMentionsMessengerSharingScore);
                                        A00(sQLiteStatementCompileStatement, contact.mAvatarId, 44);
                                        sQLiteStatementCompileStatement.bindLong(45, contact.mIsAvatarPublicAndUsableByViewer ? 1L : 0L);
                                        A00(sQLiteStatementCompileStatement, contact.mAvatarPreviewUri, 46);
                                        if (enumC94414bQ == enumC94414bQ2) {
                                            sQLiteStatementCompileStatement.bindLong(47, contact.mLastFetchTime);
                                        } else {
                                            sQLiteStatementCompileStatement.bindString(47, contact.mContactId);
                                        }
                                        AbstractC058503g.A00(1107272551);
                                        long jExecuteInsert = sQLiteStatementCompileStatement.executeInsert();
                                        AbstractC058503g.A00(2099130931);
                                        if (z) {
                                            AAL aal = new AAL();
                                            aal.A00 = jExecuteInsert;
                                            aal.A01 = ImmutableList.builder();
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A02.A03(contact, aal);
                                            AbstractC058503g.A01(sQLiteDatabase2, -703999620);
                                            try {
                                                sQLiteDatabase2.delete("contacts_indexed_data", "contact_internal_id = ?", new String[]{String.valueOf(jExecuteInsert)});
                                                C4GG it2 = aal.A01.build().iterator();
                                                while (it2.hasNext()) {
                                                    ContentValues contentValues = (ContentValues) it2.next();
                                                    AbstractC058503g.A00(1474309530);
                                                    sQLiteDatabase2.insertOrThrow("contacts_indexed_data", null, contentValues);
                                                    AbstractC058503g.A00(1806633613);
                                                }
                                                sQLiteDatabase2.setTransactionSuccessful();
                                                AbstractC058503g.A03(sQLiteDatabase2, 107439759);
                                            } catch (Throwable th) {
                                                AbstractC058503g.A03(sQLiteDatabase2, -347376630);
                                                throw th;
                                            }
                                        }
                                        sQLiteDatabase2.setTransactionSuccessful();
                                        AbstractC058503g.A03(sQLiteDatabase2, 481210963);
                                        C02M.A00(1429894836);
                                    } catch (IOException e2) {
                                        throw new RuntimeException(C18M.A00(310), e2);
                                    }
                                } catch (Throwable th2) {
                                    C02M.A00(1771727758);
                                    throw th2;
                                }
                            } finally {
                                sQLiteStatementCompileStatement.close();
                            }
                        } catch (Throwable th3) {
                            AbstractC058503g.A03(sQLiteDatabase2, -1268186726);
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        C02M.A00(844986645);
                        throw th4;
                    }
                }
                sQLiteDatabase.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabase, 645477669);
                C02M.A00(1603787260);
            } catch (Throwable th5) {
                AbstractC058503g.A03(sQLiteDatabase, -650813729);
                throw th5;
            }
        } catch (Throwable th6) {
            C02M.A00(590098247);
            throw th6;
        }
    }
}
