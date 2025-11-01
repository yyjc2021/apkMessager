package p000X;

import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.send.SendError;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.FfV */
/* loaded from: classes7.dex */
public final class C32938FfV {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C101054ni A03;
    public C100654n3 A04;
    public C44A A05;
    public C100864nP A06;

    public void A00() {
        Long lValueOf;
        C0M4 c0m4 = this.A01;
        if (((G3B) c0m4.get()).A03) {
            return;
        }
        if (this.A02.get() == C02P.A0X) {
            SendError sendError = new SendError(C5QL.PENDING_SEND_ON_STARTUP);
            C02M.A05("DbSendHandler.changePendingSendsToFailedSends(SendError, PendingSendQueueKey)", 462155877);
            try {
                C101154nt c101154nt = new C101154nt();
                AbstractC93744aC.A1C(c101154nt, TraceFieldType.MsgType, Integer.toString(C2A9.A0M.dbKeyValue));
                C02M.A05("DbSendHandler.updateMessageDatabase", 551413849);
                try {
                    SQLiteDatabase sQLiteDatabaseAVx = this.A05.A00.AVx();
                    AbstractC058503g.A01(sQLiteDatabaseAVx, 1962504524);
                    try {
                        try {
                            ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                            C18N.A1B(contentValuesA0A, TraceFieldType.MsgType, C2A9.A0A.dbKeyValue);
                            C5QL c5ql = sendError.A02;
                            contentValuesA0A.put(AbstractC76793hO.A00(217), c5ql == C5QL.NONE ? null : c5ql.serializedString);
                            contentValuesA0A.put(AbstractC76793hO.A00(649), sendError.A06);
                            contentValuesA0A.put(AbstractC76793hO.A00(647), sendError.A03);
                            contentValuesA0A.put(AbstractC76793hO.A00(651), sendError.A07);
                            String strA00 = AbstractC76793hO.A00(650);
                            int i = sendError.A00;
                            contentValuesA0A.put(strA00, i == -1 ? null : Integer.valueOf(i));
                            contentValuesA0A.put(AbstractC76793hO.A00(648), sendError.A04);
                            long j = sendError.A01;
                            if (j != -1 && (lValueOf = Long.valueOf(j)) != null) {
                                contentValuesA0A.put(AbstractC76793hO.A00(652), lValueOf);
                            }
                            ECI.A1B(contentValuesA0A, sQLiteDatabaseAVx, c101154nt, "messages");
                            sQLiteDatabaseAVx.setTransactionSuccessful();
                            AbstractC058503g.A03(sQLiteDatabaseAVx, -266960659);
                            C02M.A00(209519362);
                            C02M.A00(128364562);
                        } catch (SQLException e) {
                            C18960nH.A06(C32938FfV.class, "SQLException", e);
                            throw e;
                        }
                    } catch (Throwable th) {
                        AbstractC058503g.A03(sQLiteDatabaseAVx, -142040500);
                        throw th;
                    }
                } catch (Throwable th2) {
                    C02M.A00(1700733367);
                    throw th2;
                }
            } catch (Throwable th3) {
                C02M.A00(-583966545);
                throw th3;
            }
        }
        ((G3B) c0m4.get()).A03 = true;
    }
}
