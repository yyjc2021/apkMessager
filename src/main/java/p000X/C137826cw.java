package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationcart.BuyerPersistentNavigationCartImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6cw */
/* loaded from: classes4.dex */
public final class C137826cw {
    public int A00;
    public LithoView A01;
    public C137866d0 A02;
    public InterfaceC161457h9 A03;
    public C43961wV A04;
    public boolean A05;
    public boolean A06;
    public final Context A07;
    public final C273418w A08;
    public final C137836cx A09;

    public C137826cw(Context context) {
        C24750yX.A0G(context, 1);
        this.A07 = context;
        this.A08 = C27791Ba.A00(context, 69136);
        this.A09 = new C137836cx(this);
    }

    private final AnonymousClass271 A00(List list) {
        Context context = this.A07;
        C41681s6 c41681s6 = new C41681s6(context);
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        C137866d0 c137866d0 = this.A02;
        if (c137866d0 == null) {
            C24750yX.A0O("buyerPersistentNavigationInterface");
            throw C0RU.createAndThrow();
        }
        C195429Jp c195429Jp = new C195429Jp();
        c195429Jp.A01 = list;
        c195429Jp.A00 = c137866d0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass273A00.A2P(c195429Jp);
        anonymousClass273A00.A1O(2132344837);
        anonymousClass273A00.A15(migColorScheme.BHB());
        return anonymousClass273A00.A00;
    }

    public final void A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C43961wV c43961wV = this.A04;
        if (c43961wV == null || !c43961wV.A06()) {
            return;
        }
        C43961wV c43961wV2 = this.A04;
        if (c43961wV2 == null) {
            C24750yX.A0O("persistentNavigationViewStub");
            throw C0RU.createAndThrow();
        }
        c43961wV2.A03();
        if (C18N.A1X(C1CO.A08(), 36324969373784099L)) {
            return;
        }
        C0M4 c0m4 = this.A08.A00;
        ((C137416cF) c0m4.get()).A09 = false;
        ((C137416cF) c0m4.get()).A04(fbUserSession, null, null, false);
    }

    public final void A02(FbUserSession fbUserSession) {
        String str;
        C24750yX.A0G(fbUserSession, 0);
        if (this.A05) {
            C137866d0 c137866d0 = this.A02;
            if (c137866d0 != null) {
                C137856cz c137856cz = c137866d0.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c137856cz.A0A;
                c1ye.A05("messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.buyerpersistentnavigationinterface.BuyerPersistentNavigationInterfaceSpec", "getItem");
                try {
                    ArrayList arrayListA0u = AnonymousClass001.A0u(C137856cz.A00(c137856cz));
                    if (C137856cz.A02(c137856cz)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.composerpersistentnavigation.buyerpersistentnavigationcart.BuyerPersistentNavigationCartImplementation", "getItem");
                        try {
                            try {
                                BuyerPersistentNavigationCartImplementation buyerPersistentNavigationCartImplementation = c137856cz.A01;
                                arrayListA0u.add(new BTL(buyerPersistentNavigationCartImplementation.A07, "cart", buyerPersistentNavigationCartImplementation.A09));
                            } catch (Exception e) {
                                throw e;
                            }
                        } finally {
                            C18P.A18(c1ye);
                        }
                    }
                    if (C137856cz.A03(c137856cz)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.composerpersistentnavigation.buyerpersistentnavigationcatalog.BuyerPersistentNavigationCatalogImplementation", "getItem");
                        arrayListA0u.add(new BTL((Number) 0, AbstractC165597oP.A00(78), c137856cz.A02.A05));
                    }
                    if (C137856cz.A01(c137856cz)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.composerpersistentnavigation.buyerpersistentnavigationbooknow.BuyerPersistentNavigationBookNowImplementation", "getItem");
                        arrayListA0u.add(new BTL((Number) 0, "book_now", c137856cz.A00.A04));
                    }
                    if (C137856cz.A04(c137856cz)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.composerpersistentnavigation.buyerpersistentnavigationgetquote.BuyerPersistentNavigationGetQuoteImplementation", "getItem");
                        arrayListA0u.add(new BTL((Number) 0, "get_quote", c137856cz.A03.A05));
                    }
                    if (C137856cz.A05(c137856cz)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.composerpersistentnavigation.buyerpersistentnavigationinfo.BuyerPersistentNavigationInfoImplementation", "getItem");
                        throw AnonymousClass001.A0R("isVisible");
                    }
                    while (arrayListA0u.size() < C137856cz.A00(c137856cz)) {
                        arrayListA0u.add(null);
                    }
                    c1ye.A00();
                    if (!(arrayListA0u instanceof Collection) || !arrayListA0u.isEmpty()) {
                        Iterator it = arrayListA0u.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (((BTL) it.next()).A01) {
                                C0M4 c0m4 = this.A08.A00;
                                C43961wV c43961wV = ((C137416cF) c0m4.get()).A04;
                                if (c43961wV != null && c43961wV.A06()) {
                                    if (!C18N.A1X(C1CO.A08(), 36324969373784099L)) {
                                        ((C137416cF) c0m4.get()).A09 = true;
                                        ((C137416cF) c0m4.get()).A02();
                                    }
                                }
                                AnonymousClass271 anonymousClass271A00 = A00(arrayListA0u);
                                LithoView lithoView = this.A01;
                                str = "lithoView";
                                if (lithoView != null) {
                                    lithoView.A11(anonymousClass271A00);
                                    C43961wV c43961wV2 = this.A04;
                                    if (c43961wV2 == null) {
                                        str = "persistentNavigationViewStub";
                                    } else {
                                        c43961wV2.A04();
                                        LithoView lithoView2 = this.A01;
                                        if (lithoView2 != null) {
                                            lithoView2.requestLayout();
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    A01(fbUserSession);
                    return;
                } catch (Throwable th) {
                    c1ye.A00();
                    throw th;
                }
            }
            str = "buyerPersistentNavigationInterface";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }
}
