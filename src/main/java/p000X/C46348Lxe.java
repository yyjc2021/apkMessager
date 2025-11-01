package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2p.datamodel.GeneralP2pPaymentCustomConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Lxe */
/* loaded from: classes9.dex */
public final class C46348Lxe extends N3y {
    public Context A00;
    public C62082rd A01;
    public InterfaceC76673fl A02;
    public C46350Lxg A03;
    public P2pPaymentConfig A04;
    public C48275MyS A05;
    public N1Y A06;
    public C48388N2b A07;

    public static void A00(FbUserSession fbUserSession, C46348Lxe c46348Lxe, InterfaceC50534OXh interfaceC50534OXh, MH2 mh2) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C46350Lxg c46350Lxg = c46348Lxe.A03;
        ImmutableList immutableList = c46350Lxg.A0B;
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof PaymentCard) {
                    builderA0x.add(next);
                }
            }
        }
        PaymentMethod paymentMethod = c46350Lxg.A08;
        PaymentCard paymentCard = paymentMethod instanceof PaymentCard ? (PaymentCard) paymentMethod : null;
        GeneralP2pPaymentCustomConfig generalP2pPaymentCustomConfig = (GeneralP2pPaymentCustomConfig) c46348Lxe.A04.A09;
        ImmutableList.m410of();
        c46348Lxe.A07.A02(fbUserSession, interfaceC50534OXh, new C48184MvV(c46348Lxe.A01, generalP2pPaymentCustomConfig.A00, c46348Lxe.A04.A07, paymentCard, mh2, builderA0x.build(), null, false));
    }
}
