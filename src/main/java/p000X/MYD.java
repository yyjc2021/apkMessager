package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.contacts.graphql.Contact;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.payments.p2p.model.Amount;
import com.facebook.payments.p2p.model.CommerceOrder;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.facebook.payments.p2p.model.Receiver;
import com.facebook.payments.p2p.model.Sender;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.io.IOException;

/* loaded from: classes9.dex */
public final class MYD {
    public FbUserSession A00;
    public C0NH A01;
    public LZQ A02;
    public M1Z A03;
    public AA6 A04;
    public C47952Mr3 A05;
    public C48380N1i A06;
    public C47953Mr4 A07;
    public C48381N1j A08;

    /* JADX WARN: Removed duplicated region for block: B:128:0x01a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PaymentTransaction A00(long j) {
        Cursor cursorQuery;
        int i;
        int i2;
        int i3;
        C45678LiJ c45678LiJ;
        String strA0T;
        int i4;
        CommerceOrder commerceOrder;
        C02M.A05("getPaymentTransaction", -1761334769);
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.A03.get();
                ImmutableList immutableList = LZb.A0H;
                PaymentTransaction paymentTransaction = null;
                cursorQuery = sQLiteDatabase.query("transactions", null, AbstractC10760Rg.A0Y("transaction_id", j, InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR), null, null, null, null);
                PaymentTransaction paymentTransaction2 = null;
                try {
                    if (cursorQuery.getCount() > 1) {
                        AbstractC44812L6r.A1H(cursorQuery, this.A01, "Transactions table should only have one row for a given transaction ID, but it has ", "DbFetchPaymentTransactionsHandler");
                        cursorQuery.close();
                        i = 349086315;
                    } else if (cursorQuery.getCount() == 0) {
                        cursorQuery.close();
                        i = 1908292867;
                    } else {
                        cursorQuery.moveToFirst();
                        String strA0T2 = AbstractC44811L6q.A0T(cursorQuery, "sender_id");
                        Contact contactA00 = this.A04.A00(strA0T2);
                        Sender sender = contactA00 == null ? null : new Sender(strA0T2, contactA00.mName.A00(), contactA00.mIsMessengerUser);
                        String strA0T3 = AbstractC44811L6q.A0T(cursorQuery, "receiver_id");
                        Contact contactA002 = this.A04.A00(strA0T3);
                        Receiver receiver = contactA002 == null ? null : new Receiver(strA0T3, contactA002.mName.A00(), contactA002.mIsMessengerUser);
                        if (sender != null && receiver != null) {
                            Amount amount = new Amount(AbstractC44811L6q.A0T(cursorQuery, "currency"), cursorQuery.getInt(cursorQuery.getColumnIndex("amount_offset")), cursorQuery.getInt(cursorQuery.getColumnIndex("raw_amount")));
                            Amount amount2 = new Amount(AbstractC44811L6q.A0T(cursorQuery, "currency"), cursorQuery.getInt(cursorQuery.getColumnIndex("amount_offset")), cursorQuery.getInt(cursorQuery.getColumnIndex("raw_amount_fb_discount")));
                            Object obj = HTY.A01;
                            C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder("PeerToPeerTransferContext", C64Z.class, 299761361);
                            c64z.setString("memo_text", AbstractC44811L6q.A0T(cursorQuery, "memo_text"));
                            c64z.setTreeList("memo_images", (Iterable) this.A06.A00(AbstractC44811L6q.A0T(cursorQuery, "memo_image_list")));
                            c64z.setTree("transfer_theme", (Tree) this.A08.A00(AbstractC44811L6q.A0T(cursorQuery, "theme")));
                            C58462jc c58462jc = (C58462jc) c64z.getResult(C58462jc.class, 299761361);
                            Parcelable.Creator creator = PaymentTransaction.CREATOR;
                            NE7 ne7 = new NE7();
                            ne7.A0B = AbstractC44811L6q.A0T(cursorQuery, "transaction_id");
                            ne7.A06 = sender;
                            ne7.A05 = receiver;
                            ne7.A0A = AbstractC44811L6q.A0T(cursorQuery, "creation_time");
                            ne7.A0D = AbstractC44811L6q.A0T(cursorQuery, "updated_time");
                            ne7.A09 = AbstractC44811L6q.A0T(cursorQuery, "completed_time");
                            ne7.A07 = EnumC56819SXd.A00(AbstractC44811L6q.A0T(cursorQuery, "transfer_status"));
                            ne7.A01 = amount;
                            ne7.A02 = amount2;
                            ne7.A00 = c58462jc;
                            C47953Mr4 c47953Mr4 = this.A07;
                            String strA0T4 = AbstractC44811L6q.A0T(cursorQuery, "platform_item");
                            C02M.A05("deserializePlatformItem", -89669477);
                            try {
                                try {
                                    if (strA0T4 == null) {
                                        i3 = -1784559872;
                                    } else {
                                        try {
                                            c45678LiJ = (C45678LiJ) c47953Mr4.A01.A0S(strA0T4, C45678LiJ.class);
                                            C02M.A00(98382293);
                                        } catch (IOException unused) {
                                            c47953Mr4.A00.DBI("DbPlatformItemSerialization", "IO Exception when reading PlatformItem from JSON string.");
                                            i3 = 1931215264;
                                        }
                                        ne7.A08 = c45678LiJ;
                                        C47952Mr3 c47952Mr3 = this.A05;
                                        strA0T = AbstractC44811L6q.A0T(cursorQuery, "commerce_order");
                                        C02M.A05("deserializeCommerceOrder", -1953092469);
                                        if (strA0T != null) {
                                            i4 = -1997865186;
                                        } else {
                                            try {
                                                commerceOrder = (CommerceOrder) c47952Mr3.A01.A0S(strA0T, CommerceOrder.class);
                                                C02M.A00(480714801);
                                            } catch (IOException unused2) {
                                                c47952Mr3.A00.DBI("DbCommerceOrderSerialization", "IO Exception when reading CommerceOrder from JSON string.");
                                                i4 = -1141007969;
                                            }
                                            ne7.A03 = commerceOrder;
                                            paymentTransaction = new PaymentTransaction(ne7);
                                        }
                                        C02M.A00(i4);
                                        commerceOrder = null;
                                        ne7.A03 = commerceOrder;
                                        paymentTransaction = new PaymentTransaction(ne7);
                                    }
                                    if (strA0T != null) {
                                    }
                                    C02M.A00(i4);
                                    commerceOrder = null;
                                    ne7.A03 = commerceOrder;
                                    paymentTransaction = new PaymentTransaction(ne7);
                                } catch (Throwable th) {
                                    th = th;
                                    i2 = -308387749;
                                    C02M.A00(i2);
                                    throw th;
                                }
                                C02M.A00(i3);
                                c45678LiJ = null;
                                ne7.A08 = c45678LiJ;
                                C47952Mr3 c47952Mr32 = this.A05;
                                strA0T = AbstractC44811L6q.A0T(cursorQuery, "commerce_order");
                                C02M.A05("deserializeCommerceOrder", -1953092469);
                            } catch (Throwable th2) {
                                th = th2;
                                i2 = 612985123;
                            }
                        }
                        paymentTransaction2 = paymentTransaction;
                        cursorQuery.close();
                        i = 961996450;
                    }
                } catch (Exception e) {
                    this.A01.DBS("DbFetchPaymentTransactionsHandler", "Reading the transaction from the database threw an exception.", e);
                    cursorQuery.close();
                    i = 662052661;
                }
                C02M.A00(i);
                return paymentTransaction2;
            } catch (Throwable th3) {
                C02M.A00(-642185150);
                throw th3;
            }
        } catch (Throwable th4) {
            cursorQuery.close();
            throw th4;
        }
    }
}
