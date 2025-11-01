package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1g8 */
/* loaded from: classes2.dex */
public final class C35521g8 {
    public long A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C35541gA A07;
    public final C37691jz A08;
    public final C37671jw A09;
    public final C62082rd A0A;
    public final AbstractC90674Kz A0B;
    public final InterfaceC878747m A0C;
    public final InterfaceC875945w A0D;
    public final List A0E;

    public C35521g8(Context context, FbUserSession fbUserSession, C62082rd c62082rd, AbstractC90674Kz abstractC90674Kz, InterfaceC875945w interfaceC875945w, List list) {
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(abstractC90674Kz, 3);
        C24750yX.A0G(list, 5);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A0B = abstractC90674Kz;
        this.A0A = c62082rd;
        this.A0E = list;
        this.A0D = interfaceC875945w;
        C273418w c273418wA00 = C273318u.A00(67138);
        this.A06 = c273418wA00;
        this.A04 = C273318u.A00(67413);
        this.A05 = C273518x.A00(68262);
        this.A03 = C273518x.A00(131160);
        c273418wA00.A00.get();
        C35541gA c35541gA = new C35541gA(context, fbUserSession, abstractC90674Kz, interfaceC875945w, list);
        this.A07 = c35541gA;
        this.A04.A00.get();
        this.A09 = new C37671jw(c35541gA);
        C37691jz c37691jz = new C37691jz();
        c37691jz.addSource(c35541gA, new ECN(new C61792r9(c37691jz, 22), 4));
        this.A08 = c37691jz;
        C62902sy c62902sy = new C62902sy(this, 0);
        this.A0C = c62902sy;
        AbstractC35081fI.A00(c62082rd, c62902sy);
    }

    public final C35581gE A00() {
        C35581gE c35581gE = (C35581gE) this.A07.getValue();
        return c35581gE == null ? C35581gE.A05 : c35581gE;
    }

    public final EnumC28201Db A01() {
        C35651gL c35651gL = this.A07.A01;
        if (c35651gL == null) {
            C24750yX.A0O("itemSupplierPluginLifecycle");
            throw C0RU.createAndThrow();
        }
        EnumC28201Db enumC28201DbA01 = c35651gL.A00.A01();
        C24750yX.A0C(enumC28201DbA01);
        return enumC28201DbA01;
    }

    public final void A02() {
        C35541gA c35541gA = this.A07;
        C02M.A05("InboxLoaderCoordinator.pause", -63590491);
        try {
            C4EB c4eb = c35541gA.A00;
            if (c4eb != null) {
                c4eb.DGl();
            }
            c35541gA.A00 = null;
            C35651gL c35651gL = c35541gA.A01;
            if (c35651gL == null) {
                C24750yX.A0O("itemSupplierPluginLifecycle");
                throw C0RU.createAndThrow();
            }
            c35651gL.A02();
            C02M.A00(395624367);
        } catch (Throwable th) {
            C02M.A00(-1396062441);
            throw th;
        }
    }

    public final void A03() {
        C35541gA c35541gA = this.A07;
        C02M.A05("InboxLoaderCoordinator.resume", -342931674);
        try {
            if (c35541gA.A00 == null) {
                C28301Dr c28301DrA00 = AbstractC35411fv.A00(c35541gA.A06, new C61792r9(c35541gA, 21));
                c35541gA.A00 = c28301DrA00;
                c28301DrA00.Cm1();
            }
            C35651gL c35651gL = c35541gA.A01;
            if (c35651gL == null) {
                C24750yX.A0O("itemSupplierPluginLifecycle");
                throw C0RU.createAndThrow();
            }
            c35651gL.A03();
            C02M.A00(-648752209);
        } catch (Throwable th) {
            C02M.A00(1500482457);
            throw th;
        }
    }

    public final void A04() {
        this.A09.setValue(false);
        C35541gA c35541gA = this.A07;
        C02M.A05("InboxLoaderCoordinator.startLoadMoreThreads", -1381618546);
        try {
            C35651gL c35651gL = c35541gA.A01;
            if (c35651gL == null) {
                C24750yX.A0O("itemSupplierPluginLifecycle");
                throw C0RU.createAndThrow();
            }
            Iterator it = c35651gL.A01.iterator();
            while (it.hasNext()) {
                ((C35681gO) it.next()).A00.A00.Bdm("THREAD_LIST");
            }
            Iterator it2 = c35651gL.A01.iterator();
            while (it2.hasNext()) {
                ((C35681gO) it2.next()).A00.A00.Bdm("MSYS_THREAD_LIST");
            }
            Iterator it3 = c35651gL.A01.iterator();
            while (it3.hasNext()) {
                ((C35681gO) it3.next()).A00.A00.Bdm("FILTERED_THREAD_LIST");
            }
            C02M.A00(-167564777);
        } catch (Throwable th) {
            C02M.A00(121411505);
            throw th;
        }
    }

    public final void A05(EnumC28011By enumC28011By) {
        C24750yX.A0G(enumC28011By, 0);
        C35541gA c35541gA = this.A07;
        C02M.A05("InboxLoaderCoordinator.setFolderName", 1007432158);
        try {
            C35651gL c35651gL = c35541gA.A01;
            if (c35651gL == null) {
                C24750yX.A0O("itemSupplierPluginLifecycle");
                throw C0RU.createAndThrow();
            }
            C35641gK c35641gKA00 = C35651gL.A00(c35651gL);
            Long l = c35641gKA00.A04;
            String str = c35641gKA00.A05;
            HeterogeneousMap heterogeneousMap = c35641gKA00.A03;
            ThreadKey threadKey = c35641gKA00.A02;
            EnumC28201Db enumC28201Db = c35641gKA00.A01;
            HashSet hashSetA0y = C18N.A0y(c35641gKA00.A06);
            c35651gL.A05(new C35641gK(enumC28011By, enumC28201Db, threadKey, heterogeneousMap, l, str, C18P.A0s("folderName", hashSetA0y, hashSetA0y), true));
            C02M.A00(-1217121820);
        } catch (Throwable th) {
            C02M.A00(-2002851634);
            throw th;
        }
    }

    public final void A06(EnumC28201Db enumC28201Db) {
        C35541gA c35541gA = this.A07;
        C02M.A05("InboxLoaderCoordinator.setFilter", -62592572);
        try {
            C35651gL c35651gL = c35541gA.A01;
            if (c35651gL == null) {
                C24750yX.A0O("itemSupplierPluginLifecycle");
                throw C0RU.createAndThrow();
            }
            EnumC28201Db enumC28201DbA01 = c35651gL.A00.A01();
            C24750yX.A0C(enumC28201DbA01);
            if (enumC28201DbA01 != enumC28201Db) {
                C35641gK c35641gKA00 = C35651gL.A00(c35651gL);
                Long l = c35641gKA00.A04;
                EnumC28011By enumC28011By = c35641gKA00.A00;
                String str = c35641gKA00.A05;
                HeterogeneousMap heterogeneousMap = c35641gKA00.A03;
                ThreadKey threadKey = c35641gKA00.A02;
                HashSet hashSetA0y = C18N.A0y(c35641gKA00.A06);
                c35651gL.A05(new C35641gK(enumC28011By, enumC28201Db, threadKey, heterogeneousMap, l, str, C18P.A0s("threadTypeFilter", hashSetA0y, hashSetA0y), true));
            }
            C02M.A00(322578694);
        } catch (Throwable th) {
            C02M.A00(860341199);
            throw th;
        }
    }
}
