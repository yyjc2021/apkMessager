package com.facebook.interstitial.configuration;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165617oR;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C056302e;
import p000X.C06F;
import p000X.C118915ip;
import p000X.C18N;
import p000X.C18O;
import p000X.C19p;
import p000X.C1Ae;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C48c;
import p000X.C49524Npx;
import p000X.C4ZB;
import p000X.C58342jQ;
import p000X.C58452jb;
import p000X.C59882nj;
import p000X.HMK;
import p000X.InterfaceC056402f;
import p000X.InterfaceC50549OYa;
import p000X.InterfaceC76453fL;
import p000X.MZ8;
import p000X.NOi;
import p000X.OWB;

/* loaded from: classes9.dex */
public final class InterstitialConfigurationComponent implements InterfaceC50549OYa, OWB, HMK {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public NOi A0D;
    public C118915ip A0E;
    public String A0F;
    public boolean A0G;

    @Override // p000X.InterfaceC50549OYa
    public void A83(AnonymousClass473 anonymousClass473) {
        boolean z;
        InterfaceC76453fL interfaceC76453fLA02;
        C24750yX.A0G(anonymousClass473, 0);
        if (this.A0G) {
            FbUserSession fbUserSession = (FbUserSession) anonymousClass473;
            if (((C58342jQ) C273418w.A0D(this.A07)).A0c(fbUserSession)) {
                return;
            }
            InterfaceC056402f interfaceC056402fA00 = ((C056302e) C273418w.A0D(this.A09)).A00(AbstractC10760Rg.A0Z("interstitial_", ((FbUserSessionImpl) fbUserSession).A00));
            C48c c48cA0A = C273418w.A0A(this.A04);
            Collection collectionA02 = ((MZ8) C273418w.A0D(this.A06)).A02();
            if (collectionA02.isEmpty()) {
                z = true;
            } else {
                ArrayList arrayListA0u = AnonymousClass001.A0u(collectionA02.size());
                HashMap map = new HashMap(collectionA02.size());
                Iterator it = collectionA02.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    String string = interfaceC056402fA00.getString(strA0h, null);
                    int i = interfaceC056402fA00.getInt(AbstractC10760Rg.A0Z("data_type/", strA0h), 0);
                    if (string != null && string.length() != 0 && (interfaceC76453fLA02 = ((C59882nj) AbstractC165617oR.A0m(this.A00, fbUserSession, 131099)).A02(strA0h, string, i)) != null) {
                        arrayListA0u.add(interfaceC76453fLA02);
                        String strA0Z = AbstractC10760Rg.A0Z(AbstractC93724aA.A00(161), strA0h);
                        if (interfaceC056402fA00.contains(strA0Z)) {
                            AbstractC93734aB.A1T(strA0h, map, interfaceC056402fA00.getLong(strA0Z, 0L));
                        }
                    }
                }
                if (arrayListA0u.isEmpty()) {
                    z = false;
                    if (interfaceC056402fA00.getBoolean("data_stored", false)) {
                    }
                } else {
                    ((C58342jQ) C273418w.A0D(this.A07)).A0b(fbUserSession, null, arrayListA0u);
                    if (!map.isEmpty()) {
                        C58452jb c58452jb = (C58452jb) AbstractC165617oR.A0m(this.A00, fbUserSession, 131100);
                        Iterator itA10 = AnonymousClass001.A10(map);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            c48cA0A.CkB(c58452jb.A03(AnonymousClass001.A0j(entryA13)), AnonymousClass001.A07(entryA13.getValue()));
                        }
                    }
                }
                z = true;
            }
            c48cA0A.putBoolean(C18N.A0T(((C58452jb) AbstractC165617oR.A0m(this.A00, fbUserSession, 131100)).A04), z);
            c48cA0A.commit();
        }
    }

    @Override // p000X.InterfaceC50549OYa
    public void AB9(AnonymousClass473 anonymousClass473) {
        C24750yX.A0G(anonymousClass473, 0);
        if (this.A0G) {
            FbUserSession fbUserSession = (FbUserSession) anonymousClass473;
            String str = ((FbUserSessionImpl) fbUserSession).A00;
            C06F c06fA0E = C18O.A0E((C056302e) C273418w.A0D(this.A09), AbstractC10760Rg.A0Z("interstitial_", str));
            c06fA0E.A06();
            Set stringSet = ((C056302e) C273418w.A0D(this.A09)).A00("interstitial").getStringSet("interstitial_retained_data_id_list", new TreeSet());
            C24750yX.A0C(stringSet);
            stringSet.add(str);
            C06F c06fA0E2 = C18O.A0E((C056302e) C273418w.A0D(this.A09), "interstitial");
            c06fA0E2.A0B("interstitial_retained_data_id_list", stringSet);
            c06fA0E2.A0D();
            Collection collectionA02 = ((MZ8) C273418w.A0D(this.A06)).A02();
            if (!collectionA02.isEmpty()) {
                Iterator it = collectionA02.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    C58452jb c58452jb = (C58452jb) AbstractC165617oR.A0m(this.A00, fbUserSession, 131100);
                    C28051Cd c28051CdA01 = c58452jb.A01(strA0h);
                    C28051Cd c28051CdA02 = c58452jb.A02(strA0h);
                    String strA0q = AbstractC93754aD.A0q(C273418w.A0B(this.A04), c28051CdA01);
                    int iAtr = C273418w.A0B(this.A04).Atr(c28051CdA02, 0);
                    if (strA0q.length() == 0) {
                        c06fA0E.A07(strA0h);
                    } else {
                        c06fA0E.A0A(strA0h, strA0q);
                        c06fA0E.A08(AbstractC10760Rg.A0Z("data_type/", strA0h), iAtr);
                        C28051Cd c28051CdA03 = c58452jb.A03(strA0h);
                        if (C273418w.A0B(this.A04).BRj(c28051CdA03)) {
                            c06fA0E.A09(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(161), strA0h), C18O.A06(C273418w.A0B(this.A04), c28051CdA03));
                        }
                    }
                }
            }
            c06fA0E.A0C("data_stored", true);
            c06fA0E.A0D();
        }
    }

    @Override // p000X.InterfaceC50549OYa
    public C4ZB AbK() {
        FbUserSession fbUserSession = C19p.A07;
        return new C49524Npx(C273418w.A04(this.A0C), this, true);
    }

    @Override // p000X.OWB
    public C4ZB AbL(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return new C49524Npx(fbUserSession, this, false);
    }

    @Override // p000X.InterfaceC50549OYa
    public String AvF() {
        return this.A0F;
    }

    @Override // p000X.OWB
    public long B0X() {
        return 7200000L;
    }

    @Override // p000X.InterfaceC50549OYa
    public boolean BcK() {
        if (!this.A0G) {
            return false;
        }
        FbUserSession fbUserSession = C19p.A07;
        return C273418w.A0B(this.A04).Ac7(C18N.A0T(((C58452jb) AbstractC165617oR.A0m(this.A00, C273418w.A04(this.A0C), 131100)).A04), false);
    }

    @Override // p000X.HMK
    public void BuX() {
        Set stringSet = ((C056302e) C273418w.A0D(this.A09)).A00("interstitial").getStringSet("interstitial_retained_data_id_list", new TreeSet());
        C24750yX.A0C(stringSet);
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A0C);
        Iterator it = stringSet.iterator();
        while (it.hasNext()) {
            C06F c06fA0E = C18O.A0E((C056302e) C273418w.A0D(this.A09), AbstractC10760Rg.A0Z("interstitial_", AnonymousClass001.A0h(it)));
            c06fA0E.A06();
            c06fA0E.A0D();
        }
        C06F c06fA0E2 = C18O.A0E((C056302e) C273418w.A0D(this.A09), "interstitial");
        c06fA0E2.A07("interstitial_retained_data_id_list");
        c06fA0E2.A0D();
    }

    @Override // p000X.InterfaceC50549OYa
    public boolean D8F() {
        return false;
    }
}
