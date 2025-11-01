package p000X;

import android.os.Parcelable;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.payments.p2p.model.Amount;
import com.facebook.payments.p2p.model.CommerceOrder;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.facebook.payments.p2p.model.Receiver;
import com.facebook.payments.p2p.model.Sender;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MXQ {
    public C0NH A00;
    public C45761zk A01;
    public MPF A02;

    public PaymentTransaction A00(C58462jc c58462jc) {
        EnumC46606MHo enumC46606MHo;
        String strA0v;
        String strA0v2;
        Parcelable.Creator creator = PaymentTransaction.CREATOR;
        CommerceOrder commerceOrder = null;
        Sender sender = null;
        EnumC56819SXd enumC56819SXdA00 = null;
        String strA0m = c58462jc.A0m();
        String typeName = c58462jc.getTypeName();
        EnumC46606MHo[] enumC46606MHoArrValues = EnumC46606MHo.values();
        int length = enumC46606MHoArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                enumC46606MHo = EnumC46606MHo.UNKNOWN;
                break;
            }
            enumC46606MHo = enumC46606MHoArrValues[i];
            if (enumC46606MHo.mValue.equalsIgnoreCase(typeName)) {
                break;
            }
            i++;
        }
        String strValueOf = String.valueOf(c58462jc.getTimeValue(1932333101));
        String strValueOf2 = String.valueOf(c58462jc.getTimeValue(-472881199));
        C58462jc c58462jcA0K = C18N.A0K(c58462jc, 1070233947, 299761361);
        String strValueOf3 = String.valueOf(c58462jc.getTimeValue(1563774017));
        String strA0t = c58462jc.A0t(1234304940);
        boolean booleanValue = c58462jc.getBooleanValue(-1165065198);
        if (enumC46606MHo == EnumC46606MHo.UNKNOWN) {
            this.A00.DBS("P2P", AbstractC10760Rg.A0k("Cannot map ", c58462jc.getTypeName(), "! Please add to PaymentType.java"), AbstractC10760Rg.A06("P2P - Unable to parse transaction type", c58462jc.getTypeName()));
            return null;
        }
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, -905962955, 684260477);
        if (ht4A0J != null) {
            sender = new Sender(ht4A0J.A0m(), ht4A0J.A0l(), ht4A0J.getBooleanValue(-401406676));
        } else if (EnumC46606MHo.INCENTIVE_TRANSACTION.equals(enumC46606MHo)) {
            int iA04 = this.A01.A04(EnumC34131dQ.A0K);
            sender = new Sender();
            sender.mId = null;
            sender.mName = "From Meta Pay";
            sender.mIsMessengerUser = false;
            sender.mThumbnailResId = iA04;
            sender.mId = ConstantsKt.CAMERA_ID_FRONT;
            sender.mName = "From Meta Pay";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        HT4 ht4A0J2 = C18N.A0J(c58462jc, C58462jc.class, 64273241, 684260477);
        Receiver receiver = ht4A0J2 != null ? new Receiver(ht4A0J2.A0m(), ht4A0J2.A0l(), ht4A0J2.getBooleanValue(-401406676)) : null;
        HT4 ht4A0J3 = C18N.A0J(c58462jc, C45909LmF.class, -1413853096, 57213880);
        Amount amountA0M = ht4A0J3 != null ? AbstractC44813L6s.A0M(ht4A0J3) : null;
        HT4 ht4A0J4 = C18N.A0J(c58462jc, C45909LmF.class, -1683810307, 57213880);
        Amount amountA0M2 = ht4A0J4 != null ? AbstractC44813L6s.A0M(ht4A0J4) : null;
        if (ht4A0J2 != null && (strA0v = c58462jc.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(23), 1059235906)) != null && (strA0v2 = c58462jc.A0v(GraphQLStringDefUtil.A00(), "GraphQLPeerToPeerTransferSenderStatus", -1033192132)) != null) {
            if (AbstractC44811L6q.A0k(this.A02.A00).equals(ht4A0J2.A0m())) {
                strA0v2 = strA0v;
            }
            enumC56819SXdA00 = EnumC56819SXd.A00(strA0v2);
        }
        C45678LiJ c45678LiJ = (C45678LiJ) c58462jc.A0L(537729887, C45678LiJ.class, 1180209620);
        C45678LiJ c45678LiJ2 = c45678LiJ != null ? c45678LiJ : null;
        HT4 ht4A0J5 = C18N.A0J(c58462jc, C58462jc.class, -1973222166, -2054921640);
        if (ht4A0J5 != null) {
            String strA0m2 = ht4A0J5.A0m();
            String strA0l = ht4A0J5.A0l();
            String strA0j = ht4A0J5.A0j();
            String strA0t2 = ht4A0J5.A0t(1247651182);
            String strA0t3 = ht4A0J5.A0t(-877823861);
            commerceOrder = new CommerceOrder();
            commerceOrder.mId = strA0m2;
            commerceOrder.mName = strA0l;
            commerceOrder.mDescription = strA0j;
            commerceOrder.mSellerInfo = strA0t2;
            commerceOrder.mImageUrl = strA0t3;
        }
        PaymentTransaction paymentTransaction = new PaymentTransaction();
        paymentTransaction.A0B = strA0m;
        paymentTransaction.A04 = enumC46606MHo;
        paymentTransaction.A0A = strValueOf;
        paymentTransaction.A07 = enumC56819SXdA00;
        paymentTransaction.A0D = strValueOf2;
        paymentTransaction.A09 = strValueOf3;
        paymentTransaction.A06 = sender;
        paymentTransaction.A05 = receiver;
        paymentTransaction.A01 = amountA0M;
        paymentTransaction.A02 = amountA0M2;
        paymentTransaction.A00 = c58462jcA0K;
        paymentTransaction.A08 = c45678LiJ2;
        paymentTransaction.A03 = commerceOrder;
        paymentTransaction.A0C = strA0t;
        paymentTransaction.A0E = booleanValue;
        PaymentTransaction.A01(paymentTransaction);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return paymentTransaction;
    }
}
