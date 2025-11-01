package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;

/* renamed from: X.MWx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46933MWx {
    public C0NH A00;
    public M1Z A01;

    public String A00(long j) {
        int i;
        C02M.A05("getPaymentCardIdForTransaction", -2141131063);
        try {
            SQLiteDatabase sQLiteDatabase = this.A01.get();
            ImmutableList immutableList = LZY.A03;
            Cursor cursorQuery = sQLiteDatabase.query("transaction_payment_card_id", new String[]{"transaction_id", "credential_id"}, AbstractC10760Rg.A0Y("transaction_id", j, InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR), null, null, null, null);
            try {
                if (cursorQuery.getCount() > 1) {
                    AbstractC44812L6r.A1H(cursorQuery, this.A00, "TransactionPaymentCardId table should only have one row for a given transactionID, but it has ", "DbFetchTransactionPaymentCardIdHandler");
                    cursorQuery.close();
                    i = 936188563;
                } else {
                    if (cursorQuery.getCount() != 0) {
                        cursorQuery.moveToFirst();
                        String strA0T = AbstractC44811L6q.A0T(cursorQuery, "credential_id");
                        C02M.A00(-1609116881);
                        return strA0T;
                    }
                    cursorQuery.close();
                    i = 2007681682;
                }
                C02M.A00(i);
                return null;
            } finally {
                cursorQuery.close();
            }
        } catch (Throwable th) {
            C02M.A00(2001097190);
            throw th;
        }
    }
}
