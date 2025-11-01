package p000X;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.List;

/* renamed from: X.1Ab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C27571Ab {
    public static final String[] A04 = {DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY};
    public final int A00;
    public final Context A01;
    public final ImmutableList A02;
    public final boolean A03;

    public C27571Ab(Context context, List list, int i, boolean z) {
        this.A02 = ImmutableList.copyOf((Collection) list);
        this.A00 = i;
        this.A01 = context.getApplicationContext();
        this.A03 = z;
    }

    public static int A00(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery(AbstractC10760Rg.A0Z("PRAGMA ", str), null);
        try {
            cursorRawQuery.moveToNext();
            int i = cursorRawQuery.getInt(0);
            cursorRawQuery.close();
            return i;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    @NeverInline
    public static void A01(SQLiteDatabase sQLiteDatabase, String str, int i) throws SQLException {
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", str);
        contentValues.put(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, Integer.valueOf(i));
        AbstractC058503g.A00(-196916162);
        sQLiteDatabase.replaceOrThrow("_shared_version", null, contentValues);
        AbstractC058503g.A00(-374338645);
    }

    public static void A02(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery(AbstractC10760Rg.A0x("PRAGMA ", str, InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, str2), null);
        try {
            cursorRawQuery.moveToNext();
            cursorRawQuery.close();
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }
}
