package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationbooknow.BuyerPersistentNavigationBookNowImplementation;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationcart.BuyerPersistentNavigationCartImplementation;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationcatalog.BuyerPersistentNavigationCatalogImplementation;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationgetquote.BuyerPersistentNavigationGetQuoteImplementation;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.persistentnavigationcomposerlifecycle.PersistentNavigationComposerLifecycleImplementation;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Dgr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28792Dgr implements Runnable {
    public static final String __redex_internal_original_name = "PersistentNavigationComposerLifecycleImplementation$onThreadUpdated$callback$1$1$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C25758CBw A01;
    public final /* synthetic */ PersistentNavigationComposerLifecycleImplementation A02;

    @NeverInline
    public RunnableC28792Dgr(C25758CBw c25758CBw, PersistentNavigationComposerLifecycleImplementation persistentNavigationComposerLifecycleImplementation, int i) {
        this.A02 = persistentNavigationComposerLifecycleImplementation;
        this.A01 = c25758CBw;
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x01de  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        User user;
        C180208df c180208dfA00;
        User user2;
        String str;
        C180208df c180208dfA002;
        User user3;
        String str2;
        C180208df c180208dfA003;
        User user4;
        String str3;
        C180208df c180208dfA004;
        User user5;
        String str4;
        String str5;
        PersistentNavigationComposerLifecycleImplementation persistentNavigationComposerLifecycleImplementation = this.A02;
        C137826cw c137826cw = (C137826cw) C273418w.A0D(persistentNavigationComposerLifecycleImplementation.A02);
        FbUserSession fbUserSession = persistentNavigationComposerLifecycleImplementation.A00;
        boolean z = this.A01.mResultSet.getBoolean(0, 2);
        int i = this.A00;
        if (c137826cw.A04 != null) {
            InterfaceC161457h9 interfaceC161457h9 = c137826cw.A03;
            if (interfaceC161457h9 == null) {
                str5 = "hasCurrentThread";
            } else {
                C180208df c180208dfA005 = C136696ax.A00(interfaceC161457h9);
                if (c180208dfA005 == null || (user = c180208dfA005.A03) == null || !user.A0D() || !C18N.A1X(C1CO.A08(), 36317547670745768L)) {
                    return;
                }
                c137826cw.A05 = true;
                c137826cw.A06 = z;
                c137826cw.A00 = i;
                C137866d0 c137866d0 = c137826cw.A02;
                if (c137866d0 != null) {
                    C137856cz c137856cz = c137866d0.A00.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = c137856cz.A0A;
                    c1ye.A05(AbstractC93724aA.A00(400), "init");
                    try {
                        if (C137856cz.A02(c137856cz)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(402), "init");
                            try {
                                try {
                                    BuyerPersistentNavigationCartImplementation buyerPersistentNavigationCartImplementation = c137856cz.A01;
                                    InterfaceC161457h9 interfaceC161457h92 = buyerPersistentNavigationCartImplementation.A04;
                                    if (interfaceC161457h92 != null && (c180208dfA004 = C136696ax.A00(interfaceC161457h92)) != null && (user5 = c180208dfA004.A03) != null && (str4 = user5.A17) != null && ((C137826cw) C273418w.A0D(buyerPersistentNavigationCartImplementation.A03)).A06) {
                                        C28271DSr c28271DSr = new C28271DSr(str4, buyerPersistentNavigationCartImplementation, 0);
                                        FbUserSession fbUserSession2 = buyerPersistentNavigationCartImplementation.A01;
                                        Context context = buyerPersistentNavigationCartImplementation.A00;
                                        CBO cbo = (CBO) AbstractC29061Hl.A04(context, fbUserSession2, 99773);
                                        cbo.A00(c28271DSr, Long.parseLong(str4));
                                        if (!C24750yX.areEqual(buyerPersistentNavigationCartImplementation.A08, str4)) {
                                            buyerPersistentNavigationCartImplementation.A06 = new C28266DSm(cbo, c28271DSr, str4);
                                            C4GJ c4gj = (C4GJ) AbstractC29061Hl.A04(context, fbUserSession2, 16585);
                                            InterfaceC76223ei interfaceC76223ei = buyerPersistentNavigationCartImplementation.A06;
                                            if (interfaceC76223ei == null) {
                                                C24750yX.A0O("storedProcedureChangedListener");
                                                throw C0RU.createAndThrow();
                                            }
                                            AbstractC45281yp.A00(interfaceC76223ei, c4gj);
                                            buyerPersistentNavigationCartImplementation.A08 = str4;
                                        }
                                    }
                                    C18P.A18(c1ye);
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                        if (C137856cz.A03(c137856cz)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(403), "init");
                            BuyerPersistentNavigationCatalogImplementation buyerPersistentNavigationCatalogImplementation = c137856cz.A02;
                            InterfaceC161457h9 interfaceC161457h93 = buyerPersistentNavigationCatalogImplementation.A03;
                            if (interfaceC161457h93 != null && (c180208dfA003 = C136696ax.A00(interfaceC161457h93)) != null && (user4 = c180208dfA003.A03) != null && (str3 = user4.A17) != null) {
                                ((C30449ENp) C273318u.A05(buyerPersistentNavigationCatalogImplementation.A00, 98825)).A00(buyerPersistentNavigationCatalogImplementation.A01, str3, new C22481AmL(str3, buyerPersistentNavigationCatalogImplementation, 4));
                            }
                            C18P.A18(c1ye);
                        }
                        if (C137856cz.A01(c137856cz)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(401), "init");
                            BuyerPersistentNavigationBookNowImplementation buyerPersistentNavigationBookNowImplementation = c137856cz.A00;
                            boolean z2 = ((C137826cw) C273418w.A0D(buyerPersistentNavigationBookNowImplementation.A02)).A00 == 1 && C18N.A1X(C1CO.A08(), 36322482587782040L);
                            buyerPersistentNavigationBookNowImplementation.A04 = z2;
                            if (z2) {
                                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "p2b_diff_msgr_consumer_actions_impression");
                                if (c62112rgA0A.isSampled()) {
                                    long j = 0;
                                    c62112rgA0A.A0J("user_id");
                                    InterfaceC161457h9 interfaceC161457h94 = buyerPersistentNavigationBookNowImplementation.A03;
                                    if (interfaceC161457h94 != null && (c180208dfA002 = C136696ax.A00(interfaceC161457h94)) != null && (user3 = c180208dfA002.A03) != null && (str2 = user3.A17) != null) {
                                        j = Long.parseLong(str2);
                                    }
                                    AbstractC93744aC.A1A(c62112rgA0A, j);
                                    c62112rgA0A.A5q(C8VO.IN_PERSISTENT_NAV, "entrypoint");
                                    c62112rgA0A.A5q(C9ZY.LEAD_FORM_BOOK_NOW, "action_type");
                                    c62112rgA0A.Beo();
                                }
                            }
                            ((C137826cw) C273418w.A0D(buyerPersistentNavigationBookNowImplementation.A02)).A02(buyerPersistentNavigationBookNowImplementation.A01);
                            C18P.A18(c1ye);
                        }
                        if (C137856cz.A04(c137856cz)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(404), "init");
                            BuyerPersistentNavigationGetQuoteImplementation buyerPersistentNavigationGetQuoteImplementation = c137856cz.A03;
                            if (((C137826cw) C273418w.A0D(buyerPersistentNavigationGetQuoteImplementation.A02)).A00 == 2) {
                                boolean z3 = C18N.A1X(C1CO.A08(), 36322482587782040L);
                                buyerPersistentNavigationGetQuoteImplementation.A05 = z3;
                                if (z3) {
                                    C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "p2b_diff_msgr_consumer_actions_impression");
                                    if (c62112rgA0A2.isSampled()) {
                                        long j2 = 0;
                                        c62112rgA0A2.A0J("user_id");
                                        InterfaceC161457h9 interfaceC161457h95 = buyerPersistentNavigationGetQuoteImplementation.A03;
                                        if (interfaceC161457h95 != null && (c180208dfA00 = C136696ax.A00(interfaceC161457h95)) != null && (user2 = c180208dfA00.A03) != null && (str = user2.A17) != null) {
                                            j2 = Long.parseLong(str);
                                        }
                                        AbstractC93744aC.A1A(c62112rgA0A2, j2);
                                        c62112rgA0A2.A5q(C8VO.IN_PERSISTENT_NAV, "entrypoint");
                                        c62112rgA0A2.A5q(C9ZY.LEAD_FORM_GET_QUOTE, "action_type");
                                        c62112rgA0A2.Beo();
                                    }
                                }
                                ((C137826cw) C273418w.A0D(buyerPersistentNavigationGetQuoteImplementation.A02)).A02(buyerPersistentNavigationGetQuoteImplementation.A01);
                            }
                        }
                        if (C137856cz.A05(c137856cz)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(405), "init");
                            throw AnonymousClass001.A0R("isVisible");
                        }
                        c1ye.A00();
                        c137826cw.A02(fbUserSession);
                        return;
                    } catch (Throwable th) {
                        c1ye.A00();
                        throw th;
                    }
                }
                str5 = "buyerPersistentNavigationInterface";
            }
            C24750yX.A0O(str5);
            throw C0RU.createAndThrow();
        }
    }
}
