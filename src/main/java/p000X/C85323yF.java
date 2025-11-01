package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* renamed from: X.3yF */
/* loaded from: classes3.dex */
public final class C85323yF implements InterfaceC36412HRm {
    public InterfaceC93344Yu A00;
    public final C273418w A05 = C273318u.A00(65552);
    public final C273418w A04 = C273318u.A00(98431);
    public final C273418w A02 = C273518x.A00(49594);
    public final C273418w A03 = C273518x.A00(49593);
    public final C273418w A01 = C273518x.A00(68228);
    public final C4G2 A06 = new C4G2() { // from class: X.3yG
        @Override // p000X.C4G2
        public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
            InterfaceC93344Yu interfaceC93344Yu = this.A00.A00;
            if (interfaceC93344Yu != null) {
                interfaceC93344Yu.BnO();
            }
        }

        @Override // p000X.C4G2
        public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
            InterfaceC93344Yu interfaceC93344Yu = this.A00.A00;
            if (interfaceC93344Yu != null) {
                interfaceC93344Yu.BnO();
            }
        }

        @Override // p000X.C4G2
        public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
        @Override // p000X.C4G2
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
            C101324oA c101324oAA0w;
            C101314o9 c101314o9A0w;
            C101324oA c101324oAA0w2;
            C101334oB c101334oBA0w;
            ImmutableList immutableListA0a;
            HT4 ht4A0J;
            HT4 ht4;
            C101324oA c101324oAA0w3;
            C101334oB c101334oBA0w2;
            HT4 ht4A0J2;
            C101324oA c101324oAA0w4;
            C101334oB c101334oBA0w3;
            HT4 ht4A0J3;
            C100394mP c100394mP = (C100394mP) obj2;
            C24750yX.A0G(c100394mP, 1);
            FbUserSession fbUserSession = C19p.A07;
            C85323yF c85323yF = this.A00;
            FbUserSession fbUserSessionA04 = C273418w.A04(c85323yF.A05);
            C85343yH c85343yH = (C85343yH) C273418w.A0D(c85323yF.A04);
            C24750yX.A0G(fbUserSessionA04, 0);
            c85343yH.A02();
            C101314o9 c101314o9A0w2 = c100394mP.A0w();
            if (c101314o9A0w2 != null && (c101324oAA0w = c101314o9A0w2.A0w()) != null && c101324oAA0w.A0w() != null && (c101314o9A0w = c100394mP.A0w()) != null && (c101324oAA0w2 = c101314o9A0w.A0w()) != null && (c101334oBA0w = c101324oAA0w2.A0w()) != null && c101334oBA0w.A0L(-280769590, C101344oC.class, -158614660) != null) {
                C101314o9 c101314o9A0w3 = c100394mP.A0w();
                if (c101314o9A0w3 == null || (c101324oAA0w4 = c101314o9A0w3.A0w()) == null || (c101334oBA0w3 = c101324oAA0w4.A0w()) == null || (ht4A0J3 = C18N.A0J(c101334oBA0w3, C101344oC.class, -280769590, -158614660)) == null) {
                    C101314o9 c101314o9A0w4 = c100394mP.A0w();
                    if (c101314o9A0w4 == null || (c101324oAA0w3 = c101314o9A0w4.A0w()) == null || (c101334oBA0w2 = c101324oAA0w3.A0w()) == null || (ht4A0J2 = C18N.A0J(c101334oBA0w2, C101344oC.class, -280769590, -158614660)) == null) {
                        immutableListA0a = null;
                    } else {
                        immutableListA0a = ht4A0J2.A0a(-319559030, C101354oD.class);
                        C24750yX.A0C(immutableListA0a);
                    }
                    if (immutableListA0a == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C4GG c4ggA0e = C18N.A0e(immutableListA0a);
                    while (c4ggA0e.hasNext()) {
                        HT4 ht42 = (HT4) ((HT4) c4ggA0e.next()).A0M(-509987806, C101364oE.class, 1035810904);
                        HT4 ht4A0J4 = C18N.A0J(ht42, C101374oF.class, -686569289, 171260811);
                        if (ht4A0J4 != null && ht4A0J4.A0t(-1938933922) != null) {
                            HT4 ht4A0J5 = C18N.A0J(ht42, C101374oF.class, -686569289, 171260811);
                            if (ht4A0J5 != null) {
                                ImmutableList immutableListA0Z = ht4A0J5.A0Z(-1944554010);
                                C24750yX.A0C(immutableListA0Z);
                                if (immutableListA0Z.isEmpty()) {
                                    continue;
                                }
                            }
                            HT4 ht4A0J6 = C18N.A0J(ht42, C101394oH.class, -309425751, -494327106);
                            if (ht4A0J6 != null && ht4A0J6.A0m() != null && (ht4A0J = C18N.A0J(ht42, C101394oH.class, -309425751, -494327106)) != null && ht4A0J.A0l() != null) {
                                HT4 ht4A0J7 = C18N.A0J(ht42, C101374oF.class, -686569289, 171260811);
                                if (ht4A0J7 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                String strA0t = ht4A0J7.A0t(-1938933922);
                                ImmutableList immutableListA0Z2 = ht4A0J7.A0Z(-1944554010);
                                C24750yX.A0C(immutableListA0Z2);
                                String strA03 = C24750yX.A03(immutableListA0Z2);
                                HT4 ht4A0J8 = C18N.A0J(ht42, C101394oH.class, -309425751, -494327106);
                                if (ht4A0J8 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                String strA0t2 = ht4A0J8.A0t(-1843381686);
                                String strA0l = ht4A0J8.A0l();
                                String strA0m = ht4A0J8.A0m();
                                if (strA0m != null) {
                                    String strA0n = null;
                                    long jAxM = -1;
                                    MessengerAccountType messengerAccountType = MessengerAccountType.A08;
                                    HT4 ht43 = (HT4) ht4A0J8.A0P(C101404oI.class, 476874762);
                                    if (ht43 != null && ht43.A0n() != null && (ht4 = (HT4) ht4A0J8.A0P(C101404oI.class, 476874762)) != null) {
                                        strA0n = ht4.A0n();
                                    }
                                    if (strA0m.equals(AbstractC272018e.A05(66266))) {
                                        MessengerAccountInfo messengerAccountInfoAX5 = ((InterfaceC36412HRm) C273418w.A0D(c85343yH.A01)).AX5(strA0m);
                                        if (messengerAccountInfoAX5 != null) {
                                            jAxM = messengerAccountInfoAX5.A01;
                                        }
                                    } else {
                                        C85343yH.A00(c85343yH);
                                        C28051Cd c28051CdA0K = C18O.A0K(C30721Ph.A0F, strA0m);
                                        synchronized (c85343yH) {
                                            jAxM = C85343yH.A00(c85343yH).AxM(c28051CdA0K, -1L);
                                        }
                                    }
                                    MessengerAccountInfo messengerAccountInfo = new MessengerAccountInfo(messengerAccountType, strA0t, strA0l, strA0n, strA0t2, strA03, strA0t, strA0m, 0, jAxM, 0L, false, false, false, true, false, false);
                                    C85343yH.A00(c85343yH);
                                    String str = messengerAccountInfo.A0A;
                                    if (str != null) {
                                        C28051Cd c28051CdA0K2 = C18O.A0K(C30721Ph.A0D, str);
                                        synchronized (c85343yH) {
                                            try {
                                                String strA00 = messengerAccountInfo.A00();
                                                C48c c48cEdit = C85343yH.A00(c85343yH).edit();
                                                c48cEdit.CkF(c28051CdA0K2, strA00);
                                                c48cEdit.commit();
                                            } catch (JSONException e) {
                                                C273418w.A06(c85343yH.A00).softReport("Corrupt MessengerSOAPAccountInfo Write", "", e);
                                            }
                                        }
                                        if (c85343yH.A05) {
                                            C85343yH.A01(c85343yH);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    ImmutableList immutableListA0a2 = ht4A0J3.A0a(-319559030, C101354oD.class);
                    C24750yX.A0C(immutableListA0a2);
                    if (!immutableListA0a2.isEmpty()) {
                    }
                }
            }
            InterfaceC93344Yu interfaceC93344Yu = c85323yF.A00;
            if (interfaceC93344Yu != null) {
                interfaceC93344Yu.BnO();
            }
        }
    };

    public final void A00(FbUserSession fbUserSession, Integer num) {
        C24750yX.A0I(fbUserSession, num);
        C0M4 c0m4 = this.A03.A00;
        if (((C48Q) c0m4.get()).A00 == null) {
            ((C48Q) c0m4.get()).Cwp(this.A06);
            C48Q c48q = (C48Q) c0m4.get();
            C100324mI c100324mI = new C100324mI();
            c100324mI.A01 = num;
            c100324mI.A00 = fbUserSession;
            c48q.DCN(c100324mI);
        }
    }

    @Override // p000X.InterfaceC36412HRm
    public void AFE(FbUserSession fbUserSession) {
        C100344mK c100344mK = (C100344mK) C273418w.A0D(this.A02);
        synchronized (c100344mK) {
            c100344mK.A02 = null;
            c100344mK.A03 = null;
            c100344mK.A00 = 0L;
        }
        ((C85343yH) C273418w.A0D(this.A04)).A02();
    }

    @Override // p000X.InterfaceC36412HRm
    public MessengerAccountInfo AX5(String str) {
        String str2;
        C24750yX.A0G(str, 0);
        C85343yH c85343yH = (C85343yH) this.A04.A00.get();
        C85343yH.A00(c85343yH);
        C4JC c4jcA06 = C30721Ph.A0D.A06(str);
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051Cd = (C28051Cd) c4jcA06;
        synchronized (c85343yH) {
            String strBGH = C85343yH.A00(c85343yH).BGH(c28051Cd);
            if (strBGH != null) {
                try {
                    MessengerAccountInfo messengerAccountInfoA02 = AbstractC85433yQ.A02(strBGH);
                    String str3 = messengerAccountInfoA02.A05;
                    if (str3 != null && str3.length() != 0 && (str2 = messengerAccountInfoA02.A0A) != null && str2.length() != 0) {
                        return messengerAccountInfoA02;
                    }
                } catch (JSONException e) {
                    C273418w.A06(c85343yH.A00).softReport("Corrupt MessengerSOAPAccountInfo Read", strBGH, e);
                }
                C48c c48cEdit = C85343yH.A00(c85343yH).edit();
                c48cEdit.Co4(c28051Cd);
                c48cEdit.commit();
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x005f  */
    @Override // p000X.InterfaceC36412HRm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List AX6() {
        boolean z;
        MessengerAccountInfo messengerAccountInfoA02;
        String str;
        String str2;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (!((C469524r) this.A01.A00.get()).A03(fbUserSessionA06)) {
            return new ArrayList();
        }
        synchronized (this) {
            C100344mK c100344mK = (C100344mK) C273418w.A0D(this.A02);
            synchronized (c100344mK) {
                if (c100344mK.A02(C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552))) || c100344mK.A01() == null || c100344mK.A01().A0w() == null) {
                    z = false;
                } else {
                    z = true;
                    if (c100344mK.A01().A0w().A0w() == null) {
                    }
                }
            }
            if (!z) {
                C24750yX.A0G(fbUserSessionA06, 0);
                A00(fbUserSessionA06, C0RG.A01);
            }
        }
        C85343yH c85343yH = (C85343yH) C273418w.A0D(this.A04);
        C85343yH.A00(c85343yH);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        synchronized (c85343yH) {
            Iterator itA10 = AnonymousClass001.A10(C85343yH.A00(c85343yH).AmS(C30721Ph.A0D));
            while (itA10.hasNext()) {
                Object next = itA10.next();
                C24750yX.A0C(next);
                Object value = ((Map.Entry) next).getValue();
                C24750yX.A0K(value, "null cannot be cast to non-null type kotlin.String");
                String str3 = (String) value;
                try {
                    messengerAccountInfoA02 = AbstractC85433yQ.A02(str3);
                } catch (JSONException e) {
                    C273418w.A06(c85343yH.A00).softReport("Corrupt MessengerSOAPAccountInfo Read", str3, e);
                    messengerAccountInfoA02 = null;
                }
                if (messengerAccountInfoA02 != null && (str = messengerAccountInfoA02.A05) != null && str.length() != 0 && (str2 = messengerAccountInfoA02.A0A) != null && str2.length() != 0) {
                    arrayListA0t.add(messengerAccountInfoA02);
                }
            }
        }
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC36412HRm
    public int B2j() {
        C85343yH c85343yH = (C85343yH) C273418w.A0D(this.A04);
        if (!c85343yH.A05 || !c85343yH.A04) {
            C85343yH.A00(c85343yH);
            C85343yH.A01(c85343yH);
        }
        return c85343yH.A03;
    }

    @Override // p000X.InterfaceC36412HRm
    public boolean BRl() {
        return false;
    }

    @Override // p000X.InterfaceC36412HRm
    public MessengerAccountInfo Clv(FbUserSession fbUserSession) {
        return null;
    }

    @Override // p000X.InterfaceC36412HRm
    public void Co6(String str) {
    }

    @Override // p000X.InterfaceC36412HRm
    public void Ctb(MessengerAccountInfo messengerAccountInfo) {
    }

    @Override // p000X.InterfaceC36412HRm
    public void D0g(InterfaceC93344Yu interfaceC93344Yu) {
        this.A00 = interfaceC93344Yu;
    }
}
