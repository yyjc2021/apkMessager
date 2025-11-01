package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.gating.MontageTabGatingUtil;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.1eh */
/* loaded from: classes2.dex */
public final class C34771eh {
    public static final Set A05 = AbstractC061004r.A0G(new EnumC34711eb[]{EnumC34711eb.A0A, EnumC34711eb.A0E, EnumC34711eb.A0G, EnumC34711eb.A04, EnumC34711eb.A0D});
    public final C273418w A04 = C273518x.A00(68049);
    public final C273418w A02 = C273518x.A00(67937);
    public final C273418w A00 = C273518x.A00(67762);
    public final C273418w A01 = C273518x.A00(66034);
    public final C273418w A03 = C273318u.A00(67974);

    private final boolean A00(Context context, FbUserSession fbUserSession) {
        C0M4 c0m4 = this.A03.A00;
        c0m4.get();
        C24750yX.A0G(fbUserSession, 0);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323646524707192L)) {
            return false;
        }
        if (context == null || !AbstractC31971Xk.A00(context)) {
            return true;
        }
        return C18N.A1X(C1CO.A09(c0m4), 36323646524445047L);
    }

    private final boolean A01(FbUserSession fbUserSession) {
        if (((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
            return false;
        }
        C0M4 c0m4 = this.A01.A00;
        c0m4.get();
        C24750yX.A0G(fbUserSession, 0);
        if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340211478106606L)) {
            return false;
        }
        C273418w.A0G(this.A00);
        return C34781ei.A0Y(fbUserSession) || ((C34801ek) c0m4.get()).A02(fbUserSession);
    }

    private final boolean A02(FbUserSession fbUserSession) {
        if (((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
            return false;
        }
        C0M4 c0m4 = this.A00.A00;
        c0m4.get();
        if (!C34781ei.A0N()) {
            return false;
        }
        c0m4.get();
        C24750yX.A0G(fbUserSession, 0);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342164061598794957L)) {
            return false;
        }
        c0m4.get();
        return !C34781ei.A0O();
    }

    private final boolean A03(FbUserSession fbUserSession) {
        C272118f.A01(66949);
        if (!((MontageTabGatingUtil) C272118f.A01(98441)).A02()) {
            return false;
        }
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342595184436138L);
    }

    public static final boolean A04(FbUserSession fbUserSession, EnumC34711eb enumC34711eb) {
        AbstractC272018e.A05(68103);
        AbstractC34811el abstractC34811el = AbstractC34811el.$redex_init_class;
        if (enumC34711eb.ordinal() == 2) {
            return !C18N.A1X(C1CO.A0A(fbUserSession), 36325794007833352L);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public C34851ep A05(Context context) {
        int i;
        List listA1P;
        C02M.A05("MessengerTabConfigurationCreator.createTabConfiguration", 1165634909);
        try {
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            if (!A02(fbUserSessionA06)) {
                C0M4 c0m4 = this.A02.A00;
                c0m4.get();
                if (C34791ej.A00(fbUserSessionA06)) {
                    c0m4.get();
                    if (!C34791ej.A00(fbUserSessionA06)) {
                        throw AnonymousClass001.A0P("FB Tab is not enabled");
                    }
                    i = 98344;
                    EnumC34711eb enumC34711eb = C18P.A1P(98344) ? EnumC34711eb.A0E : EnumC34711eb.A08;
                    EnumC34711eb enumC34711eb2 = EnumC34711eb.A0A;
                    EnumC34711eb enumC34711eb3 = EnumC34711eb.A07;
                    if (!A04(fbUserSessionA06, enumC34711eb)) {
                        enumC34711eb = null;
                    }
                    EnumC34711eb enumC34711eb4 = EnumC34711eb.A0C;
                    if (!((MontageTabGatingUtil) C272118f.A01(98441)).A02()) {
                        enumC34711eb4 = null;
                    }
                    listA1P = C79273mJ.A00.A05(enumC34711eb3, false, AbstractC061004r.A0C(new EnumC34711eb[]{enumC34711eb2, enumC34711eb3, enumC34711eb, enumC34711eb4, A00(context, fbUserSessionA06) ? EnumC34711eb.A0B : null}), false);
                } else {
                    C09H c09hA1O = AbstractC16950jO.A1O();
                    c09hA1O.add(EnumC34711eb.A0A);
                    if (((C34611eL) AbstractC272018e.A05(68103)).A00(fbUserSessionA06)) {
                        c09hA1O.add(EnumC34711eb.A0G);
                    }
                    if (A01(fbUserSessionA06)) {
                        c09hA1O.add(EnumC34711eb.A03);
                    }
                    AbstractC272018e.A05(68105);
                    if (C34601eJ.A00(fbUserSessionA06)) {
                        c09hA1O.add(EnumC34711eb.A04);
                    }
                    i = 98344;
                    EnumC34711eb enumC34711eb5 = ((Boolean) AbstractC272018e.A05(98344)).booleanValue() ? EnumC34711eb.A0E : EnumC34711eb.A08;
                    if (A04(fbUserSessionA06, enumC34711eb5)) {
                        c09hA1O.add(enumC34711eb5);
                    }
                    int size = c09hA1O.size();
                    if (A00(context, fbUserSessionA06)) {
                        size++;
                    }
                    C0M4 c0m42 = this.A04.A00;
                    c0m42.get();
                    if (C34831en.A00()) {
                        size++;
                    }
                    if (A03(fbUserSessionA06)) {
                        Iterator it = C57572hz.A00.A01(fbUserSessionA06, size).iterator();
                        while (it.hasNext()) {
                            c09hA1O.add(it.next());
                        }
                    } else if (((MontageTabGatingUtil) C272118f.A01(98441)).A02()) {
                        c09hA1O.add(EnumC34711eb.A0C);
                    }
                    if (A00(context, fbUserSessionA06)) {
                        c09hA1O.add(EnumC34711eb.A0B);
                    }
                    c0m42.get();
                    if (C34831en.A00()) {
                        c09hA1O.add(EnumC34711eb.A0D);
                    }
                    listA1P = AbstractC16950jO.A1P(c09hA1O);
                }
            } else {
                if (!A02(fbUserSessionA06)) {
                    throw AnonymousClass001.A0P("Meta AI Tab is not enabled");
                }
                i = 98344;
                EnumC34711eb enumC34711eb6 = ((Boolean) AbstractC272018e.A05(98344)).booleanValue() ? EnumC34711eb.A0E : EnumC34711eb.A08;
                EnumC34711eb enumC34711eb7 = EnumC34711eb.A0A;
                EnumC34711eb enumC34711eb8 = EnumC34711eb.A02;
                EnumC34711eb enumC34711eb9 = EnumC34711eb.A03;
                if (!A01(fbUserSessionA06)) {
                    enumC34711eb9 = null;
                }
                if (!A04(fbUserSessionA06, enumC34711eb6)) {
                    enumC34711eb6 = null;
                }
                EnumC34711eb enumC34711eb10 = EnumC34711eb.A0C;
                if (!((MontageTabGatingUtil) C272118f.A01(98441)).A02() || A03(fbUserSessionA06)) {
                    enumC34711eb10 = null;
                }
                List listA0C = AbstractC061004r.A0C(new EnumC34711eb[]{enumC34711eb7, enumC34711eb8, enumC34711eb9, enumC34711eb6, enumC34711eb10, A00(context, fbUserSessionA06) ? EnumC34711eb.A0B : null});
                C79273mJ c79273mJ = C79273mJ.A00;
                List listA05 = c79273mJ.A05(enumC34711eb8, false, listA0C, A01(fbUserSessionA06));
                if (A03(fbUserSessionA06)) {
                    int size2 = listA05.size();
                    C273418w.A0G(this.A04);
                    int i2 = size2 + (C34831en.A00() ? 1 : 0);
                    listA05 = c79273mJ.A05(enumC34711eb8, true, AbstractC12100Xa.A0e(C57572hz.A00(fbUserSessionA06, i2) ? C57572hz.A00.A01(fbUserSessionA06, i2) : C24750yX.A07(enumC34711eb10), listA05), true);
                }
                C09H c09hA1O2 = AbstractC16950jO.A1O();
                this.A04.A00.get();
                if (C34831en.A00()) {
                    int size3 = listA05.size();
                    if (size3 == 2 || size3 == 3 || size3 == 4) {
                        Iterator it2 = listA05.iterator();
                        while (it2.hasNext()) {
                            c09hA1O2.add(it2.next());
                        }
                    } else if (size3 != 5) {
                        Iterator it3 = listA05.iterator();
                        while (it3.hasNext()) {
                            c09hA1O2.add(it3.next());
                        }
                    } else {
                        Iterator it4 = AbstractC12100Xa.A0p(listA05, 4).iterator();
                        while (it4.hasNext()) {
                            c09hA1O2.add(it4.next());
                        }
                    }
                    c09hA1O2.add(EnumC34711eb.A0D);
                } else {
                    Iterator it5 = listA05.iterator();
                    while (it5.hasNext()) {
                        c09hA1O2.add(it5.next());
                    }
                }
                listA1P = AbstractC16950jO.A1P(c09hA1O2);
            }
            ?? A0t = listA1P;
            if (((Boolean) AbstractC272018e.A05(i)).booleanValue()) {
                A0t = AnonymousClass001.A0t();
                for (Object obj : listA1P) {
                    if (A05.contains(obj)) {
                        A0t.add(obj);
                    }
                }
            }
            List listSingletonList = Collections.singletonList(EnumC34711eb.A08);
            C24750yX.A0C(listSingletonList);
            C34851ep c34851ep = new C34851ep(A0t, listSingletonList);
            C02M.A00(827407460);
            return c34851ep;
        } catch (Throwable th) {
            C02M.A00(1111958690);
            throw th;
        }
    }
}
