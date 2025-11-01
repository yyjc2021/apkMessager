package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationbooknow.BuyerPersistentNavigationBookNowImplementation;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationcart.BuyerPersistentNavigationCartImplementation;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationcatalog.BuyerPersistentNavigationCatalogImplementation;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationgetquote.BuyerPersistentNavigationGetQuoteImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6cz */
/* loaded from: classes4.dex */
public final class C137856cz {
    public BuyerPersistentNavigationBookNowImplementation A00;
    public BuyerPersistentNavigationCartImplementation A01;
    public BuyerPersistentNavigationCatalogImplementation A02;
    public BuyerPersistentNavigationGetQuoteImplementation A03;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public Object A09;
    public final Context A0B;
    public final FbUserSession A0C;
    public final InterfaceC161457h9 A0E;
    public final ThreadKey A0F;
    public final C4H2 A0D = C1Y9.A02;
    public int A04 = -1;
    public final C1YE A0A = C1YE.A01;

    public C137856cz(Context context, FbUserSession fbUserSession, InterfaceC161457h9 interfaceC161457h9, ThreadKey threadKey) {
        this.A0B = context;
        this.A0C = fbUserSession;
        this.A0F = threadKey;
        this.A0E = interfaceC161457h9;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    public static int A00(C137856cz c137856cz) {
        int i = c137856cz.A04;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A02(c137856cz) ? 1 : 0);
            int i3 = A1N;
            if (A03(c137856cz)) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A01(c137856cz)) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A04(c137856cz)) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A05(c137856cz)) {
                i6 = i5 + 1;
            }
            c137856cz.A04 = i6;
            i2 = i6;
        }
        return i2;
    }

    public static boolean A01(C137856cz c137856cz) {
        boolean zA00;
        Boolean bool;
        if (c137856cz.A05 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137856cz.A0A;
            c1ye.A02("messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.composerpersistentnavigation.buyerpersistentnavigationbooknow.BuyerPersistentNavigationBookNowImplementation");
            try {
                try {
                    Boolean boolBZU = c137856cz.A0D.BZU("com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.BusinessBmcconsiderationgrowthBuyerpersistentnavigationComposerpersistentnavigationKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC137816cu.A00 != i || (bool = AbstractC137816cu.A01) == null) ? AbstractC137816cu.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c137856cz.A0B;
                        InterfaceC161457h9 interfaceC161457h9 = c137856cz.A0E;
                        FbUserSession fbUserSession = c137856cz.A0C;
                        C18O.A1L(context, 1, fbUserSession);
                        BuyerPersistentNavigationBookNowImplementation buyerPersistentNavigationBookNowImplementation = new BuyerPersistentNavigationBookNowImplementation();
                        buyerPersistentNavigationBookNowImplementation.A00 = context;
                        buyerPersistentNavigationBookNowImplementation.A03 = interfaceC161457h9;
                        buyerPersistentNavigationBookNowImplementation.A01 = fbUserSession;
                        buyerPersistentNavigationBookNowImplementation.A02 = C27791Ba.A00(context, 67839);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c137856cz.A00 = buyerPersistentNavigationBookNowImplementation;
                        c137856cz.A05 = C1Y5.A02;
                    } else {
                        c137856cz.A05 = C1Y5.A03;
                    }
                } catch (Exception e) {
                    c137856cz.A05 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137856cz.A05 != C1Y5.A03;
    }

    public static boolean A02(C137856cz c137856cz) {
        boolean zA00;
        Boolean bool;
        if (c137856cz.A06 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137856cz.A0A;
            c1ye.A02("messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.composerpersistentnavigation.buyerpersistentnavigationcart.BuyerPersistentNavigationCartImplementation");
            try {
                try {
                    Boolean boolBZU = c137856cz.A0D.BZU("com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.BusinessBmcconsiderationgrowthBuyerpersistentnavigationComposerpersistentnavigationKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC137816cu.A00 != i || (bool = AbstractC137816cu.A01) == null) ? AbstractC137816cu.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c137856cz.A0B;
                        ThreadKey threadKey = c137856cz.A0F;
                        InterfaceC161457h9 interfaceC161457h9 = c137856cz.A0E;
                        FbUserSession fbUserSession = c137856cz.A0C;
                        C18O.A1M(context, 1, fbUserSession);
                        BuyerPersistentNavigationCartImplementation buyerPersistentNavigationCartImplementation = new BuyerPersistentNavigationCartImplementation();
                        buyerPersistentNavigationCartImplementation.A00 = context;
                        buyerPersistentNavigationCartImplementation.A05 = threadKey;
                        buyerPersistentNavigationCartImplementation.A04 = interfaceC161457h9;
                        buyerPersistentNavigationCartImplementation.A01 = fbUserSession;
                        buyerPersistentNavigationCartImplementation.A03 = C27791Ba.A00(context, 67839);
                        buyerPersistentNavigationCartImplementation.A02 = AbstractC93734aB.A0W();
                        buyerPersistentNavigationCartImplementation.A07 = AbstractC93734aB.A10();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c137856cz.A01 = buyerPersistentNavigationCartImplementation;
                        c137856cz.A06 = C1Y5.A02;
                    } else {
                        c137856cz.A06 = C1Y5.A03;
                    }
                } catch (Exception e) {
                    c137856cz.A06 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137856cz.A06 != C1Y5.A03;
    }

    public static boolean A03(C137856cz c137856cz) {
        boolean zA00;
        Boolean bool;
        if (c137856cz.A07 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137856cz.A0A;
            c1ye.A02("messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.composerpersistentnavigation.buyerpersistentnavigationcatalog.BuyerPersistentNavigationCatalogImplementation");
            try {
                try {
                    Boolean boolBZU = c137856cz.A0D.BZU("com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.BusinessBmcconsiderationgrowthBuyerpersistentnavigationComposerpersistentnavigationKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC137816cu.A00 != i || (bool = AbstractC137816cu.A01) == null) ? AbstractC137816cu.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c137856cz.A0B;
                        ThreadKey threadKey = c137856cz.A0F;
                        InterfaceC161457h9 interfaceC161457h9 = c137856cz.A0E;
                        FbUserSession fbUserSession = c137856cz.A0C;
                        C18O.A1M(context, 1, fbUserSession);
                        BuyerPersistentNavigationCatalogImplementation buyerPersistentNavigationCatalogImplementation = new BuyerPersistentNavigationCatalogImplementation();
                        buyerPersistentNavigationCatalogImplementation.A00 = context;
                        buyerPersistentNavigationCatalogImplementation.A04 = threadKey;
                        buyerPersistentNavigationCatalogImplementation.A03 = interfaceC161457h9;
                        buyerPersistentNavigationCatalogImplementation.A01 = fbUserSession;
                        buyerPersistentNavigationCatalogImplementation.A02 = C27791Ba.A00(context, 67839);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c137856cz.A02 = buyerPersistentNavigationCatalogImplementation;
                        c137856cz.A07 = C1Y5.A02;
                    } else {
                        c137856cz.A07 = C1Y5.A03;
                    }
                } catch (Exception e) {
                    c137856cz.A07 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137856cz.A07 != C1Y5.A03;
    }

    public static boolean A04(C137856cz c137856cz) {
        boolean zA00;
        Boolean bool;
        if (c137856cz.A08 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137856cz.A0A;
            c1ye.A02("messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.composerpersistentnavigation.buyerpersistentnavigationgetquote.BuyerPersistentNavigationGetQuoteImplementation");
            try {
                try {
                    Boolean boolBZU = c137856cz.A0D.BZU("com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.BusinessBmcconsiderationgrowthBuyerpersistentnavigationComposerpersistentnavigationKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC137816cu.A00 != i || (bool = AbstractC137816cu.A01) == null) ? AbstractC137816cu.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c137856cz.A0B;
                        ThreadKey threadKey = c137856cz.A0F;
                        InterfaceC161457h9 interfaceC161457h9 = c137856cz.A0E;
                        FbUserSession fbUserSession = c137856cz.A0C;
                        C18O.A1M(context, 1, fbUserSession);
                        BuyerPersistentNavigationGetQuoteImplementation buyerPersistentNavigationGetQuoteImplementation = new BuyerPersistentNavigationGetQuoteImplementation();
                        buyerPersistentNavigationGetQuoteImplementation.A00 = context;
                        buyerPersistentNavigationGetQuoteImplementation.A04 = threadKey;
                        buyerPersistentNavigationGetQuoteImplementation.A03 = interfaceC161457h9;
                        buyerPersistentNavigationGetQuoteImplementation.A01 = fbUserSession;
                        buyerPersistentNavigationGetQuoteImplementation.A02 = C27791Ba.A00(context, 67839);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c137856cz.A03 = buyerPersistentNavigationGetQuoteImplementation;
                        c137856cz.A08 = C1Y5.A02;
                    } else {
                        c137856cz.A08 = C1Y5.A03;
                    }
                } catch (Exception e) {
                    c137856cz.A08 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137856cz.A08 != C1Y5.A03;
    }

    public static boolean A05(C137856cz c137856cz) {
        int i;
        if (c137856cz.A09 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137856cz.A0A;
            c1ye.A02("messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.composerpersistentnavigation.buyerpersistentnavigationinfo.BuyerPersistentNavigationInfoImplementation");
            try {
                try {
                    if (c137856cz.A0D.BZU("com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.BusinessBmcconsiderationgrowthBuyerpersistentnavigationComposerpersistentnavigationKillSwitch") == null && (AbstractC137816cu.A00 != (i = C1Y5.A00) || AbstractC137816cu.A01 == null)) {
                        AbstractC137816cu.A00(c1ye, atomicIntegerA15, i);
                    }
                    c137856cz.A09 = C1Y5.A03;
                } catch (Exception e) {
                    c137856cz.A09 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137856cz.A09 != C1Y5.A03;
    }
}
