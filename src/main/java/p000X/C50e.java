package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.zero.sdk.fb4a.ZeroSDKServiceProvider;
import com.google.common.collect.SingletonImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.50e */
/* loaded from: classes4.dex */
public final class C50e {
    public long A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final HashMap A04;
    public final CopyOnWriteArrayList A05;
    public final C0M4 A06;
    public final C0M4 A07 = new C271818c(163980);
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final U8X A0D;

    public C50e() {
        C1068750f c1068750f = new C1068750f();
        InterfaceC161627hQ interfaceC161627hQ = new InterfaceC161627hQ() { // from class: X.50g
        };
        U8X u8x = C50h.A00;
        C1069450n c1069450n = new C1069450n(interfaceC161627hQ);
        this.A0D = new C1069350m(new C1069550o(c1069450n), new U8X[]{u8x, c1068750f});
        this.A06 = new C271818c(163979);
        C271818c c271818c = new C271818c(16582);
        this.A0C = c271818c;
        this.A01 = new C271818c(131185);
        this.A05 = new CopyOnWriteArrayList();
        this.A04 = new HashMap();
        this.A02 = new C271818c(132412);
        this.A03 = new C271818c(131186);
        this.A09 = new C271818c(131804);
        this.A08 = new C271818c(49161);
        this.A0A = new C271818c(163956);
        this.A0B = new C271818c(98693);
        this.A00 = 0L;
        C30421Nt c30421Nt = ((ZeroSDKServiceProvider) c271818c.get()).A07;
        c30421Nt.A01.A00(new C1070150w(C1069750q.A00, new InterfaceC76033eO() { // from class: X.50p
            @Override // p000X.InterfaceC76033eO
            public void CWH() {
                C50e c50e = this.A00;
                if (!c50e.A0H() || C50e.A02(c50e).A05 <= c50e.A00) {
                    return;
                }
                c50e.A00 = C50e.A02(c50e).A05;
                Iterator it = c50e.A05.iterator();
                while (it.hasNext()) {
                    ((Mxz) it.next()).A00();
                }
            }
        }));
    }

    public static InterfaceC78003jp A00(C50e c50e) {
        InterfaceC78003jp interfaceC78003jp = ((ZeroSDKServiceProvider) c50e.A0C.get()).A00;
        if (interfaceC78003jp != null) {
            return interfaceC78003jp;
        }
        throw AnonymousClass001.A0T("Headers component enabled but store is null");
    }

    public static C57261Sjt A01(C118455hk c118455hk) {
        if (c118455hk == null) {
            return null;
        }
        long j = c118455hk.A01;
        String str = c118455hk.A02;
        String str2 = c118455hk.A03;
        int i = c118455hk.A00;
        C57261Sjt c57261Sjt = new C57261Sjt();
        c57261Sjt.A01 = j;
        c57261Sjt.A02 = str;
        c57261Sjt.A03 = str2;
        c57261Sjt.A00 = i;
        return c57261Sjt;
    }

    public static TLR A02(C50e c50e) {
        return ((C58412TDu) A00(c50e).getState()).A02;
    }

    public static C57256Sjo A03(C50e c50e) {
        if (!c50e.A0H()) {
            return null;
        }
        return (C57256Sjo) C50h.A03.get(A00(c50e).getState());
    }

    public static void A04(FbUserSession fbUserSession, C50e c50e) {
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(((NLM) AbstractC93754aD.A0P(c50e.A0A, fbUserSession).A04.get()).A01);
        C28061Ce c28061Ce = NLM.A02;
        fbSharedPreferencesA0Q.AFq(new SingletonImmutableSet(C28061Ce.A00(c28061Ce, c28061Ce)));
    }

    public static void A05(FbUserSession fbUserSession, C50e c50e, int i) {
        boolean z;
        if (c50e.A0H()) {
            z = A02(c50e).A0O;
        } else {
            C110795Hm c110795HmA00 = C110765Hj.A00(c50e.A01);
            synchronized (c110795HmA00) {
                z = c110795HmA00.A0I;
            }
        }
        if (z) {
            int iA06 = c50e.A06();
            C57261Sjt c57261SjtA08 = c50e.A08(fbUserSession, "headwind_user_signal");
            if (c57261SjtA08 != null) {
                String str = c57261SjtA08.A02;
                if (AbstractC57703Std.A00(str)) {
                    return;
                }
                GIc gIc = (GIc) c50e.A0B.get();
                String strValueOf = String.valueOf(iA06);
                long jA0D = C18P.A0D(gIc.A00);
                gIc.A02.get();
                C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), "fos_headwind_user_signal"), 57);
                if (C0JZ.A00(c56332fO)) {
                    c56332fO.A0C("timestamp", String.valueOf(jA0D));
                    c56332fO.A0C("carrier_id", strValueOf);
                    c56332fO.A08(i != 1 ? C9ZM.TRANSPARENCY_OPT_OUT_ACTION : C9ZM.TRANSPARENCY_ACTION, "signal_type");
                    c56332fO.A0C("encrypted_payload", str);
                    c56332fO.Beo();
                }
                C4JC c4jcA06 = GIc.A03.A06(AbstractC10760Rg.A0Z(strValueOf, "/")).A06(AbstractC10760Rg.A0D(i, "/"));
                C1BN.A0B();
                C0M4 c0m4 = gIc.A01;
                C48c c48cA0V = C18P.A0V(c0m4);
                c48cA0V.CkF(C18N.A0S(c4jcA06, "encrypted"), str);
                c48cA0V.commitImmediately();
                C48c c48cA0V2 = C18P.A0V(c0m4);
                c48cA0V2.CkB(C18N.A0S(c4jcA06, "timestamp"), jA0D);
                c48cA0V2.commitImmediately();
            }
        }
    }

    public int A06() {
        return !A0H() ? ((C110765Hj) this.A01.get()).A01() : A02(this).A00;
    }

    public int A07() {
        int i;
        if (A0H()) {
            return A02(this).A01;
        }
        C110795Hm c110795HmA00 = C110765Hj.A00(this.A01);
        synchronized (c110795HmA00) {
            i = c110795HmA00.A01;
        }
        return i;
    }

    public C57261Sjt A08(FbUserSession fbUserSession, String str) {
        String str2;
        C118455hk c118455hkA00;
        C57261Sjt c57261SjtA01;
        if (!A0H()) {
            c118455hkA00 = ((C110765Hj) this.A01.get()).A02(str);
        } else {
            if (C18N.A1X(C18N.A0N(((NKn) this.A09.get()).A00), 18305279464717843L) && (c57261SjtA01 = A01(((C110765Hj) this.A01.get()).A02(str))) != null) {
                return c57261SjtA01;
            }
            String str3 = (String) C50h.A02.get(A00(this).getState());
            if (str3 == null) {
                this.A06.get();
                TLR tlr = ((C58412TDu) A00(this).getState()).A02;
                if (tlr == null || (str2 = tlr.A0J) == null) {
                    return null;
                }
                return (C57261Sjt) new HashMap(tlr.A08.A00).get(str2);
            }
            c118455hkA00 = AbstractC93754aD.A0P(this.A0A, fbUserSession).A00(str3, str, null);
        }
        return A01(c118455hkA00);
    }

    public C57261Sjt A09(FbUserSession fbUserSession, String str) {
        C118455hk c118455hkA00;
        if (A0H()) {
            String str2 = (String) C50h.A02.get(A00(this).getState());
            if (str2 == null) {
                return (C57261Sjt) (C18N.A1X(C1CO.A09(this.A08), 36320854795305876L) ? this.A0D : (U8X) this.A07.get()).get(A00(this).getState());
            }
            c118455hkA00 = AbstractC93754aD.A0P(this.A0A, fbUserSession).A00(str2, str, null);
        } else {
            C110785Hl c110785Hl = ((C110765Hj) this.A01.get()).A01;
            C110795Hm c110795Hm = c110785Hl.A01;
            synchronized (c110795Hm) {
                String str3 = c110795Hm.A09;
                List list = c110795Hm.A0D;
                if (str3 != null) {
                    c118455hkA00 = AbstractC93754aD.A0P(c110785Hl.A04.A01, AbstractC93754aD.A0N(FbInjector.A00())).A00(str3, str, list);
                } else {
                    c118455hkA00 = C110785Hl.A00(c110785Hl, c110795Hm.A0B);
                }
            }
            C110785Hl.A01(c118455hkA00, c110785Hl, "fos", str);
        }
        return A01(c118455hkA00);
    }

    public String A0A() {
        String str;
        if (A0H()) {
            return A02(this).A0B;
        }
        C110795Hm c110795HmA00 = C110765Hj.A00(this.A01);
        synchronized (c110795HmA00) {
            str = c110795HmA00.A07;
        }
        return str;
    }

    public String A0B() {
        return !A0H() ? ((C110765Hj) this.A01.get()).A03() : A02(this).A0H;
    }

    public void A0C(FbUserSession fbUserSession, String str) {
        Integer num;
        C0M4 c0m4 = this.A01;
        C110785Hl c110785Hl = ((C110765Hj) c0m4.get()).A01;
        C110795Hm c110795Hm = c110785Hl.A01;
        synchronized (c110795Hm) {
            c110795Hm.A0E = AnonymousClass001.A0w();
            c110795Hm.A08 = "";
            C110785Hl.A02(c110785Hl);
            C110725Hf c110725Hf = c110785Hl.A02.A00;
            num = C0RG.A0D;
            c110725Hf.A01(num, "", str);
        }
        C110785Hl c110785Hl2 = ((C110765Hj) c0m4.get()).A01;
        C110795Hm c110795Hm2 = c110785Hl2.A01;
        synchronized (c110795Hm2) {
            c110795Hm2.A04 = 0L;
            C110775Hk c110775Hk = c110785Hl2.A02;
            c110775Hk.A00.A01(num, "", AbstractC10760Rg.A0Z("jio:", str));
        }
        A04(fbUserSession, this);
        A00(this).AOu(new C56650SNh());
    }

    public synchronized void A0D(Mxz mxz) {
        HashMap map = this.A04;
        C47990Mrf c47990Mrf = (C47990Mrf) map.get(mxz);
        if (c47990Mrf != null) {
            HashSet hashSet = ((C110765Hj) this.A01.get()).A00.A09;
            synchronized (hashSet) {
                hashSet.remove(c47990Mrf);
            }
            map.remove(mxz);
        }
        this.A05.remove(mxz);
    }

    @NeverInline
    public void A0E(String str) {
        if (A0H()) {
            A00(this).AOu(new SO2(true, str));
        } else {
            ((C110765Hj) this.A01.get()).A00.A06(str);
        }
    }

    public void A0F(String str) {
        if (A0H()) {
            A00(this).AOu(new SO2(false, str));
            return;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C110815Ho c110815Ho = ((C110765Hj) this.A01.get()).A00;
        String string = AbstractC066106z.A00().toString();
        C48c c48cEdit = ((FbSharedPreferences) c110815Ho.A07.get()).edit();
        c48cEdit.CkF(C5K7.A00, string);
        c48cEdit.commit();
        C110775Hk c110775Hk = c110815Ho.A03;
        C110725Hf c110725Hf = c110775Hk.A00;
        Integer num = C0RG.A00;
        c110725Hf.A01(num, string, str);
        C110715He c110715He = c110775Hk.A01;
        c110715He.A02(num);
        HashMap map = new HashMap();
        map.put("trigger_reason", str);
        c110715He.A05("trigger_reason", map);
        C110705Hd c110705Hd = c110815Ho.A05;
        if (C02P.A0Q == c110705Hd.A00 && ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c110705Hd.A06.get())).Ac4(18299906460492137L)) {
            c110725Hf.A01(C0RG.A01, string, "disabled");
            c110715He.A04("headers_disabled");
            c110715He.A00(num);
            C110815Ho.A03(c110815Ho);
            return;
        }
        synchronized (c110815Ho.A08) {
            if (C110815Ho.A05(c110815Ho)) {
                Integer num2 = C0RG.A01;
                String strA00 = ECE.A00(423);
                c110725Hf.A01(num2, string, strA00);
                c110715He.A04(strA00);
            } else {
                C110785Hl c110785Hl = c110815Ho.A02;
                C110795Hm c110795Hm = c110785Hl.A01;
                synchronized (c110795Hm) {
                    long j = c110795Hm.A0J ? c110795Hm.A03 : c110795Hm.A02;
                    long j2 = c110795Hm.A05;
                    if (j != 0 && j2 != 0) {
                        boolean z = c110785Hl.A00.now() - j2 < j * 1000;
                        if (z) {
                            c110725Hf.A01(C0RG.A01, string, "data_still_fresh");
                            c110715He.A04("headers_data_fresh");
                            c110715He.A01(num);
                            C110815Ho.A02(c110815Ho);
                            C110815Ho.A03(c110815Ho);
                        }
                    }
                    C110815Ho.A04(c110815Ho, str, string);
                }
            }
        }
    }

    public boolean A0G() {
        boolean z;
        if (A0H()) {
            return A02(this).A0L;
        }
        C110795Hm c110795HmA00 = C110765Hj.A00(this.A01);
        synchronized (c110795HmA00) {
            z = c110795HmA00.A0G;
        }
        return z;
    }

    public boolean A0H() {
        InterfaceC78003jp interfaceC78003jp = ((ZeroSDKServiceProvider) this.A0C.get()).A00;
        return interfaceC78003jp != null && ((C58412TDu) interfaceC78003jp.getState()).A06;
    }

    public boolean A0I() {
        C57256Sjo c57256SjoA03 = A03(this);
        return (c57256SjoA03 == null || !c57256SjoA03.A02 || c57256SjoA03.A01.isEmpty()) ? false : true;
    }
}
