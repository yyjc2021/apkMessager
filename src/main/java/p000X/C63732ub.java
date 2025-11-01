package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: X.2ub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63732ub implements C4GU, InterfaceC75403cz {

    /* renamed from: $t */
    public final int f243$t;
    public final Object A00;

    public C63732ub(Object obj, int i) {
        this.f243$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) throws NumberFormatException {
        C37161j3 c37161j3;
        switch (this.f243$t) {
            case 0:
                C59062lc c59062lc = (C59062lc) this.A00;
                C28051Cd c28051Cd2 = C59062lc.A09;
                C18960nH.A0O("DefaultNetworkConfig", "%s: Shared preferences changed", c59062lc.A03.getPackageName());
                C59062lc.A00(c59062lc);
                return;
            case 1:
                C24750yX.A0G(c28051Cd, 1);
                if (c28051Cd.equals(AbstractC28031Ca.A0C)) {
                    C1CZ.A00((C1CZ) this.A00);
                    return;
                }
                return;
            case 2:
                C36161hH.A00((C36161hH) this.A00);
                return;
            case 3:
                C2TP c2tp = (C2TP) this.A00;
                Set set = C2TP.A03;
                c2tp.A00.getPackageName();
                C1BN.A0B();
                C2TP.A00(c2tp);
                return;
            case 4:
                C24750yX.A0G(c28051Cd, 1);
                C28051Cd c28051Cd3 = C1DM.A4D;
                ThreadKey threadKeyA00 = C5S3.A00(c28051Cd);
                if (threadKeyA00 == null || (c37161j3 = ((C37151j2) this.A00).A01) == null) {
                    return;
                }
                c37161j3.A00(C28E.A02, "com.facebook.orca.ACTION_MULTIPLE_THREADS_UPDATED_FOR_UI", "FbSharedPreferences", new SingletonImmutableSet(threadKeyA00));
                return;
            case 5:
                C35301fk c35301fk = (C35301fk) this.A00;
                Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
                C24750yX.A0C(setNewSetFromMap);
                synchronized (c35301fk) {
                    setNewSetFromMap.addAll(c35301fk.A05);
                }
                Iterator it = setNewSetFromMap.iterator();
                while (it.hasNext()) {
                    ((C4KZ) it.next()).CRb();
                }
                return;
            default:
                C1BN.A0B();
                C0NB c0nb = (C0NB) this.A00;
                C28051Cd c28051Cd4 = C51002Nl.A0B;
                c0nb.A04();
                c0nb.A05();
                return;
        }
    }
}
