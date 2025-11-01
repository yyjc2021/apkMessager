package p000X;

import com.facebook.messaging.search.repository.local.persistance.SearchDatabase_Impl;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.pushlite.persistence.PushNotificationsDatabase_Impl;
import com.instagram.direct.modularsync.persistence.database.MDCoreDatabase_Impl;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LMM extends C79C {

    /* renamed from: $t */
    public final int f2717$t = 0;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LMM(SearchDatabase_Impl searchDatabase_Impl) {
        super(25, "9786c0708dc6ccfb749c3494316a143c", "bd50d2bf2cc3dfdc5f7ae3d524f5a9a1");
        this.A00 = searchDatabase_Impl;
    }

    public static final MZO A00(InterfaceC50857OfT interfaceC50857OfT, String str) {
        C0GJ c0gj = new C0GJ();
        InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ(AbstractC10760Rg.A0k("PRAGMA table_info(`", str, "`)"));
        try {
            if (interfaceC44831L7oCiQ.DD4()) {
                int iA00 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "name");
                do {
                    c0gj.add(interfaceC44831L7oCiQ.BIV(iA00));
                } while (interfaceC44831L7oCiQ.DD4());
            }
            interfaceC44831L7oCiQ.close();
            C0GJ c0gjA04 = C0MC.A04(c0gj);
            interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ(AbstractC10760Rg.A0a("SELECT * FROM sqlite_master WHERE `name` = '", str, '\''));
            String strBIV = interfaceC44831L7oCiQ.DD4() ? interfaceC44831L7oCiQ.BIV(AbstractC103224s9.A00(interfaceC44831L7oCiQ, "sql")) : "";
            interfaceC44831L7oCiQ.close();
            Set setA00 = AbstractC48473N6p.A00(strBIV);
            MZO mzo = new MZO();
            mzo.A00 = str;
            mzo.A01 = c0gjA04;
            mzo.A02 = setA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return mzo;
        } finally {
        }
    }

    public static NGV A01(String str, String str2, int i) {
        return new NGV(str, str2, null, i, 1, true);
    }

    public static HashSet A02(Object obj, Object obj2, AbstractMap abstractMap, int i) {
        abstractMap.put(obj, obj2);
        return new HashSet(i);
    }

    public static void A03(String str, String str2, AbstractMap abstractMap) {
        abstractMap.put(str, new NGV(str, str2, null, 1, 1, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C79C
    public C7Xs A04(InterfaceC50857OfT interfaceC50857OfT) {
        boolean z;
        Object objA00;
        String str;
        String str2;
        N39 n39;
        StringBuilder sbA0k;
        switch (this.f2717$t) {
            case 0:
                HashMap map = new HashMap(17);
                A03("uid", "INTEGER", map);
                z = false;
                map.put("first_name", A01("first_name", "TEXT", 0));
                map.put("last_name", A01("last_name", "TEXT", 0));
                map.put("display_name", A01("display_name", "TEXT", 0));
                map.put("secondary_name", A01("secondary_name", "TEXT", 0));
                map.put("username", A01("username", "TEXT", 0));
                map.put("normalized_search_terms", A01("normalized_search_terms", "TEXT", 0));
                map.put("profile_picture_url", A01("profile_picture_url", "TEXT", 0));
                map.put("profile_picture_fallback_url", A01("profile_picture_fallback_url", "TEXT", 0));
                map.put("profile_picture_url_expiration_timestamp_ms", A01("profile_picture_url_expiration_timestamp_ms", "INTEGER", 0));
                map.put("profile_type", new NGV("profile_type", "TEXT", null, 0, 1, false));
                map.put("thread_type", A01("thread_type", "INTEGER", 0));
                map.put("is_bot", A01("is_bot", "INTEGER", 0));
                map.put("is_cutover", A01("is_cutover", "INTEGER", 0));
                map.put("is_default_e2ee", A01("is_default_e2ee", "INTEGER", 0));
                map.put("is_verified", A01("is_verified", "INTEGER", 0));
                N39 n392 = new N39("contacts", map, A02("relationship_score", A01("relationship_score", "INTEGER", 0), map, 0), new HashSet(0));
                objA00 = AbstractC47002MZy.A00(interfaceC50857OfT, "contacts");
                str = "\n Found:\n";
                if (!n392.equals(objA00)) {
                    str2 = "contacts(com.facebook.messaging.search.repository.local.persistance.ContactEntity).\n Expected:\n";
                    sbA0k = AnonymousClass001.A0k();
                    n39 = n392;
                    break;
                } else {
                    HashSet hashSet = new HashSet(6);
                    AbstractC44815L6u.A1K("first_name", "last_name", "display_name", "secondary_name", hashSet);
                    hashSet.add("normalized_search_terms");
                    Set setA00 = AbstractC48473N6p.A00("CREATE VIRTUAL TABLE IF NOT EXISTS `contacts_fts` USING FTS4(`first_name` TEXT NOT NULL, `last_name` TEXT NOT NULL, `display_name` TEXT NOT NULL, `secondary_name` TEXT NOT NULL, `normalized_search_terms` TEXT NOT NULL, content=`contacts`)");
                    MZO mzo = new MZO();
                    mzo.A00 = "contacts_fts";
                    mzo.A01 = hashSet;
                    mzo.A02 = setA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    objA00 = A00(interfaceC50857OfT, "contacts_fts");
                    if (!mzo.equals(objA00)) {
                        str2 = "contacts_fts(com.facebook.messaging.search.repository.local.persistance.ContactFtsEntity).\n Expected:\n";
                        sbA0k = AnonymousClass001.A0k();
                        n39 = mzo;
                        break;
                    } else {
                        HashMap map2 = new HashMap(9);
                        A03("key", "INTEGER", map2);
                        map2.put(DevicePkeKeypairStoreImplKt.PRIVATE_KEY_JSON_KEY, new NGV(DevicePkeKeypairStoreImplKt.PRIVATE_KEY_JSON_KEY, "INTEGER", null, 0, 1, false));
                        map2.put("type", A01("type", "INTEGER", 0));
                        map2.put("name", A01("name", "TEXT", 0));
                        map2.put("default_name", new NGV("default_name", "TEXT", null, 0, 1, false));
                        map2.put("secondary_default_name", new NGV("secondary_default_name", "TEXT", null, 0, 1, false));
                        map2.put("default_name_without_nickname", new NGV("default_name_without_nickname", "TEXT", null, 0, 1, false));
                        map2.put("profile_picture_urls", new NGV("profile_picture_urls", "TEXT", null, 0, 1, false));
                        N39 n393 = new N39("threads", map2, A02("last_activity_timestamp", A01("last_activity_timestamp", "INTEGER", 0), map2, 0), new HashSet(0));
                        objA00 = AbstractC47002MZy.A00(interfaceC50857OfT, "threads");
                        if (!n393.equals(objA00)) {
                            str2 = "threads(com.facebook.messaging.search.repository.local.persistance.ThreadEntity).\n Expected:\n";
                            sbA0k = AnonymousClass001.A0k();
                            n39 = n393;
                            break;
                        } else {
                            HashSet hashSet2 = new HashSet(5);
                            AbstractC44815L6u.A1K("name", "default_name", "secondary_default_name", "default_name_without_nickname", hashSet2);
                            Set setA002 = AbstractC48473N6p.A00("CREATE VIRTUAL TABLE IF NOT EXISTS `threads_fts` USING FTS4(`name` TEXT NOT NULL, `default_name` TEXT, `secondary_default_name` TEXT, `default_name_without_nickname` TEXT, content=`threads`)");
                            MZO mzo2 = new MZO();
                            mzo2.A00 = "threads_fts";
                            mzo2.A01 = hashSet2;
                            mzo2.A02 = setA002;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            objA00 = A00(interfaceC50857OfT, "threads_fts");
                            if (!mzo2.equals(objA00)) {
                                str2 = "threads_fts(com.facebook.messaging.search.repository.local.persistance.ThreadFtsEntity).\n Expected:\n";
                                sbA0k = AnonymousClass001.A0k();
                                n39 = mzo2;
                                break;
                            } else {
                                HashMap map3 = new HashMap(4);
                                A03("contact_id", "INTEGER", map3);
                                map3.put("score", A01("score", "REAL", 0));
                                map3.put("odml_score", A01("odml_score", "REAL", 0));
                                N39 n394 = new N39("ranking_scores", map3, A02("contact_type", A01("contact_type", "INTEGER", 0), map3, 0), new HashSet(0));
                                objA00 = AbstractC47002MZy.A00(interfaceC50857OfT, "ranking_scores");
                                if (!n394.equals(objA00)) {
                                    str2 = "ranking_scores(com.facebook.messaging.search.repository.local.persistance.RankingInfoEntity).\n Expected:\n";
                                    sbA0k = AnonymousClass001.A0k();
                                    n39 = n394;
                                    break;
                                } else {
                                    return new C7Xs(true, null);
                                }
                            }
                        }
                    }
                }
            case 1:
                HashMap map4 = new HashMap(2);
                A03("threadId", "TEXT", map4);
                z = false;
                N39 n395 = new N39("chat_thread_metadata", map4, A02("lastMessageTimeStamp", A01("lastMessageTimeStamp", "INTEGER", 0), map4, 0), new HashSet(0));
                objA00 = AbstractC47002MZy.A00(interfaceC50857OfT, "chat_thread_metadata");
                str = "\n Found:\n";
                if (!n395.equals(objA00)) {
                    str2 = "chat_thread_metadata(com.facebook.pushlite.persistence.ChatThreadMetadataDao.ChatThreadMetadataEntity).\n Expected:\n";
                    sbA0k = AnonymousClass001.A0k();
                    n39 = n395;
                    break;
                } else {
                    HashMap map5 = new HashMap(3);
                    A03("threadId", "TEXT", map5);
                    map5.put("messageId", A01("messageId", "TEXT", 2));
                    N39 n396 = new N39("chat_thread_suppressed_notifs", map5, A02("messageTimeStamp", A01("messageTimeStamp", "INTEGER", 0), map5, 0), new HashSet(0));
                    objA00 = AbstractC47002MZy.A00(interfaceC50857OfT, "chat_thread_suppressed_notifs");
                    if (!n396.equals(objA00)) {
                        str2 = "chat_thread_suppressed_notifs(com.facebook.pushlite.persistence.ChatThreadSuppressedNotifsDao.ChatThreadSuppressedNotifEntity).\n Expected:\n";
                        sbA0k = AnonymousClass001.A0k();
                        n39 = n396;
                        break;
                    } else {
                        return new C7Xs(true, null);
                    }
                }
            default:
                HashMap map6 = new HashMap(4);
                A03("message_id", "TEXT", map6);
                map6.put("thread_id", A01("thread_id", "TEXT", 2));
                map6.put("timestamp", A01("timestamp", "INTEGER", 0));
                z = false;
                HashSet hashSetA02 = A02("data", A01("data", "BLOB", 0), map6, 1);
                hashSetA02.add(new N3C("mdcore_threads", "CASCADE", "NO ACTION", AbstractC93744aC.A0y("thread_id"), AbstractC93744aC.A0y("thread_id")));
                HashSet hashSet3 = new HashSet(1);
                hashSet3.add(new N38("idx_mdcore_messages_timestamp", AbstractC93744aC.A0y("timestamp"), AbstractC93744aC.A0y("DESC"), false));
                N39 n397 = new N39("mdcore_messages", map6, hashSetA02, hashSet3);
                objA00 = AbstractC47002MZy.A00(interfaceC50857OfT, "mdcore_messages");
                str = "\n Found:\n";
                if (!n397.equals(objA00)) {
                    str2 = "mdcore_messages(com.instagram.direct.modularsync.persistence.database.MDCoreMessagesEntity).\n Expected:\n";
                    sbA0k = AnonymousClass001.A0k();
                    n39 = n397;
                    break;
                } else {
                    HashMap map7 = new HashMap(5);
                    A03("thread_id", "TEXT", map7);
                    map7.put("last_activity_timestamp_ms", A01("last_activity_timestamp_ms", "INTEGER", 0));
                    map7.put("folder", A01("folder", "TEXT", 0));
                    map7.put(QplEventsProvider.TAG_IDENTIFIER, A01(QplEventsProvider.TAG_IDENTIFIER, "TEXT", 0));
                    HashSet hashSetA022 = A02("data", A01("data", "BLOB", 0), map7, 0);
                    HashSet hashSet4 = new HashSet(1);
                    hashSet4.add(new N38("idx_mdcore_threads_last_activity_timestamp_ms", AbstractC93744aC.A0y("last_activity_timestamp_ms"), AbstractC93744aC.A0y("DESC"), false));
                    N39 n398 = new N39("mdcore_threads", map7, hashSetA022, hashSet4);
                    objA00 = AbstractC47002MZy.A00(interfaceC50857OfT, "mdcore_threads");
                    if (!n398.equals(objA00)) {
                        str2 = "mdcore_threads(com.instagram.direct.modularsync.persistence.database.MDCoreThreadsEntity).\n Expected:\n";
                        sbA0k = AnonymousClass001.A0k();
                        n39 = n398;
                        break;
                    } else {
                        HashMap map8 = new HashMap(3);
                        A03("user_id", "TEXT", map8);
                        map8.put("sequence_id", A01("sequence_id", "INTEGER", 0));
                        N39 n399 = new N39("mdcore_authoritative_store_info", map8, A02("data", new NGV("data", "BLOB", null, 0, 1, false), map8, 0), new HashSet(0));
                        objA00 = AbstractC47002MZy.A00(interfaceC50857OfT, "mdcore_authoritative_store_info");
                        if (!n399.equals(objA00)) {
                            str2 = "mdcore_authoritative_store_info(com.instagram.direct.modularsync.persistence.database.MDCoreAuthoritativeStoreInfoEntity).\n Expected:\n";
                            sbA0k = AnonymousClass001.A0k();
                            n39 = n399;
                            break;
                        } else {
                            HashMap map9 = new HashMap(3);
                            A03("folder", "TEXT", map9);
                            map9.put(FalcoACSProvider.TAG, A01(FalcoACSProvider.TAG, "TEXT", 2));
                            N39 n3910 = new N39("mdcore_authoritative_store_pagination_cursors", map9, A02("data", new NGV("data", "BLOB", null, 0, 1, false), map9, 0), new HashSet(0));
                            objA00 = AbstractC47002MZy.A00(interfaceC50857OfT, "mdcore_authoritative_store_pagination_cursors");
                            if (!n3910.equals(objA00)) {
                                str2 = "mdcore_authoritative_store_pagination_cursors(com.instagram.direct.modularsync.persistence.database.MDCoreAuthoritativeStorePaginationCursorsEntity).\n Expected:\n";
                                sbA0k = AnonymousClass001.A0k();
                                n39 = n3910;
                                break;
                            } else {
                                HashMap map10 = new HashMap(3);
                                A03("thread_id", "TEXT", map10);
                                map10.put("end_cursor", new NGV("end_cursor", "TEXT", null, 0, 1, false));
                                HashSet hashSetA023 = A02("has_more_messages", A01("has_more_messages", "INTEGER", 0), map10, 1);
                                hashSetA023.add(new N3C("mdcore_threads", "CASCADE", "NO ACTION", AbstractC93744aC.A0y("thread_id"), AbstractC93744aC.A0y("thread_id")));
                                N39 n3911 = new N39("mdcore_message_list_pagination_cursors", map10, hashSetA023, new HashSet(0));
                                objA00 = AbstractC47002MZy.A00(interfaceC50857OfT, "mdcore_message_list_pagination_cursors");
                                if (!n3911.equals(objA00)) {
                                    str2 = "mdcore_message_list_pagination_cursors(com.instagram.direct.modularsync.persistence.database.MDCoreMessageListPaginationCursorEntity).\n Expected:\n";
                                    sbA0k = AnonymousClass001.A0k();
                                    n39 = n3911;
                                    break;
                                } else {
                                    return new C7Xs(true, null);
                                }
                            }
                        }
                    }
                }
        }
        sbA0k.append(str2);
        sbA0k.append(n39);
        return new C7Xs(z, AnonymousClass001.A0Z(objA00, str, sbA0k));
    }

    @Override // p000X.C79C
    public void A05() {
    }

    @Override // p000X.C79C
    public void A06(InterfaceC50857OfT interfaceC50857OfT) {
        String str;
        switch (this.f2717$t) {
            case 0:
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `contacts` (`uid` INTEGER NOT NULL, `first_name` TEXT NOT NULL, `last_name` TEXT NOT NULL, `display_name` TEXT NOT NULL, `secondary_name` TEXT NOT NULL, `username` TEXT NOT NULL, `normalized_search_terms` TEXT NOT NULL, `profile_picture_url` TEXT NOT NULL, `profile_picture_fallback_url` TEXT NOT NULL, `profile_picture_url_expiration_timestamp_ms` INTEGER NOT NULL, `profile_type` TEXT, `thread_type` INTEGER NOT NULL, `is_bot` INTEGER NOT NULL, `is_cutover` INTEGER NOT NULL, `is_default_e2ee` INTEGER NOT NULL, `is_verified` INTEGER NOT NULL, `relationship_score` INTEGER NOT NULL, PRIMARY KEY(`uid`))");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE VIRTUAL TABLE IF NOT EXISTS `contacts_fts` USING FTS4(`first_name` TEXT NOT NULL, `last_name` TEXT NOT NULL, `display_name` TEXT NOT NULL, `secondary_name` TEXT NOT NULL, `normalized_search_terms` TEXT NOT NULL, content=`contacts`)");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_contacts_fts_BEFORE_UPDATE BEFORE UPDATE ON `contacts` BEGIN DELETE FROM `contacts_fts` WHERE `docid`=OLD.`rowid`; END");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_contacts_fts_BEFORE_DELETE BEFORE DELETE ON `contacts` BEGIN DELETE FROM `contacts_fts` WHERE `docid`=OLD.`rowid`; END");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_contacts_fts_AFTER_UPDATE AFTER UPDATE ON `contacts` BEGIN INSERT INTO `contacts_fts`(`docid`, `first_name`, `last_name`, `display_name`, `secondary_name`, `normalized_search_terms`) VALUES (NEW.`rowid`, NEW.`first_name`, NEW.`last_name`, NEW.`display_name`, NEW.`secondary_name`, NEW.`normalized_search_terms`); END");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_contacts_fts_AFTER_INSERT AFTER INSERT ON `contacts` BEGIN INSERT INTO `contacts_fts`(`docid`, `first_name`, `last_name`, `display_name`, `secondary_name`, `normalized_search_terms`) VALUES (NEW.`rowid`, NEW.`first_name`, NEW.`last_name`, NEW.`display_name`, NEW.`secondary_name`, NEW.`normalized_search_terms`); END");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `threads` (`key` INTEGER NOT NULL, `private_key` INTEGER, `type` INTEGER NOT NULL, `name` TEXT NOT NULL, `default_name` TEXT, `secondary_default_name` TEXT, `default_name_without_nickname` TEXT, `profile_picture_urls` TEXT, `last_activity_timestamp` INTEGER NOT NULL, PRIMARY KEY(`key`))");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE VIRTUAL TABLE IF NOT EXISTS `threads_fts` USING FTS4(`name` TEXT NOT NULL, `default_name` TEXT, `secondary_default_name` TEXT, `default_name_without_nickname` TEXT, content=`threads`)");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_threads_fts_BEFORE_UPDATE BEFORE UPDATE ON `threads` BEGIN DELETE FROM `threads_fts` WHERE `docid`=OLD.`rowid`; END");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_threads_fts_BEFORE_DELETE BEFORE DELETE ON `threads` BEGIN DELETE FROM `threads_fts` WHERE `docid`=OLD.`rowid`; END");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_threads_fts_AFTER_UPDATE AFTER UPDATE ON `threads` BEGIN INSERT INTO `threads_fts`(`docid`, `name`, `default_name`, `secondary_default_name`, `default_name_without_nickname`) VALUES (NEW.`rowid`, NEW.`name`, NEW.`default_name`, NEW.`secondary_default_name`, NEW.`default_name_without_nickname`); END");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_threads_fts_AFTER_INSERT AFTER INSERT ON `threads` BEGIN INSERT INTO `threads_fts`(`docid`, `name`, `default_name`, `secondary_default_name`, `default_name_without_nickname`) VALUES (NEW.`rowid`, NEW.`name`, NEW.`default_name`, NEW.`secondary_default_name`, NEW.`default_name_without_nickname`); END");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `ranking_scores` (`contact_id` INTEGER NOT NULL, `score` REAL NOT NULL, `odml_score` REAL NOT NULL, `contact_type` INTEGER NOT NULL, PRIMARY KEY(`contact_id`))");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                str = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '9786c0708dc6ccfb749c3494316a143c')";
                break;
            case 1:
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `chat_thread_metadata` (`threadId` TEXT NOT NULL, `lastMessageTimeStamp` INTEGER NOT NULL, PRIMARY KEY(`threadId`))");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `chat_thread_suppressed_notifs` (`threadId` TEXT NOT NULL, `messageId` TEXT NOT NULL, `messageTimeStamp` INTEGER NOT NULL, PRIMARY KEY(`threadId`, `messageId`))");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                str = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'fe943b310237b49d005c820fcb85685d')";
                break;
            default:
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `mdcore_messages` (`message_id` TEXT NOT NULL, `thread_id` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `data` BLOB NOT NULL, PRIMARY KEY(`message_id`, `thread_id`), FOREIGN KEY(`thread_id`) REFERENCES `mdcore_threads`(`thread_id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE INDEX IF NOT EXISTS `idx_mdcore_messages_timestamp` ON `mdcore_messages` (`timestamp` DESC)");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `mdcore_threads` (`thread_id` TEXT NOT NULL, `last_activity_timestamp_ms` INTEGER NOT NULL, `folder` TEXT NOT NULL, `tags` TEXT NOT NULL, `data` BLOB NOT NULL, PRIMARY KEY(`thread_id`))");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE INDEX IF NOT EXISTS `idx_mdcore_threads_last_activity_timestamp_ms` ON `mdcore_threads` (`last_activity_timestamp_ms` DESC)");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `mdcore_authoritative_store_info` (`user_id` TEXT NOT NULL, `sequence_id` INTEGER NOT NULL, `data` BLOB, PRIMARY KEY(`user_id`))");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `mdcore_authoritative_store_pagination_cursors` (`folder` TEXT NOT NULL, `tag` TEXT NOT NULL, `data` BLOB, PRIMARY KEY(`folder`, `tag`))");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS `mdcore_message_list_pagination_cursors` (`thread_id` TEXT NOT NULL, `end_cursor` TEXT, `has_more_messages` INTEGER NOT NULL, PRIMARY KEY(`thread_id`), FOREIGN KEY(`thread_id`) REFERENCES `mdcore_threads`(`thread_id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                str = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd27cb16aeaba886ddf4efbebbbb51ba5')";
                break;
        }
        AbstractC103134ru.A00(interfaceC50857OfT, str);
    }

    @Override // p000X.C79C
    public void A07(InterfaceC50857OfT interfaceC50857OfT) {
        String str;
        switch (this.f2717$t) {
            case 0:
                AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE IF EXISTS `contacts`");
                AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE IF EXISTS `contacts_fts`");
                AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE IF EXISTS `threads`");
                AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE IF EXISTS `threads_fts`");
                str = "DROP TABLE IF EXISTS `ranking_scores`";
                break;
            case 1:
                AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE IF EXISTS `chat_thread_metadata`");
                str = "DROP TABLE IF EXISTS `chat_thread_suppressed_notifs`";
                break;
            default:
                AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE IF EXISTS `mdcore_messages`");
                AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE IF EXISTS `mdcore_threads`");
                AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE IF EXISTS `mdcore_authoritative_store_info`");
                AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE IF EXISTS `mdcore_authoritative_store_pagination_cursors`");
                str = "DROP TABLE IF EXISTS `mdcore_message_list_pagination_cursors`";
                break;
        }
        AbstractC103134ru.A00(interfaceC50857OfT, str);
    }

    @Override // p000X.C79C
    public void A08(InterfaceC50857OfT interfaceC50857OfT) {
        if (2 - this.f2717$t == 0) {
            AbstractC103134ru.A00(interfaceC50857OfT, "PRAGMA foreign_keys = ON");
        }
        ((C79B) this.A00).A0C(interfaceC50857OfT);
    }

    @Override // p000X.C79C
    public void A09(InterfaceC50857OfT interfaceC50857OfT) {
        if (this.f2717$t == 0) {
            AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_contacts_fts_BEFORE_UPDATE BEFORE UPDATE ON `contacts` BEGIN DELETE FROM `contacts_fts` WHERE `docid`=OLD.`rowid`; END");
            AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_contacts_fts_BEFORE_DELETE BEFORE DELETE ON `contacts` BEGIN DELETE FROM `contacts_fts` WHERE `docid`=OLD.`rowid`; END");
            AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_contacts_fts_AFTER_UPDATE AFTER UPDATE ON `contacts` BEGIN INSERT INTO `contacts_fts`(`docid`, `first_name`, `last_name`, `display_name`, `secondary_name`, `normalized_search_terms`) VALUES (NEW.`rowid`, NEW.`first_name`, NEW.`last_name`, NEW.`display_name`, NEW.`secondary_name`, NEW.`normalized_search_terms`); END");
            AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_contacts_fts_AFTER_INSERT AFTER INSERT ON `contacts` BEGIN INSERT INTO `contacts_fts`(`docid`, `first_name`, `last_name`, `display_name`, `secondary_name`, `normalized_search_terms`) VALUES (NEW.`rowid`, NEW.`first_name`, NEW.`last_name`, NEW.`display_name`, NEW.`secondary_name`, NEW.`normalized_search_terms`); END");
            AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_threads_fts_BEFORE_UPDATE BEFORE UPDATE ON `threads` BEGIN DELETE FROM `threads_fts` WHERE `docid`=OLD.`rowid`; END");
            AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_threads_fts_BEFORE_DELETE BEFORE DELETE ON `threads` BEGIN DELETE FROM `threads_fts` WHERE `docid`=OLD.`rowid`; END");
            AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_threads_fts_AFTER_UPDATE AFTER UPDATE ON `threads` BEGIN INSERT INTO `threads_fts`(`docid`, `name`, `default_name`, `secondary_default_name`, `default_name_without_nickname`) VALUES (NEW.`rowid`, NEW.`name`, NEW.`default_name`, NEW.`secondary_default_name`, NEW.`default_name_without_nickname`); END");
            AbstractC103134ru.A00(interfaceC50857OfT, "CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_threads_fts_AFTER_INSERT AFTER INSERT ON `threads` BEGIN INSERT INTO `threads_fts`(`docid`, `name`, `default_name`, `secondary_default_name`, `default_name_without_nickname`) VALUES (NEW.`rowid`, NEW.`name`, NEW.`default_name`, NEW.`secondary_default_name`, NEW.`default_name_without_nickname`); END");
        }
    }

    @Override // p000X.C79C
    public void A0A(InterfaceC50857OfT interfaceC50857OfT) {
        AbstractC155927Te.A00(interfaceC50857OfT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LMM(MDCoreDatabase_Impl mDCoreDatabase_Impl) {
        super(18, "d27cb16aeaba886ddf4efbebbbb51ba5", "403952f804af8423e463d509d7bc65a4");
        this.A00 = mDCoreDatabase_Impl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LMM(PushNotificationsDatabase_Impl pushNotificationsDatabase_Impl) {
        super(1, "fe943b310237b49d005c820fcb85685d", "9be16e2142e65d42e900bb38ec3bf2d9");
        this.A00 = pushNotificationsDatabase_Impl;
    }
}
