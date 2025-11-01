package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.marketplace.banner.plugins.createnewitemcta.MarketplaceCreateNewItemCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.scaledratebuyercta.MarketplaceScaledRateBuyerCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.scaledratesellercta.MarketplaceScaledRateSellerCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.seedetailscta.MarketplaceSeeDetailsCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.viewmoreitemscta.MarketplaceViewMoreItemsCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.viewprofilecta.MarketplaceViewProfileCtaHandler;
import com.facebook.messaging.marketplace.banner.plugins.viewsimilaritemscta.MarketplaceViewSimilarItemsCtaHandler;
import com.facebook.messenger.nulltransport.NullTransport;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mca.SlimMailbox;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.payments.p2p.messenger.plugins.banner.acceptpendingpaymentcta.PaymentAcceptPendingPaymentHandler;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ryt */
/* loaded from: classes11.dex */
public final class C56244Ryt implements MailboxCallback {

    /* renamed from: $t */
    public final int f3262$t;
    public final Object A00;

    @NeverInline
    public C56244Ryt(Object obj, int i) {
        this.f3262$t = i;
        this.A00 = obj;
    }

    @NeverInline
    public static String A00(ECS ecs) {
        return ecs.mResultSet.getString(0, 5);
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        String strA00;
        Uri uriA04;
        C140926iV c140926iVA0K;
        FbUserSession fbUserSession;
        Context context;
        String str;
        String strA002;
        String strA003;
        String strA004;
        String strA005;
        String strA006;
        Number number;
        Function1 function1;
        Object objA0Y;
        String strA007;
        Long lA0Y;
        MailboxObservableImpl mailboxObservableImpl;
        Object sjm;
        try {
            switch (this.f3262$t) {
                case 0:
                    CQLResultSet cQLResultSet = (CQLResultSet) obj;
                    C59041ThG c59041ThG = (C59041ThG) this.A00;
                    C34Q c34q = c59041ThG.A00;
                    MailboxCallback mailboxCallback = c59041ThG.A02;
                    MailboxNullable mailboxNullableA0x = ECF.A0x(cQLResultSet == null ? null : new SJO(cQLResultSet));
                    c34q.setResult(mailboxNullableA0x);
                    mailboxCallback.onCompletion(mailboxNullableA0x);
                    return;
                case 1:
                    CQLResultSet cQLResultSet2 = (CQLResultSet) obj;
                    mailboxObservableImpl = (MailboxObservableImpl) ((C59116TiT) this.A00).A04;
                    sjm = null;
                    if (cQLResultSet2 != null) {
                        sjm = new SJM(cQLResultSet2);
                    }
                    mailboxObservableImpl.setResult(ECF.A0x(sjm));
                    return;
                case 2:
                    CQLResultSet cQLResultSet3 = (CQLResultSet) obj;
                    mailboxObservableImpl = (MailboxObservableImpl) ((C59116TiT) this.A00).A04;
                    sjm = null;
                    if (cQLResultSet3 != null) {
                        sjm = new SJI(cQLResultSet3);
                    }
                    mailboxObservableImpl.setResult(ECF.A0x(sjm));
                    return;
                case 3:
                    CQLResultSet cQLResultSet4 = (CQLResultSet) obj;
                    mailboxObservableImpl = (MailboxObservableImpl) ((C59033Th6) this.A00).A04;
                    sjm = null;
                    if (cQLResultSet4 != null) {
                        sjm = new SJG(cQLResultSet4);
                    }
                    mailboxObservableImpl.setResult(ECF.A0x(sjm));
                    return;
                case 4:
                    CQLResultSet cQLResultSet5 = (CQLResultSet) obj;
                    mailboxObservableImpl = (MailboxObservableImpl) ((C59033Th6) this.A00).A03;
                    sjm = null;
                    if (cQLResultSet5 != null) {
                        sjm = new SJH(cQLResultSet5);
                    }
                    mailboxObservableImpl.setResult(ECF.A0x(sjm));
                    return;
                case 5:
                    Sf4 sf4 = (Sf4) obj;
                    boolean z = sf4.A01;
                    String strA008 = AbstractC50862Ofx.A00(3);
                    if (!z) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("cancelStreamDownload error: ");
                        C18960nH.A0E(strA008, AnonymousClass001.A0b(sf4.A00, sbA0k));
                    }
                    R55 r55 = (R55) ((InterfaceC55932Rsi) this.A00);
                    QPN qpn = r55.A01;
                    qpn.hashCode();
                    QLC qlc = qpn.A01;
                    qlc.A0B.set(false);
                    qlc.A0C.set(false);
                    Object obj2 = qlc.A08;
                    synchronized (obj2) {
                        obj2.notifyAll();
                    }
                    R55.A00(r55);
                    return;
                case 6:
                    ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                    if (ecsA0e == null || C18N.A04(ecsA0e) <= 0 || (strA00 = A00(ecsA0e)) == null) {
                        return;
                    }
                    MarketplaceCreateNewItemCtaHandler marketplaceCreateNewItemCtaHandler = (MarketplaceCreateNewItemCtaHandler) this.A00;
                    uriA04 = C0C4.A04(strA00);
                    if (uriA04 != null) {
                        c140926iVA0K = ECH.A0K(marketplaceCreateNewItemCtaHandler.A02);
                        fbUserSession = marketplaceCreateNewItemCtaHandler.A01;
                        context = marketplaceCreateNewItemCtaHandler.A00;
                        str = "MarketplaceCreateNewItemCtaHandler.invoke";
                        c140926iVA0K.A0M(context, uriA04, fbUserSession, str);
                        return;
                    }
                    return;
                case 7:
                    ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                    if (ecsA0e2 == null || C18N.A04(ecsA0e2) <= 0 || (strA002 = A00(ecsA0e2)) == null) {
                        return;
                    }
                    MarketplaceScaledRateBuyerCtaHandler marketplaceScaledRateBuyerCtaHandler = (MarketplaceScaledRateBuyerCtaHandler) this.A00;
                    uriA04 = C0C4.A04(strA002);
                    if (uriA04 != null) {
                        c140926iVA0K = ECH.A0K(marketplaceScaledRateBuyerCtaHandler.A02);
                        fbUserSession = marketplaceScaledRateBuyerCtaHandler.A01;
                        context = marketplaceScaledRateBuyerCtaHandler.A00;
                        str = "MarketplaceScaledRateBuyerCtaHandler.invoke";
                        c140926iVA0K.A0M(context, uriA04, fbUserSession, str);
                        return;
                    }
                    return;
                case 8:
                    ECS ecsA0e3 = AbstractC22352AkD.A0e(obj);
                    if (ecsA0e3 == null || C18N.A04(ecsA0e3) <= 0) {
                        return;
                    }
                    ecsA0e3.mResultSet.getString(0, 5);
                    String string = ecsA0e3.mResultSet.getString(0, 5);
                    if (string != null) {
                        MarketplaceScaledRateSellerCtaHandler marketplaceScaledRateSellerCtaHandler = (MarketplaceScaledRateSellerCtaHandler) this.A00;
                        uriA04 = C0C4.A04(string);
                        if (uriA04 != null) {
                            c140926iVA0K = ECH.A0K(marketplaceScaledRateSellerCtaHandler.A02);
                            fbUserSession = marketplaceScaledRateSellerCtaHandler.A01;
                            context = marketplaceScaledRateSellerCtaHandler.A00;
                            str = "MarketplaceScaledRateSellerCtaHandler.invoke";
                            c140926iVA0K.A0M(context, uriA04, fbUserSession, str);
                            return;
                        }
                        return;
                    }
                    return;
                case 9:
                    ECS ecsA0e4 = AbstractC22352AkD.A0e(obj);
                    if (ecsA0e4 == null || C18N.A04(ecsA0e4) <= 0 || (strA003 = A00(ecsA0e4)) == null) {
                        return;
                    }
                    MarketplaceSeeDetailsCtaHandler marketplaceSeeDetailsCtaHandler = (MarketplaceSeeDetailsCtaHandler) this.A00;
                    uriA04 = C0C4.A04(strA003);
                    if (uriA04 != null) {
                        c140926iVA0K = ECH.A0K(marketplaceSeeDetailsCtaHandler.A02);
                        fbUserSession = marketplaceSeeDetailsCtaHandler.A01;
                        context = marketplaceSeeDetailsCtaHandler.A00;
                        str = "MarketplaceSeeDetailsCtaHandler.invoke";
                        c140926iVA0K.A0M(context, uriA04, fbUserSession, str);
                        return;
                    }
                    return;
                case 10:
                    ECS ecsA0e5 = AbstractC22352AkD.A0e(obj);
                    if (ecsA0e5 == null || C18N.A04(ecsA0e5) <= 0 || (strA004 = A00(ecsA0e5)) == null) {
                        return;
                    }
                    MarketplaceViewMoreItemsCtaHandler marketplaceViewMoreItemsCtaHandler = (MarketplaceViewMoreItemsCtaHandler) this.A00;
                    uriA04 = C0C4.A04(strA004);
                    if (uriA04 != null) {
                        c140926iVA0K = ECH.A0K(marketplaceViewMoreItemsCtaHandler.A02);
                        fbUserSession = marketplaceViewMoreItemsCtaHandler.A01;
                        context = marketplaceViewMoreItemsCtaHandler.A00;
                        str = "MarketplaceViewMoreItemsCtaHandler.invoke";
                        c140926iVA0K.A0M(context, uriA04, fbUserSession, str);
                        return;
                    }
                    return;
                case 11:
                    ECS ecsA0e6 = AbstractC22352AkD.A0e(obj);
                    if (ecsA0e6 == null || C18N.A04(ecsA0e6) <= 0 || (strA005 = A00(ecsA0e6)) == null) {
                        return;
                    }
                    MarketplaceViewProfileCtaHandler marketplaceViewProfileCtaHandler = (MarketplaceViewProfileCtaHandler) this.A00;
                    uriA04 = C0C4.A04(strA005);
                    if (uriA04 != null) {
                        c140926iVA0K = ECH.A0K(marketplaceViewProfileCtaHandler.A02);
                        fbUserSession = marketplaceViewProfileCtaHandler.A01;
                        context = marketplaceViewProfileCtaHandler.A00;
                        str = "MarketplaceViewProfileCtaHandler.invoke";
                        c140926iVA0K.A0M(context, uriA04, fbUserSession, str);
                        return;
                    }
                    return;
                case 12:
                    ECS ecsA0e7 = AbstractC22352AkD.A0e(obj);
                    if (ecsA0e7 == null || C18N.A04(ecsA0e7) <= 0 || (strA006 = A00(ecsA0e7)) == null) {
                        return;
                    }
                    MarketplaceViewSimilarItemsCtaHandler marketplaceViewSimilarItemsCtaHandler = (MarketplaceViewSimilarItemsCtaHandler) this.A00;
                    uriA04 = C0C4.A04(strA006);
                    if (uriA04 != null) {
                        c140926iVA0K = ECH.A0K(marketplaceViewSimilarItemsCtaHandler.A02);
                        fbUserSession = marketplaceViewSimilarItemsCtaHandler.A01;
                        context = marketplaceViewSimilarItemsCtaHandler.A00;
                        str = "MarketplaceViewSimilarItemsCtaHandler.invoke";
                        c140926iVA0K.A0M(context, uriA04, fbUserSession, str);
                        return;
                    }
                    return;
                case 13:
                    MailboxNullable mailboxNullable = (MailboxNullable) obj;
                    C24750yX.A0G(mailboxNullable, 0);
                    ECS ecs = (ECS) mailboxNullable.value;
                    if (ecs != null) {
                        function1 = (Function1) this.A00;
                        objA0Y = ecs.mResultSet.getString(0, 0);
                        function1.invoke(objA0Y);
                        return;
                    }
                    return;
                case 14:
                    Number number2 = (Number) ((MailboxNullable) obj).value;
                    if (number2 == null || (lA0Y = AbstractC93744aC.A0Y(number2)) == null || lA0Y.longValue() <= 0) {
                        ((AbstractC62992t9) this.A00).set(null);
                        return;
                    } else {
                        ((AbstractC62992t9) this.A00).set(lA0Y);
                        return;
                    }
                case 15:
                    ((Mailbox) obj).addStoredProcedureChangedListener(((C56569SIa) this.A00).A04);
                    return;
                case 16:
                    ((Mailbox) obj).removeStoredProcedureChangedListener(((C56569SIa) this.A00).A04);
                    return;
                case 17:
                    Mailbox mailbox = (Mailbox) obj;
                    C58368TBu c58368TBu = (C58368TBu) this.A00;
                    TI9 ti9 = NullTransport.Companion;
                    C24750yX.A0G(mailbox, 1);
                    NullTransport nullTransport = new NullTransport();
                    nullTransport.nativeHolder = NullTransport.initNativeHolder(mailbox, "NullTransport");
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c58368TBu.mNullTransport = nullTransport;
                    return;
                case 18:
                    Boolean bool = (Boolean) obj;
                    C58453TGs c58453TGs = (C58453TGs) this.A00;
                    c58453TGs.A0N = false;
                    if (bool != null) {
                        C18N.A1I(C273418w.A0A(c58453TGs.A08), c58453TGs.A0I, !bool.booleanValue());
                        return;
                    }
                    return;
                case 19:
                    C58373TBz c58373TBz = (C58373TBz) obj;
                    if (c58373TBz == null || (number = c58373TBz.A00) == null) {
                        return;
                    }
                    function1 = (Function1) this.A00;
                    objA0Y = AbstractC93744aC.A0Y(number);
                    function1.invoke(objA0Y);
                    return;
                case 20:
                    CQLResultSet cQLResultSet6 = (CQLResultSet) obj;
                    mailboxObservableImpl = (MailboxObservableImpl) ((Th4) this.A00).A04;
                    sjm = null;
                    if (cQLResultSet6 != null) {
                        sjm = new C6DI(cQLResultSet6);
                    }
                    mailboxObservableImpl.setResult(ECF.A0x(sjm));
                    return;
                case 21:
                    C31381Sn.A01(((C34W) this.A00).A01);
                    return;
                case 22:
                    ((SlimMailbox) obj).mCallbackExecutor.execute((Runnable) this.A00);
                    return;
                case 23:
                    ECS ecsA0e8 = AbstractC22352AkD.A0e(obj);
                    if (ecsA0e8 == null || C18N.A04(ecsA0e8) <= 0 || (strA007 = A00(ecsA0e8)) == null) {
                        return;
                    }
                    PaymentAcceptPendingPaymentHandler paymentAcceptPendingPaymentHandler = (PaymentAcceptPendingPaymentHandler) this.A00;
                    C140926iV c140926iVA0K2 = ECH.A0K(paymentAcceptPendingPaymentHandler.A02);
                    FbUserSession fbUserSession2 = paymentAcceptPendingPaymentHandler.A01;
                    Context context2 = paymentAcceptPendingPaymentHandler.A00;
                    Uri uriA042 = C0C4.A04(strA007);
                    C24750yX.A0C(uriA042);
                    c140926iVA0K2.A0M(context2, uriA042, fbUserSession2, "PaymentAcceptPendingPaymentHandler.invoke");
                    return;
                default:
                    CQLResultSet cQLResultSet7 = (CQLResultSet) obj;
                    mailboxObservableImpl = (MailboxObservableImpl) ((C59116TiT) this.A00).A04;
                    sjm = null;
                    if (cQLResultSet7 != null) {
                        sjm = new C56597SJl(cQLResultSet7);
                    }
                    mailboxObservableImpl.setResult(ECF.A0x(sjm));
                    return;
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
    }
}
