package p000X;

import com.facebook.messaging.rtc.incall.plugins.notification.feature.coplay.CoplayImplementation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.ATn, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21615ATn implements Runnable {
    public static final String __redex_internal_original_name = "CoplayPlayerSharedStateImpl$CoplayStateSyncTopicListener$onStateReceived$1";
    public final /* synthetic */ C21312AGs A00;
    public final /* synthetic */ C8QB A01;
    public final /* synthetic */ C8QA A02;

    public RunnableC21615ATn(C21312AGs c21312AGs, C8QB c8qb, C8QA c8qa) {
        this.A02 = c8qa;
        this.A00 = c21312AGs;
        this.A01 = c8qb;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        if (r1 != r0) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        EnumC198539Zk enumC198539Zk;
        EnumC198539Zk enumC198539Zk2;
        String str;
        List list;
        Collection<?> collection;
        List list2;
        Collection<?> collection2;
        String strA00;
        String strA002;
        C21314AGu c21314AGu;
        C21314AGu c21314AGu2;
        EnumC198539Zk enumC198539Zk3;
        C194669Gg c194669GgA0w;
        BOE boeA0w;
        C78353kW c78353kW = C78343kV.A03;
        C8QA c8qa = this.A02;
        C21312AGs c21312AGs = c8qa.A02;
        C21312AGs c21312AGs2 = this.A00;
        c78353kW.A05("CoplayPlayerSharedState", "onStateReceived. currentState: %s,\n newState: %s", c21312AGs, c21312AGs2);
        C21312AGs c21312AGs3 = c8qa.A02;
        if (c21312AGs3 == null || !c21312AGs3.equals(c21312AGs2)) {
            C21312AGs c21312AGs4 = c8qa.A02;
            C24750yX.A0G(AbstractC93754aD.A0l(66270), 4);
            c8qa.A02 = c21312AGs2;
            C21314AGu c21314AGu3 = c21312AGs2.matchState;
            if (c21314AGu3 != null) {
                enumC198539Zk = c21314AGu3.matchStatus;
                if (enumC198539Zk != EnumC198539Zk.ABANDONED) {
                    enumC198539Zk2 = EnumC198539Zk.CONCLUDED;
                }
                str = "coplay_end_game";
                c78353kW.A05("CoplayPlayerSharedState", "action: %s", str);
                if (!str.equals("coplay_end_game")) {
                    C194739Gn c194739Gn = c8qa.A01;
                    String strA0l = (c194739Gn == null || (c194669GgA0w = c194739Gn.A0w()) == null || (boeA0w = c194669GgA0w.A0w()) == null) ? null : boeA0w.A0l();
                    C8QB c8qb = this.A01;
                    C21314AGu c21314AGu4 = c21312AGs2.matchState;
                    boolean z = c21314AGu4 == null || (enumC198539Zk3 = c21314AGu4.matchStatus) == EnumC198539Zk.ABANDONED || enumC198539Zk3 == EnumC198539Zk.CONCLUDED;
                    C8QA c8qa2 = c8qb.A00;
                    c8qa2.A01 = null;
                    c8qa2.A00 = null;
                    if (z) {
                        c8qa2.A02();
                        Iterator it = c8qa2.A0E.iterator();
                        while (it.hasNext()) {
                            ((AbstractC201719hh) it.next()).A03(strA0l);
                        }
                        c8qa2.A08(false);
                        return;
                    }
                    return;
                }
                if (str.equals("coplay_update_participant")) {
                    C8QB c8qb2 = this.A01;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C21314AGu c21314AGu5 = c21312AGs2.matchState;
                    if (c21314AGu5 == null || (list = c21314AGu5.participants) == null) {
                        list = C17700kr.A00;
                    }
                    arrayListA0t.addAll(list);
                    if (c21312AGs4 == null || (c21314AGu2 = c21312AGs4.matchState) == null || (collection = c21314AGu2.participants) == null) {
                        collection = C17700kr.A00;
                    }
                    arrayListA0t.removeAll(collection);
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    if (c21312AGs4 == null || (c21314AGu = c21312AGs4.matchState) == null || (list2 = c21314AGu.participants) == null) {
                        list2 = C17700kr.A00;
                    }
                    arrayListA0t2.addAll(list2);
                    C21314AGu c21314AGu6 = c21312AGs2.matchState;
                    if (c21314AGu6 == null || (collection2 = c21314AGu6.participants) == null) {
                        collection2 = C17700kr.A00;
                    }
                    arrayListA0t2.removeAll(collection2);
                    for (AbstractC201719hh abstractC201719hh : c8qb2.A00.A0E) {
                        if (abstractC201719hh instanceof C9RI) {
                            C9RI c9ri = (C9RI) abstractC201719hh;
                            switch (c9ri.f692$t) {
                                case 1:
                                    C176248Ks c176248Ks = (C176248Ks) c9ri.A00;
                                    if (AbstractC165627oS.A0g(c176248Ks.A0B).A03 != C0RG.A0C && (!arrayListA0t.isEmpty() || !arrayListA0t2.isEmpty())) {
                                        C176248Ks.A03(c176248Ks);
                                        break;
                                    } else {
                                        break;
                                    }
                                case 3:
                                    CoplayImplementation coplayImplementation = (CoplayImplementation) c9ri.A00;
                                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                    CoplayImplementation.A01(coplayImplementation, arrayListA0t, arrayListA0t3);
                                    if (arrayListA0t3.size() >= 1 && (strA002 = CoplayImplementation.A00(coplayImplementation, arrayListA0t3)) != null) {
                                        AbstractC93754aD.A0I(coplayImplementation.A07).post(new RunnableC21618ATq(coplayImplementation, strA002, arrayListA0t3));
                                    }
                                    if (arrayListA0t2.isEmpty()) {
                                        break;
                                    } else {
                                        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                        CoplayImplementation.A01(coplayImplementation, arrayListA0t2, arrayListA0t4);
                                        if (!arrayListA0t4.isEmpty() && (strA00 = CoplayImplementation.A00(coplayImplementation, arrayListA0t4)) != null) {
                                            AbstractC93754aD.A0I(coplayImplementation.A07).post(new RunnableC21619ATr(coplayImplementation, strA00, arrayListA0t4));
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                    break;
                            }
                        }
                    }
                    return;
                }
            } else {
                if (c21312AGs4 != null) {
                    C21314AGu c21314AGu7 = c21312AGs4.matchState;
                    if (c21314AGu7 != null) {
                        enumC198539Zk = c21314AGu7.matchStatus;
                        if (enumC198539Zk != EnumC198539Zk.PENDING) {
                            enumC198539Zk2 = EnumC198539Zk.RUNNING;
                        }
                        str = "coplay_end_game";
                        c78353kW.A05("CoplayPlayerSharedState", "action: %s", str);
                        if (!str.equals("coplay_end_game")) {
                        }
                    }
                    if (c21312AGs4 != null && c21312AGs4.matchState != null) {
                        if (c21314AGu3 != null) {
                            HashSet hashSetA0y = C18N.A0y(c21314AGu3.participants);
                            C21314AGu c21314AGu8 = c21312AGs4.matchState;
                            if (!hashSetA0y.equals(C18N.A0y(c21314AGu8 != null ? c21314AGu8.participants : null))) {
                                str = "coplay_update_participant";
                            }
                        }
                        str = "none";
                    }
                    c78353kW.A05("CoplayPlayerSharedState", "action: %s", str);
                    if (!str.equals("coplay_end_game")) {
                    }
                }
                if (c21314AGu3 == null) {
                    str = "none";
                }
                c78353kW.A05("CoplayPlayerSharedState", "action: %s", str);
                if (!str.equals("coplay_end_game")) {
                }
            }
        }
        C8QA.A00(c8qa, false);
    }
}
