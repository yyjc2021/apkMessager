package p000X;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.contacts.graphql.Contact;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.payments.p2p.model.Amount;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.facebook.payments.p2p.model.Receiver;
import com.facebook.payments.p2p.model.Sender;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Lxm */
/* loaded from: classes9.dex */
public final class C46356Lxm extends AbstractC35721Gzp {
    public C35291fi A00;
    public FbUserSession A01;
    public C48316MzA A02;
    public N0x A03;
    public AA6 A04;
    public C49191Niy A05;
    public N1Z A06;
    public MPF A07;

    @Override // p000X.AbstractC35721Gzp
    public Bundle A00(C34199GCc c34199GCc) {
        Long l;
        String str;
        C59225TkT c59225TkT = (C59225TkT) C56615SLq.A00((C56615SLq) c34199GCc.A02, 1);
        Bundle bundleA0G = C18N.A0G();
        if (c59225TkT.themeId != null || c59225TkT.commerceOrderId != null || c59225TkT.platformItemId != null) {
            this.A05.A01(String.valueOf(c59225TkT.transferFbId));
            return bundleA0G;
        }
        AA6 aa6 = this.A04;
        Contact contactA00 = aa6.A00(String.valueOf(c59225TkT.senderFbId));
        Contact contactA002 = aa6.A00(String.valueOf(c59225TkT.recipientFbId));
        if (contactA00 == null || contactA002 == null) {
            this.A05.A01(String.valueOf(c59225TkT.transferFbId));
            return bundleA0G;
        }
        Sender sender = new Sender(contactA00.mContactId, contactA00.mName.A00(), contactA00.mIsMessengerUser);
        Receiver receiver = new Receiver(contactA002.mContactId, contactA002.mName.A00(), contactA002.mIsMessengerUser);
        EnumC56819SXd enumC56819SXdA00 = EnumC56819SXd.A00((AbstractC44811L6q.A0k(this.A07.A00).equals(String.valueOf(c59225TkT.recipientFbId)) ? c59225TkT.receiverStatus : c59225TkT.senderStatus).name());
        String strA0j = ((enumC56819SXdA00 == EnumC56819SXd.A0A || enumC56819SXdA00 == EnumC56819SXd.A0S) && (l = c59225TkT.timestampMs) != null) ? AbstractC44815L6u.A0j(l) : null;
        Amount amount = new Amount(c59225TkT.currency, c59225TkT.amountOffset.intValue(), c59225TkT.amount.intValue());
        Object obj = HTY.A01;
        TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("PeerToPeerTransferContext", C64Z.class, 299761361);
        treeBuilderJNI.setString("memo_text", c59225TkT.memoText);
        C58462jc c58462jc = (C58462jc) treeBuilderJNI.getResult(C58462jc.class, 299761361);
        Parcelable.Creator creator = PaymentTransaction.CREATOR;
        NE7 ne7 = new NE7();
        ne7.A0B = String.valueOf(c59225TkT.transferFbId);
        ne7.A06 = sender;
        ne7.A05 = receiver;
        Long l2 = c59225TkT.timestampMs;
        ne7.A0A = l2 == null ? null : AbstractC44815L6u.A0j(l2);
        Long l3 = c59225TkT.timestampMs;
        ne7.A0D = l3 == null ? null : AbstractC44815L6u.A0j(l3);
        ne7.A09 = strA0j;
        ne7.A07 = enumC56819SXdA00;
        ne7.A01 = amount;
        ne7.A00 = c58462jc;
        Long l4 = c59225TkT.amountFBDiscount;
        if (l4 != null) {
            ne7.A02 = new Amount(c59225TkT.currency, c59225TkT.amountOffset.intValue(), l4.intValue());
        }
        PaymentTransaction paymentTransaction = new PaymentTransaction(ne7);
        N0x n0x = this.A03;
        n0x.A01(paymentTransaction);
        C02M.A05("insertOrUpdateTransactionInRecentTables", 1367411790);
        try {
            ImmutableList immutableList = LZe.A03;
            N0x.A00(n0x, paymentTransaction, "recent_all_transactions");
            if (AbstractC44811L6q.A0k(n0x.A08.A00).equals(paymentTransaction.A05.mId)) {
                str = "recent_incoming_transactions";
                ImmutableList immutableList2 = LZf.A03;
            } else {
                str = "recent_outgoing_transactions";
                ImmutableList immutableList3 = C45204LZg.A03;
            }
            N0x.A00(n0x, paymentTransaction, str);
            C02M.A00(-1094759004);
            N1Z n1z = this.A06;
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.setAction("com.facebook.messaging.payment.ACTION_NEW_TRANSFER");
            n1z.A00.Cur(intentA03);
            String str2 = AbstractC44811L6q.A0k(this.A07.A00).equals(String.valueOf(c59225TkT.recipientFbId)) ? "p2p_receive" : "p2p_send";
            C35291fi c35291fi = this.A00;
            if (LNM.A00 == null) {
                synchronized (LNM.class) {
                    if (LNM.A00 == null) {
                        LNM.A00 = new LNM(c35291fi);
                    }
                }
            }
            LNM lnm = LNM.A00;
            C45075LNs c45075LNsA05 = C45075LNs.A05("p2p_sync_delta", str2);
            c45075LNsA05.A0E("delta_name", "DeltaNewTransfer");
            c45075LNsA05.A0A(c59225TkT.irisSeqId, "iris_seq_id");
            lnm.A03(c45075LNsA05);
            bundleA0G.putParcelable("newPaymentTransaction", paymentTransaction);
            return bundleA0G;
        } catch (Throwable th) {
            C02M.A00(1413477122);
            throw th;
        }
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        C59225TkT c59225TkT = (C59225TkT) C56615SLq.A00((C56615SLq) c34199GCc.A02, 1);
        PaymentTransaction paymentTransaction = (PaymentTransaction) bundle.getParcelable("newPaymentTransaction");
        if (paymentTransaction != null) {
            C48316MzA c48316MzA = this.A02;
            c48316MzA.A00(paymentTransaction);
            Long l = c59225TkT.offlineThreadingId;
            if (l != null) {
                long jLongValue = l.longValue();
                synchronized (c48316MzA) {
                    c48316MzA.A00.put(Long.valueOf(jLongValue), paymentTransaction);
                }
            }
            this.A06.A00(paymentTransaction.A07, Long.parseLong(paymentTransaction.A0B));
        }
    }
}
