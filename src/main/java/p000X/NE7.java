package p000X;

import com.facebook.payments.p2p.model.Amount;
import com.facebook.payments.p2p.model.CommerceOrder;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.facebook.payments.p2p.model.Receiver;
import com.facebook.payments.p2p.model.Sender;

/* loaded from: classes9.dex */
public final class NE7 {
    public C58462jc A00;
    public Amount A01;
    public Amount A02;
    public CommerceOrder A03;
    public EnumC46606MHo A04;
    public Receiver A05;
    public Sender A06;
    public EnumC56819SXd A07;
    public C45678LiJ A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public boolean A0E;

    public static NE7 A00(PaymentTransaction paymentTransaction) {
        NE7 ne7 = new NE7();
        ne7.A0B = paymentTransaction.A0B;
        ne7.A04 = paymentTransaction.A04;
        ne7.A06 = paymentTransaction.A06;
        ne7.A05 = paymentTransaction.A05;
        ne7.A07 = paymentTransaction.A07;
        ne7.A01 = paymentTransaction.A01;
        ne7.A02 = paymentTransaction.A02;
        ne7.A0A = paymentTransaction.A0A;
        ne7.A09 = paymentTransaction.A09;
        ne7.A0D = paymentTransaction.A0D;
        ne7.A00 = paymentTransaction.A00;
        ne7.A08 = paymentTransaction.A08;
        ne7.A03 = paymentTransaction.A03;
        ne7.A0C = paymentTransaction.A0C;
        ne7.A0E = paymentTransaction.A0E;
        return ne7;
    }
}
