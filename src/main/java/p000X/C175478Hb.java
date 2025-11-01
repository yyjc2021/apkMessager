package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* renamed from: X.8Hb */
/* loaded from: classes5.dex */
public final class C175478Hb {
    public int A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public Future A03;
    public final C06A A04;
    public final FbUserSession A05;
    public final InterfaceC22094Afc A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C4BO A0J;
    public final C4I1 A0K;
    public final C4H8 A0L;
    public final Set A0M;

    public C175478Hb(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A05 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0F = C273318u.A01(contextA00, 66832);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0A = C273318u.A01(contextA002, 66397);
        this.A0B = AbstractC29061Hl.A02(fbUserSession, 66018);
        this.A0E = AbstractC29061Hl.A02(fbUserSession, 66438);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 65714);
        this.A0G = AbstractC29061Hl.A02(fbUserSession, 66419);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A08 = C273518x.A00(16422);
        this.A0H = C273518x.A00(16421);
        this.A0I = AbstractC29061Hl.A02(fbUserSession, 67691);
        this.A0C = C273318u.A00(66892);
        this.A0D = C273318u.A00(66454);
        this.A0L = new C187788sY(this, 0);
        this.A0J = new C188478uY(this, 0);
        this.A0K = new C191368zZ(this, 0);
        this.A06 = new C191378za(this, 0);
        this.A0M = new CopyOnWriteArraySet();
        this.A04 = new C06A(0);
    }

    public static final void A00(final C175478Hb c175478Hb, final ImmutableList immutableList) {
        if (!((C123995sc) c175478Hb.A0D.A00.get()).A01(false) && (immutableList == null || !immutableList.isEmpty())) {
            c175478Hb.A01 = ImmutableList.m410of();
            C273418w.A0E(c175478Hb.A0H).execute(new RunnableC175618Hq(c175478Hb));
            return;
        }
        Future future = c175478Hb.A03;
        if (future == null || future.isDone()) {
            c175478Hb.A03 = ((ExecutorService) c175478Hb.A08.A00.get()).submit(new Runnable() { // from class: X.8Hg
                public static final String __redex_internal_original_name = "EffectAvailabilitySharedStateImpl$refreshAvailableInteractiveEffectIdsForCall$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C175478Hb c175478Hb2 = this.A00;
                    ImmutableList immutableListAdI = ((C4FH) c175478Hb2.A09.A00.get()).AdI();
                    boolean zA02 = false;
                    C0SN c0sn = new C0SN(0);
                    C4GG it = immutableListAdI.iterator();
                    C24750yX.A0C(it);
                    while (it.hasNext()) {
                        C8MC c8mc = (C8MC) it.next();
                        if (!C8MF.A03(c8mc)) {
                            C8MA c8ma = c8mc.A03;
                            if (c8ma.A00() != C1q6.CONNECTING) {
                                C06A c06a = c175478Hb2.A04;
                                synchronized (c06a) {
                                    c06a.remove(c8ma.A03);
                                }
                            }
                        }
                        Collection collection = (Collection) c175478Hb2.A04.get(c8mc.A03.A03);
                        if (collection == null) {
                            c175478Hb2.A0A.A00.get();
                            zA02 |= C8MF.A02(EnumC177128Rd.INTERACTIVE_MULTIPLAYER, c8mc);
                        } else {
                            c0sn.addAll(collection);
                        }
                    }
                    ImmutableList.Builder builder = ImmutableList.builder();
                    ImmutableSet immutableSetA01 = ((C175558Hj) c175478Hb2.A0E.A00.get()).A01();
                    if (zA02) {
                        builder.addAll(immutableSetA01);
                    } else {
                        C4GG it2 = immutableSetA01.iterator();
                        C24750yX.A0C(it2);
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            if (c0sn.contains(next)) {
                                builder.add(next);
                            }
                        }
                    }
                    ImmutableList immutableListBuild = builder.build();
                    if (C24750yX.areEqual(immutableListBuild, immutableList)) {
                        return;
                    }
                    c175478Hb2.A01 = immutableListBuild;
                    ((Executor) c175478Hb2.A0H.A00.get()).execute(new RunnableC175618Hq(c175478Hb2));
                }
            });
        }
    }

    public void A01() {
        C175488Hc c175488Hc = (C175488Hc) C273418w.A0D(this.A0I);
        InterfaceC22094Afc interfaceC22094Afc = this.A06;
        C24750yX.A0G(interfaceC22094Afc, 0);
        c175488Hc.A0X.remove(interfaceC22094Afc);
        AbstractC165627oS.A0v(this.A0G).A0h(this.A0K);
        AbstractC165617oR.A0M(this.A07).A02(this.A0J);
        ((InterfaceC89804Gu) C273418w.A0D(this.A09)).Coy(this.A0L);
    }
}
