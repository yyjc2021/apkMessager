package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.rsys.state.gen.State;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.1pr */
/* loaded from: classes2.dex */
public final class C40561pr {
    public AbstractC186988qx A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final Runnable A03;
    public final Set A04;
    public final Set A05;
    public final ConcurrentHashMap A06;

    public C40561pr(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A04 = new CopyOnWriteArraySet();
        this.A02 = C273518x.A00(16424);
        this.A06 = new ConcurrentHashMap();
        this.A05 = new LinkedHashSet();
        this.A03 = new Runnable() { // from class: X.1ps
            public static final String __redex_internal_original_name = "RsysAppModelStateImpl$dispatchNextSharedStateUpdateRunnable$1";

            public RunnableC40571ps() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                C40561pr c40561pr = this.A00;
                C02M.A05("RsysAppModelStateImpl.dispatchSharedStateUpdates", 2099640430);
                try {
                    Set set = c40561pr.A05;
                    if (set.isEmpty()) {
                        i = 553107721;
                    } else {
                        HashSet hashSet = new HashSet(set);
                        set.clear();
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            C4BO c4bo = (C4BO) it.next();
                            C02M.A05(AbstractC10760Rg.A0Z(c4bo.BKa(), ".onModelUpdate"), -1910817542);
                            try {
                                c4bo.CFc(c40561pr.A01());
                                C02M.A00(-1984340664);
                            } finally {
                            }
                        }
                        i = -1013535837;
                    }
                    C02M.A00(i);
                } catch (Throwable th) {
                    C02M.A00(-389461442);
                    throw th;
                }
            }
        };
        this.A00 = A00(this);
    }

    public static final C40581pu A00(C40561pr c40561pr) {
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) c40561pr.A01;
        return new C40581pu(C03S.A01(new C03R(State.class, new State(fbUserSessionImpl.A04 ? "" : fbUserSessionImpl.A00, null, 0, false))));
    }

    public AbstractC186988qx A01() {
        if (this.A00 == A00(this)) {
            C78343kV.A03.A05("RsysAppModelStateImpl", "currentAppModel == inactiveAppModel", C18N.A1Z());
        }
        return this.A00;
    }

    public void A02(C4BO c4bo) {
        C24750yX.A0G(c4bo, 0);
        this.A04.remove(c4bo);
        this.A05.remove(c4bo);
        Iterator it = this.A06.entrySet().iterator();
        while (it.hasNext()) {
            ((List) ((Map.Entry) it.next()).getValue()).remove(c4bo);
        }
    }

    public void A03(C4BO c4bo, Set set) {
        C24750yX.A0G(c4bo, 0);
        C24750yX.A0G(set, 1);
        this.A04.add(c4bo);
        for (Object obj : set) {
            ConcurrentHashMap concurrentHashMap = this.A06;
            List list = (List) concurrentHashMap.get(obj);
            if (list == null) {
                List listSingletonList = Collections.singletonList(c4bo);
                C24750yX.A0C(listSingletonList);
                concurrentHashMap.put(obj, new CopyOnWriteArrayList(listSingletonList));
            } else {
                list.add(c4bo);
            }
        }
    }

    public void A04(EnumC175668Hv enumC175668Hv) {
        List list = (List) this.A06.get(enumC175668Hv);
        if (list == null || list.isEmpty()) {
            return;
        }
        Set set = this.A05;
        boolean zIsEmpty = set.isEmpty();
        set.addAll(list);
        if (zIsEmpty) {
            ((C1CI) this.A02.A00.get()).A04(this.A03);
        }
    }

    public final void A05(final AbstractC186988qx abstractC186988qx) {
        C02M.A05("RsysAppModelStateImpl.onNewModel", 1483723193);
        try {
            ((C1CI) this.A02.A00.get()).A06(new Runnable() { // from class: X.8oG
                public static final String __redex_internal_original_name = "RsysAppModelStateImpl$onNewModel$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C40561pr c40561pr = this.A00;
                    AbstractC186988qx abstractC186988qx2 = abstractC186988qx;
                    c40561pr.A00 = abstractC186988qx2;
                    for (C4BO c4bo : c40561pr.A04) {
                        C02M.A05(AbstractC10760Rg.A0Z(c4bo.BKa(), ".onModelUpdate"), -1091845553);
                        try {
                            c4bo.CFc(abstractC186988qx2);
                            C02M.A00(-100484005);
                        } catch (Throwable th) {
                            C02M.A00(-1845836179);
                            throw th;
                        }
                    }
                }
            });
            C02M.A00(1042822636);
        } catch (Throwable th) {
            C02M.A00(-1575608248);
            throw th;
        }
    }
}
