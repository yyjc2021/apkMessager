package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.N3n, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48407N3n {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public NH0 A06;
    public OX0 A07;

    private boolean A00(OX0 ox0, Integer num, String str) {
        try {
            AbstractC272018e.A05(83194);
            if (C18N.A1X(C104494uz.A00(), 36314262024167645L)) {
                return true;
            }
        } catch (Exception unused) {
        }
        boolean zBVb = ((C104794vW) this.A05.get()).A01.BVb();
        if (zBVb) {
            return zBVb;
        }
        ox0.C4g(str, "payments have not been successfully initialized yet", num, "PAYMENTS_NOT_INITIALIZED");
        return zBVb;
    }

    public void A01(Activity activity, FbUserSession fbUserSession, String str, String str2, String str3) {
        C0M4 c0m4 = this.A03;
        NPc nPcA0R = AbstractC44810L6p.A0R(c0m4);
        InterfaceC12540aG interfaceC12540aGA03 = C273418w.A03(nPcA0R.A03);
        String strA00 = C18M.A00(1117);
        C1OD c1od = C1OD.A02;
        C62112rg c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aGA03, c1od, strA00);
        if (c62112rgA00.isSampled()) {
            String str4 = nPcA0R.A01;
            NPc.A04(c62112rgA00, nPcA0R, str4);
            NPc.A03(C45106LOx.A00(str4, str2), c62112rgA00, nPcA0R, null, true);
            c62112rgA00.Beo();
        }
        NPc nPcA0R2 = AbstractC44810L6p.A0R(c0m4);
        C62112rg c62112rgA0K = AbstractC93734aB.A0K(c1od, C273418w.A03(nPcA0R2.A03), C18M.A00(1101));
        if (c62112rgA0K.isSampled()) {
            String str5 = nPcA0R2.A01;
            NPc.A04(c62112rgA0K, nPcA0R2, str5);
            AbstractC44810L6p.A1A(C45107LOy.A00(str5), c62112rgA0K);
            AbstractC44811L6q.A0y(c62112rgA0K, C18O.A0x(MJX.A0R.value, str2));
        }
        OX0 ox0 = this.A07;
        if (ox0 != null) {
            Integer num = C0RG.A0Y;
            if (A00(ox0, num, str)) {
                if (C0RG.A01.equals(this.A06.A0E)) {
                    MUZ muz = (MUZ) this.A02.get();
                    C48364N0f c48364N0f = new C48364N0f(activity, fbUserSession, this, str2, str, str3);
                    CallableC44966LEp callableC44966LEp = new CallableC44966LEp(fbUserSession, muz, str2, 4);
                    C273418w.A07(muz.A02).A06(new RunnableC50163OEx(LWn.A00(c48364N0f, 26), muz, c48364N0f, callableC44966LEp));
                    return;
                }
                AbstractC44810L6p.A0R(c0m4).A07(null, str2, "Cannot call purchaseAsync before startGameAsync resolves", null);
                NPc nPcA0R3 = AbstractC44810L6p.A0R(c0m4);
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                linkedHashMapA10.put(MJX.A07.value, "game_not_started");
                NPc.A05(nPcA0R3, linkedHashMapA10);
                this.A07.C4g(str, "Cannot call purchaseAsync before startGameAsync resolves", num, "INVALID_OPERATION");
                return;
            }
        }
        AbstractC44810L6p.A0R(c0m4).A07(null, str2, "payments have not been successfully initialized yet", null);
        NPc nPcA0R4 = AbstractC44810L6p.A0R(c0m4);
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        linkedHashMapA102.put(MJX.A07.value, "payments_not_initialized");
        NPc.A05(nPcA0R4, linkedHashMapA102);
        if (C18N.A1X(C1CO.A08(), 36320429596623211L)) {
            AbstractC272018e.A05(147460);
        }
    }

    public void A02(final FbUserSession fbUserSession, OX0 ox0, final InterfaceC50476OUn interfaceC50476OUn) {
        String str;
        if (!C18N.A1X(C1CO.A08(), 36314262023119055L)) {
            C0M4 c0m4 = this.A05;
            if (((C104794vW) c0m4.get()).A01.BVb()) {
                ((C104794vW) c0m4.get()).onDestroy();
            }
        }
        NH0 nh0 = this.A06;
        C48215Mw4 c48215Mw4 = nh0.A09;
        C0M4 c0m42 = this.A03;
        NPc nPcA0R = AbstractC44810L6p.A0R(c0m42);
        if (c48215Mw4 == null || (str = c48215Mw4.A0f) == null) {
            str = "";
        }
        C24750yX.A0G(str, 0);
        nPcA0R.A00 = str;
        final HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(MJX.A0U, "instant_games");
        mapA0w.put(MJX.A0C, nh0.A0K);
        mapA0w.put(MJX.A0N, c48215Mw4 != null ? c48215Mw4.A0f : "");
        C194959Hk c194959Hk = new C194959Hk(AbstractC50862Ofx.A00(162), null, false);
        NPc nPcA0R2 = AbstractC44810L6p.A0R(c0m42);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(nPcA0R2.A03), C18M.A00(1087));
        if (c62112rgA0A.isSampled()) {
            Set setEntrySet = mapA0w.entrySet();
            LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(setEntrySet));
            Iterator it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                linkedHashMapA0s.put(entryA13.getKey().toString(), entryA13.getValue());
            }
            String str2 = nPcA0R2.A01;
            NPc.A04(c62112rgA0A, nPcA0R2, str2);
            NPc.A02(MKZ.INITIALIZE, new C45106LOx(), c62112rgA0A, nPcA0R2, str2);
            AbstractC44811L6q.A0y(c62112rgA0A, linkedHashMapA0s);
        }
        ((C104794vW) this.A05.get()).A01.BTY(c194959Hk, new InterfaceC162697jC() { // from class: X.NvD
            @Override // p000X.InterfaceC162697jC
            public final void CU3(MI9 mi9) {
                C62112rg c62112rgA0A2;
                C48407N3n c48407N3n = this;
                InterfaceC50476OUn interfaceC50476OUn2 = interfaceC50476OUn;
                Map map = mapA0w;
                MI9 mi92 = MI9.A0P;
                NPc nPcA0R3 = AbstractC44810L6p.A0R(c48407N3n.A03);
                if (mi9 == mi92) {
                    c62112rgA0A2 = C18O.A0A(C273418w.A03(nPcA0R3.A03), C18M.A00(1088));
                    if (c62112rgA0A2.isSampled()) {
                        Set setEntrySet2 = map.entrySet();
                        LinkedHashMap linkedHashMapA0s2 = AbstractC22352AkD.A0s(AbstractC93764aE.A03(setEntrySet2));
                        Iterator it2 = setEntrySet2.iterator();
                        while (it2.hasNext()) {
                            Map.Entry entryA132 = AnonymousClass001.A13(it2);
                            linkedHashMapA0s2.put(entryA132.getKey().toString(), entryA132.getValue());
                        }
                        String str3 = nPcA0R3.A01;
                        NPc.A04(c62112rgA0A2, nPcA0R3, str3);
                        NPc.A02(MKZ.INITIALIZE, new C45106LOx(), c62112rgA0A2, nPcA0R3, str3);
                        AbstractC22352AkD.A1E(c62112rgA0A2, linkedHashMapA0s2);
                        c62112rgA0A2.Beo();
                    }
                } else {
                    C18O.A1K(mi9, 0, map);
                    c62112rgA0A2 = C18O.A0A(C273418w.A03(nPcA0R3.A03), "client_activate_gamingteamiap_fail");
                    if (c62112rgA0A2.isSampled()) {
                        C03R c03rA01 = NPc.A01(mi9);
                        Set setEntrySet3 = map.entrySet();
                        LinkedHashMap linkedHashMapA0s3 = AbstractC22352AkD.A0s(AbstractC93764aE.A03(setEntrySet3));
                        Iterator it3 = setEntrySet3.iterator();
                        while (it3.hasNext()) {
                            Map.Entry entryA133 = AnonymousClass001.A13(it3);
                            C03R c03rA17 = C18N.A17(entryA133.getKey().toString(), entryA133.getValue());
                            linkedHashMapA0s3.put(c03rA17.first, c03rA17.second);
                        }
                        String str4 = nPcA0R3.A01;
                        NPc.A04(c62112rgA0A2, nPcA0R3, str4);
                        NPc.A02(MKZ.INITIALIZE, new C45106LOx(), c62112rgA0A2, nPcA0R3, str4);
                        AbstractC22352AkD.A1E(c62112rgA0A2, linkedHashMapA0s3);
                        c62112rgA0A2.A7f("error_message", (String) c03rA01.second);
                        c62112rgA0A2.A7f(TraceFieldType.ErrorCode, (String) c03rA01.first);
                        c62112rgA0A2.Beo();
                    }
                }
                interfaceC50476OUn2.BwP(mi92);
            }
        });
        this.A07 = ox0;
    }

    public void A03(FbUserSession fbUserSession, String str) {
        C0M4 c0m4 = this.A03;
        AbstractC44810L6p.A0R(c0m4).A0C(null, true);
        OX0 ox0 = this.A07;
        if (ox0 == null || !A00(ox0, C0RG.A01, str)) {
            AbstractC44810L6p.A0R(c0m4).A0A("payments have not been successfully initialized yet", null, true);
            return;
        }
        MUZ muz = (MUZ) this.A02.get();
        C48353Mzr c48353Mzr = new C48353Mzr(fbUserSession, this, str);
        C24750yX.A0G(fbUserSession, 0);
        L7R l7r = new L7R(fbUserSession, muz, 28);
        C273418w.A07(muz.A02).A06(new RunnableC50162OEw(LWn.A00(c48353Mzr, 25), muz, c48353Mzr, l7r));
    }

    public void A04(FbUserSession fbUserSession, String str) {
        C0M4 c0m4 = this.A03;
        AbstractC44810L6p.A0R(c0m4).A0E(null, true);
        NPc nPcA0R = AbstractC44810L6p.A0R(c0m4);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(nPcA0R.A03), C18M.A00(1111));
        if (c62112rgA0A.isSampled()) {
            String str2 = nPcA0R.A01;
            NPc.A04(c62112rgA0A, nPcA0R, str2);
            C45107LOy c45107LOyA00 = C45107LOy.A00(str2);
            AbstractC44810L6p.A1B(c45107LOyA00, "instant_game_iap_purchases");
            AbstractC44810L6p.A1A(c45107LOyA00, c62112rgA0A);
            c62112rgA0A.Beo();
        }
        OX0 ox0 = this.A07;
        if (ox0 == null || !A00(ox0, C0RG.A0N, str)) {
            AbstractC44810L6p.A0R(c0m4).A0B("payments have not been successfully initialized yet", null, true);
            NPc nPcA0R2 = AbstractC44810L6p.A0R(c0m4);
            C24750yX.A0G(fbUserSession, 0);
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            linkedHashMapA10.put(MJX.A07.value, "payments_not_initialized");
            NPc.A06(nPcA0R2, linkedHashMapA10);
            return;
        }
        MUZ muz = (MUZ) this.A02.get();
        C48354Mzs c48354Mzs = new C48354Mzs(fbUserSession, this, str);
        C24750yX.A0G(fbUserSession, 0);
        L7R l7r = new L7R(fbUserSession, muz, 29);
        C273418w.A07(muz.A02).A06(new RunnableC50164OEy(LWn.A00(c48354Mzs, 27), muz, c48354Mzs, l7r));
    }

    public void A05(FbUserSession fbUserSession, String str, String str2) {
        C0M4 c0m4 = this.A03;
        AbstractC44810L6p.A0R(c0m4).A08(str2, null, true);
        NPc nPcA0R = AbstractC44810L6p.A0R(c0m4);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(nPcA0R.A03), "client_edit_instantgameiap_init");
        if (c62112rgA0A.isSampled()) {
            String str3 = nPcA0R.A01;
            NPc.A04(c62112rgA0A, nPcA0R, str3);
            C45107LOy c45107LOyA00 = C45107LOy.A00(str3);
            c45107LOyA00.A06("purchase_token", C18O.A0c(str2));
            AbstractC44810L6p.A1A(c45107LOyA00, c62112rgA0A);
            c62112rgA0A.Beo();
        }
        OX0 ox0 = this.A07;
        if (ox0 == null || !A00(ox0, C0RG.A0j, str)) {
            c0m4.get();
            c0m4.get();
            return;
        }
        MUZ muz = (MUZ) this.A02.get();
        N0L n0l = new N0L(fbUserSession, this, str2, str);
        C24750yX.A0G(fbUserSession, 0);
        CallableC44966LEp callableC44966LEp = new CallableC44966LEp(fbUserSession, muz, str2, 3);
        C273418w.A07(muz.A02).A06(new RunnableC50161OEv(LWn.A00(n0l, 24), muz, n0l, callableC44966LEp));
    }
}
