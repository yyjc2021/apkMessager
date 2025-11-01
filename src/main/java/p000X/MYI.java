package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class MYI {
    public FbUserSession A00;
    public C0NH A01;
    public LZQ A02;
    public M1Z A03;
    public MYD A04;
    public AA6 A05;
    public C48380N1i A06;
    public C48381N1j A07;
    public C48401N2t A08;
    public String A09;

    public C45918LmQ A00(long j) {
        int i;
        C02M.A05("getPaymentRequest", 742687998);
        try {
            SQLiteDatabase sQLiteDatabase = this.A03.get();
            ImmutableList immutableList = LZa.A0F;
            Cursor cursorQuery = sQLiteDatabase.query("requests", null, AbstractC10760Rg.A0Y(TraceFieldType.RequestID, j, InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR), null, null, null, null);
            C45918LmQ c45918LmQ = null;
            try {
                try {
                    if (cursorQuery.getCount() > 1) {
                        AbstractC44812L6r.A1H(cursorQuery, this.A01, "Requests table should only have one row for a given request ID, but it has ", "DbFetchPaymentRequestsHandler");
                        cursorQuery.close();
                        i = -799773485;
                    } else if (cursorQuery.getCount() == 0) {
                        cursorQuery.close();
                        i = -1960695242;
                    } else {
                        cursorQuery.moveToFirst();
                        String strA0T = AbstractC44811L6q.A0T(cursorQuery, "requester_id");
                        String strA0T2 = AbstractC44811L6q.A0T(cursorQuery, "requestee_id");
                        C64Z c64zA00 = C45909LmF.A00();
                        c64zA00.A07("amount_with_offset", cursorQuery.getInt(cursorQuery.getColumnIndex("raw_amount")));
                        c64zA00.A07("offset", cursorQuery.getInt(cursorQuery.getColumnIndex("amount_offset")));
                        c64zA00.setString("currency", AbstractC44811L6q.A0T(cursorQuery, "currency"));
                        C45909LmF c45909LmF = (C45909LmF) c64zA00.getResult(C45909LmF.class, 57213880);
                        C45908LmE c45908LmEA00 = this.A07.A00(AbstractC44811L6q.A0T(cursorQuery, "theme"));
                        ImmutableList immutableListA00 = this.A06.A00(AbstractC44811L6q.A0T(cursorQuery, "memo_image_list"));
                        String strA0T3 = AbstractC44811L6q.A0T(cursorQuery, "transaction_id");
                        PaymentTransaction paymentTransactionA00 = strA0T3 != null ? this.A04.A00(Long.parseLong(strA0T3)) : null;
                        C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder("PeerToPeerPaymentRequest", C64Z.class, -928754971);
                        c64z.setString("id", AbstractC44811L6q.A0T(cursorQuery, TraceFieldType.RequestID));
                        AA6 aa6 = this.A05;
                        c64z.setTree("requester", (Tree) C58462jc.A05(aa6.A01(strA0T)));
                        c64z.setTree("requestee", (Tree) C58462jc.A05(aa6.A01(strA0T2)));
                        c64z.A08("creation_time", cursorQuery.getLong(cursorQuery.getColumnIndex("creation_time")));
                        c64z.A08("updated_time", cursorQuery.getLong(cursorQuery.getColumnIndex("updated_time")));
                        c64z.A00((MJ7) EnumHelper.A00(AbstractC44811L6q.A0T(cursorQuery, "request_status"), MJ7.UNSET_OR_UNRECOGNIZED_ENUM_VALUE), "request_status");
                        c64z.setTree("amount", (Tree) c45909LmF);
                        c64z.setString("memo_text", AbstractC44811L6q.A0T(cursorQuery, "memo_text"));
                        c64z.setTree("request_theme", (Tree) c45908LmEA00);
                        c64z.setTreeList("memo_images", (Iterable) immutableListA00);
                        c64z.setString("group_thread_fbid", AbstractC44811L6q.A0T(cursorQuery, "group_thread_id"));
                        c64z.setTree("generic_money_transfer", (Tree) (paymentTransactionA00 != null ? paymentTransactionA00.A02() : null));
                        c45918LmQ = (C45918LmQ) c64z.getResult(C45918LmQ.class, -928754971);
                        cursorQuery.close();
                        i = -1698879428;
                    }
                } catch (Exception e) {
                    this.A01.DBS("DbFetchPaymentRequestHandler", "Reading the request from the database threw an exception.", e);
                    cursorQuery.close();
                    i = -2009372113;
                }
                C02M.A00(i);
                return c45918LmQ;
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(699991330);
            throw th2;
        }
    }
}
