package p000X;

import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.auth.pin.model.PaymentPin;
import com.google.common.base.Absent;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableList;

/* renamed from: X.MyO, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48271MyO {
    public final C0M4 A00 = AbstractC93744aC.A0G();

    public void A00(FbUserSession fbUserSession, PaymentPin paymentPin) {
        int i;
        long jLongValue;
        C02M.A05("insertOrReplacePaymentPin", 1606710361);
        try {
            SQLiteDatabase sQLiteDatabase = ((C36651i7) C272118f.A01(65991)).A02(fbUserSession, new C36771iL(null, null, "payment_pin_db", false), ImmutableList.m411of(C272118f.A01(99784)), 1802284869).get();
            C24750yX.A0C(sQLiteDatabase);
            AbstractC058503g.A01(sQLiteDatabase, -300024718);
            try {
                try {
                    C02M.A05("clearPinTable", -425617763);
                    try {
                        sQLiteDatabase.delete("payment_pin_id", null, null);
                        C02M.A00(209918183);
                        ContentValues contentValues = new ContentValues();
                        if (AbstractC44811L6q.A1X(paymentPin)) {
                            Long l = paymentPin.mPinId;
                            jLongValue = ((Long) (l != null ? new Present(l) : Absent.INSTANCE).get()).longValue();
                        } else {
                            jLongValue = 0;
                        }
                        ImmutableList immutableList = LZS.A02;
                        AbstractC93744aC.A15(contentValues, "pin_id", jLongValue);
                        AbstractC058503g.A00(-2028279402);
                        sQLiteDatabase.insertOrThrow("payment_pin_id", null, contentValues);
                        AbstractC058503g.A00(89422543);
                        sQLiteDatabase.setTransactionSuccessful();
                        i = -734880716;
                    } catch (Throwable th) {
                        C02M.A00(699440081);
                        throw th;
                    }
                } catch (SQLException e) {
                    C18N.A0I(this.A00).DBS("DbInsertPaymentPinHandler", "A SQLException occurred when trying to insert into the database", e);
                    i = -1837196259;
                }
                AbstractC058503g.A03(sQLiteDatabase, i);
                C02M.A00(1173585056);
            } catch (Throwable th2) {
                AbstractC058503g.A03(sQLiteDatabase, -1132262092);
                throw th2;
            }
        } catch (Throwable th3) {
            C02M.A00(-1155966702);
            throw th3;
        }
    }
}
