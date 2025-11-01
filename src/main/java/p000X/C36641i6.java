package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.1i6 */
/* loaded from: classes2.dex */
public final class C36641i6 {
    public final C0M4 A00 = new C271818c(16424);
    public final C0M4 A02 = new C271818c(68262);
    public final C0M4 A01 = new C271818c(65727);
    public final C37561jj A03 = (C37561jj) C1C7.A04(((C19p) C272118f.A01(66011)).A02(), 16680);

    public static Cursor A00(SQLiteDatabase sQLiteDatabase, EnumC36231hP enumC36231hP, ImmutableList immutableList, String str, String[] strArr) {
        String strValueOf = str;
        C44n c38171l0 = new C38171l0("score_type", String.valueOf(enumC36231hP.dbValue));
        if (immutableList != null) {
            c38171l0 = AbstractC105354x7.A00(new C6GI("user_fbid", immutableList), c38171l0);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC36691iB.A04);
        sb.append(" DESC");
        String string = sb.toString();
        if (str == null && immutableList != null) {
            strValueOf = String.valueOf(immutableList.size());
        }
        return sQLiteDatabase.query(true, "contact_scores", strArr, c38171l0.A01(), c38171l0.A02(), null, null, string, strValueOf);
    }

    public static C61652qu A01(EnumC36231hP enumC36231hP, C36641i6 c36641i6, ImmutableList immutableList, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ImmutableList.Builder builder = ImmutableList.builder();
        String strA03 = null;
        try {
            SQLiteDatabase sQLiteDatabase = c36641i6.A03.get();
            strA03 = A03(sQLiteDatabase, enumC36231hP);
            Cursor cursorA00 = A00(sQLiteDatabase, enumC36231hP, immutableList, str, C36671i9.A02);
            try {
                if (cursorA00.moveToFirst()) {
                    do {
                        builder.add((Object) A02(cursorA00, enumC36231hP));
                    } while (cursorA00.moveToNext());
                }
                cursorA00.close();
            } finally {
            }
        } catch (Exception e) {
            C18N.A0I(c36641i6.A01).softReport("MessagingContactsRankingStoreHelper_exception_getting_ranked_fbids", e);
        }
        return new C61652qu(builder.build(), strA03);
    }

    public static C38261l9 A02(Cursor cursor, EnumC36231hP enumC36231hP) {
        EnumC38231l6 enumC38231l6;
        String strA01 = AbstractC36691iB.A06.A01(cursor);
        float f = cursor.getFloat(cursor.getColumnIndexOrThrow("score"));
        int iA00 = AbstractC36691iB.A00.A00(cursor);
        EnumC38231l6[] enumC38231l6Arr = EnumC38231l6.A00;
        int length = enumC38231l6Arr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                enumC38231l6 = EnumC38231l6.A0D;
                break;
            }
            enumC38231l6 = enumC38231l6Arr[i];
            if (enumC38231l6.dbValue == iA00) {
                break;
            }
            i++;
        }
        return new C38261l9(enumC38231l6, enumC36231hP, strA01, AbstractC36691iB.A02.A01(cursor), f, AbstractC36691iB.A01.A00(cursor));
    }

    public static String A03(SQLiteDatabase sQLiteDatabase, EnumC36231hP enumC36231hP) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C38171l0 c38171l0 = new C38171l0("score_type", String.valueOf(enumC36231hP.dbValue));
        Cursor cursorQuery = sQLiteDatabase.query(true, "contact_scores_metadata", C36751iI.A00, c38171l0.A01(), c38171l0.A02(), null, null, null, ConstantsKt.CAMERA_ID_BACK);
        try {
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return null;
            }
            String strA01 = AbstractC36761iJ.A00.A01(cursorQuery);
            cursorQuery.close();
            return strA01;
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

    public static void A04(SQLiteDatabase sQLiteDatabase, C3IA c3ia) {
        EnumC36231hP enumC36231hP = c3ia.A01;
        String str = c3ia.A03;
        Long lValueOf = Long.valueOf(c3ia.A00);
        ContentValues contentValues = new ContentValues();
        C18N.A1B(contentValues, "score_type", enumC36231hP.dbValue);
        contentValues.put(TraceFieldType.RequestID, str);
        contentValues.put("request_time", lValueOf);
        AbstractC058503g.A00(289888496);
        sQLiteDatabase.insertWithOnConflict("contact_scores_metadata", null, contentValues, 5);
        AbstractC058503g.A00(-603001239);
        ImmutableList immutableList = c3ia.A02;
        C38171l0 c38171l0 = new C38171l0("score_type", String.valueOf(enumC36231hP.dbValue));
        sQLiteDatabase.delete("contact_scores", c38171l0.A01(), c38171l0.A02());
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            C4LD c4ld = (C4LD) it.next();
            EnumC36231hP enumC36231hP2 = c4ld.A03;
            Preconditions.checkArgument(C18O.A1W(enumC36231hP2, enumC36231hP));
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("user_fbid", c4ld.A04);
            C18N.A1B(contentValues2, "score_type", enumC36231hP2.dbValue);
            contentValues2.put("score", Float.valueOf(c4ld.A00));
            C18N.A1B(contentValues2, "entity_type", c4ld.A02.dbValue);
            contentValues2.put(TraceFieldType.RequestID, str);
            contentValues2.put("request_time", lValueOf);
            C18N.A1B(contentValues2, "ranking_index", c4ld.A01);
            AbstractC058503g.A00(1120559265);
            sQLiteDatabase.insertWithOnConflict("contact_scores", null, contentValues2, 5);
            AbstractC058503g.A00(1550842208);
        }
    }
}
