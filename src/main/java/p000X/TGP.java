package p000X;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.litho.ComponentTree;
import com.facebook.messaging.navigation.home.drawer.fragment.HomeDrawerSwipeStateController$DrawerSwipeAction;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.orca.R;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TGP {
    public final /* synthetic */ TLN A00;

    public TGP(TLN tln) {
        this.A00 = tln;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00() throws Throwable {
        C22560Anf c22560AnfA00;
        int i;
        int i2;
        C41681s6 c41681s6;
        int i3;
        C27575Cxt c27575Cxt = this.A00.A02;
        if (c27575Cxt != null) {
            TRr tRr = c27575Cxt.A00;
            if (TRr.A00(tRr) == null) {
                C0X0 c0x0 = tRr.A01;
                if (C0A8.A01(c0x0)) {
                    C0A7 c0a7 = new C0A7(c0x0);
                    FolderNameDrawerFolderKey folderNameDrawerFolderKey = AbstractC140106h3.A0U;
                    C02M.A05("Companion.newInstanceForSwipe", -2103221261);
                    try {
                        C22560Anf c22560Anf = new C22560Anf();
                        c22560Anf.A0G = false;
                        c22560Anf.A02 = true;
                        C02M.A00(878414420);
                        c0a7.A0S(c22560Anf, C18M.A00(87), R.id._name_removed__res_0x7f0b1632);
                        c0a7.A06 = 0;
                        c0a7.A06();
                        c0x0.A0s();
                        c22560AnfA00 = TRr.A00(tRr);
                        if (c22560AnfA00 != null) {
                            return;
                        }
                        C27787D4e c27787D4e = c22560AnfA00.A0C;
                        if (c27787D4e.A03 == HomeDrawerSwipeStateController$DrawerSwipeAction.A03) {
                            ((EM2) C273418w.A0D(tRr.A03)).A01();
                        }
                        C02M.A05("HomeDrawerFragment.startSwipe", 1609912090);
                        try {
                            ComponentTree componentTree = c22560AnfA00.A1X().A00;
                            if (componentTree == null || (c41681s6 = componentTree.A0V) == null || !c22560AnfA00.A1j()) {
                                EM2 em2A1Y = c22560AnfA00.A1Y();
                                if (c22560AnfA00.A00 == null) {
                                    C18N.A1A();
                                    throw C0RU.createAndThrow();
                                }
                                EM2.A00(em2A1Y, AbstractC93724aA.A00(1667), (short) 87, false);
                                i2 = 333160190;
                            } else {
                                C22560Anf c22560Anf2 = c27787D4e.A02;
                                HomeDrawerSwipeStateController$DrawerSwipeAction homeDrawerSwipeStateController$DrawerSwipeAction = c27787D4e.A03;
                                C24750yX.A0G(homeDrawerSwipeStateController$DrawerSwipeAction, 0);
                                C02M.A05("HomeDrawerFragment.onBeforeSwipeBegan", 1570186656);
                                try {
                                    if (homeDrawerSwipeStateController$DrawerSwipeAction == HomeDrawerSwipeStateController$DrawerSwipeAction.A02) {
                                        i3 = 150320460;
                                    } else {
                                        C22560Anf.A04(c22560Anf2, c22560Anf2.A02 ? C0RG.A00 : C0RG.A0C);
                                        i3 = 1865299677;
                                    }
                                    C02M.A00(i3);
                                    C27787D4e.A01(c41681s6, c27787D4e, DPJ.A00, null);
                                    i2 = -557466646;
                                } catch (Throwable th) {
                                    C02M.A00(129622058);
                                    throw th;
                                }
                            }
                            C02M.A00(i2);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            i = -802968847;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i = -552871956;
                    }
                } else {
                    c22560AnfA00 = TRr.A00(tRr);
                    if (c22560AnfA00 != null) {
                    }
                }
            }
            C02M.A00(i);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(ViewGroup viewGroup, float f) {
        EnumC56753SUn enumC56753SUnA01;
        int iCompare;
        float f2;
        C58342TAq c58342TAq;
        E98 e98;
        String str;
        C22560Anf c22560AnfA00;
        C41681s6 c41681s6;
        int iOrdinal;
        float f3;
        SHS shs;
        TLN tln = this.A00;
        float fA00 = TLN.A00(tln);
        float fAbs = Math.abs(f);
        C6Z0 c6z0 = tln.A05;
        if (c6z0 == null) {
            str = "swipeThresholdConfig";
        } else {
            float f4 = c6z0.A01;
            if (Float.compare(fAbs, f4) <= 0) {
                float f5 = c6z0.A00;
                enumC56753SUnA01 = TLN.A01(tln, fA00);
                if (enumC56753SUnA01 != null) {
                    iCompare = Float.compare(Math.abs(fA00), f5);
                    if (iCompare > 0 && (iOrdinal = enumC56753SUnA01.ordinal()) != -1) {
                        if (iOrdinal != 0) {
                            f3 = -1.0f;
                        } else {
                            if (iOrdinal != 1) {
                                throw C18N.A16();
                            }
                            f3 = 1.0f;
                        }
                        shs = tln.A06;
                        if (shs != null) {
                            f2 = f3 * shs.A00;
                            if (TLN.A00(tln) == f2) {
                                C27575Cxt c27575Cxt = tln.A02;
                                if (c27575Cxt != null) {
                                    c27575Cxt.A01();
                                }
                                viewGroup.requestDisallowInterceptTouchEvent(false);
                                return;
                            }
                            c58342TAq = tln.A00;
                            TLN.A00(tln);
                            e98 = tln.A03;
                            C24750yX.A0G(e98, 2);
                            c22560AnfA00 = TRr.A00(c58342TAq.A00);
                            if (c22560AnfA00 != null) {
                                C22415AlF c22415AlF = new C22415AlF(e98, 29);
                                ComponentTree componentTree = c22560AnfA00.A1X().A00;
                                if (componentTree != null && (c41681s6 = componentTree.A0V) != null) {
                                    C27787D4e c27787D4e = c22560AnfA00.A0C;
                                    if (c22560AnfA00.A00 == null) {
                                        str = "fbUserSession";
                                    } else {
                                        Context context = c41681s6.A0C;
                                        C24750yX.A0C(context);
                                        float fA002 = C27787D4e.A00(context, c27787D4e, f2);
                                        BVs bVs = new BVs();
                                        bVs.A00 = fA002;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        C27787D4e.A01(c41681s6, c27787D4e, bVs, new C58964Tfr(c22415AlF));
                                    }
                                }
                            }
                            viewGroup.requestDisallowInterceptTouchEvent(false);
                            return;
                        }
                        str = "swipeViewPositionConfig";
                    }
                }
                if (tln.A06 != null) {
                    f2 = 0.0f;
                    if (TLN.A00(tln) == 0.0f) {
                        C27575Cxt c27575Cxt2 = tln.A02;
                        if (c27575Cxt2 != null) {
                            c27575Cxt2.A00();
                        }
                        viewGroup.requestDisallowInterceptTouchEvent(false);
                        return;
                    }
                    c58342TAq = tln.A00;
                    TLN.A00(tln);
                    e98 = tln.A04;
                    C24750yX.A0G(e98, 2);
                    c22560AnfA00 = TRr.A00(c58342TAq.A00);
                    if (c22560AnfA00 != null) {
                    }
                    viewGroup.requestDisallowInterceptTouchEvent(false);
                    return;
                }
                str = "swipeViewPositionConfig";
            } else {
                enumC56753SUnA01 = TLN.A01(tln, f);
                if (enumC56753SUnA01 != null) {
                    iCompare = Float.compare(fAbs, f4);
                    if (iCompare > 0) {
                        if (iOrdinal != 0) {
                        }
                        shs = tln.A06;
                        if (shs != null) {
                        }
                        str = "swipeViewPositionConfig";
                    }
                }
                if (tln.A06 != null) {
                }
                str = "swipeViewPositionConfig";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public void A02(ViewGroup viewGroup, float f) {
        float f2;
        C22560Anf c22560AnfA00;
        int i;
        C41681s6 c41681s6;
        float f3;
        TLN tln = this.A00;
        viewGroup.requestDisallowInterceptTouchEvent(true);
        EnumC56753SUn enumC56753SUnA01 = TLN.A01(tln, f);
        if (enumC56753SUnA01 != null) {
            C6Z0 c6z0 = tln.A05;
            if (c6z0 == null) {
                C24750yX.A0O("swipeThresholdConfig");
                throw C0RU.createAndThrow();
            }
            float f4 = c6z0.A00;
            float fAbs = Math.abs(f);
            int iOrdinal = enumC56753SUnA01.ordinal();
            if (iOrdinal == 0) {
                f3 = -1.0f;
            } else {
                if (iOrdinal != 1) {
                    throw C18N.A16();
                }
                f3 = 1.0f;
            }
            float f5 = c6z0.A03;
            float f6 = f5 * fAbs;
            if (Float.compare(f6, f4) <= 0) {
                tln.A0B = false;
                tln.A0A = false;
            } else {
                tln.A0B = true;
                f6 = f4 + ((fAbs - ((1.0f * f4) / f5)) * c6z0.A02);
            }
            f2 = f3 * f6;
        } else {
            f2 = 0.0f;
        }
        if (TLN.A00(tln) != f2) {
            C27575Cxt c27575Cxt = tln.A02;
            if (c27575Cxt != null && (c22560AnfA00 = TRr.A00(c27575Cxt.A00)) != null) {
                C02M.A05("HomeDrawerFragment.updateTranslationX", -1401494179);
                try {
                    ComponentTree componentTree = c22560AnfA00.A1X().A00;
                    if (componentTree == null || (c41681s6 = componentTree.A0V) == null) {
                        i = -1017599328;
                    } else {
                        C27787D4e c27787D4e = c22560AnfA00.A0C;
                        if (c22560AnfA00.A00 == null) {
                            C18N.A1A();
                            throw C0RU.createAndThrow();
                        }
                        Context context = c41681s6.A0C;
                        C24750yX.A0C(context);
                        float fA00 = C27787D4e.A00(context, c27787D4e, f2);
                        C273418w.A0G(c27787D4e.A00);
                        C57162hE c57162hE = c27787D4e.A01;
                        C24750yX.A0G(c57162hE, 1);
                        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 2028944979, c57162hE);
                        if (eventTrigger != null) {
                            C58341TAp c58341TAp = new C58341TAp();
                            c58341TAp.A00 = fA00;
                            eventTrigger.A00(c58341TAp, new Object[0]);
                        }
                        i = 2014290475;
                    }
                    C02M.A00(i);
                } catch (Throwable th) {
                    C02M.A00(1260603871);
                    throw th;
                }
            }
            if (enumC56753SUnA01 == null || !tln.A0B || tln.A0A) {
                return;
            }
            tln.A0A = true;
        }
    }
}
