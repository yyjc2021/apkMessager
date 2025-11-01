package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.database.sqlite.SQLiteStatement;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.stickers.model.AvatarStickerMetadata;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerCapabilities;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.model.StickerTag;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.6m9 */
/* loaded from: classes4.dex */
public final class C142846m9 {
    public static final ImmutableMap A03;
    public static final String A04;
    public static final String A05;
    public static final String A06;
    public static final String[] A07 = {AbstractC10760Rg.A0Z("sticker_packs.", "id"), "name", "artist", "description", "thumbnail", "thumbnail_disk_uri", "preview_uri", "tab_icon_uri", "price", "updated_time", "hasAssets", "is_auto_downloadable", "is_comments_capable", "is_composer_capable", "is_messenger_capable", "is_featured", "is_promoted", "in_sticker_tray", "copyrights", "sticker_id_list", "is_sms_capable", "is_posts_capable", "is_montage_capable", "is_messenger_kids_capable", "is_ghost_pack", "is_invalid_pack", "can_download"};
    public final C143306mu A00;
    public final C140156h9 A01;
    public final C143296mt A02;

    static {
        ImmutableMap immutableMapM427of = ImmutableMap.m427of((Object) EnumC142416lP.A04, (Object) 0, (Object) EnumC142416lP.A05, (Object) 1, (Object) EnumC142416lP.A03, (Object) 2, (Object) EnumC142416lP.A02, (Object) 3);
        C24750yX.A0C(immutableMapM427of);
        A03 = immutableMapM427of;
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ");
        sb.append("pack_id");
        sb.append(" FROM stickers WHERE ");
        sb.append(AbstractC142856mA.A01);
        sb.append(" = ?");
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("INSERT OR REPLACE INTO sticker_asserts (");
        sb2.append("sticker_id");
        sb2.append(", ");
        sb2.append("type");
        sb2.append(", ");
        sb2.append("pack_id");
        sb2.append(", ");
        sb2.append("_data");
        sb2.append(", ");
        sb2.append("mime_type");
        sb2.append(") VALUES (?, ?, (%s), ?, ?)");
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(sb2.toString(), string);
        C24750yX.A0C(strLocaleSafe);
        A06 = strLocaleSafe;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("SELECT s.");
        sb3.append("id");
        sb3.append(" as sticker_id, s.");
        sb3.append("pack_id");
        sb3.append(" as sticker_pack_id, s.");
        sb3.append("label");
        sb3.append(" as label, s.");
        sb3.append(TraceFieldType.Uri);
        sb3.append(" as static_uri, s.");
        sb3.append("animated_uri");
        sb3.append(" as animated_uri, s.");
        sb3.append("keyframe2_uri");
        sb3.append(" as keyframe2_uri, s.");
        sb3.append("lottie_uri");
        sb3.append(" as lottie_uri, s.");
        sb3.append("preview_uri");
        sb3.append(" as preview_uri, s.");
        sb3.append("is_comments_capable");
        sb3.append(" as is_comments_capable, s.");
        sb3.append("is_composer_capable");
        sb3.append(" as is_composer_capable, s.");
        sb3.append("is_messenger_capable");
        sb3.append(" as is_messenger_capable, s.");
        sb3.append("is_sms_capable");
        sb3.append(" as is_sms_capable, s.");
        sb3.append("is_posts_capable");
        sb3.append(" as is_posts_capable, s.");
        sb3.append("is_montage_capable");
        sb3.append(" as is_montage_capable, s.");
        sb3.append("is_messenger_kids_capable");
        sb3.append(" as is_messenger_kids_capable, s.");
        sb3.append("sticker_type");
        sb3.append(" as sticker_type, ");
        sb3.append("is_avatar_studio_sticker");
        sb3.append(" as is_avatar_studio_sticker, static_assets.");
        sb3.append("_data");
        sb3.append(" as static_asset, animated_assets.");
        sb3.append("_data");
        sb3.append(" as animated_asset, preview_assets.");
        sb3.append("_data");
        sb3.append(" as preview_asset FROM stickers AS s LEFT OUTER JOIN sticker_asserts as static_assets ON (static_assets.");
        sb3.append("type");
        sb3.append(" = '");
        sb3.append(EnumC142866mB.A05.dbName);
        sb3.append("' AND static_assets.");
        sb3.append("sticker_id");
        sb3.append(" = s.");
        sb3.append("id");
        sb3.append(") LEFT OUTER JOIN sticker_asserts as animated_assets ON (animated_assets.");
        sb3.append("type");
        sb3.append(" = '");
        sb3.append(EnumC142866mB.A03.dbName);
        sb3.append("' AND animated_assets.");
        sb3.append("sticker_id");
        sb3.append(" = s.");
        sb3.append("id");
        sb3.append(") LEFT OUTER JOIN sticker_asserts as preview_assets ON (preview_assets.");
        sb3.append("type");
        sb3.append(" = '");
        sb3.append(EnumC142866mB.A04.dbName);
        sb3.append("' AND preview_assets.");
        sb3.append("sticker_id");
        sb3.append(" = s.");
        sb3.append("id");
        sb3.append(") ");
        A05 = sb3.toString();
        A04 = AbstractC10760Rg.A0k("select * FROM sticker_suggestions_rule_model WHERE ", "locale", " = ? ");
    }

    public C142846m9(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        C140156h9 c140156h9 = (C140156h9) C1C7.A02(null, fbUserSession, 66704);
        C143296mt c143296mt = (C143296mt) C272118f.A01(66702);
        C143306mu c143306mu = (C143306mu) AbstractC272018e.A05(66703);
        this.A01 = c140156h9;
        this.A02 = c143296mt;
        this.A00 = c143306mu;
    }

    public static final int A00(EnumC142416lP enumC142416lP) {
        Number number = (Number) A03.get(enumC142416lP);
        if (number != null) {
            return number.intValue();
        }
        throw AnonymousClass002.A05(enumC142416lP, "Unknown sticker pack type ", AnonymousClass001.A0k());
    }

    private final ContentValues A01(StickerPack stickerPack) {
        String string;
        String string2;
        ImmutableList immutableList = stickerPack.A08;
        if (immutableList == null) {
            string = null;
        } else {
            C38941mF c38941mF = C38941mF.A00;
            C77173i9 c77173i9 = new C77173i9(c38941mF);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                c2l6A0w.A0r("id", strA0h);
                c77173i9.A0h(c2l6A0w);
            }
            string = c77173i9.toString();
        }
        ContentValues contentValuesA0A = AbstractC93734aB.A0A();
        contentValuesA0A.put("id", stickerPack.A0B);
        contentValuesA0A.put("name", stickerPack.A0C);
        contentValuesA0A.put("artist", stickerPack.A09);
        String str = stickerPack.A0A;
        contentValuesA0A.put("description", str);
        contentValuesA0A.put("thumbnail", AbstractC93754aD.A0s(stickerPack.A05));
        contentValuesA0A.put("thumbnail_disk_uri", AbstractC93754aD.A0s(stickerPack.A04));
        contentValuesA0A.put("preview_uri", AbstractC93754aD.A0s(stickerPack.A02));
        contentValuesA0A.put("tab_icon_uri", AbstractC93754aD.A0s(stickerPack.A03));
        contentValuesA0A.put("description", str);
        C18N.A1B(contentValuesA0A, "price", stickerPack.A00);
        AbstractC93744aC.A15(contentValuesA0A, "updated_time", stickerPack.A01);
        AbstractC93744aC.A16(contentValuesA0A, "hasAssets", stickerPack.A0E);
        C18N.A1B(contentValuesA0A, "is_auto_downloadable", stickerPack.A0F ? 1 : 0);
        C18N.A1B(contentValuesA0A, "is_featured", stickerPack.A0G ? 1 : 0);
        C18N.A1B(contentValuesA0A, "is_promoted", stickerPack.A0K ? 1 : 0);
        C18N.A1B(contentValuesA0A, "in_sticker_tray", stickerPack.A0I ? 1 : 0);
        ImmutableList immutableList2 = stickerPack.A07;
        if (immutableList2 == null) {
            string2 = null;
        } else {
            C77173i9 c77173i92 = new C77173i9(C38941mF.A00);
            Iterator<E> it2 = immutableList2.iterator();
            while (it2.hasNext()) {
                c77173i92.A0i(AnonymousClass001.A0h(it2));
            }
            string2 = c77173i92.toString();
        }
        contentValuesA0A.put("copyrights", string2);
        contentValuesA0A.put("sticker_id_list", string);
        StickerCapabilities stickerCapabilities = stickerPack.A06;
        AbstractC93754aD.A12(contentValuesA0A, stickerCapabilities.A00, "is_comments_capable");
        AbstractC93754aD.A12(contentValuesA0A, stickerCapabilities.A01, "is_composer_capable");
        AbstractC93754aD.A12(contentValuesA0A, stickerCapabilities.A02, "is_messenger_capable");
        AbstractC93754aD.A12(contentValuesA0A, stickerCapabilities.A06, "is_sms_capable");
        AbstractC93754aD.A12(contentValuesA0A, stickerCapabilities.A05, "is_posts_capable");
        AbstractC93754aD.A12(contentValuesA0A, stickerCapabilities.A04, "is_montage_capable");
        AbstractC93754aD.A12(contentValuesA0A, stickerCapabilities.A03, "is_messenger_kids_capable");
        C18N.A1B(contentValuesA0A, "is_ghost_pack", stickerPack.A0H ? 1 : 0);
        C18N.A1B(contentValuesA0A, "is_invalid_pack", stickerPack.A0J ? 1 : 0);
        C18N.A1B(contentValuesA0A, "can_download", stickerPack.A0D ? 1 : 0);
        return contentValuesA0A;
    }

    private final StickerPack A02(Cursor cursor) throws IllegalArgumentException, AbstractC79203mA {
        ImmutableList immutableListBuild;
        ImmutableList immutableListA01;
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow("id");
        int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("name");
        int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("artist");
        int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("description");
        int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow("thumbnail");
        int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow("thumbnail_disk_uri");
        int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow("preview_uri");
        int columnIndexOrThrow8 = cursor.getColumnIndexOrThrow("tab_icon_uri");
        int columnIndexOrThrow9 = cursor.getColumnIndexOrThrow("price");
        int columnIndexOrThrow10 = cursor.getColumnIndexOrThrow("updated_time");
        int columnIndexOrThrow11 = cursor.getColumnIndexOrThrow("hasAssets");
        int columnIndexOrThrow12 = cursor.getColumnIndexOrThrow("is_auto_downloadable");
        int columnIndexOrThrow13 = cursor.getColumnIndexOrThrow("is_featured");
        int columnIndexOrThrow14 = cursor.getColumnIndexOrThrow("is_promoted");
        int columnIndexOrThrow15 = cursor.getColumnIndexOrThrow("in_sticker_tray");
        int columnIndexOrThrow16 = cursor.getColumnIndexOrThrow("copyrights");
        int columnIndexOrThrow17 = cursor.getColumnIndexOrThrow("sticker_id_list");
        int columnIndexOrThrow18 = cursor.getColumnIndexOrThrow("is_comments_capable");
        int columnIndexOrThrow19 = cursor.getColumnIndexOrThrow("is_composer_capable");
        int columnIndexOrThrow20 = cursor.getColumnIndexOrThrow("is_messenger_capable");
        int columnIndexOrThrow21 = cursor.getColumnIndexOrThrow("is_sms_capable");
        int columnIndexOrThrow22 = cursor.getColumnIndexOrThrow("is_posts_capable");
        int columnIndexOrThrow23 = cursor.getColumnIndexOrThrow("is_montage_capable");
        int columnIndexOrThrow24 = cursor.getColumnIndexOrThrow("is_messenger_kids_capable");
        int columnIndexOrThrow25 = cursor.getColumnIndexOrThrow("is_ghost_pack");
        int columnIndexOrThrow26 = cursor.getColumnIndexOrThrow("is_invalid_pack");
        int columnIndexOrThrow27 = cursor.getColumnIndexOrThrow("can_download");
        String string = cursor.getString(columnIndexOrThrow);
        C143296mt c143296mt = this.A02;
        String string2 = cursor.getString(columnIndexOrThrow16);
        if (string2 == null || string2.length() == 0) {
            immutableListBuild = null;
        } else {
            AbstractC38141kx abstractC38141kxA0F = c143296mt.A00.A0F(string2);
            ImmutableList.Builder builder = ImmutableList.builder();
            int iA08 = abstractC38141kxA0F.A08();
            for (int i = 0; i < iA08; i++) {
                builder.add((Object) abstractC38141kxA0F.A0E(i).A0L());
            }
            immutableListBuild = builder.build();
        }
        String string3 = cursor.getString(columnIndexOrThrow17);
        if (string3 == null || string3.length() == 0) {
            immutableListA01 = null;
        } else {
            AbstractC38141kx abstractC38141kxA0F2 = c143296mt.A00.A0F(string3);
            C24750yX.A0F(abstractC38141kxA0F2);
            ImmutableList.Builder builder2 = ImmutableList.builder();
            int iA082 = abstractC38141kxA0F2.A08();
            for (int i2 = 0; i2 < iA082; i2++) {
                String strA0r = AbstractC93754aD.A0r(abstractC38141kxA0F2.A0E(i2), "id");
                if (strA0r != null) {
                    builder2.add((Object) strA0r);
                }
            }
            immutableListA01 = C1C4.A01(builder2);
        }
        String string4 = cursor.getString(columnIndexOrThrow6);
        String string5 = cursor.getString(columnIndexOrThrow8);
        StickerCapabilities stickerCapabilitiesA01 = AbstractC1718680i.A01(TriState.fromDbValue(cursor.getInt(columnIndexOrThrow18)), TriState.fromDbValue(cursor.getInt(columnIndexOrThrow19)), TriState.fromDbValue(cursor.getInt(columnIndexOrThrow20)), TriState.fromDbValue(cursor.getInt(columnIndexOrThrow24)), TriState.fromDbValue(cursor.getInt(columnIndexOrThrow23)), TriState.fromDbValue(cursor.getInt(columnIndexOrThrow22)), TriState.fromDbValue(cursor.getInt(columnIndexOrThrow21)));
        AbstractC93754aD.A1J(string);
        String string6 = cursor.getString(columnIndexOrThrow2);
        String string7 = cursor.getString(columnIndexOrThrow3);
        String string8 = cursor.getString(columnIndexOrThrow4);
        String string9 = cursor.getString(columnIndexOrThrow5);
        Uri uriA04 = string9 != null ? C0C4.A04(string9) : null;
        Uri uriA042 = string4 != null ? C0C4.A04(string4) : null;
        String string10 = cursor.getString(columnIndexOrThrow7);
        return new StickerPack(string10 != null ? C0C4.A04(string10) : null, string5 != null ? C0C4.A04(string5) : null, uriA042, uriA04, stickerCapabilitiesA01, string7, string8, string, string6, immutableListBuild, immutableListA01, cursor.getInt(columnIndexOrThrow9), cursor.getInt(columnIndexOrThrow10), AnonymousClass001.A1P(cursor.getInt(columnIndexOrThrow27), 1), AnonymousClass001.A1P(cursor.getInt(columnIndexOrThrow11), 1), AnonymousClass001.A1P(cursor.getInt(columnIndexOrThrow12), 1), AnonymousClass001.A1P(cursor.getInt(columnIndexOrThrow13), 1), AnonymousClass001.A1P(cursor.getInt(columnIndexOrThrow25), 1), cursor.getInt(columnIndexOrThrow15) == 1, AnonymousClass001.A1P(cursor.getInt(columnIndexOrThrow26), 1), AnonymousClass001.A1P(cursor.getInt(columnIndexOrThrow14), 1));
    }

    public static final void A03(C142846m9 c142846m9, Collection collection) {
        C6GI c6gi = new C6GI("sticker_id", collection);
        SQLiteDatabase sQLiteDatabaseA0E = AbstractC93734aB.A0E(c142846m9);
        AbstractC058503g.A01(sQLiteDatabaseA0E, 624024444);
        try {
            try {
                AbstractC93754aD.A16(sQLiteDatabaseA0E, c6gi, "sticker_asserts");
                sQLiteDatabaseA0E.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabaseA0E, 1423556537);
            } catch (Exception e) {
                C18960nH.A06(C142846m9.class, "error deleting old assets files.", e);
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabaseA0E, -1797119802);
            throw th;
        }
    }

    private final void A04(EnumC142416lP enumC142416lP, List list) {
        SQLiteDatabase sQLiteDatabase;
        int i;
        C140156h9 c140156h9 = this.A01;
        SQLiteDatabase sQLiteDatabase2 = c140156h9.get();
        C38171l0 c38171l0 = new C38171l0("type", String.valueOf(A00(enumC142416lP)));
        AbstractC058503g.A01(sQLiteDatabase2, -1294706790);
        try {
            Cursor cursorQuery = sQLiteDatabase2.query("pack_types", new String[]{"pack_order"}, c38171l0.A01(), c38171l0.A02(), null, null, AbstractC10760Rg.A0Z("pack_order", " DESC"));
            C24750yX.A0C(cursorQuery);
            long j = cursorQuery.moveToFirst() ? cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("pack_order")) + 1 : 0L;
            cursorQuery.close();
            for (StickerPack stickerPack : AbstractC29301Ir.A05(list)) {
                if (A05(this, enumC142416lP, stickerPack.A0B)) {
                    sQLiteDatabase = c140156h9.get();
                    AbstractC058503g.A01(sQLiteDatabase, -593430578);
                    ContentValues contentValuesA01 = A01(stickerPack);
                    AbstractC058503g.A00(-701675056);
                    sQLiteDatabase.replaceOrThrow("sticker_packs", null, contentValuesA01);
                    AbstractC058503g.A00(1185240202);
                    sQLiteDatabase.setTransactionSuccessful();
                    AbstractC058503g.A03(sQLiteDatabase, -1474645629);
                } else {
                    int iA00 = A00(enumC142416lP);
                    sQLiteDatabase = c140156h9.get();
                    AbstractC058503g.A01(sQLiteDatabase, -619541328);
                    try {
                        ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                        C18N.A1B(contentValuesA0A, "type", iA00);
                        contentValuesA0A.put("id", stickerPack.A0B);
                        AbstractC93744aC.A15(contentValuesA0A, "pack_order", j);
                        AbstractC058503g.A00(437796523);
                        sQLiteDatabase.insertOrThrow("pack_types", null, contentValuesA0A);
                        AbstractC058503g.A00(-978768181);
                        sQLiteDatabase.setTransactionSuccessful();
                        AbstractC058503g.A03(sQLiteDatabase, -503039025);
                        j++;
                        sQLiteDatabase = c140156h9.get();
                        AbstractC058503g.A01(sQLiteDatabase, -593430578);
                        try {
                            ContentValues contentValuesA012 = A01(stickerPack);
                            AbstractC058503g.A00(-701675056);
                            sQLiteDatabase.replaceOrThrow("sticker_packs", null, contentValuesA012);
                            AbstractC058503g.A00(1185240202);
                            sQLiteDatabase.setTransactionSuccessful();
                            AbstractC058503g.A03(sQLiteDatabase, -1474645629);
                        } catch (Throwable th) {
                            th = th;
                            i = -1597726728;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i = 869414784;
                    }
                }
                AbstractC058503g.A03(sQLiteDatabase, i);
                throw th;
            }
            sQLiteDatabase2.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabase2, 2022218977);
        } catch (Throwable th3) {
            AbstractC058503g.A03(sQLiteDatabase2, -726616124);
            throw th3;
        }
    }

    public static final boolean A05(C142846m9 c142846m9, EnumC142416lP enumC142416lP, String str) {
        C24750yX.A0G(str, 0);
        C101154nt c101154nt = new C101154nt();
        AbstractC93744aC.A1C(c101154nt, "type", String.valueOf(A00(enumC142416lP)));
        AbstractC93744aC.A1C(c101154nt, "id", str);
        SQLiteDatabase sQLiteDatabaseA0E = AbstractC93734aB.A0E(c142846m9);
        AbstractC058503g.A01(sQLiteDatabaseA0E, 222876330);
        Cursor cursorQuery = sQLiteDatabaseA0E.query("pack_types", null, c101154nt.A01(), c101154nt.A02(), null, null, null);
        C24750yX.A0C(cursorQuery);
        try {
            boolean zA1T = C18O.A1T(cursorQuery.getCount());
            sQLiteDatabaseA0E.setTransactionSuccessful();
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabaseA0E, 100507392);
            return zA1T;
        } catch (Throwable th) {
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabaseA0E, -32942305);
            throw th;
        }
    }

    public StickerPack A06(String str) {
        StickerPack stickerPackA02;
        C24750yX.A0G(str, 0);
        C38171l0 c38171l0 = new C38171l0("id", str);
        SQLiteDatabase sQLiteDatabaseA0E = AbstractC93734aB.A0E(this);
        AbstractC058503g.A01(sQLiteDatabaseA0E, -24068053);
        Cursor cursorQuery = sQLiteDatabaseA0E.query("sticker_packs", null, c38171l0.A01(), c38171l0.A02(), null, null, null);
        C24750yX.A0C(cursorQuery);
        try {
            if (cursorQuery.getCount() > 0) {
                cursorQuery.moveToNext();
                stickerPackA02 = A02(cursorQuery);
            } else {
                stickerPackA02 = null;
            }
            sQLiteDatabaseA0E.setTransactionSuccessful();
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabaseA0E, -2012852459);
            return stickerPackA02;
        } catch (Throwable th) {
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabaseA0E, 375959097);
            throw th;
        }
    }

    public ImmutableList A07() {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        SQLiteDatabase sQLiteDatabaseA0E = AbstractC93734aB.A0E(this);
        AbstractC058503g.A01(sQLiteDatabaseA0E, -345348889);
        Cursor cursorQuery = sQLiteDatabaseA0E.query("closed_download_preview_sticker_packs", null, null, null, null, null, null);
        C24750yX.A0C(cursorQuery);
        try {
            int columnIndex = cursorQuery.getColumnIndex("pack_id");
            while (cursorQuery.moveToNext()) {
                builderA0x.add((Object) cursorQuery.getString(columnIndex));
            }
            sQLiteDatabaseA0E.setTransactionSuccessful();
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabaseA0E, 1976633428);
            return C1C4.A01(builderA0x);
        } catch (Throwable th) {
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabaseA0E, 810117392);
            throw th;
        }
    }

    public ImmutableList A08() {
        SQLiteDatabase sQLiteDatabase = this.A01.get();
        AbstractC058503g.A01(sQLiteDatabase, -504685115);
        Cursor cursorQuery = sQLiteDatabase.query("recent_stickers", null, null, null, null, null, null);
        C24750yX.A0C(cursorQuery);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        try {
            if (cursorQuery.moveToFirst()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("list"));
                C143296mt c143296mt = this.A02;
                if (string != null && string.length() != 0) {
                    AbstractC38141kx abstractC38141kxA0F = c143296mt.A00.A0F(string);
                    if (abstractC38141kxA0F == null) {
                        C24750yX.A0F(abstractC38141kxA0F);
                    }
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C143476nB c143476nB = new C143476nB();
                    int iA08 = abstractC38141kxA0F.A08();
                    for (int i = 0; i < iA08; i++) {
                        AbstractC38141kx abstractC38141kxA0E = abstractC38141kxA0F.A0E(i);
                        if (abstractC38141kxA0E == null) {
                            C24750yX.A0F(abstractC38141kxA0E);
                        }
                        C24750yX.A0G(abstractC38141kxA0E, 0);
                        String strA0J = C0FA.A0J(abstractC38141kxA0E.A0G("id"), null);
                        String strA0J2 = C0FA.A0J(abstractC38141kxA0E.A0G("pack_id"), null);
                        String strA0J3 = C0FA.A0J(abstractC38141kxA0E.A0G("label"), null);
                        String strA0J4 = C0FA.A0J(abstractC38141kxA0E.A0G("avatar_sticker_template_id"), null);
                        String strA0J5 = C0FA.A0J(abstractC38141kxA0E.A0G("avatar_sticker_template_name"), null);
                        AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA0E.A0G(TraceFieldType.Uri);
                        C24750yX.A0C(abstractC38141kxA0G);
                        String strA0J6 = C0FA.A0J(abstractC38141kxA0G, null);
                        Uri uriA04 = strA0J6 != null ? C0C4.A04(strA0J6) : null;
                        AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA0E.A0G("disk_uri");
                        C24750yX.A0C(abstractC38141kxA0G2);
                        String strA0J7 = C0FA.A0J(abstractC38141kxA0G2, null);
                        Uri uriA042 = strA0J7 != null ? C0C4.A04(strA0J7) : null;
                        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kxA0E.A0G("animated_uri");
                        C24750yX.A0C(abstractC38141kxA0G3);
                        String strA0J8 = C0FA.A0J(abstractC38141kxA0G3, null);
                        Uri uriA043 = strA0J8 != null ? C0C4.A04(strA0J8) : null;
                        AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kxA0E.A0G("animated_disk_uri");
                        C24750yX.A0C(abstractC38141kxA0G4);
                        String strA0J9 = C0FA.A0J(abstractC38141kxA0G4, null);
                        Uri uriA044 = strA0J9 != null ? C0C4.A04(strA0J9) : null;
                        AbstractC38141kx abstractC38141kxA0G5 = abstractC38141kxA0E.A0G("preview_uri");
                        C24750yX.A0C(abstractC38141kxA0G5);
                        String strA0J10 = C0FA.A0J(abstractC38141kxA0G5, null);
                        Uri uriA045 = strA0J10 != null ? C0C4.A04(strA0J10) : null;
                        AbstractC38141kx abstractC38141kxA0G6 = abstractC38141kxA0E.A0G("preview_disk_uri");
                        C24750yX.A0C(abstractC38141kxA0G6);
                        String strA0J11 = C0FA.A0J(abstractC38141kxA0G6, null);
                        Uri uriA046 = strA0J11 != null ? C0C4.A04(strA0J11) : null;
                        EnumC143496nE enumC143496nE = (EnumC143496nE) EnumHelper.A00(C0FA.A0J(abstractC38141kxA0E.A0G("sticker_type"), null), EnumC143496nE.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                        AbstractC38141kx abstractC38141kxA0G7 = abstractC38141kxA0E.A0G("is_comments_capable");
                        TriState triState = TriState.UNSET;
                        TriState triStateFromDbValue = TriState.fromDbValue(C0FA.A02(abstractC38141kxA0G7, triState.getDbValue()));
                        AbstractC38141kx abstractC38141kxA0G8 = abstractC38141kxA0E.A0G("is_composer_capable");
                        int dbValue = triState.getDbValue();
                        StickerCapabilities stickerCapabilities = new StickerCapabilities(triStateFromDbValue, TriState.fromDbValue(C0FA.A02(abstractC38141kxA0G8, dbValue)), TriState.fromDbValue(C0FA.A02(abstractC38141kxA0E.A0G("is_messenger_capable"), dbValue)), TriState.fromDbValue(C0FA.A02(abstractC38141kxA0E.A0G("is_sms_capable"), dbValue)), TriState.fromDbValue(C0FA.A02(abstractC38141kxA0E.A0G("is_posts_capable"), dbValue)), TriState.fromDbValue(C0FA.A02(abstractC38141kxA0E.A0G("is_montage_capable"), dbValue)), TriState.fromDbValue(C0FA.A02(abstractC38141kxA0E.A0G("is_messenger_kids_capable"), dbValue)));
                        if (enumC143496nE == EnumC143496nE.AVATAR || enumC143496nE == EnumC143496nE.AVATAR_STUDIO || enumC143496nE == EnumC143496nE.AVATAR_AI_GENERATED) {
                            if (strA0J2 != null && strA0J2.length() == 0) {
                                strA0J2 = "2191329907595522";
                            }
                        }
                        if (strA0J == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c143476nB.A0D = strA0J;
                        if (strA0J2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c143476nB.A0F = strA0J2;
                        c143476nB.A0E = strA0J3;
                        c143476nB.A0B = new AvatarStickerMetadata(strA0J5, 1, strA0J4, null, false);
                        if (uriA04 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c143476nB.A08 = uriA04;
                        c143476nB.A07 = uriA042;
                        c143476nB.A01 = uriA043;
                        c143476nB.A00 = uriA044;
                        c143476nB.A06 = uriA045;
                        c143476nB.A05 = uriA046;
                        c143476nB.A03(stickerCapabilities);
                        c143476nB.A0A = enumC143496nE;
                        Sticker stickerA00 = c143476nB.A00();
                        c143476nB.A01();
                        builder.add((Object) stickerA00);
                    }
                    immutableListM410of = builder.build();
                    C24750yX.A0C(immutableListM410of);
                }
            }
            sQLiteDatabase.setTransactionSuccessful();
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabase, -1712334162);
            C24750yX.A0F(immutableListM410of);
            return immutableListM410of;
        } catch (Throwable th) {
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabase, -1149933243);
            throw th;
        }
    }

    public ImmutableList A09() {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        SQLiteDatabase sQLiteDatabaseA0E = AbstractC93734aB.A0E(this);
        AbstractC058503g.A01(sQLiteDatabaseA0E, 704934162);
        Cursor cursorQuery = sQLiteDatabaseA0E.query("sticker_tags", null, null, null, null, null, null);
        C24750yX.A0C(cursorQuery);
        try {
            int columnIndex = cursorQuery.getColumnIndex("id");
            int columnIndex2 = cursorQuery.getColumnIndex(FalcoACSProvider.TAG);
            int columnIndex3 = cursorQuery.getColumnIndex("color_code");
            int columnIndex4 = cursorQuery.getColumnIndex("is_featured");
            int columnIndex5 = cursorQuery.getColumnIndex("display_order");
            int columnIndex6 = cursorQuery.getColumnIndex("thumbnail_uri");
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(columnIndex);
                C24750yX.A0C(string);
                String string2 = cursorQuery.getString(columnIndex2);
                C24750yX.A0C(string2);
                String string3 = cursorQuery.getString(columnIndex3);
                C24750yX.A0C(string3);
                boolean zA1T = C18O.A1T(cursorQuery.getInt(columnIndex4));
                int i = cursorQuery.getInt(columnIndex5);
                String string4 = cursorQuery.getString(columnIndex6);
                C24750yX.A0C(string4);
                StickerTag stickerTag = new StickerTag();
                stickerTag.A02 = string;
                stickerTag.A03 = string2;
                stickerTag.A01 = string3;
                stickerTag.A05 = zA1T;
                stickerTag.A00 = i;
                stickerTag.A04 = string4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x.add((Object) stickerTag);
            }
            sQLiteDatabaseA0E.setTransactionSuccessful();
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabaseA0E, 671250895);
            return C1C4.A01(builderA0x);
        } catch (Throwable th) {
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabaseA0E, 134957668);
            throw th;
        }
    }

    public ImmutableList A0A(EnumC142416lP enumC142416lP) {
        C24750yX.A0G(enumC142416lP, 0);
        int iA00 = A00(enumC142416lP);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables(AbstractC10760Rg.A0x("pack_types INNER JOIN sticker_packs ON pack_types.", "id", "=sticker_packs.", "id"));
        C38171l0 c38171l0 = new C38171l0("type", String.valueOf(iA00));
        C140156h9 c140156h9 = this.A01;
        SQLiteDatabase sQLiteDatabase = c140156h9.get();
        AbstractC058503g.A01(sQLiteDatabase, -734629868);
        SQLiteDatabase sQLiteDatabase2 = c140156h9.get();
        String[] strArr = A07;
        String strA01 = c38171l0.A01();
        String[] strArrA02 = c38171l0.A02();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC143146me.A01);
        Cursor cursorQuery = sQLiteQueryBuilder.query(sQLiteDatabase2, strArr, strA01, strArrA02, null, null, AnonymousClass001.A0e(" DESC", sbA0k));
        while (cursorQuery.moveToNext()) {
            try {
                builderA0x.add((Object) A02(cursorQuery));
            } catch (Throwable th) {
                cursorQuery.close();
                if (sQLiteDatabase.isOpen()) {
                    AbstractC058503g.A03(sQLiteDatabase, 872052996);
                }
                throw th;
            }
        }
        sQLiteDatabase.setTransactionSuccessful();
        cursorQuery.close();
        if (sQLiteDatabase.isOpen()) {
            AbstractC058503g.A03(sQLiteDatabase, 668146988);
        }
        return C1C4.A01(builderA0x);
    }

    public ImmutableList A0B(Collection collection) {
        C24750yX.A0G(collection, 0);
        C6GI c6gi = new C6GI("id", collection);
        C140156h9 c140156h9 = this.A01;
        SQLiteDatabase sQLiteDatabase = c140156h9.get();
        AbstractC058503g.A01(sQLiteDatabase, 1505290184);
        Cursor cursorRawQuery = c140156h9.get().rawQuery(AbstractC10760Rg.A0k(A05, "WHERE s.", c6gi.A01()), c6gi.A02());
        C24750yX.A0C(cursorRawQuery);
        ImmutableList.Builder builder = ImmutableList.builder();
        try {
            int columnIndex = cursorRawQuery.getColumnIndex("sticker_id");
            int columnIndex2 = cursorRawQuery.getColumnIndex("label");
            int columnIndex3 = cursorRawQuery.getColumnIndex("sticker_pack_id");
            int columnIndex4 = cursorRawQuery.getColumnIndex("static_uri");
            int columnIndex5 = cursorRawQuery.getColumnIndex("animated_uri");
            int columnIndex6 = cursorRawQuery.getColumnIndex("keyframe2_uri");
            int columnIndex7 = cursorRawQuery.getColumnIndex("static_asset");
            int columnIndex8 = cursorRawQuery.getColumnIndex("animated_asset");
            int columnIndex9 = cursorRawQuery.getColumnIndex("preview_uri");
            int columnIndex10 = cursorRawQuery.getColumnIndex("preview_asset");
            int columnIndex11 = cursorRawQuery.getColumnIndex("is_comments_capable");
            int columnIndex12 = cursorRawQuery.getColumnIndex("is_composer_capable");
            int columnIndex13 = cursorRawQuery.getColumnIndex("is_messenger_capable");
            int columnIndex14 = cursorRawQuery.getColumnIndex("is_sms_capable");
            int columnIndex15 = cursorRawQuery.getColumnIndex("is_posts_capable");
            int columnIndex16 = cursorRawQuery.getColumnIndex("is_montage_capable");
            int columnIndex17 = cursorRawQuery.getColumnIndex("is_messenger_kids_capable");
            int columnIndex18 = cursorRawQuery.getColumnIndex("sticker_type");
            int columnIndex19 = cursorRawQuery.getColumnIndex("lottie_uri");
            int columnIndex20 = cursorRawQuery.getColumnIndex("is_avatar_studio_sticker");
            C143476nB c143476nB = new C143476nB();
            while (cursorRawQuery.moveToNext()) {
                builder.add((Object) C89V.A00(cursorRawQuery, c143476nB, columnIndex8, columnIndex5, columnIndex, columnIndex20, columnIndex11, columnIndex12, columnIndex13, columnIndex17, columnIndex16, columnIndex15, columnIndex14, columnIndex6, columnIndex2, columnIndex19, columnIndex3, columnIndex10, columnIndex9, columnIndex7, columnIndex4, columnIndex18));
            }
            sQLiteDatabase.setTransactionSuccessful();
            cursorRawQuery.close();
            AbstractC058503g.A03(sQLiteDatabase, -1601368452);
            ImmutableList immutableListBuild = builder.build();
            C24750yX.A0C(immutableListBuild);
            return immutableListBuild;
        } catch (Throwable th) {
            cursorRawQuery.close();
            AbstractC058503g.A03(sQLiteDatabase, -1367386827);
            throw th;
        }
    }

    public String A0C() {
        SQLiteDatabase sQLiteDatabaseA0E = AbstractC93734aB.A0E(this);
        AbstractC058503g.A01(sQLiteDatabaseA0E, 1114002347);
        Cursor cursorQuery = sQLiteDatabaseA0E.query("sticker_tags_ranking_id", null, null, null, null, null, null);
        C24750yX.A0C(cursorQuery);
        int columnIndex = cursorQuery.getColumnIndex(((C275219w) C18N.A0p(C143226mm.A00)).A00);
        String string = "";
        while (cursorQuery.moveToNext()) {
            try {
                string = cursorQuery.getString(columnIndex);
            } catch (Throwable th) {
                AbstractC058503g.A03(sQLiteDatabaseA0E, -696249686);
                cursorQuery.close();
                throw th;
            }
        }
        sQLiteDatabaseA0E.setTransactionSuccessful();
        AbstractC058503g.A03(sQLiteDatabaseA0E, 1029046081);
        cursorQuery.close();
        return string == null ? "" : string;
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x012e A[Catch: all -> 0x01d5, TryCatch #2 {all -> 0x01d5, blocks: (B:116:0x0023, B:124:0x007f, B:126:0x008a, B:128:0x0092, B:131:0x009a, B:133:0x00a0, B:140:0x00b7, B:158:0x0107, B:163:0x011c, B:198:0x01d1, B:199:0x01d4, B:164:0x011f, B:165:0x0123, B:168:0x012e, B:170:0x014d, B:172:0x015c, B:173:0x0162, B:180:0x0173, B:182:0x017a, B:181:0x0177, B:196:0x01c6, B:160:0x010c, B:161:0x0113, B:117:0x0065, B:119:0x006c, B:120:0x0073, B:123:0x007b, B:193:0x01b5, B:194:0x01c4, B:141:0x00ce, B:143:0x00e3, B:145:0x00ec, B:149:0x00f1, B:151:0x00f9, B:155:0x00ff), top: B:209:0x0023, inners: #0, #1, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0D(EnumC142866mB enumC142866mB, File file, String str) throws SQLException {
        String string;
        int iA07;
        int i;
        int i2;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(file, 2);
        C140156h9 c140156h9 = this.A01;
        SQLiteDatabase sQLiteDatabase = c140156h9.get();
        AbstractC058503g.A01(sQLiteDatabase, -1097725142);
        SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement(A06);
        String absolutePath = null;
        try {
            C101154nt c101154nt = new C101154nt();
            AbstractC93744aC.A1C(c101154nt, "sticker_id", str);
            AbstractC93744aC.A1C(c101154nt, "type", enumC142866mB.dbName);
            SQLiteDatabase sQLiteDatabase2 = c140156h9.get();
            AbstractC058503g.A01(sQLiteDatabase2, -2133840770);
            Cursor cursorQuery = sQLiteDatabase2.query("sticker_asserts", new String[]{"_data"}, c101154nt.A01(), c101154nt.A02(), null, null, null);
            C24750yX.A0C(cursorQuery);
            try {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToNext();
                        string = cursorQuery.getString(0);
                    } else {
                        string = null;
                    }
                    sQLiteDatabase2.setTransactionSuccessful();
                    File fileA0G = string != null ? AnonymousClass001.A0G(string) : null;
                    cursorQuery.close();
                    AbstractC058503g.A03(sQLiteDatabase2, -55542774);
                    if (fileA0G != null) {
                        if (fileA0G.exists() && file.exists()) {
                            if (fileA0G != file && !fileA0G.equals(file)) {
                                long length = fileA0G.length();
                                long length2 = file.length();
                                if (length == 0 || length2 == 0 || length == length2) {
                                    C101564oY c101564oY = new C101564oY(fileA0G);
                                    C101564oY c101564oY2 = new C101564oY(file);
                                    byte[] bArr = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
                                    byte[] bArr2 = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
                                    C101574oZ c101574oZ = new C101574oZ(C101574oZ.A03);
                                    try {
                                        FileInputStream fileInputStream = new FileInputStream(c101564oY.A00);
                                        c101574oZ.A00(fileInputStream);
                                        FileInputStream fileInputStream2 = new FileInputStream(c101564oY2.A00);
                                        c101574oZ.A00(fileInputStream2);
                                        do {
                                            i2 = 0;
                                            do {
                                                int i3 = fileInputStream.read(bArr, i2, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED - i2);
                                                if (i3 == -1) {
                                                    break;
                                                } else {
                                                    i2 += i3;
                                                }
                                            } while (i2 < 8192);
                                            int i4 = 0;
                                            do {
                                                int i5 = fileInputStream2.read(bArr2, i4, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED - i4);
                                                if (i5 == -1) {
                                                    break;
                                                } else {
                                                    i4 += i5;
                                                }
                                            } while (i4 < 8192);
                                            if (i2 != i4 || !Arrays.equals(bArr, bArr2)) {
                                                c101574oZ.close();
                                            }
                                        } while (i2 == 8192);
                                        c101574oZ.close();
                                    } catch (Throwable th) {
                                        try {
                                            c101574oZ.A01(th);
                                            throw C0RU.createAndThrow();
                                        } catch (Throwable th2) {
                                            c101574oZ.close();
                                            throw th2;
                                        }
                                    }
                                }
                            }
                            sQLiteStatementCompileStatement.close();
                            i = 1491079963;
                        }
                        absolutePath = fileA0G.getAbsolutePath();
                        if (C24750yX.areEqual(absolutePath, file.getAbsolutePath())) {
                        }
                    } else {
                        if (C24750yX.areEqual(absolutePath, file.getAbsolutePath())) {
                            sQLiteStatementCompileStatement.bindString(1, str);
                            sQLiteStatementCompileStatement.bindString(2, enumC142866mB.dbName);
                            sQLiteStatementCompileStatement.bindString(3, str);
                            sQLiteStatementCompileStatement.bindString(4, file.getPath());
                            String name = file.getName();
                            String strA18 = (name == null || (iA07 = AbstractC18130li.A07(name, ".", name.length() + (-1))) == -1) ? null : AbstractC93734aB.A18(name, iA07 + 1);
                            if (AbstractC29281Ij.A0D(strA18)) {
                                strA18 = null;
                            }
                            if (strA18 != null) {
                                sQLiteStatementCompileStatement.bindString(5, strA18);
                            } else {
                                sQLiteStatementCompileStatement.bindNull(5);
                            }
                            AbstractC058503g.A00(-1304373199);
                            sQLiteStatementCompileStatement.executeInsert();
                            AbstractC058503g.A00(-1832578708);
                            sQLiteDatabase.setTransactionSuccessful();
                            sQLiteStatementCompileStatement.close();
                            AbstractC058503g.A03(sQLiteDatabase, 868746866);
                            if (fileA0G == null || fileA0G.delete()) {
                                return;
                            }
                            C18960nH.A0C(C142846m9.class, "cannot delete old asset file: %s", fileA0G);
                            return;
                        }
                        sQLiteStatementCompileStatement.close();
                        i = -158516589;
                    }
                    AbstractC058503g.A03(sQLiteDatabase, i);
                } catch (Exception e) {
                    C18960nH.A06(C142846m9.class, "error deleting old asset file.", e);
                    Throwables.propagate(e);
                    throw C0RU.createAndThrow();
                }
            } catch (Throwable th3) {
                cursorQuery.close();
                AbstractC058503g.A03(sQLiteDatabase2, -967717865);
                throw th3;
            }
        } catch (Throwable th4) {
            try {
                C18960nH.A06(C142846m9.class, "failed saving file", th4);
                Throwables.propagate(th4);
                throw C0RU.createAndThrow();
            } catch (Throwable th5) {
                sQLiteStatementCompileStatement.close();
                AbstractC058503g.A03(sQLiteDatabase, 629174528);
                throw th5;
            }
        }
    }

    public void A0E(EnumC142866mB enumC142866mB, String str) {
        C24750yX.A0G(str, 0);
        C101154nt c101154nt = new C101154nt();
        AbstractC93744aC.A1C(c101154nt, "sticker_id", str);
        AbstractC93744aC.A1C(c101154nt, "type", enumC142866mB.dbName);
        SQLiteDatabase sQLiteDatabaseA0E = AbstractC93734aB.A0E(this);
        AbstractC058503g.A01(sQLiteDatabaseA0E, 833762871);
        try {
            try {
                AbstractC93754aD.A16(sQLiteDatabaseA0E, c101154nt, "sticker_asserts");
                sQLiteDatabaseA0E.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabaseA0E, -92498310);
            } catch (Exception e) {
                C18960nH.A06(C142846m9.class, "error deleting one asset file.", e);
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabaseA0E, 1689871981);
            throw th;
        }
    }

    public void A0F(StickerPack stickerPack) {
        C24750yX.A0G(stickerPack, 0);
        C38171l0 c38171l0 = new C38171l0("id", stickerPack.A0B);
        SQLiteDatabase sQLiteDatabaseA0E = AbstractC93734aB.A0E(this);
        AbstractC058503g.A01(sQLiteDatabaseA0E, 1434288916);
        try {
            int iUpdate = sQLiteDatabaseA0E.update("sticker_packs", A01(stickerPack), c38171l0.A01(), c38171l0.A02());
            sQLiteDatabaseA0E.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabaseA0E, -1852535601);
            if (iUpdate != 1) {
                throw AnonymousClass001.A0L("Cannot update a sticker pack not originally in the table.");
            }
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabaseA0E, -1198439997);
            throw th;
        }
    }

    public void A0G(EnumC142416lP enumC142416lP, List list) {
        C24750yX.A0I(enumC142416lP, list);
        SQLiteDatabase sQLiteDatabaseA0E = AbstractC93734aB.A0E(this);
        AbstractC058503g.A01(sQLiteDatabaseA0E, 1929041336);
        try {
            A04(enumC142416lP, list);
            sQLiteDatabaseA0E.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabaseA0E, 2092174102);
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabaseA0E, -307647331);
            throw th;
        }
    }

    public void A0H(EnumC142416lP enumC142416lP, List list) {
        SQLiteDatabase sQLiteDatabase;
        int i;
        C24750yX.A0I(enumC142416lP, list);
        C140156h9 c140156h9 = this.A01;
        SQLiteDatabase sQLiteDatabase2 = c140156h9.get();
        AbstractC058503g.A01(sQLiteDatabase2, -1977894866);
        try {
            HashMap map = new HashMap(A03);
            map.remove(enumC142416lP);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator itA11 = AnonymousClass001.A11(map);
            while (itA11.hasNext()) {
                arrayListA0t.add(String.valueOf(C18P.A08(itA11)));
            }
            C101154nt c101154ntA00 = AbstractC105354x7.A00(new C38171l0("type", String.valueOf(A00(enumC142416lP))), new EYS(new C6GI("type", arrayListA0t)));
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            SQLiteDatabase sQLiteDatabase3 = c140156h9.get();
            AbstractC058503g.A01(sQLiteDatabase3, 1463723186);
            Cursor cursorQuery = sQLiteDatabase3.query("pack_types", null, c101154ntA00.A01(), c101154ntA00.A02(), null, null, null);
            C24750yX.A0C(cursorQuery);
            try {
                int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("id");
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(columnIndexOrThrow);
                    C24750yX.A0C(string);
                    arrayListA0t2.add(string);
                }
                sQLiteDatabase3.setTransactionSuccessful();
                cursorQuery.close();
                AbstractC058503g.A03(sQLiteDatabase3, 1774149575);
                if (arrayListA0t2.isEmpty()) {
                    C38171l0 c38171l0 = new C38171l0("type", String.valueOf(A00(enumC142416lP)));
                    sQLiteDatabase = c140156h9.get();
                    AbstractC058503g.A01(sQLiteDatabase, -1734856277);
                    AbstractC93754aD.A16(sQLiteDatabase, c38171l0, "pack_types");
                    sQLiteDatabase.setTransactionSuccessful();
                    AbstractC058503g.A03(sQLiteDatabase, -128616541);
                    A04(enumC142416lP, list);
                    sQLiteDatabase2.setTransactionSuccessful();
                    AbstractC058503g.A03(sQLiteDatabase2, -1969248328);
                    return;
                }
                C6GI c6gi = new C6GI("id", arrayListA0t2);
                sQLiteDatabase = c140156h9.get();
                AbstractC058503g.A01(sQLiteDatabase, 497567804);
                try {
                    AbstractC93754aD.A16(sQLiteDatabase, c6gi, "sticker_packs");
                    sQLiteDatabase.setTransactionSuccessful();
                    AbstractC058503g.A03(sQLiteDatabase, 632776088);
                    C38171l0 c38171l02 = new C38171l0("type", String.valueOf(A00(enumC142416lP)));
                    sQLiteDatabase = c140156h9.get();
                    AbstractC058503g.A01(sQLiteDatabase, -1734856277);
                    try {
                        AbstractC93754aD.A16(sQLiteDatabase, c38171l02, "pack_types");
                        sQLiteDatabase.setTransactionSuccessful();
                        AbstractC058503g.A03(sQLiteDatabase, -128616541);
                        A04(enumC142416lP, list);
                        sQLiteDatabase2.setTransactionSuccessful();
                        AbstractC058503g.A03(sQLiteDatabase2, -1969248328);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        i = 1042494797;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i = -678841754;
                }
                AbstractC058503g.A03(sQLiteDatabase, i);
                throw th;
            } catch (Throwable th3) {
                cursorQuery.close();
                AbstractC058503g.A03(sQLiteDatabase3, 701986176);
                throw th3;
            }
        } catch (Throwable th4) {
            AbstractC058503g.A03(sQLiteDatabase2, 2066068050);
            throw th4;
        }
    }

    public void A0I(Collection collection) {
        C24750yX.A0G(collection, 0);
        C140156h9 c140156h9 = this.A01;
        SQLiteDatabase sQLiteDatabase = c140156h9.get();
        AbstractC058503g.A01(sQLiteDatabase, -1086388569);
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                Sticker sticker = (Sticker) it.next();
                ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                contentValuesA0A.put("id", sticker.A0D);
                contentValuesA0A.put("pack_id", sticker.A0F);
                contentValuesA0A.put("label", sticker.A0E);
                Uri uri = sticker.A08;
                contentValuesA0A.put(TraceFieldType.Uri, uri != null ? uri.toString() : null);
                Uri uri2 = sticker.A01;
                contentValuesA0A.put("animated_uri", uri2 != null ? uri2.toString() : null);
                Uri uri3 = sticker.A02;
                contentValuesA0A.put("keyframe2_uri", uri3 != null ? uri3.toString() : null);
                Uri uri4 = sticker.A04;
                contentValuesA0A.put("lottie_uri", uri4 != null ? uri4.toString() : null);
                Uri uri5 = sticker.A06;
                contentValuesA0A.put("preview_uri", uri5 != null ? uri5.toString() : null);
                StickerCapabilities stickerCapabilities = sticker.A0C;
                AbstractC93754aD.A12(contentValuesA0A, stickerCapabilities.A00, "is_comments_capable");
                AbstractC93754aD.A12(contentValuesA0A, stickerCapabilities.A01, "is_composer_capable");
                AbstractC93754aD.A12(contentValuesA0A, stickerCapabilities.A02, "is_messenger_capable");
                AbstractC93754aD.A12(contentValuesA0A, stickerCapabilities.A06, "is_sms_capable");
                AbstractC93754aD.A12(contentValuesA0A, stickerCapabilities.A05, "is_posts_capable");
                AbstractC93754aD.A12(contentValuesA0A, stickerCapabilities.A04, "is_montage_capable");
                AbstractC93754aD.A12(contentValuesA0A, stickerCapabilities.A03, "is_messenger_kids_capable");
                EnumC143496nE enumC143496nE = sticker.A0A;
                if (enumC143496nE == null) {
                    enumC143496nE = EnumC143496nE.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                }
                contentValuesA0A.put("sticker_type", enumC143496nE.name());
                C18N.A1B(contentValuesA0A, "is_avatar_studio_sticker", sticker.A0H ? 1 : 0);
                SQLiteDatabase sQLiteDatabase2 = c140156h9.get();
                AbstractC058503g.A01(sQLiteDatabase2, -1351028626);
                try {
                    AbstractC058503g.A00(1458439043);
                    sQLiteDatabase2.replaceOrThrow("stickers", null, contentValuesA0A);
                    AbstractC058503g.A00(-1208168229);
                    sQLiteDatabase2.setTransactionSuccessful();
                    AbstractC058503g.A03(sQLiteDatabase2, 1940362045);
                } catch (Throwable th) {
                    AbstractC058503g.A03(sQLiteDatabase2, -1867919245);
                    throw th;
                }
            }
            sQLiteDatabase.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabase, 1340567757);
        } catch (Throwable th2) {
            AbstractC058503g.A03(sQLiteDatabase, -286294064);
            throw th2;
        }
    }

    public void A0J(List list) {
        String str;
        C38941mF c38941mF = C38941mF.A00;
        C77173i9 c77173i9 = new C77173i9(c38941mF);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Sticker sticker = (Sticker) it.next();
            C24750yX.A0G(sticker, 0);
            C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w.A0r("id", sticker.A0D);
            c2l6A0w.A0r("pack_id", sticker.A0F);
            c2l6A0w.A0r("label", sticker.A0E);
            c2l6A0w.A0r(TraceFieldType.Uri, AbstractC93754aD.A0s(sticker.A08));
            c2l6A0w.A0r("disk_uri", AbstractC93754aD.A0s(sticker.A07));
            c2l6A0w.A0r("animated_uri", AbstractC93754aD.A0s(sticker.A01));
            c2l6A0w.A0r("animated_disk_uri", AbstractC93754aD.A0s(sticker.A00));
            c2l6A0w.A0r("preview_uri", AbstractC93754aD.A0s(sticker.A06));
            c2l6A0w.A0r("preview_disk_uri", AbstractC93754aD.A0s(sticker.A05));
            EnumC143496nE enumC143496nE = sticker.A0A;
            if (enumC143496nE != null) {
                c2l6A0w.A0r("sticker_type", enumC143496nE.name());
            }
            String strA00 = sticker.A00();
            if (strA00 != null) {
                c2l6A0w.A0r("avatar_sticker_template_id", strA00);
            }
            AvatarStickerMetadata avatarStickerMetadata = sticker.A0B;
            if (avatarStickerMetadata != null && (str = avatarStickerMetadata.A03) != null) {
                c2l6A0w.A0r("avatar_sticker_template_name", str);
            }
            StickerCapabilities stickerCapabilities = sticker.A0C;
            c2l6A0w.A0n("is_comments_capable", stickerCapabilities.A00.getDbValue());
            c2l6A0w.A0n("is_composer_capable", stickerCapabilities.A01.getDbValue());
            c2l6A0w.A0n("is_messenger_capable", stickerCapabilities.A02.getDbValue());
            c2l6A0w.A0n("is_sms_capable", stickerCapabilities.A06.getDbValue());
            c2l6A0w.A0n("is_posts_capable", stickerCapabilities.A05.getDbValue());
            c2l6A0w.A0n("is_montage_capable", stickerCapabilities.A04.getDbValue());
            c2l6A0w.A0n("is_messenger_kids_capable", stickerCapabilities.A03.getDbValue());
            c77173i9.A0h(c2l6A0w);
        }
        String string = c77173i9.toString();
        SQLiteDatabase sQLiteDatabaseA0E = AbstractC93734aB.A0E(this);
        AbstractC058503g.A01(sQLiteDatabaseA0E, 602274731);
        try {
            ContentValues contentValuesA0A = AbstractC93734aB.A0A();
            contentValuesA0A.put("list", string);
            if (sQLiteDatabaseA0E.update("recent_stickers", contentValuesA0A, null, new String[0]) == 0) {
                AbstractC058503g.A00(-1563952017);
                sQLiteDatabaseA0E.insertOrThrow("recent_stickers", null, contentValuesA0A);
                AbstractC058503g.A00(1534822020);
            }
            sQLiteDatabaseA0E.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabaseA0E, -834526219);
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabaseA0E, -681016729);
            throw th;
        }
    }

    public boolean A0K(EnumC142416lP enumC142416lP) {
        C24750yX.A0G(enumC142416lP, 0);
        C38171l0 c38171l0 = new C38171l0("type", String.valueOf(A00(enumC142416lP)));
        SQLiteDatabase sQLiteDatabaseA0E = AbstractC93734aB.A0E(this);
        AbstractC058503g.A01(sQLiteDatabaseA0E, -559435036);
        Cursor cursorQuery = sQLiteDatabaseA0E.query("pack_types", null, c38171l0.A01(), c38171l0.A02(), null, null, null);
        C24750yX.A0C(cursorQuery);
        try {
            boolean zA1T = C18O.A1T(cursorQuery.getCount());
            sQLiteDatabaseA0E.setTransactionSuccessful();
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabaseA0E, 9187873);
            return zA1T;
        } catch (Throwable th) {
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabaseA0E, 1356362677);
            throw th;
        }
    }

    public boolean A0L(String str) {
        C38171l0 c38171l0 = new C38171l0("id", str);
        SQLiteDatabase sQLiteDatabaseA0E = AbstractC93734aB.A0E(this);
        AbstractC058503g.A01(sQLiteDatabaseA0E, -1601018749);
        Cursor cursorQuery = sQLiteDatabaseA0E.query("sticker_packs", null, c38171l0.A01(), c38171l0.A02(), null, null, null);
        C24750yX.A0C(cursorQuery);
        try {
            boolean zA1T = C18O.A1T(cursorQuery.getCount());
            sQLiteDatabaseA0E.setTransactionSuccessful();
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabaseA0E, 460694788);
            return zA1T;
        } catch (Throwable th) {
            cursorQuery.close();
            AbstractC058503g.A03(sQLiteDatabaseA0E, -1353956915);
            throw th;
        }
    }
}
