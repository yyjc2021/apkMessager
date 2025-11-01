package p000X;

import android.app.ActivityManager;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.L8u */
/* loaded from: classes9.dex */
public final class C44858L8u implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f2660$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C44858L8u(Object obj, Object obj2, int i) {
        this.f2660$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    public static C0SJ A00() {
        C0SJ c0sj = new C0SJ(0);
        c0sj.put(C106754zq.class, new C50I());
        c0sj.put(C106794zu.class, new C50J());
        c0sj.put(C106814zw.class, new C50K());
        c0sj.put(C106844zz.class, new C50L());
        return c0sj;
    }

    public static C0SJ A01() {
        C0SJ c0sj = new C0SJ(0);
        c0sj.put(C106754zq.class, new C106764zr());
        c0sj.put(C106794zu.class, new C106804zv());
        c0sj.put(C106814zw.class, new C106824zx());
        c0sj.put(C106844zz.class, new AnonymousClass500());
        return c0sj;
    }

    public static C50Q A02(C0SJ c0sj) {
        c0sj.put(AnonymousClass502.class, new C50M());
        c0sj.put(AnonymousClass504.class, new C50N());
        c0sj.put(AnonymousClass506.class, new C50O());
        c0sj.put(AnonymousClass508.class, new C50P());
        return new C50Q();
    }

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        int i;
        int i2;
        switch (this.f2660$t) {
            case 0:
                i = 16473;
                break;
            case 1:
                i = 49241;
                break;
            case 2:
            case 9:
            default:
                i2 = 66264;
                return AbstractC272018e.A07((Context) this.A01, i2);
            case 3:
                return C1C7.A03(null, C1BN.A08(this.A01), 16838);
            case 4:
                return new C106734zo(this);
            case 5:
                HashSet hashSetA0x = AnonymousClass001.A0x();
                final C106704zl c106704zl = (C106704zl) this.A00;
                final FbUserSession fbUserSession = (FbUserSession) this.A01;
                final C0SJ c0sj = new C0SJ(0);
                c0sj.put(C106754zq.class, new C106764zr());
                c0sj.put(C106794zu.class, new C106804zv());
                c0sj.put(C106814zw.class, new C106824zx());
                c0sj.put(C106844zz.class, new AnonymousClass500());
                c0sj.put(AnonymousClass502.class, new AnonymousClass503());
                c0sj.put(AnonymousClass504.class, new AnonymousClass505());
                c0sj.put(AnonymousClass506.class, new AnonymousClass507());
                C0M4 c0m4 = c106704zl.A05;
                C2CI c2ci = (C2CI) c0m4.get();
                AnonymousClass509 anonymousClass509 = new AnonymousClass509();
                anonymousClass509.A00 = c2ci;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c0sj.put(AnonymousClass508.class, anonymousClass509);
                C0M4 c0m42 = c106704zl.A01;
                ActivityManager activityManager = (ActivityManager) c0m42.get();
                C50B c50b = new C50B();
                c50b.A00 = activityManager;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c0sj.put(C50A.class, c50b);
                final C0SJ c0sjA00 = A00();
                c0sjA00.put(C50A.class, A02(c0sjA00));
                C0M4 c0m43 = c106704zl.A04;
                if (C18N.A1X(C1CO.A09(c0m43), 36312720127759939L)) {
                    c0sj.put(LWP.class, new NjV());
                    c0sjA00.put(LWP.class, new NjW());
                }
                InterfaceC161997i1 interfaceC161997i1 = new InterfaceC161997i1(c0sj) { // from class: X.50R
                    public final C0SJ A00;

                    {
                        C0SJ c0sj2 = new C0SJ(0);
                        this.A00 = c0sj2;
                        c0sj2.A09(c0sj);
                    }

                    @Override // p000X.InterfaceC161997i1
                    public /* bridge */ /* synthetic */ C7N1 B0N() {
                        C1069050j c1069050j = new C1069050j();
                        C0SJ c0sj2 = this.A00;
                        int size = c0sj2.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            Object objA04 = c0sj2.A04(i3);
                            Object objA06 = c0sj2.A06(i3);
                            if (objA06 == null) {
                                AnonymousClass066.A00(objA06);
                                throw C0RU.createAndThrow();
                            }
                            c1069050j.A00.put(objA04, ((InterfaceC161997i1) objA06).B0N());
                        }
                        return c1069050j;
                    }
                };
                InterfaceC162007i2 interfaceC162007i2 = new InterfaceC162007i2(c0sjA00) { // from class: X.50S
                    public final C0SJ A00;

                    {
                        C0SJ c0sj2 = new C0SJ(0);
                        this.A00 = c0sj2;
                        c0sj2.A09(c0sjA00);
                    }

                    @Override // p000X.InterfaceC162007i2
                    public /* bridge */ /* synthetic */ void Cr2(C7N1 c7n1, InterfaceC161357gz interfaceC161357gz) {
                        C1069050j c1069050j = (C1069050j) c7n1;
                        int i3 = 0;
                        while (true) {
                            C0SJ c0sj2 = this.A00;
                            if (i3 >= c0sj2.size()) {
                                return;
                            }
                            Class cls = (Class) c0sj2.A04(i3);
                            Object objA06 = c0sj2.A06(i3);
                            if (c1069050j.A00.containsKey(cls)) {
                                C7N1 c7n1A00 = c1069050j.A00(cls);
                                if (objA06 == null) {
                                    Preconditions.checkNotNull(objA06);
                                    throw C0RU.createAndThrow();
                                }
                                ((InterfaceC162007i2) objA06).Cr2(c7n1A00, interfaceC161357gz);
                            }
                            i3++;
                        }
                    }
                };
                C0M4 c0m44 = c106704zl.A02;
                C1MV c1mv = (C1MV) c0m44.get();
                C50T c50t = new C50T();
                c50t.A00 = c1mv;
                C50U c50u = new C50U(c106704zl);
                C7Pe c7PeA00 = C106704zl.A00(c106704zl);
                InterfaceC162017i3 interfaceC162017i3 = new InterfaceC162017i3() { // from class: X.50V
                    @Override // p000X.InterfaceC162017i3
                    public boolean BY3() {
                        c106704zl.A04.get();
                        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312720127235648L);
                    }
                };
                C50W c50w = new C50W();
                c50w.A00 = interfaceC161997i1;
                c50w.A02 = interfaceC162007i2;
                c50w.A01 = c50t;
                c50w.A05 = c50u;
                c50w.A03 = interfaceC162017i3;
                c50w.A04 = c7PeA00;
                hashSetA0x.add(c50w);
                final C0SJ c0sjA01 = A01();
                c0sjA01.put(AnonymousClass502.class, new AnonymousClass503());
                c0sjA01.put(AnonymousClass504.class, new AnonymousClass505());
                c0sjA01.put(AnonymousClass506.class, new AnonymousClass507());
                C2CI c2ci2 = (C2CI) c0m4.get();
                AnonymousClass509 anonymousClass5092 = new AnonymousClass509();
                anonymousClass5092.A00 = c2ci2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c0sjA01.put(AnonymousClass508.class, anonymousClass5092);
                ActivityManager activityManager2 = (ActivityManager) c0m42.get();
                C50B c50b2 = new C50B();
                c50b2.A00 = activityManager2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c0sjA01.put(C50A.class, c50b2);
                InterfaceC161997i1 interfaceC161997i12 = new InterfaceC161997i1(c0sjA01) { // from class: X.50R
                    public final C0SJ A00;

                    {
                        C0SJ c0sj2 = new C0SJ(0);
                        this.A00 = c0sj2;
                        c0sj2.A09(c0sjA01);
                    }

                    @Override // p000X.InterfaceC161997i1
                    public /* bridge */ /* synthetic */ C7N1 B0N() {
                        C1069050j c1069050j = new C1069050j();
                        C0SJ c0sj2 = this.A00;
                        int size = c0sj2.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            Object objA04 = c0sj2.A04(i3);
                            Object objA06 = c0sj2.A06(i3);
                            if (objA06 == null) {
                                AnonymousClass066.A00(objA06);
                                throw C0RU.createAndThrow();
                            }
                            c1069050j.A00.put(objA04, ((InterfaceC161997i1) objA06).B0N());
                        }
                        return c1069050j;
                    }
                };
                final C0SJ c0sjA002 = A00();
                c0sjA002.put(C50A.class, A02(c0sjA002));
                InterfaceC162007i2 interfaceC162007i22 = new InterfaceC162007i2(c0sjA002) { // from class: X.50S
                    public final C0SJ A00;

                    {
                        C0SJ c0sj2 = new C0SJ(0);
                        this.A00 = c0sj2;
                        c0sj2.A09(c0sjA002);
                    }

                    @Override // p000X.InterfaceC162007i2
                    public /* bridge */ /* synthetic */ void Cr2(C7N1 c7n1, InterfaceC161357gz interfaceC161357gz) {
                        C1069050j c1069050j = (C1069050j) c7n1;
                        int i3 = 0;
                        while (true) {
                            C0SJ c0sj2 = this.A00;
                            if (i3 >= c0sj2.size()) {
                                return;
                            }
                            Class cls = (Class) c0sj2.A04(i3);
                            Object objA06 = c0sj2.A06(i3);
                            if (c1069050j.A00.containsKey(cls)) {
                                C7N1 c7n1A00 = c1069050j.A00(cls);
                                if (objA06 == null) {
                                    Preconditions.checkNotNull(objA06);
                                    throw C0RU.createAndThrow();
                                }
                                ((InterfaceC162007i2) objA06).Cr2(c7n1A00, interfaceC161357gz);
                            }
                            i3++;
                        }
                    }
                };
                C1MV c1mv2 = (C1MV) c0m44.get();
                C50T c50t2 = new C50T();
                c50t2.A00 = c1mv2;
                C50U c50u2 = new C50U(c106704zl);
                C7Pe c7PeA002 = C106704zl.A00(c106704zl);
                InterfaceC162017i3 interfaceC162017i32 = new InterfaceC162017i3() { // from class: X.50X
                    @Override // p000X.InterfaceC162017i3
                    public boolean BY3() {
                        c106704zl.A04.get();
                        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312720127170111L);
                    }
                };
                C50Y c50y = new C50Y();
                ((C50W) c50y).A00 = interfaceC161997i12;
                c50y.A02 = interfaceC162007i22;
                c50y.A01 = c50t2;
                c50y.A05 = c50u2;
                c50y.A03 = interfaceC162017i32;
                c50y.A04 = c7PeA002;
                hashSetA0x.add(c50y);
                if (!C18N.A1X(C1CO.A09(c0m43), 36312720127497794L)) {
                    return hashSetA0x;
                }
                final C0SJ c0sjA012 = A01();
                InterfaceC161997i1 interfaceC161997i13 = new InterfaceC161997i1(c0sjA012) { // from class: X.50R
                    public final C0SJ A00;

                    {
                        C0SJ c0sj2 = new C0SJ(0);
                        this.A00 = c0sj2;
                        c0sj2.A09(c0sjA012);
                    }

                    @Override // p000X.InterfaceC161997i1
                    public /* bridge */ /* synthetic */ C7N1 B0N() {
                        C1069050j c1069050j = new C1069050j();
                        C0SJ c0sj2 = this.A00;
                        int size = c0sj2.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            Object objA04 = c0sj2.A04(i3);
                            Object objA06 = c0sj2.A06(i3);
                            if (objA06 == null) {
                                AnonymousClass066.A00(objA06);
                                throw C0RU.createAndThrow();
                            }
                            c1069050j.A00.put(objA04, ((InterfaceC161997i1) objA06).B0N());
                        }
                        return c1069050j;
                    }
                };
                final C0SJ c0sjA003 = A00();
                InterfaceC162007i2 interfaceC162007i23 = new InterfaceC162007i2(c0sjA003) { // from class: X.50S
                    public final C0SJ A00;

                    {
                        C0SJ c0sj2 = new C0SJ(0);
                        this.A00 = c0sj2;
                        c0sj2.A09(c0sjA003);
                    }

                    @Override // p000X.InterfaceC162007i2
                    public /* bridge */ /* synthetic */ void Cr2(C7N1 c7n1, InterfaceC161357gz interfaceC161357gz) {
                        C1069050j c1069050j = (C1069050j) c7n1;
                        int i3 = 0;
                        while (true) {
                            C0SJ c0sj2 = this.A00;
                            if (i3 >= c0sj2.size()) {
                                return;
                            }
                            Class cls = (Class) c0sj2.A04(i3);
                            Object objA06 = c0sj2.A06(i3);
                            if (c1069050j.A00.containsKey(cls)) {
                                C7N1 c7n1A00 = c1069050j.A00(cls);
                                if (objA06 == null) {
                                    Preconditions.checkNotNull(objA06);
                                    throw C0RU.createAndThrow();
                                }
                                ((InterfaceC162007i2) objA06).Cr2(c7n1A00, interfaceC161357gz);
                            }
                            i3++;
                        }
                    }
                };
                C1MV c1mv3 = (C1MV) c0m44.get();
                C50T c50t3 = new C50T();
                c50t3.A00 = c1mv3;
                C50U c50u3 = new C50U(c106704zl);
                C7Pe c7PeA003 = C106704zl.A00(c106704zl);
                NjX njX = new NjX(fbUserSession, c106704zl);
                C50Z c50z = new C50Z();
                c50z.A00 = interfaceC161997i13;
                c50z.A02 = interfaceC162007i23;
                c50z.A01 = c50t3;
                c50z.A05 = c50u3;
                c50z.A03 = njX;
                c50z.A04 = c7PeA003;
                hashSetA0x.add(c50z);
                return hashSetA0x;
            case 6:
                i = 49309;
                break;
            case 7:
                N2O n2o = (N2O) this.A00;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                C28051Cd c28051Cd = N2O.A05;
                InterfaceC76673fl interfaceC76673fl = n2o.A03;
                C4MP c4mp = (C4MP) AbstractC272018e.A09(interfaceC76673fl, 639);
                C4MP c4mp2 = (C4MP) AbstractC272018e.A09(interfaceC76673fl, 638);
                Context contextA0A = ECF.A0A(interfaceC76673fl);
                C28051Cd c28051Cd2 = N2O.A05;
                AbstractC272018e.A0F(c4mp);
                try {
                    FbSharedPreferences fbSharedPreferencesA0W = ECH.A0W();
                    MR5 mr5 = new MR5();
                    mr5.A00 = fbSharedPreferencesA0W;
                    mr5.A01 = c28051Cd2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    AbstractC272018e.A0F(c4mp2);
                    C48376N0u c48376N0u = new C48376N0u();
                    c48376N0u.A07 = (KeyStore) AbstractC272018e.A05(132327);
                    c48376N0u.A06 = (KeyPairGenerator) AbstractC272018e.A05(132326);
                    c48376N0u.A05 = (KeyFactory) AbstractC272018e.A05(132325);
                    c48376N0u.A03 = (C48685NKi) AbstractC272018e.A05(132324);
                    c48376N0u.A01 = fbUserSession2;
                    c48376N0u.A00 = contextA0A;
                    c48376N0u.A02 = mr5;
                    c48376N0u.A04 = "fingerprint_nonce_keystore_alias";
                    try {
                        c48376N0u.A07.load(null);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c48376N0u;
                    } catch (IOException | GeneralSecurityException e) {
                        throw AnonymousClass001.A0U(e);
                    }
                } finally {
                    AbstractC272018e.A0D();
                }
            case 8:
                i = 132278;
                break;
            case 10:
                i2 = 69404;
                return AbstractC272018e.A07((Context) this.A01, i2);
            case 11:
                return C1C7.A03(null, C1BN.A08(this.A01), 132223);
            case 12:
                i = 132217;
                break;
            case 13:
                return ECF.A0I(AbstractC93734aB.A0K(C18N.A1X((InterfaceC90164Io) this.A01, 36320408118575425L) ? C1OD.A02 : C1OD.A03, (InterfaceC12540aG) this.A00, C18M.A00(2029)), 199);
            case 14:
                return C28231Dh.A01((Context) this.A01, 132790);
        }
        return C28231Dh.A01((Context) this.A01, i);
    }
}
