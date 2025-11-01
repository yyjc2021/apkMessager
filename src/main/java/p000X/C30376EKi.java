package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.EKi */
/* loaded from: classes7.dex */
public final class C30376EKi implements InterfaceC90424Jx {
    public static final String A09;
    public final C0M4 A02;
    public final C0M4 A08;
    public final C0M4 A00 = C271818c.A00(16424);
    public final C0M4 A01 = AbstractC93744aC.A0H();
    public final C7E3 A04 = (C7E3) C272118f.A01(100114);
    public final GJV A06 = (GJV) AbstractC272018e.A05(99296);
    public final C208909wL A07 = (C208909wL) C272118f.A01(67496);
    public final G8V A03 = (G8V) C272118f.A01(99162);
    public final G8W A05 = (G8W) C272118f.A01(98562);

    static {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("delete from recent_search_items where ");
        C275219w c275219w = AbstractC33641Ft2.A09;
        sbA0k.append(c275219w);
        sbA0k.append(" in (select ");
        sbA0k.append(c275219w);
        sbA0k.append(" from ");
        sbA0k.append("recent_search_items");
        sbA0k.append(" order by ");
        sbA0k.append(AbstractC33641Ft2.A0P);
        sbA0k.append(" asc limit MAX(0, (select count(*) from ");
        sbA0k.append("recent_search_items");
        A09 = AnonymousClass001.A0e(") - ?));", sbA0k);
    }

    public C30376EKi() {
        C271818c c271818cA00 = C271818c.A00(67668);
        this.A08 = c271818cA00;
        this.A02 = C271818c.A00(16433);
        ((C476427v) c271818cA00.get()).A01(this);
    }

    public static C34181GBe A00(Cursor cursor) throws JSONException {
        ImmutableList immutableListM410of;
        String strA01 = AbstractC33641Ft2.A09.A01(cursor);
        EnumC32503FMv enumC32503FMvA00 = AbstractC34391GLo.A00(AbstractC33641Ft2.A0M.A00(cursor));
        String strA012 = AbstractC33641Ft2.A0E.A01(cursor);
        EnumC52332Tp enumC52332Tp = strA012 != null ? (EnumC52332Tp) EnumHelper.A00(strA012, EnumC52332Tp.A0E) : EnumC52332Tp.A0E;
        long jA02 = cursor.isNull(cursor.getColumnIndexOrThrow("flags")) ? 0L : ECH.A02(cursor, "flags");
        if (enumC32503FMvA00 == EnumC32503FMv.A09 || AbstractC34391GLo.A01(enumC32503FMvA00) || enumC32503FMvA00 == EnumC32503FMv.A0B) {
            String strA013 = AbstractC33641Ft2.A0D.A01(cursor);
            if (strA013 == null) {
                C18960nH.A0G("RecentSearchGroupParticipantBlobConverter", "convertBlobToGroupParticipants() provided a null blob");
                immutableListM410of = ImmutableList.m410of();
            } else {
                try {
                    JSONArray jSONArray = new JSONArray(strA013);
                    int length = jSONArray.length();
                    if (length == 0) {
                        C18960nH.A0G("RecentSearchGroupParticipantBlobConverter", "convertBlobToGroupParticipants() got an empty array from blob");
                        immutableListM410of = ImmutableList.m410of();
                    } else {
                        ImmutableList.Builder builder = ImmutableList.builder();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String string = jSONObject.getString("fbid");
                            builder.add((Object) AbstractC34256GFa.A00(AbstractC33156Fkt.A00(jSONObject.getInt("admin_type")), EnumC32503FMv.A0A, C2LF.A00(Integer.valueOf(jSONObject.getInt("restriction_type"))), string, jSONObject.getString("display_name"), null, null, null, 0L));
                        }
                        immutableListM410of = builder.build();
                    }
                } catch (JSONException e) {
                    C18960nH.A0S("RecentSearchGroupParticipantBlobConverter", e, "convertBlobToGroupParticipants() threw a JSONException");
                    immutableListM410of = ImmutableList.m410of();
                }
            }
        } else {
            immutableListM410of = null;
        }
        long jA022 = ECH.A02(cursor, "community_group_id");
        boolean zA1O = ECJ.A1O(cursor, AbstractC33641Ft2.A0K);
        boolean zA1O2 = ECJ.A1O(cursor, AbstractC33641Ft2.A0L);
        boolean zA1O3 = ECJ.A1O(cursor, AbstractC33641Ft2.A0C);
        boolean zA1O4 = ECJ.A1O(cursor, AbstractC33641Ft2.A0F);
        boolean zA1O5 = ECJ.A1O(cursor, AbstractC33641Ft2.A0J);
        C2MG c2mgA00 = AbstractC33156Fkt.A00(Ft1.A01.A00(cursor));
        String strA014 = AbstractC33641Ft2.A0G.A01(cursor);
        boolean zA1O6 = ECJ.A1O(cursor, AbstractC33641Ft2.A0I);
        C06D.A02(strA01);
        int columnIndex = cursor.getColumnIndex("msys_thread_pk");
        String string2 = (columnIndex == -1 || cursor.isNull(columnIndex)) ? null : Long.toString(cursor.getLong(columnIndex));
        String strA015 = AbstractC33641Ft2.A08.A01(cursor);
        String strA016 = AbstractC33641Ft2.A0A.A01(cursor);
        String strA017 = AbstractC33641Ft2.A0N.A01(cursor);
        String strA018 = AbstractC33641Ft2.A0S.A01(cursor);
        String strA019 = AbstractC33641Ft2.A0R.A01(cursor);
        boolean zA1O7 = ECJ.A1O(cursor, AbstractC33641Ft2.A02);
        return new C34181GBe(enumC52332Tp, c2mgA00, enumC32503FMvA00, C2LF.A00(Integer.valueOf(AbstractC33641Ft2.A0T.A00(cursor))), immutableListM410of, strA01, string2, strA015, strA016, strA017, strA018, strA019, AbstractC33641Ft2.A06.A01(cursor), AbstractC33641Ft2.A07.A01(cursor), strA014, jA02, jA022, ECH.A02(cursor, "capabilities_1"), ECH.A02(cursor, "capabilities_2"), ECH.A02(cursor, "activity_id"), zA1O7, ECJ.A1O(cursor, AbstractC33641Ft2.A0H), zA1O, zA1O2, zA1O3, zA1O4, zA1O5, zA1O6);
    }

    public static void A01(SQLiteDatabase sQLiteDatabase, FbUserSession fbUserSession, C34181GBe c34181GBe, GJV gjv) {
        ContentValues contentValuesA0A = AbstractC93734aB.A0A();
        C4GG it = gjv.A01(fbUserSession, c34181GBe).iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            contentValuesA0A.put("name_index_fbid", c34181GBe.A0D);
            contentValuesA0A.put("normalized_name_token", strA0h);
            AbstractC058503g.A00(-187157169);
            sQLiteDatabase.insertWithOnConflict("recent_search_name_index", null, contentValuesA0A, 4);
            AbstractC058503g.A00(10426713);
            contentValuesA0A.clear();
        }
    }

    public final synchronized boolean A02(ImmutableList immutableList) {
        C18O.A12(this.A00);
        SQLiteDatabase sQLiteDatabase = this.A04.get();
        try {
            try {
                AbstractC058503g.A01(sQLiteDatabase, 115601608);
                immutableList.size();
                AbstractC93754aD.A16(sQLiteDatabase, new C6GI("fbid", immutableList), "recent_search_items");
                sQLiteDatabase.setTransactionSuccessful();
                try {
                    AbstractC058503g.A03(sQLiteDatabase, -104939792);
                } catch (Exception e) {
                    C18960nH.A0J("RecentSearchDb#deleteRecentSearch", "Exception ending transaction", e);
                }
                this.A03.A00();
            } finally {
            }
        } catch (Exception e2) {
            C18960nH.A0J("RecentSearchDb#deleteRecentSearch", "Exception storing items", e2);
            try {
                AbstractC058503g.A03(sQLiteDatabase, 910520763);
            } catch (Exception e3) {
                C18960nH.A0J("RecentSearchDb#deleteRecentSearch", "Exception ending transaction", e3);
            }
            this.A03.A00();
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        c476527w.A00(47);
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVr(C4GI c4gi) {
        if (c4gi.AVp() == 47) {
            final C34815Gfp c34815Gfp = (C34815Gfp) c4gi;
            synchronized (this) {
                ((AnonymousClass469) this.A02.get()).execute(new Runnable() { // from class: X.HCq
                    public static final String __redex_internal_original_name = "RecentSearchDb$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        C30376EKi c30376EKi = this.A00;
                        C34815Gfp c34815Gfp2 = c34815Gfp;
                        C18O.A12(c30376EKi.A00);
                        SQLiteDatabase sQLiteDatabase = c30376EKi.A04.get();
                        try {
                            try {
                                AbstractC058503g.A01(sQLiteDatabase, -771603706);
                                String[] strArr = {c34815Gfp2.A01 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT, c34815Gfp2.A00};
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("update recent_search_items set ");
                                sbA0k.append(AbstractC33641Ft2.A0H);
                                sbA0k.append(" = ? where ");
                                sbA0k.append(AbstractC33641Ft2.A09);
                                String strA0e = AnonymousClass001.A0e(" = ?", sbA0k);
                                AbstractC058503g.A00(1053069735);
                                sQLiteDatabase.execSQL(strA0e, strArr);
                                AbstractC058503g.A00(1556216086);
                                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                sbA0k2.append("update search_items set ");
                                sbA0k2.append(Ft1.A0H);
                                sbA0k2.append(" = ? where ");
                                sbA0k2.append(Ft1.A0A);
                                String strA0e2 = AnonymousClass001.A0e(" = ?", sbA0k2);
                                AbstractC058503g.A00(-1763979739);
                                sQLiteDatabase.execSQL(strA0e2, strArr);
                                AbstractC058503g.A00(803374661);
                                sQLiteDatabase.setTransactionSuccessful();
                                i = -808021750;
                            } catch (Exception e) {
                                C18960nH.A0J("RecentSearchDb#updateRecentSearch", "Exception updating items", e);
                                i = -862614352;
                            }
                            try {
                                AbstractC058503g.A03(sQLiteDatabase, i);
                            } catch (Exception e2) {
                                C18960nH.A0J("RecentSearchDb#updateRecentSearch", "Exception updating transaction", e2);
                            }
                            c30376EKi.A05.A00(c34815Gfp2.A00, Boolean.valueOf(c34815Gfp2.A01));
                            c30376EKi.A03.A00();
                        } catch (Throwable th) {
                            try {
                                AbstractC058503g.A03(sQLiteDatabase, -1214250964);
                            } catch (Exception e3) {
                                C18960nH.A0J("RecentSearchDb#updateRecentSearch", "Exception updating transaction", e3);
                            }
                            c30376EKi.A05.A00(c34815Gfp2.A00, Boolean.valueOf(c34815Gfp2.A01));
                            c30376EKi.A03.A00();
                            throw th;
                        }
                    }
                });
            }
        }
    }

    public void finalize() {
        int iA03 = C0DX.A03(1889568153);
        try {
            ((C476427v) this.A08.get()).A02(this);
            C0DX.A09(667194966, iA03);
        } catch (Throwable th) {
            C0DX.A09(2014695090, iA03);
            throw th;
        }
    }
}
