package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.HEh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36091HEh implements Runnable {
    public static final String __redex_internal_original_name = "SearchCacheDbUiHelper$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C34032G0z A01;
    public final /* synthetic */ C34181GBe A02;
    public final /* synthetic */ String A03;

    public RunnableC36091HEh(FbUserSession fbUserSession, C34032G0z c34032G0z, C34181GBe c34181GBe, String str) {
        this.A01 = c34032G0z;
        this.A02 = c34181GBe;
        this.A03 = str;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00c8 A[Catch: Exception -> 0x01eb, all -> 0x0203, TryCatch #1 {Exception -> 0x01eb, blocks: (B:3:0x0027, B:5:0x00a8, B:7:0x00ae, B:18:0x00d1, B:20:0x00e3, B:21:0x00e8, B:23:0x00ec, B:24:0x00f1, B:26:0x00f5, B:27:0x00fe, B:29:0x0127, B:30:0x0129, B:34:0x0162, B:35:0x01be, B:37:0x01c7, B:38:0x01e2, B:10:0x00b4, B:12:0x00ba, B:14:0x00be, B:40:0x01ea, B:15:0x00c4, B:17:0x00c8, B:39:0x01e6), top: B:49:0x0027, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00e3 A[Catch: Exception -> 0x01eb, all -> 0x0203, TryCatch #1 {Exception -> 0x01eb, blocks: (B:3:0x0027, B:5:0x00a8, B:7:0x00ae, B:18:0x00d1, B:20:0x00e3, B:21:0x00e8, B:23:0x00ec, B:24:0x00f1, B:26:0x00f5, B:27:0x00fe, B:29:0x0127, B:30:0x0129, B:34:0x0162, B:35:0x01be, B:37:0x01c7, B:38:0x01e2, B:10:0x00b4, B:12:0x00ba, B:14:0x00be, B:40:0x01ea, B:15:0x00c4, B:17:0x00c8, B:39:0x01e6), top: B:49:0x0027, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ec A[Catch: Exception -> 0x01eb, all -> 0x0203, TryCatch #1 {Exception -> 0x01eb, blocks: (B:3:0x0027, B:5:0x00a8, B:7:0x00ae, B:18:0x00d1, B:20:0x00e3, B:21:0x00e8, B:23:0x00ec, B:24:0x00f1, B:26:0x00f5, B:27:0x00fe, B:29:0x0127, B:30:0x0129, B:34:0x0162, B:35:0x01be, B:37:0x01c7, B:38:0x01e2, B:10:0x00b4, B:12:0x00ba, B:14:0x00be, B:40:0x01ea, B:15:0x00c4, B:17:0x00c8, B:39:0x01e6), top: B:49:0x0027, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f5 A[Catch: Exception -> 0x01eb, all -> 0x0203, TryCatch #1 {Exception -> 0x01eb, blocks: (B:3:0x0027, B:5:0x00a8, B:7:0x00ae, B:18:0x00d1, B:20:0x00e3, B:21:0x00e8, B:23:0x00ec, B:24:0x00f1, B:26:0x00f5, B:27:0x00fe, B:29:0x0127, B:30:0x0129, B:34:0x0162, B:35:0x01be, B:37:0x01c7, B:38:0x01e2, B:10:0x00b4, B:12:0x00ba, B:14:0x00be, B:40:0x01ea, B:15:0x00c4, B:17:0x00c8, B:39:0x01e6), top: B:49:0x0027, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0127 A[Catch: Exception -> 0x01eb, all -> 0x0203, TryCatch #1 {Exception -> 0x01eb, blocks: (B:3:0x0027, B:5:0x00a8, B:7:0x00ae, B:18:0x00d1, B:20:0x00e3, B:21:0x00e8, B:23:0x00ec, B:24:0x00f1, B:26:0x00f5, B:27:0x00fe, B:29:0x0127, B:30:0x0129, B:34:0x0162, B:35:0x01be, B:37:0x01c7, B:38:0x01e2, B:10:0x00b4, B:12:0x00ba, B:14:0x00be, B:40:0x01ea, B:15:0x00c4, B:17:0x00c8, B:39:0x01e6), top: B:49:0x0027, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0162 A[Catch: Exception -> 0x01eb, all -> 0x0203, TryCatch #1 {Exception -> 0x01eb, blocks: (B:3:0x0027, B:5:0x00a8, B:7:0x00ae, B:18:0x00d1, B:20:0x00e3, B:21:0x00e8, B:23:0x00ec, B:24:0x00f1, B:26:0x00f5, B:27:0x00fe, B:29:0x0127, B:30:0x0129, B:34:0x0162, B:35:0x01be, B:37:0x01c7, B:38:0x01e2, B:10:0x00b4, B:12:0x00ba, B:14:0x00be, B:40:0x01ea, B:15:0x00c4, B:17:0x00c8, B:39:0x01e6), top: B:49:0x0027, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01c7 A[Catch: Exception -> 0x01eb, all -> 0x0203, TryCatch #1 {Exception -> 0x01eb, blocks: (B:3:0x0027, B:5:0x00a8, B:7:0x00ae, B:18:0x00d1, B:20:0x00e3, B:21:0x00e8, B:23:0x00ec, B:24:0x00f1, B:26:0x00f5, B:27:0x00fe, B:29:0x0127, B:30:0x0129, B:34:0x0162, B:35:0x01be, B:37:0x01c7, B:38:0x01e2, B:10:0x00b4, B:12:0x00ba, B:14:0x00be, B:40:0x01ea, B:15:0x00c4, B:17:0x00c8, B:39:0x01e6), top: B:49:0x0027, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01e6 A[Catch: Exception -> 0x01eb, all -> 0x0203, TryCatch #1 {Exception -> 0x01eb, blocks: (B:3:0x0027, B:5:0x00a8, B:7:0x00ae, B:18:0x00d1, B:20:0x00e3, B:21:0x00e8, B:23:0x00ec, B:24:0x00f1, B:26:0x00f5, B:27:0x00fe, B:29:0x0127, B:30:0x0129, B:34:0x0162, B:35:0x01be, B:37:0x01c7, B:38:0x01e2, B:10:0x00b4, B:12:0x00ba, B:14:0x00be, B:40:0x01ea, B:15:0x00c4, B:17:0x00c8, B:39:0x01e6), top: B:49:0x0027, outer: #0 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        int i;
        ImmutableList immutableList;
        String strA00;
        String str;
        String str2;
        EnumC52332Tp enumC52332Tp;
        long jInsertWithOnConflict;
        boolean z;
        C30376EKi c30376EKi = (C30376EKi) this.A01.A01.get();
        C34181GBe c34181GBe = this.A02;
        String str3 = this.A03;
        FbUserSession fbUserSession = this.A00;
        C18O.A12(c30376EKi.A00);
        SQLiteDatabase sQLiteDatabase = c30376EKi.A04.get();
        AbstractC058503g.A01(sQLiteDatabase, 2002175924);
        try {
            try {
                String str4 = c34181GBe.A0D;
                long jA0D = C18P.A0D(c30376EKi.A01);
                ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                C275219w c275219w = AbstractC33641Ft2.A09;
                contentValuesA0A.put("fbid", str4);
                EnumC32503FMv enumC32503FMv = c34181GBe.A07;
                C18N.A1B(contentValuesA0A, "item_type", enumC32503FMv.dbValue);
                contentValuesA0A.put("display_name", c34181GBe.A0C);
                contentValuesA0A.put("first_name", c34181GBe.A0E);
                contentValuesA0A.put("last_name", c34181GBe.A0G);
                contentValuesA0A.put("picture_url", c34181GBe.A0J);
                C275219w c275219w2 = AbstractC33641Ft2.A0R;
                String str5 = c34181GBe.A0I;
                contentValuesA0A.put("participant_url_list", str5);
                contentValuesA0A.put("community_profile_pic_url", c34181GBe.A0A);
                AbstractC93744aC.A15(contentValuesA0A, "flags", c34181GBe.A04);
                contentValuesA0A.put("restriction_type", c34181GBe.A08.dbValue);
                C275219w c275219w3 = AbstractC33641Ft2.A0P;
                AbstractC93744aC.A15(contentValuesA0A, "most_recent_pick_time_ms", jA0D);
                C275219w c275219w4 = AbstractC33641Ft2.A0O;
                contentValuesA0A.put("most_recent_pick_rank_section", str3);
                C18N.A1B(contentValuesA0A, "can_reply_to", c34181GBe.A0K ? 1 : 0);
                C275219w c275219w5 = AbstractC33641Ft2.A0V;
                C18N.A1B(contentValuesA0A, "total_pick_count", 1);
                C18N.A1B(contentValuesA0A, "is_blocked_by_viewer", c34181GBe.A0N ? 1 : 0);
                if (enumC32503FMv == EnumC32503FMv.A09) {
                    immutableList = c34181GBe.A09;
                    if (immutableList != null) {
                        throw AnonymousClass001.A0O();
                    }
                    strA00 = AbstractC33285Fmz.A00(immutableList);
                    contentValuesA0A.put("group_participants_blob", strA00);
                    AbstractC93744aC.A15(contentValuesA0A, "community_group_id", c34181GBe.A03);
                    AbstractC93744aC.A15(contentValuesA0A, "capabilities_2", c34181GBe.A02);
                    str = c34181GBe.A0H;
                    if (str != null) {
                        contentValuesA0A.put("msys_thread_pk", str);
                    }
                    str2 = c34181GBe.A0B;
                    if (str2 != null) {
                        contentValuesA0A.put("context_line", str2);
                    }
                    enumC52332Tp = c34181GBe.A05;
                    if (enumC52332Tp != null) {
                        contentValuesA0A.put("group_thread_sub_type", enumC52332Tp.toString());
                    }
                    C18N.A1B(contentValuesA0A, "is_subscribed", c34181GBe.A0Q ? 1 : 0);
                    C18N.A1B(contentValuesA0A, "is_taken_down", c34181GBe.A0R ? 1 : 0);
                    C18N.A1B(contentValuesA0A, "force_e2ee", c34181GBe.A0L ? 1 : 0);
                    C18N.A1B(contentValuesA0A, "has_cutover_thread", c34181GBe.A0M ? 1 : 0);
                    C18N.A1B(contentValuesA0A, "is_default_e2ee_eligible_for_one_to_one", c34181GBe.A0P ? 1 : 0);
                    C2MG c2mg = c34181GBe.A06;
                    C18N.A1B(contentValuesA0A, "admin_type", c2mg == null ? c2mg.dbValue : -1);
                    contentValuesA0A.put("invite_link", c34181GBe.A0F);
                    contentValuesA0A.put("is_creator_verified", Boolean.valueOf(c34181GBe.A0O));
                    AbstractC93744aC.A15(contentValuesA0A, "activity_id", c34181GBe.A00);
                    AbstractC058503g.A00(894340845);
                    jInsertWithOnConflict = sQLiteDatabase.insertWithOnConflict("recent_search_items", null, contentValuesA0A, 4);
                    AbstractC058503g.A00(311976810);
                    z = false;
                    if (jInsertWithOnConflict == -1) {
                        z = true;
                        String[] strArr = {String.valueOf(jA0D), str3, str5, strA00, str4};
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("update recent_search_items set ");
                        sbA0k.append(c275219w3);
                        sbA0k.append(" = ?, ");
                        sbA0k.append(c275219w4);
                        sbA0k.append(" = ?, ");
                        sbA0k.append(c275219w2);
                        sbA0k.append(" = ?, ");
                        sbA0k.append(AbstractC33641Ft2.A0D);
                        sbA0k.append(" = ?, ");
                        sbA0k.append(c275219w5);
                        sbA0k.append(" = COALESCE(");
                        sbA0k.append(c275219w5);
                        sbA0k.append(", 0) + 1 where ");
                        sbA0k.append(c275219w);
                        String strA0e = AnonymousClass001.A0e(" = ?", sbA0k);
                        AbstractC058503g.A00(-2023596361);
                        sQLiteDatabase.execSQL(strA0e, strArr);
                        AbstractC058503g.A00(-215746405);
                    }
                    C30376EKi.A01(sQLiteDatabase, fbUserSession, c34181GBe, c30376EKi.A06);
                    if (!z) {
                        String str6 = C30376EKi.A09;
                        String[] strArr2 = {String.valueOf(100)};
                        AbstractC058503g.A00(1141954358);
                        sQLiteDatabase.execSQL(str6, strArr2);
                        AbstractC058503g.A00(-1971800916);
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                    i = -1416018888;
                } else if (AbstractC34391GLo.A01(enumC32503FMv) || enumC32503FMv == EnumC32503FMv.A0B) {
                    if (!AbstractC34391GLo.A01(enumC32503FMv) && enumC32503FMv != EnumC32503FMv.A0B) {
                        throw C18N.A0k();
                    }
                    immutableList = c34181GBe.A09;
                    if (immutableList != null) {
                    }
                } else {
                    strA00 = null;
                    AbstractC93744aC.A15(contentValuesA0A, "community_group_id", c34181GBe.A03);
                    AbstractC93744aC.A15(contentValuesA0A, "capabilities_2", c34181GBe.A02);
                    str = c34181GBe.A0H;
                    if (str != null) {
                    }
                    str2 = c34181GBe.A0B;
                    if (str2 != null) {
                    }
                    enumC52332Tp = c34181GBe.A05;
                    if (enumC52332Tp != null) {
                    }
                    C18N.A1B(contentValuesA0A, "is_subscribed", c34181GBe.A0Q ? 1 : 0);
                    C18N.A1B(contentValuesA0A, "is_taken_down", c34181GBe.A0R ? 1 : 0);
                    C18N.A1B(contentValuesA0A, "force_e2ee", c34181GBe.A0L ? 1 : 0);
                    C18N.A1B(contentValuesA0A, "has_cutover_thread", c34181GBe.A0M ? 1 : 0);
                    C18N.A1B(contentValuesA0A, "is_default_e2ee_eligible_for_one_to_one", c34181GBe.A0P ? 1 : 0);
                    C2MG c2mg2 = c34181GBe.A06;
                    C18N.A1B(contentValuesA0A, "admin_type", c2mg2 == null ? c2mg2.dbValue : -1);
                    contentValuesA0A.put("invite_link", c34181GBe.A0F);
                    contentValuesA0A.put("is_creator_verified", Boolean.valueOf(c34181GBe.A0O));
                    AbstractC93744aC.A15(contentValuesA0A, "activity_id", c34181GBe.A00);
                    AbstractC058503g.A00(894340845);
                    jInsertWithOnConflict = sQLiteDatabase.insertWithOnConflict("recent_search_items", null, contentValuesA0A, 4);
                    AbstractC058503g.A00(311976810);
                    z = false;
                    if (jInsertWithOnConflict == -1) {
                    }
                    C30376EKi.A01(sQLiteDatabase, fbUserSession, c34181GBe, c30376EKi.A06);
                    if (!z) {
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                    i = -1416018888;
                }
            } catch (Exception e) {
                C18960nH.A0J("RecentSearchDb#storeRecentSearchItem", "Exception storing item", e);
                i = -585140568;
            }
            AbstractC058503g.A03(sQLiteDatabase, i);
            c30376EKi.A03.A00();
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabase, 1891883086);
            c30376EKi.A03.A00();
            throw th;
        }
    }
}
