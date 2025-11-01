package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Preconditions;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableSet;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Locale;

/* loaded from: classes7.dex */
public final class GT2 {
    public static final String A07 = String.format(Locale.US, "%s INNER JOIN %s ON %s = %s", "group_participants", "search_items", "fbid", "participant_fbid");
    public final C0M4 A00 = C271818c.A00(16424);
    public final C0M4 A04 = AbstractC93744aC.A0H();
    public final C34590Gc1 A02 = (C34590Gc1) AbstractC272018e.A05(99428);
    public final C7E3 A01 = (C7E3) C272118f.A01(100114);
    public final GJV A06 = (GJV) AbstractC272018e.A05(99296);
    public final C208909wL A03 = (C208909wL) C272118f.A01(67496);
    public final C30376EKi A05 = (C30376EKi) AbstractC272018e.A05(99425);

    public static ContentValues A00(GT2 gt2, C34181GBe c34181GBe) {
        ContentValues contentValuesA0A = AbstractC93734aB.A0A();
        contentValuesA0A.put("fbid", c34181GBe.A0D);
        C18N.A1B(contentValuesA0A, "item_type", c34181GBe.A07.dbValue);
        contentValuesA0A.put("display_name", c34181GBe.A0C);
        contentValuesA0A.put("first_name", c34181GBe.A0E);
        contentValuesA0A.put("last_name", c34181GBe.A0G);
        contentValuesA0A.put("picture_url", c34181GBe.A0J);
        AbstractC93744aC.A15(contentValuesA0A, "flags", c34181GBe.A04);
        AbstractC93744aC.A15(contentValuesA0A, "client_fetch_time_ms", C18P.A0D(gt2.A04));
        C18N.A1B(contentValuesA0A, "can_reply_to", c34181GBe.A0K ? 1 : 0);
        contentValuesA0A.put("restriction_type", c34181GBe.A08.dbValue);
        C18N.A1B(contentValuesA0A, "is_blocked_by_viewer", c34181GBe.A0N ? 1 : 0);
        AbstractC93744aC.A15(contentValuesA0A, "community_group_id", c34181GBe.A03);
        AbstractC93744aC.A15(contentValuesA0A, "capabilities_1", c34181GBe.A01);
        AbstractC93744aC.A15(contentValuesA0A, "capabilities_2", c34181GBe.A02);
        return contentValuesA0A;
    }

    public static C101154nt A01(GT2 gt2, long j) {
        C0M4 c0m4 = gt2.A04;
        return AbstractC105354x7.A00(new C7E5("client_fetch_time_ms", String.valueOf(C18P.A0D(c0m4) - j), ">"), new EYN("client_fetch_time_ms", String.valueOf(C18P.A0D(c0m4) + j), "<"));
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C34181GBe A02(Cursor cursor, C4G6 c4g6) {
        boolean z;
        String strA01 = Ft1.A0A.A01(cursor);
        EnumC32503FMv enumC32503FMvA00 = AbstractC34391GLo.A00(Ft1.A0M.A00(cursor));
        String strA012 = Ft1.A0E.A01(cursor);
        Preconditions.checkNotNull(strA012);
        EnumC52332Tp enumC52332Tp = (EnumC52332Tp) EnumHelper.A00(strA012, EnumC52332Tp.A0E);
        int columnIndex = cursor.getColumnIndex("flags");
        long j = (columnIndex == -1 || cursor.isNull(columnIndex)) ? 0L : cursor.getLong(columnIndex);
        ImmutableList immutableListCopyOf = enumC32503FMvA00 == EnumC32503FMv.A09 ? ImmutableList.copyOf(c4g6.AWR(strA01)) : null;
        C1CS c1csA00 = C2LF.A00(Integer.valueOf(Ft1.A0R.A00(cursor)));
        long j2 = cursor.getLong(cursor.getColumnIndex("community_group_id"));
        C2MG c2mgA00 = AbstractC33156Fkt.A00(Ft1.A01.A00(cursor));
        Preconditions.checkNotNull(strA01);
        int columnIndex2 = cursor.getColumnIndex("msys_thread_pk");
        String string = (columnIndex2 == -1 || cursor.isNull(columnIndex2)) ? null : Long.toString(cursor.getLong(columnIndex2));
        String strA013 = Ft1.A09.A01(cursor);
        String strA014 = Ft1.A0B.A01(cursor);
        String strA015 = Ft1.A0N.A01(cursor);
        String strA016 = Ft1.A0Q.A01(cursor);
        String strA017 = Ft1.A0P.A01(cursor);
        boolean zA1O = ECJ.A1O(cursor, Ft1.A02);
        int columnIndex3 = cursor.getColumnIndex("is_blocked_by_viewer");
        if (columnIndex3 == -1 || cursor.isNull(columnIndex3)) {
            z = false;
        } else {
            z = true;
            if (cursor.getInt(columnIndex3) != 1) {
            }
        }
        String strA018 = Ft1.A07.A01(cursor);
        long jA02 = ECH.A02(cursor, "capabilities_1");
        long jA022 = ECH.A02(cursor, "capabilities_2");
        return new C34181GBe(enumC52332Tp, c2mgA00, enumC32503FMvA00, c1csA00, immutableListCopyOf, strA01, string, strA013, strA014, strA015, strA016, strA017, strA018, Ft1.A08.A01(cursor), Ft1.A0G.A01(cursor), j, j2, jA02, jA022, ECH.A02(cursor, "activity_id"), zA1O, z, ECJ.A1O(cursor, Ft1.A0K), ECJ.A1O(cursor, Ft1.A0L), ECJ.A1O(cursor, Ft1.A0D), ECJ.A1O(cursor, Ft1.A0F), ECJ.A1O(cursor, Ft1.A0J), ECJ.A1O(cursor, Ft1.A0I));
    }

    public static AbstractC50880OgH A03(Cursor cursor, SQLiteDatabase sQLiteDatabase) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ImmutableList.Builder builder = ImmutableList.builder();
        if (cursor.moveToFirst()) {
            do {
                if (Ft1.A0M.A00(cursor) == EnumC32503FMv.A09.dbValue) {
                    String strA01 = Ft1.A0A.A01(cursor);
                    Preconditions.checkNotNull(strA01);
                    builder.add((Object) strA01);
                }
            } while (cursor.moveToNext());
        }
        ImmutableList immutableListBuild = builder.build();
        if (immutableListBuild.isEmpty()) {
            return ImmutableListMultimap.A00();
        }
        ArrayListMultimap arrayListMultimap = new ArrayListMultimap();
        try {
            SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
            sQLiteQueryBuilder.setTables(A07);
            C275219w c275219w = FsP.A00;
            C6GI c6gi = new C6GI("group_fbid", immutableListBuild);
            Cursor cursorQuery = sQLiteQueryBuilder.query(sQLiteDatabase, AbstractC33635Fsu.A01, c6gi.A01(), c6gi.A02(), null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    String strA012 = c275219w.A01(cursorQuery);
                    C34181GBe c34181GBeA02 = A02(cursorQuery, ImmutableListMultimap.A00());
                    Preconditions.checkNotNull(strA012);
                    arrayListMultimap.Cjv(strA012, c34181GBeA02);
                } finally {
                }
            }
            cursorQuery.close();
            return arrayListMultimap;
        } catch (Exception e) {
            C18960nH.A0H("SearchCacheDb", "Error getting group participants", e);
            return arrayListMultimap;
        }
    }

    public static StringBuilder A04() {
        StringBuilder sb = new StringBuilder("SELECT ");
        String[] strArr = AbstractC33635Fsu.A02;
        int i = 0;
        do {
            sb.append(strArr[i]);
            if (i == 27) {
                break;
            }
            sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            i++;
        } while (i < 28);
        sb.append(" FROM ");
        sb.append("search_items");
        sb.append(" WHERE ");
        return sb;
    }

    public static void A05(SQLiteDatabase sQLiteDatabase, FbUserSession fbUserSession, GT2 gt2, C34181GBe c34181GBe) {
        try {
            ContentValues contentValuesA0A = AbstractC93734aB.A0A();
            C4GG it = gt2.A06.A01(fbUserSession, c34181GBe).iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                contentValuesA0A.put("name_index_fbid", c34181GBe.A0D);
                contentValuesA0A.put("normalized_name_token", strA0h);
                AbstractC058503g.A00(-72235424);
                sQLiteDatabase.insertWithOnConflict("name_index", null, contentValuesA0A, 4);
                AbstractC058503g.A00(-335909318);
                contentValuesA0A.clear();
            }
        } catch (RuntimeException e) {
            C18960nH.A0H("SearchCacheDb", "Exception indexing search cache", e);
        }
    }

    public static void A06(GT2 gt2, long j) {
        EYS eys = new EYS(A01(gt2, j));
        gt2.A01.get().delete("search_items", eys.A01(), eys.A02());
    }

    public final ImmutableList A07(FbUserSession fbUserSession, ImmutableSet immutableSet, String str, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ImmutableList immutableListM410of;
        Cursor cursorRawQuery;
        C18O.A12(this.A00);
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        try {
            if (!C18N.A0Q(this.A02.A00).Ac7(C34590Gc1.A01, false)) {
                try {
                    A09(fbUserSession);
                } catch (Exception e) {
                    C18960nH.A0H("SearchCacheDb", "Exception indexing search cache", e);
                }
            }
            StringBuilder sbA04 = A04();
            ImmutableList.Builder builder = ImmutableList.builder();
            if (!immutableSet.isEmpty()) {
                C6GI c6gi = new C6GI("item_type", ImmutableList.copyOf((Collection) new C36721iF(new H75(11), immutableSet)));
                sbA04.append(c6gi.A01());
                sbA04.append(" AND ");
                String[] strArrA02 = c6gi.A02();
                for (String str2 : strArrA02) {
                    builder.add((Object) str2);
                }
            }
            boolean zContains = immutableSet.contains(EnumC32503FMv.A09);
            if (zContains) {
                sbA04.append('(');
            }
            sbA04.append("fbid");
            sbA04.append(" IN (SELECT DISTINCT ");
            C275219w c275219w = AbstractC33607FsQ.A00;
            sbA04.append(c275219w);
            sbA04.append(" FROM ");
            sbA04.append("name_index");
            sbA04.append(" WHERE ");
            C208909wL c208909wL = this.A03;
            String strJoin = TextUtils.join(".", c208909wL.A00(str));
            C24750yX.A0C(strJoin);
            C275219w c275219w2 = AbstractC33607FsQ.A01;
            sbA04.append(c275219w2);
            sbA04.append(" LIKE ? )");
            builder.add((Object) AbstractC10760Rg.A0Z(strJoin, "%"));
            if (zContains) {
                sbA04.append(" OR ");
                sbA04.append("fbid");
                sbA04.append(" IN (");
                ImmutableList immutableListA00 = c208909wL.A00(str);
                int size = immutableListA00.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    sbA04.append("SELECT ");
                    sbA04.append(c275219w);
                    AnonymousClass001.A1F(" FROM ", "name_index", " WHERE ", sbA04);
                    sbA04.append(c275219w2);
                    sbA04.append(" LIKE ? GROUP BY ");
                    sbA04.append(c275219w);
                    builder.add((Object) AbstractC10760Rg.A0Z(C18N.A0w(immutableListA00, size), "%"));
                    if (size == 0) {
                        break;
                    }
                    sbA04.append(" INTERSECT ");
                }
                sbA04.append(')');
                sbA04.append(')');
            }
            if (i > 0) {
                sbA04.append(" LIMIT ?");
                builder.add((Object) String.valueOf(i));
            }
            String string = sbA04.toString();
            String[] strArrA1b = C18O.A1b(builder.build(), 0);
            try {
                C7E3 c7e3 = this.A01;
                cursorRawQuery = c7e3.get().rawQuery(string, strArrA1b);
                if (cursorRawQuery != null) {
                    try {
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        AbstractC50880OgH abstractC50880OgHA03 = A03(cursorRawQuery, c7e3.get());
                        if (cursorRawQuery.moveToFirst()) {
                            do {
                                builder2.add((Object) A02(cursorRawQuery, abstractC50880OgHA03));
                            } while (cursorRawQuery.moveToNext());
                        }
                        immutableListM410of2 = builder2.build();
                        cursorRawQuery.close();
                    } finally {
                        try {
                            cursorRawQuery.close();
                        } catch (Throwable th) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th);
                        }
                    }
                }
            } catch (RuntimeException e2) {
                C18960nH.A0H("SearchCacheDb", "Exception indexing search cache", e2);
            }
        } catch (Exception e3) {
            C18960nH.A0H("SearchCacheDb", "Exception searching cache", e3);
        }
        C30376EKi c30376EKi = this.A05;
        C18O.A12(c30376EKi.A00);
        try {
            StringBuilder sb = new StringBuilder("SELECT ");
            String[] strArr = AbstractC33635Fsu.A03;
            int i2 = 0;
            do {
                sb.append(strArr[i2]);
                if (i2 == 28) {
                    break;
                }
                sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                i2++;
            } while (i2 < 29);
            sb.append(" FROM ");
            sb.append("recent_search_items");
            sb.append(" WHERE ");
            ImmutableList.Builder builder3 = ImmutableList.builder();
            C6GI c6gi2 = immutableSet.isEmpty() ? null : new C6GI("item_type", ImmutableList.copyOf((Collection) new C36721iF(new H75(11), immutableSet)));
            if (c6gi2 != null) {
                sb.append(c6gi2.A01());
                sb.append(" AND ");
                String[] strArrA022 = c6gi2.A02();
                for (String str3 : strArrA022) {
                    builder3.add((Object) str3);
                }
            }
            sb.append("fbid");
            sb.append(" IN (SELECT DISTINCT ");
            sb.append(AbstractC33608FsR.A00);
            sb.append(" FROM ");
            sb.append("recent_search_name_index");
            sb.append(" WHERE ");
            String strJoin2 = TextUtils.join(".", c30376EKi.A07.A00(str));
            C24750yX.A0C(strJoin2);
            sb.append(AbstractC33608FsR.A01);
            sb.append(" LIKE ? )");
            builder3.add((Object) AbstractC10760Rg.A0Z(strJoin2, "%"));
            if (i > 0) {
                sb.append(" LIMIT ?");
                builder3.add((Object) String.valueOf(i));
            }
            cursorRawQuery = c30376EKi.A04.get().rawQuery(sb.toString(), C18O.A1b(builder3.build(), 0));
            try {
                ImmutableList.Builder builder4 = ImmutableList.builder();
                while (cursorRawQuery.moveToNext()) {
                    builder4.add((Object) C30376EKi.A00(cursorRawQuery));
                }
                immutableListM410of = builder4.build();
                cursorRawQuery.close();
            } finally {
            }
        } catch (Exception e4) {
            C18960nH.A0S("RecentSearchDb#search", e4, "Exception searching recents");
            immutableListM410of = ImmutableList.m410of();
        }
        return (immutableListM410of2.isEmpty() && immutableListM410of.isEmpty()) ? ImmutableList.m410of() : !immutableListM410of2.isEmpty() ? !immutableListM410of.isEmpty() ? ECH.A0n(immutableListM410of2, immutableListM410of) : immutableListM410of2 : immutableListM410of;
    }

    public final ImmutableList A08(ImmutableList immutableList) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C18O.A12(this.A00);
        C6GI c6gi = new C6GI("fbid", immutableList);
        C7E3 c7e3 = this.A01;
        Cursor cursorQuery = c7e3.get().query("search_items", AbstractC33635Fsu.A02, c6gi.A01(), c6gi.A02(), null, null, null, String.valueOf(immutableList.size()));
        try {
            ImmutableList.Builder builder = ImmutableList.builder();
            AbstractC50880OgH abstractC50880OgHA03 = A03(cursorQuery, c7e3.get());
            if (cursorQuery.moveToFirst()) {
                do {
                    builder.add((Object) A02(cursorQuery, abstractC50880OgHA03));
                } while (cursorQuery.moveToNext());
            }
            ImmutableList immutableListBuild = builder.build();
            cursorQuery.close();
            return immutableListBuild;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public void A09(FbUserSession fbUserSession) {
        int i;
        C7E3 c7e3 = this.A01;
        SQLiteDatabase sQLiteDatabase = c7e3.get();
        try {
            try {
                try {
                    StringBuilder sbA04 = A04();
                    sbA04.append("fbid");
                    sbA04.append(" NOT IN (SELECT DISTINCT ");
                    sbA04.append(AbstractC33607FsQ.A00);
                    sbA04.append(" FROM ");
                    sbA04.append("name_index");
                    Cursor cursorRawQuery = c7e3.get().rawQuery(AnonymousClass001.A0e(")", sbA04), null);
                    if (cursorRawQuery != null) {
                        try {
                            AbstractC058503g.A01(sQLiteDatabase, -318221352);
                            AbstractC50880OgH abstractC50880OgHA03 = A03(cursorRawQuery, sQLiteDatabase);
                            cursorRawQuery.moveToPosition(-1);
                            while (cursorRawQuery.moveToNext()) {
                                C34181GBe c34181GBeA02 = A02(cursorRawQuery, abstractC50880OgHA03);
                                A05(sQLiteDatabase, fbUserSession, this, c34181GBeA02);
                                if (c34181GBeA02.A07 == EnumC32503FMv.A09) {
                                    ImmutableList immutableList = c34181GBeA02.A09;
                                    if (C0DB.A00(immutableList)) {
                                        C4GG it = immutableList.iterator();
                                        while (it.hasNext()) {
                                            A05(sQLiteDatabase, fbUserSession, this, (C34181GBe) it.next());
                                        }
                                    }
                                }
                            }
                            C18N.A1I(C18P.A0V(this.A02.A00), C34590Gc1.A01, true);
                            sQLiteDatabase.setTransactionSuccessful();
                            cursorRawQuery.close();
                        } catch (Throwable th) {
                            try {
                                cursorRawQuery.close();
                            } catch (Throwable th2) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            }
                            throw th;
                        }
                    }
                } catch (Exception e) {
                    C18960nH.A0H("SearchCacheDb", "Exception indexing search cache", e);
                    if (!sQLiteDatabase.inTransaction()) {
                        return;
                    } else {
                        i = -1307631026;
                    }
                }
            } catch (RuntimeException e2) {
                C18960nH.A0H("SearchCacheDb", "Exception indexing search cache", e2);
            }
            if (sQLiteDatabase.inTransaction()) {
                i = 1612284050;
                AbstractC058503g.A03(sQLiteDatabase, i);
            }
        } catch (Throwable th3) {
            if (sQLiteDatabase.inTransaction()) {
                AbstractC058503g.A03(sQLiteDatabase, 553125176);
            }
            throw th3;
        }
    }
}
