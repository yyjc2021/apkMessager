package p000X;

import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class N2R {
    public FbUserSession A00;
    public C0NH A01;
    public LZQ A02;
    public M1Z A03;
    public C48380N1i A04;
    public C48381N1j A05;

    public static void A00(N2R n2r, InterfaceC50614ObU interfaceC50614ObU) {
        C02M.A05("insertOrUpdateIncomingPaymentRequest", 98750018);
        try {
            SQLiteDatabase sQLiteDatabase = n2r.A03.get();
            AbstractC058503g.A01(sQLiteDatabase, 1897369446);
            try {
                ContentValues contentValues = new ContentValues();
                ImmutableList immutableList = LZa.A0F;
                String strA1J = AbstractC36435HSq.A1J(interfaceC50614ObU);
                contentValues.put(TraceFieldType.RequestID, strA1J);
                if (sQLiteDatabase.update("incoming_request_ids", contentValues, AbstractC10760Rg.A0Z(TraceFieldType.RequestID, " = ? "), new String[]{String.valueOf(strA1J)}) == 0) {
                    AbstractC44812L6r.A1E(contentValues, sQLiteDatabase, "incoming_request_ids", 1052722392);
                    AbstractC058503g.A00(2042251691);
                }
                sQLiteDatabase.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabase, -598690226);
                C02M.A00(1523436427);
            } catch (Throwable th) {
                AbstractC058503g.A03(sQLiteDatabase, 288165344);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(-486351935);
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A01(InterfaceC50614ObU interfaceC50614ObU) {
        C58462jc c58462jcA0K;
        C45909LmF c45909LmFAYn;
        MJ7 mj7BAP;
        int i;
        HT4 ht4 = (HT4) interfaceC50614ObU;
        C58462jc c58462jcA0K2 = C18N.A0K(ht4, 693933948, 684260477);
        if (c58462jcA0K2 == null || (c58462jcA0K = C18N.A0K(ht4, 693933935, 684260477)) == null || (c45909LmFAYn = interfaceC50614ObU.AYn()) == null || (mj7BAP = interfaceC50614ObU.BAP()) == null) {
            return;
        }
        C02M.A05("insertOrUpdatePaymentRequest", 539009928);
        try {
            SQLiteDatabase sQLiteDatabase = this.A03.get();
            AbstractC058503g.A01(sQLiteDatabase, 1262002613);
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    ImmutableList immutableList = LZa.A0F;
                    String strA0m = ht4.A0m();
                    contentValues.put(TraceFieldType.RequestID, strA0m);
                    contentValues.put("requester_id", c58462jcA0K2.A0m());
                    contentValues.put("requestee_id", c58462jcA0K.A0m());
                    contentValues.put("request_status", mj7BAP.toString());
                    TreeJNI treeJNI = (TreeJNI) interfaceC50614ObU;
                    AbstractC93744aC.A15(contentValues, "creation_time", treeJNI.getTimeValue(1932333101));
                    AbstractC93744aC.A15(contentValues, "updated_time", treeJNI.getTimeValue(-472881199));
                    C18N.A1B(contentValues, "raw_amount", c45909LmFAYn.getIntValue(-565489467));
                    C18N.A1B(contentValues, "amount_offset", c45909LmFAYn.getIntValue(-1019779949));
                    contentValues.put("currency", AbstractC44810L6p.A0l(c45909LmFAYn));
                    contentValues.put("memo_text", ht4.A0t(1708924178));
                    ImmutableList.Builder builder = ImmutableList.builder();
                    int i2 = 0;
                    while (true) {
                        ImmutableList immutableListA0c = ht4.A0c(1290401053, C58462jc.class, 1129561912);
                        if (i2 >= immutableListA0c.size()) {
                            break;
                        }
                        builder.add((Object) C58462jc.A04((C58462jc) immutableListA0c.get(i2)));
                        i2++;
                    }
                    contentValues.put("memo_image_list", this.A04.A01(builder.build()));
                    contentValues.put("theme", this.A05.A01(C45908LmE.A00(interfaceC50614ObU.BAQ())));
                    contentValues.put("group_thread_id", ht4.A0t(-1088468436));
                    C58462jc c58462jcA0K3 = C18N.A0K(ht4, 1638153202, 1899957318);
                    contentValues.put("transaction_id", c58462jcA0K3 == null ? null : c58462jcA0K3.A0m());
                    if (sQLiteDatabase.update("requests", contentValues, AbstractC10760Rg.A0Z(TraceFieldType.RequestID, " = ? "), new String[]{String.valueOf(strA0m)}) == 0) {
                        AbstractC058503g.A00(-131181820);
                        sQLiteDatabase.insertOrThrow("requests", null, contentValues);
                        AbstractC058503g.A00(-1129937530);
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                    i = -429980211;
                } catch (Throwable th) {
                    AbstractC058503g.A03(sQLiteDatabase, 549795905);
                    throw th;
                }
            } catch (SQLException e) {
                this.A01.DBS("DbInsertPaymentRequestsHandler", "A SQLException occurred when trying to insert into the database", e);
                i = -736468247;
            }
            AbstractC058503g.A03(sQLiteDatabase, i);
            C02M.A00(-486237360);
        } catch (Throwable th2) {
            C02M.A00(-964503042);
            throw th2;
        }
    }

    public void A02(ImmutableList immutableList) {
        C02M.A05("insertOrUpdateIncomingPaymentRequests", 418886481);
        try {
            SQLiteDatabase sQLiteDatabase = this.A03.get();
            AbstractC058503g.A01(sQLiteDatabase, 563828100);
            try {
                sQLiteDatabase.delete("incoming_request_ids", null, null);
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    InterfaceC50614ObU interfaceC50614ObU = (InterfaceC50614ObU) it.next();
                    A00(this, interfaceC50614ObU);
                    A01(interfaceC50614ObU);
                }
                this.A02.A04(AbstractC33639Fsy.A01, ConstantsKt.CAMERA_ID_BACK);
                sQLiteDatabase.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabase, 1919574858);
                C02M.A00(-1901926732);
            } catch (Throwable th) {
                AbstractC058503g.A03(sQLiteDatabase, 1039706755);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(-749169304);
            throw th2;
        }
    }
}
