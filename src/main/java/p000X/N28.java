package p000X;

import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class N28 {
    public C0NH A00;
    public M1Z A01;
    public MYZ A02;

    public static void A00(N28 n28, String str) {
        int i;
        int i2;
        C02M.A05("addPaymentCardId", -708041438);
        try {
            if (n28.A02.A00().contains(str)) {
                i2 = 2131698919;
            } else {
                SQLiteDatabase sQLiteDatabase = n28.A01.get();
                AbstractC058503g.A01(sQLiteDatabase, -743267402);
                try {
                    try {
                        ContentValues contentValues = new ContentValues();
                        ImmutableList immutableList = LZU.A02;
                        contentValues.put("credential_id", str);
                        AbstractC44812L6r.A1E(contentValues, sQLiteDatabase, "payment_card_ids", -114597538);
                        AbstractC058503g.A00(-2128081575);
                        sQLiteDatabase.setTransactionSuccessful();
                        i = -1654500;
                    } catch (SQLException e) {
                        n28.A00.DBS("DbInsertPaymentCardIdsHandler", "A SQLException occurred when trying to insert into the database", e);
                        i = -1535574704;
                    }
                    AbstractC058503g.A03(sQLiteDatabase, i);
                    i2 = -306171531;
                } catch (Throwable th) {
                    AbstractC058503g.A03(sQLiteDatabase, 334582438);
                    throw th;
                }
            }
            C02M.A00(i2);
        } catch (Throwable th2) {
            C02M.A00(1295471971);
            throw th2;
        }
    }

    public void A01() {
        C02M.A05("clearPrimaryCardIdStatus", 1886953533);
        try {
            SQLiteDatabase sQLiteDatabase = this.A01.get();
            AbstractC058503g.A01(sQLiteDatabase, -673122656);
            try {
                sQLiteDatabase.delete("primary_payment_card_id", null, null);
                sQLiteDatabase.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabase, 1128913044);
                C02M.A00(2105240592);
            } catch (Throwable th) {
                AbstractC058503g.A03(sQLiteDatabase, 1103095563);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(-472428179);
            throw th2;
        }
    }

    public void A02(String str) {
        int i;
        C02M.A05("insertOrReplacePrimaryPaymentCardId", -1695207038);
        try {
            SQLiteDatabase sQLiteDatabase = this.A01.get();
            AbstractC058503g.A01(sQLiteDatabase, -1590157631);
            try {
                try {
                    A00(this, str);
                    sQLiteDatabase.delete("primary_payment_card_id", null, null);
                    ContentValues contentValues = new ContentValues();
                    ImmutableList immutableList = LZV.A02;
                    contentValues.put("credential_id", str);
                    AbstractC058503g.A00(-443541166);
                    sQLiteDatabase.insertOrThrow("primary_payment_card_id", null, contentValues);
                    AbstractC058503g.A00(1447931378);
                    sQLiteDatabase.setTransactionSuccessful();
                    i = -1579472968;
                } catch (SQLException e) {
                    this.A00.DBS("DbInsertPaymentCardIdsHandler", "A SQLException occurred when trying to insert into the database", e);
                    i = -945227823;
                }
                AbstractC058503g.A03(sQLiteDatabase, i);
                C02M.A00(-729223923);
            } finally {
            }
        } catch (Throwable th) {
            C02M.A00(1960568449);
            throw th;
        }
    }
}
