package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nja, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49196Nja implements C4AW {
    public Queue A00;
    public boolean A01;
    public volatile boolean A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ C46887MUt A04;
    public final /* synthetic */ C48339Mza A05;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C49196Nja(FbUserSession fbUserSession, C46887MUt c46887MUt, C48339Mza c48339Mza) {
        this();
        this.A05 = c48339Mza;
        this.A04 = c46887MUt;
        this.A03 = fbUserSession;
    }

    @Override // p000X.C47S
    public boolean BWW() {
        return this.A02;
    }

    @Override // p000X.C4AW
    public void dispose() {
        this.A02 = true;
        Queue queue = this.A00;
        if (queue != null) {
            queue.clear();
        }
    }

    @Override // p000X.C4LW
    public final void onFailure(Throwable th) {
        if (this.A02) {
            return;
        }
        if (this.A01) {
            if (th instanceof CancellationException) {
                return;
            }
            this.A04.A05.remove(this);
            this.A05.A00();
            return;
        }
        C45195LWq c45195LWq = new C45195LWq(this, th);
        Queue linkedBlockingQueue = this.A00;
        if (linkedBlockingQueue == null) {
            linkedBlockingQueue = new LinkedBlockingQueue();
            this.A00 = linkedBlockingQueue;
        }
        linkedBlockingQueue.add(c45195LWq);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0273 A[LOOP:4: B:92:0x026d->B:94:0x0273, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02b5  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSuccess(Object obj) {
        HT4 ht4;
        HT4 ht4A0F;
        Boolean boolValueOf;
        ImmutableList immutableListCopyOf;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        String strA0n;
        C62112rg c62112rgA0A;
        String strA0t;
        C4GG c4ggA0e;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        if (this.A02) {
            return;
        }
        if (!this.A01) {
            C45196LWr c45196LWr = new C45196LWr(this, obj);
            Queue linkedBlockingQueue = this.A00;
            if (linkedBlockingQueue == null) {
                linkedBlockingQueue = new LinkedBlockingQueue();
                this.A00 = linkedBlockingQueue;
            }
            linkedBlockingQueue.add(c45196LWr);
            return;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0F = AbstractC165607oQ.A0F(ht4, C45576LgE.class, -1878712093)) != null) {
            HT4 ht4A0J5 = C18N.A0J(ht4A0F, C45573LgA.class, 1939588171, 1033377599);
            if (ht4A0J5 != null) {
                ImmutableList immutableListA0a = ht4A0J5.A0a(86942791, C45572Lg9.class);
                C24750yX.A0C(immutableListA0a);
                boolValueOf = Boolean.valueOf(immutableListA0a.isEmpty());
            } else {
                boolValueOf = null;
            }
            HT4 ht4A0J6 = C18N.A0J(ht4A0F, C45571Lg8.class, 92645877, -706755304);
            if (ht4A0J5 != null && !C18O.A1Y(boolValueOf, true) && ht4A0J6 != null) {
                C46887MUt c46887MUt = this.A04;
                N1O n1o = (N1O) C273418w.A0D(c46887MUt.A02);
                ImmutableList immutableListA0a2 = ht4A0J5.A0a(86942791, C45572Lg9.class);
                C24750yX.A0C(immutableListA0a2);
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                HashMap mapA0w = AnonymousClass001.A0w();
                ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                int size = immutableListA0a2.size();
                for (int i = 0; i < size; i++) {
                    HT4 ht4A0K = AbstractC165647oU.A0K(AbstractC165607oQ.A0G(immutableListA0a2, i), C45567Lg3.class, -963769956, -390990636);
                    HT4 ht4A0K2 = AbstractC165647oU.A0K(ht4A0K, C45568Lg4.class, 187022711, 1291669363);
                    String strA0v = ht4A0K2.A0v(GraphQLStringDefUtil.A00(), "GraphQLAvatarCategoryGrouping", 506371331);
                    String strA0m = ht4A0K2.A0m();
                    if (strA0m != null && strA0m.length() != 0 && strA0v != null) {
                        List list = (List) mapA0w.get(strA0v);
                        if (list != null) {
                            list.add(ht4A0K);
                        } else {
                            MQM mqm = new MQM();
                            mqm.A00 = strA0v;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builderA0x.add((Object) mqm);
                            mapA0w.put(strA0v, ECG.A15(ht4A0K));
                        }
                    }
                }
                ImmutableList immutableListBuild = builderA0x.build();
                int size2 = immutableListBuild.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    MQM mqm2 = (MQM) immutableListBuild.get(i2);
                    Object obj2 = mapA0w.get(mqm2.A00);
                    C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.fbavatar.protocol.CategoryContainerFields>");
                    List list2 = (List) obj2;
                    C24750yX.A0G(list2, 0);
                    mqm2.A01 = list2;
                    int size3 = list2.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        builderA0x2.add(list2.get(i3));
                    }
                }
                n1o.A00 = builderA0x2.build();
                HT4 ht42 = (HT4) ht4A0J6.A0N(C45570Lg7.class, 1229267050);
                HT4 ht4A0K3 = (ht42 == null || (ht4A0J4 = C18N.A0J(ht42, Lg6.class, -664008627, 1832858163)) == null) ? null : AbstractC165647oU.A0K(ht4A0J4, C45581LgL.class, -373560263, -719086250);
                N2U n2u = (N2U) C273418w.A0D(c46887MUt.A01);
                FbUserSession fbUserSession = this.A03;
                HT4 ht4A0J7 = C18N.A0J(ht4A0F, C45575LgD.class, 1641975063, 652395466);
                C24750yX.A0G(fbUserSession, 0);
                C0M4 c0m4 = n2u.A05.A00;
                boolean zA02 = ((C6XW) c0m4.get()).A02();
                if (ht4A0K3 == null || ht4A0K3.A0L(564950663, C45579LgI.class, 510229267) == null) {
                    n2u.A01(true);
                    if (((N1O) C273418w.A0D(n2u.A06)).A00.size() != 0 && ht4A0J7 != null) {
                        ImmutableList immutableListA0c = ht4A0J7.A0c(-1354792126, C45574LgB.class, -1878128599);
                        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                        C4GG c4ggA0e2 = C18N.A0e(immutableListA0c);
                        while (c4ggA0e2.hasNext()) {
                            arrayListA0y.add(AbstractC165607oQ.A0H(AbstractC93734aB.A0V(c4ggA0e2), C45569Lg5.class, -1766107077, -1915602136));
                        }
                        immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0y);
                        strA0n = (ht4A0J7.A0L(804201975, LgC.class, -1120116990) == null || (ht4A0J = C18N.A0J(ht4A0J7, LgC.class, 804201975, -1120116990)) == null) ? null : ht4A0J.A0n();
                        boolean z = n2u.A03;
                        if (zA02 ? !z : z) {
                            C42028Ju8 c42028Ju8 = (C42028Ju8) n2u.A04.get();
                            boolean zA022 = ((C6XW) c0m4.get()).A02();
                            boolean z2 = n2u.A03;
                            c62112rgA0A = C18O.A0A(C42028Ju8.A01(c42028Ju8), C18M.A00(979));
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A5N("client_has_avatar", Boolean.valueOf(zA022));
                                c62112rgA0A.A5N("backend_has_avatar", Boolean.valueOf(z2));
                                c62112rgA0A.Beo();
                            }
                        }
                        strA0t = ht4A0J7 != null ? ht4A0J7.A0t(1746464963) : null;
                        if (strA0n != null) {
                            n2u.A01 = strA0n;
                        }
                        if (strA0t != null) {
                            n2u.A02 = strA0t;
                        }
                        c4ggA0e = C18N.A0e(immutableListCopyOf);
                        while (c4ggA0e.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                            n2u.A07.put(ht4A0V.A0t(1537780732), ht4A0V.A0t(848569465));
                        }
                    }
                } else {
                    n2u.A01(false);
                    HT4 ht4A0J8 = C18N.A0J(ht4A0K3, C45579LgI.class, 564950663, 510229267);
                    ImmutableList immutableListA0x = ht4A0J8 != null ? AbstractC165607oQ.A0x(ht4A0J8, LgH.class, -438092613, -1189228945) : null;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    if (immutableListA0x != null) {
                        C4GG c4ggA0e3 = C18N.A0e(immutableListA0x);
                        while (c4ggA0e3.hasNext()) {
                            arrayListA0t.add(AbstractC165607oQ.A0H(AbstractC93734aB.A0V(c4ggA0e3), C45569Lg5.class, -1766107077, -1915602136));
                        }
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
                    strA0n = (ht4A0K3.A0L(-935700189, C45580LgJ.class, 1893214552) == null || (ht4A0J3 = C18N.A0J(ht4A0K3, C45580LgJ.class, -935700189, 1893214552)) == null) ? null : ht4A0J3.A0n();
                    boolean z3 = n2u.A03;
                    if (zA02) {
                        C42028Ju8 c42028Ju82 = (C42028Ju8) n2u.A04.get();
                        boolean zA0222 = ((C6XW) c0m4.get()).A02();
                        boolean z22 = n2u.A03;
                        c62112rgA0A = C18O.A0A(C42028Ju8.A01(c42028Ju82), C18M.A00(979));
                        if (c62112rgA0A.isSampled()) {
                        }
                        if (ht4A0J7 != null) {
                        }
                        if (strA0n != null) {
                        }
                        if (strA0t != null) {
                        }
                        c4ggA0e = C18N.A0e(immutableListCopyOf);
                        while (c4ggA0e.hasNext()) {
                        }
                    } else {
                        C42028Ju8 c42028Ju822 = (C42028Ju8) n2u.A04.get();
                        boolean zA02222 = ((C6XW) c0m4.get()).A02();
                        boolean z222 = n2u.A03;
                        c62112rgA0A = C18O.A0A(C42028Ju8.A01(c42028Ju822), C18M.A00(979));
                        if (c62112rgA0A.isSampled()) {
                        }
                        if (ht4A0J7 != null) {
                        }
                        if (strA0n != null) {
                        }
                        if (strA0t != null) {
                        }
                        c4ggA0e = C18N.A0e(immutableListCopyOf);
                        while (c4ggA0e.hasNext()) {
                        }
                    }
                }
                if (AbstractC165647oU.A0K(ht4A0F, C45566Lg2.class, 150241331, -1495544446).A0L(396809936, C45565Lg1.class, -265959058) != null) {
                    N2U n2u2 = (N2U) C273418w.A0D(c46887MUt.A01);
                    HT4 ht4A0J9 = C18N.A0J(AbstractC165647oU.A0K(ht4A0F, C45566Lg2.class, 150241331, -1495544446), C45565Lg1.class, 396809936, -265959058);
                    n2u2.A00(ht4A0J9 != null ? (C45564Lg0) ht4A0J9.A0L(1881603113, C45564Lg0.class, -310905744) : null);
                }
                if (ht4A0K3 != null && (ht4A0J2 = C18N.A0J(ht4A0K3, LgK.class, -1695157746, 245128252)) != null && ht4A0J2.A0t(-391658615) != null && ht4A0J2.A0t(-1893603892) != null) {
                    C273418w.A0G(c46887MUt.A03);
                    C273418w.A0G(c46887MUt.A03);
                }
                c46887MUt.A05.remove(this);
                C48339Mza c48339Mza = this.A05;
                C49311Nlq c49311Nlq = c48339Mza.A01;
                C273418w.A0C(((C46753MOh) C273418w.A0D(c49311Nlq.A02)).A00).markerPoint(27656200, "editor_config_fetch_ended");
                c49311Nlq.A0D = true;
                CountDownLatch countDownLatch = c48339Mza.A02;
                countDownLatch.countDown();
                C49311Nlq.A01(c48339Mza.A00, c49311Nlq, countDownLatch);
                return;
            }
        }
        this.A05.A00();
    }

    public C49196Nja() {
        this.A01 = false;
    }
}
