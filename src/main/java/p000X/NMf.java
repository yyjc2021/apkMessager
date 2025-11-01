package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2p.model.PaymentCard;
import com.google.common.base.Absent;
import com.google.common.base.Preconditions;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class NMf {
    public static void A00(FbUserSession fbUserSession) {
        ((N28) C1C7.A04(fbUserSession, 132176)).A01();
        C48350Mzn c48350Mzn = (C48350Mzn) C1C7.A04(fbUserSession, 132180);
        synchronized (c48350Mzn) {
            c48350Mzn.A01 = Absent.INSTANCE;
        }
    }

    public static void A01(FbUserSession fbUserSession, PaymentCard paymentCard) {
        ((N28) C1C7.A04(fbUserSession, 132176)).A02(paymentCard.A07);
        C48350Mzn c48350Mzn = (C48350Mzn) C1C7.A04(fbUserSession, 132180);
        synchronized (c48350Mzn) {
            c48350Mzn.A01 = new Present(paymentCard);
        }
    }

    public static void A02(FbUserSession fbUserSession, ImmutableList immutableList) {
        int i;
        SQLiteDatabase sQLiteDatabase;
        int i2;
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            builder.add((Object) ((PaymentCard) it.next()).A07);
        }
        N28 n28 = (N28) C1C7.A04(fbUserSession, 132176);
        C02M.A05("deleteAllCardIds", 1626873742);
        try {
            sQLiteDatabase = n28.A01.get();
            AbstractC058503g.A01(sQLiteDatabase, -100765163);
        } catch (Throwable th) {
            th = th;
            i = -1556345688;
        }
        try {
            n28.A01();
            sQLiteDatabase.delete("payment_card_ids", null, null);
            sQLiteDatabase.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabase, -1273778508);
            C02M.A00(1885348731);
            N28 n282 = (N28) C1C7.A04(fbUserSession, 132176);
            ImmutableList immutableListBuild = builder.build();
            Preconditions.checkNotNull(immutableListBuild);
            C02M.A07("insertPaymentCardIds (%d paymentCardIds)", Integer.valueOf(immutableListBuild.size()), -1365426852);
            try {
                SQLiteDatabase sQLiteDatabase2 = n282.A01.get();
                AbstractC058503g.A01(sQLiteDatabase2, 366994175);
                try {
                    try {
                        C4GG it2 = immutableListBuild.iterator();
                        while (it2.hasNext()) {
                            N28.A00(n282, AnonymousClass001.A0h(it2));
                        }
                        sQLiteDatabase2.setTransactionSuccessful();
                        i2 = -601485020;
                    } catch (SQLException e) {
                        n282.A00.DBS("DbInsertPaymentCardIdsHandler", "A SQLException occurred when trying to insert into the database", e);
                        i2 = 247899008;
                    }
                    AbstractC058503g.A03(sQLiteDatabase2, i2);
                    C02M.A00(-923193155);
                    C48350Mzn c48350Mzn = (C48350Mzn) C1C7.A04(fbUserSession, 132180);
                    synchronized (c48350Mzn) {
                        c48350Mzn.A00 = new Present(immutableList);
                    }
                } catch (Throwable th2) {
                    AbstractC058503g.A03(sQLiteDatabase2, 495587835);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                i = -1729970547;
                C02M.A00(i);
                throw th;
            }
        } catch (Throwable th4) {
            AbstractC058503g.A03(sQLiteDatabase, 1286467244);
            throw th4;
        }
    }
}
