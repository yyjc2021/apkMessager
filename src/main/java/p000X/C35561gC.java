package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.1gC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35561gC {
    public C35581gE A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C35591gF A03;
    public final ReentrantLock A04;
    public final C0K4 A05;
    public final C35571gD A06;

    public C35561gC(FbUserSession fbUserSession, List list) {
        this.A02 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = contextA00;
        this.A06 = (C35571gD) C272118f.A01(100191);
        this.A04 = new ReentrantLock();
        C35581gE c35581gE = C35581gE.A05;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        C33901cz c33901cz = C33901cz.A01;
        C24750yX.A0D(c33901cz);
        this.A00 = new C35581gE(c33901cz, immutableListM410of, true);
        this.A05 = AnonymousClass016.A01(new C61862rG(14, list, this));
        this.A03 = (C35591gF) C1C7.A01(null, null, fbUserSession, 67984);
    }

    public static final C33901cz A00(List list) {
        C02M.A05("InboxLoaderResultFactory.createSecondaryData", -1268104476);
        try {
            C478428q c478428q = new C478428q();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((C35681gO) it.next()).A00.A00.BCN(c478428q);
            }
            C33901cz c33901czA00 = c478428q.A00();
            C02M.A00(255504987);
            return c33901czA00;
        } catch (Throwable th) {
            C02M.A00(1397404674);
            throw th;
        }
    }

    public static final ImmutableList A01(C35561gC c35561gC, HeterogeneousMap heterogeneousMap, C33901cz c33901cz, ImmutableList immutableList) {
        Iterator it = ((List) c35561gC.A05.getValue()).iterator();
        while (it.hasNext()) {
            C4B9 c4b9 = ((C478828v) it.next()).A00.A00;
            C09U c09uA00 = C09T.A00(c4b9.B1f());
            while (c09uA00.hasNext()) {
                String str = (String) c09uA00.next();
                C02M.A05(AbstractC10760Rg.A0Z("finderKey=", str), 1758868074);
                try {
                    immutableList = c4b9.CjG(heterogeneousMap, c33901cz, immutableList, str);
                    if (immutableList == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C02M.A00(-721045913);
                } catch (Throwable th) {
                    C02M.A00(515987526);
                    throw th;
                }
            }
        }
        C24750yX.A0G(immutableList, 0);
        C4GG it2 = immutableList.iterator();
        C24750yX.A0C(it2);
        InterfaceC877646s interfaceC877646s = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (it2.hasNext()) {
            InterfaceC877646s interfaceC877646s2 = (InterfaceC877646s) it2.next();
            C24750yX.A0F(interfaceC877646s2);
            if (interfaceC877646s != null) {
                String str2 = ((C48U) interfaceC877646s).A00.A03;
                C24750yX.A0C(str2);
                String str3 = ((C48U) interfaceC877646s2).A00.A03;
                C24750yX.A0C(str3);
                if (!Objects.equal(str2, str3)) {
                    i++;
                    i2 = 0;
                }
            }
            ((AbstractC877946x) interfaceC877646s2).AxD().A02 = i2;
            interfaceC877646s2.BTk(i3);
            interfaceC877646s2.BTp(i);
            i3++;
            i2++;
            interfaceC877646s = interfaceC877646s2;
        }
        return immutableList;
    }

    public static final ImmutableList A02(List list, Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String[] strArrB1f = ((C35681gO) it.next()).A00.A00.B1f();
            C24750yX.A0C(strArrB1f);
            AbstractC11850Vz.A06(hashSet, strArrB1f);
        }
        return A03(list, AbstractC061104s.A02(set, hashSet));
    }

    public static final ImmutableList A03(List list, Set set) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC89644Gd interfaceC89644Gd = ((C35681gO) it.next()).A00.A00;
            C09U c09uA00 = C09T.A00(interfaceC89644Gd.B1f());
            while (c09uA00.hasNext()) {
                String str = (String) c09uA00.next();
                if (set.contains(str)) {
                    C02M.A05(AbstractC10760Rg.A0Z("finderKey=", str), -648523247);
                    try {
                        ImmutableList immutableListAsn = interfaceC89644Gd.Asn(str);
                        if (immutableListAsn == null) {
                            throw AnonymousClass001.A0O();
                        }
                        arrayList.addAll(immutableListAsn);
                        C02M.A00(-1689286177);
                    } catch (Throwable th) {
                        C02M.A00(557078173);
                        throw th;
                    }
                }
            }
        }
        return AbstractC07670Bu.A00(arrayList);
    }
}
