package p000X;

import com.facebook.litho.ComponentTree;
import com.facebook.messaging.navigation.home.drawer.fragment.HomeDrawerSwipeStateController$DrawerSwipeAction;

/* renamed from: X.Cxt */
/* loaded from: classes6.dex */
public final class C27575Cxt {
    public final /* synthetic */ TRr A00;

    public C27575Cxt(TRr tRr) {
        this.A00 = tRr;
    }

    public void A00() {
        int i;
        C41681s6 c41681s6;
        COE coe;
        HomeDrawerSwipeStateController$DrawerSwipeAction homeDrawerSwipeStateController$DrawerSwipeAction;
        C22560Anf c22560AnfA00 = TRr.A00(this.A00);
        if (c22560AnfA00 != null) {
            C02M.A05("HomeDrawerFragment.swipeAborted", 491379537);
            try {
                C22560Anf.A02(c22560AnfA00);
                ComponentTree componentTree = c22560AnfA00.A1X().A00;
                if (componentTree == null || (c41681s6 = componentTree.A0V) == null) {
                    i = 627630944;
                } else {
                    C27787D4e c27787D4e = c22560AnfA00.A0C;
                    int iOrdinal = c27787D4e.A03.ordinal();
                    if (iOrdinal == 0) {
                        coe = COE.A02;
                        homeDrawerSwipeStateController$DrawerSwipeAction = HomeDrawerSwipeStateController$DrawerSwipeAction.A02;
                    } else {
                        if (iOrdinal != 1) {
                            throw C18N.A16();
                        }
                        coe = COE.A03;
                        homeDrawerSwipeStateController$DrawerSwipeAction = HomeDrawerSwipeStateController$DrawerSwipeAction.A03;
                    }
                    C27787D4e.A01(c41681s6, c27787D4e, coe, null);
                    if (homeDrawerSwipeStateController$DrawerSwipeAction.ordinal() != 0) {
                        c27787D4e.A02.A1l();
                    } else {
                        c27787D4e.A02.A1m();
                    }
                    i = 974583233;
                }
                C02M.A00(i);
            } catch (Throwable th) {
                C02M.A00(1929029467);
                throw th;
            }
        }
    }

    public void A01() {
        int i;
        C41681s6 c41681s6;
        COE coe;
        HomeDrawerSwipeStateController$DrawerSwipeAction homeDrawerSwipeStateController$DrawerSwipeAction;
        C22560Anf c22560AnfA00 = TRr.A00(this.A00);
        if (c22560AnfA00 != null) {
            C02M.A05("HomeDrawerFragment.swipeSuccessfullyCompleted", 315097573);
            try {
                C22560Anf.A02(c22560AnfA00);
                ComponentTree componentTree = c22560AnfA00.A1X().A00;
                if (componentTree == null || (c41681s6 = componentTree.A0V) == null) {
                    i = -184364570;
                } else {
                    C27787D4e c27787D4e = c22560AnfA00.A0C;
                    HomeDrawerSwipeStateController$DrawerSwipeAction homeDrawerSwipeStateController$DrawerSwipeAction2 = c27787D4e.A03;
                    int iOrdinal = homeDrawerSwipeStateController$DrawerSwipeAction2.ordinal();
                    if (iOrdinal == 0) {
                        coe = COE.A03;
                    } else {
                        if (iOrdinal != 1) {
                            throw C18N.A16();
                        }
                        coe = COE.A02;
                    }
                    C27787D4e.A01(c41681s6, c27787D4e, coe, null);
                    int iOrdinal2 = homeDrawerSwipeStateController$DrawerSwipeAction2.ordinal();
                    if (iOrdinal2 == 0) {
                        homeDrawerSwipeStateController$DrawerSwipeAction = HomeDrawerSwipeStateController$DrawerSwipeAction.A02;
                    } else {
                        if (iOrdinal2 != 1) {
                            throw C18N.A16();
                        }
                        homeDrawerSwipeStateController$DrawerSwipeAction = HomeDrawerSwipeStateController$DrawerSwipeAction.A03;
                    }
                    c27787D4e.A03 = homeDrawerSwipeStateController$DrawerSwipeAction;
                    if (iOrdinal2 != 0) {
                        c27787D4e.A02.A1l();
                    } else {
                        c27787D4e.A02.A1m();
                    }
                    C22560Anf c22560Anf = c27787D4e.A02;
                    C02M.A05("HomeDrawerFragment.onAfterSwipeCompleted", 719705280);
                    try {
                        if (homeDrawerSwipeStateController$DrawerSwipeAction2 == HomeDrawerSwipeStateController$DrawerSwipeAction.A03) {
                            C140096h2 c140096h2 = ((AbstractC140106h3) c22560Anf).A07;
                            if (c140096h2 == null) {
                                C24750yX.A0O("homeDrawerLogger");
                            } else if (c22560Anf.A00 == null) {
                                C18N.A1A();
                            } else {
                                c140096h2.A03("swipe", "");
                            }
                            throw C0RU.createAndThrow();
                        }
                        C02M.A00(312499689);
                        i = -1083636226;
                    } catch (Throwable th) {
                        C02M.A00(1840710108);
                        throw th;
                    }
                }
                C02M.A00(i);
            } catch (Throwable th2) {
                C02M.A00(437668235);
                throw th2;
            }
        }
    }
}
