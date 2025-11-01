package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1C7 */
/* loaded from: classes2.dex */
public abstract class C1C7 {
    public static final Integer A00 = new Integer(-1);

    public static C29931Lm A00(AnonymousClass473 anonymousClass473) {
        return new C29931Lm(anonymousClass473, 49192);
    }

    @Deprecated
    public static Object A01(Context context, InterfaceC76673fl interfaceC76673fl, AnonymousClass473 anonymousClass473, int i) {
        Object objA03;
        C4CX c4cx;
        C4CX c4cx2;
        InterfaceC76673fl interfaceC76673fl2 = (InterfaceC76673fl) (context != null ? FbInjector.get(context) : AbstractC272018e.A01(interfaceC76673fl));
        if (C1C9.A00 == null) {
            C1C9.A00 = (C1CA) AbstractC272018e.A05(16466);
        }
        FbUserSession fbUserSession = (FbUserSession) anonymousClass473;
        if (C1CB.A00 == null) {
            C1CB.A00 = (InterfaceC89084Dk) AbstractC272018e.A05(66269);
        }
        ViewerContext viewerContextAx1 = C1CB.A00.Ax1();
        C18X c18xBC1 = interfaceC76673fl2.BC1();
        String str = ((FbUserSessionImpl) fbUserSession).A02;
        C1CA.A01();
        if (C1CA.A06 == null) {
            C1CA.A06 = C1CA.A01.A01;
        }
        AbstractC056702i.A00();
        long j = C1CA.A00;
        if (j > 0 && C1CA.A06.now() >= j) {
            synchronized (C1CA.class) {
                C1CA.A00 = -1L;
            }
            synchronized (C1CA.class) {
                C1CA.A01();
                c4cx = C1CA.A02;
                if (c4cx == null) {
                    c4cx = C1CA.A01.A00;
                    C1CA.A02 = c4cx;
                }
            }
            HashMap map = c4cx.BcO() ? new HashMap(C1CA.A04) : null;
            C1CA.A04.clear();
            if (map != null) {
                try {
                    Iterator itA11 = AnonymousClass001.A11(map);
                    while (itA11.hasNext()) {
                        Iterator itA0u = C18O.A0u((Map) itA11.next());
                        while (itA0u.hasNext()) {
                            Object next = itA0u.next();
                            synchronized (C1CA.class) {
                                C1CA.A01();
                                c4cx2 = C1CA.A02;
                                if (c4cx2 == null) {
                                    c4cx2 = C1CA.A01.A00;
                                    C1CA.A02 = c4cx2;
                                }
                            }
                            C1CH c1ch = (C1CH) c4cx2;
                            C24750yX.A0G(next, 0);
                            if (c1ch.BcO()) {
                                C0M4 c0m4 = c1ch.A00.A00;
                                c0m4.get();
                                if (!C33981d9.A00()) {
                                    C33981d9 c33981d9 = (C33981d9) c0m4.get();
                                    Integer numValueOf = c33981d9.A06;
                                    if (numValueOf == null) {
                                        c33981d9.A0C.get();
                                        C1BN.A0D(FbInjector.A00());
                                        numValueOf = Integer.valueOf(C18N.A08(C1CO.A08(), 36595350450801389L));
                                        c33981d9.A06 = numValueOf;
                                    }
                                    int iIntValue = numValueOf.intValue();
                                    if (iIntValue == 100 || (iIntValue >= 1 && c1ch.A02.nextInt(iIntValue) == 0)) {
                                    }
                                }
                                c1ch.DFT(next, "userscoped");
                            }
                        }
                    }
                } catch (Exception e) {
                    C18960nH.A05(C1CA.class, "Error occurs when registering objects for memory leak detector", e);
                }
            }
        }
        if (!(c18xBC1.AtA().A00() instanceof C1BH) && viewerContextAx1 == ViewerContext.A01 && !C1CA.A04.containsKey(str) && !C1CA.A05.containsKey(str)) {
            str = ConstantsKt.CAMERA_ID_FRONT;
        }
        if (C1CB.A01 == null) {
            C1CB.A01 = (C1CJ) C272118f.A01(67660);
        }
        ConcurrentHashMap concurrentHashMapA00 = C1CA.A00(viewerContextAx1, str);
        Integer numValueOf2 = Integer.valueOf(i);
        Object obj = concurrentHashMapA00.get(numValueOf2);
        if (obj != null) {
            return obj;
        }
        Integer numA00 = AbstractC272618k.A00(numValueOf2);
        synchronized (numA00) {
            objA03 = concurrentHashMapA00.get(numA00);
            if (objA03 == null) {
                Integer num = A00;
                C1BH c1bh = (C1BH) concurrentHashMapA00.get(num);
                if (c1bh == null) {
                    if (C1C9.A01 == null) {
                        C1C9.A01 = (C1CK) C272118f.A01(65654);
                    }
                    if (!(anonymousClass473 instanceof FbUserSession)) {
                        throw AnonymousClass001.A0L("a non FbUserSession was supplied to UserScope.get()");
                    }
                    c1bh = new C1BH(fbUserSession, c18xBC1);
                    C1BH c1bh2 = (C1BH) concurrentHashMapA00.putIfAbsent(num, c1bh);
                    if (c1bh2 != null) {
                        c1bh = c1bh2;
                    }
                }
                AbstractC272018e.A0F(c1bh);
                C272318h c272318hARv = c1bh.ARv();
                try {
                    objA03 = C17L.A03(i, c1bh.BC1(), anonymousClass473);
                    if (objA03 != null) {
                        concurrentHashMapA00.put(numA00, objA03);
                    } else {
                        C1BR.A00.add(numValueOf2);
                    }
                    AbstractC272018e.A0D();
                    c272318hARv.A01();
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    c272318hARv.A01();
                    throw th;
                }
            }
        }
        return objA03;
    }

    public static Object A02(Context context, AnonymousClass473 anonymousClass473, int i) {
        return A01(context, null, anonymousClass473, i);
    }

    public static Object A03(InterfaceC76673fl interfaceC76673fl, AnonymousClass473 anonymousClass473, int i) {
        return A01(null, interfaceC76673fl, anonymousClass473, i);
    }

    public static Object A04(AnonymousClass473 anonymousClass473, int i) {
        return A01(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, C272518j.A01(), anonymousClass473, i);
    }

    public static Object A05(AnonymousClass473 anonymousClass473, int i) {
        return A01(null, null, anonymousClass473, i);
    }

    public static Set A06(Context context, InterfaceC76673fl interfaceC76673fl, AnonymousClass473 anonymousClass473, int i) {
        boolean z;
        Set set = (Set) AbstractC272018e.A08(context, interfaceC76673fl, i);
        if (set instanceof C27611Ah) {
            C27611Ah c27611Ah = (C27611Ah) set;
            synchronized (c27611Ah) {
                z = c27611Ah.A06;
            }
            if (z) {
                c27611Ah.A05 = new C4IS(context, interfaceC76673fl, anonymousClass473) { // from class: X.1ZV
                    public final Context A00;
                    public final InterfaceC76673fl A01;
                    public final AnonymousClass473 A02;

                    public C1ZV(Context context2, InterfaceC76673fl interfaceC76673fl2, AnonymousClass473 anonymousClass4732) {
                        this.A02 = anonymousClass4732;
                        this.A00 = context2;
                        this.A01 = interfaceC76673fl2;
                    }

                    @Override // p000X.C4IS
                    public Object get(int i2) {
                        return C1C7.A01(this.A00, this.A01, this.A02, i2);
                    }
                };
                c27611Ah.A06 = false;
            }
        }
        return set;
    }

    public static Set A07(AnonymousClass473 anonymousClass473, int i) {
        return A06(null, C272518j.A01(), anonymousClass473, i);
    }

    public static void A08() {
        HashMap map;
        if (C1C9.A00 == null) {
            C1C9.A00 = (C1CA) AbstractC272018e.A05(16466);
        }
        C1CA.A01();
        synchronized (C1CA.A03) {
            ConcurrentHashMap concurrentHashMap = C1CA.A05;
            map = new HashMap(concurrentHashMap);
            C1CA.A01();
            C1CA.A00 = C1CA.A01.A01.now();
            synchronized (C1CA.class) {
                C1CA.A00 += LocationComponentOptions.STALE_STATE_DELAY_MS;
            }
            ConcurrentHashMap concurrentHashMap2 = C1CA.A04;
            concurrentHashMap2.clear();
            concurrentHashMap2.putAll(concurrentHashMap);
            concurrentHashMap.clear();
        }
        C0M4 c0m4 = C1CA.A01.A02;
        Iterator itA11 = AnonymousClass001.A11(map);
        while (itA11.hasNext()) {
            Iterator itA0u = C18O.A0u((Map) itA11.next());
            while (itA0u.hasNext()) {
                Object next = itA0u.next();
                if (next instanceof C4H3) {
                    try {
                        ((C4H3) next).AG0();
                    } catch (Exception e) {
                        C18N.A0I(c0m4).DBS("UserScope", AbstractC10760Rg.A0Z(AnonymousClass001.A0Y(next), ".clearUserData() failure"), e);
                    }
                }
            }
        }
    }
}
