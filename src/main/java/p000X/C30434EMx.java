package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* renamed from: X.EMx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30434EMx {
    public final C273418w A00;
    public final HOs A01;
    public final EnumC28201Db A02;
    public final Context A03;
    public final FbUserSession A04;

    public C30434EMx(Context context, FbUserSession fbUserSession, HOs hOs, EnumC28201Db enumC28201Db) {
        AbstractC22360AkL.A1N(context, fbUserSession);
        this.A03 = context;
        this.A01 = hOs;
        this.A02 = enumC28201Db;
        this.A04 = fbUserSession;
        this.A00 = AbstractC29061Hl.A00(context, fbUserSession, 99360);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(C2JS c2js, C2JT c2jt) {
        boolean z;
        ThreadSummary threadSummary;
        Object c30433EMw;
        ArrayList arrayListA00 = c2jt.A00();
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator it = arrayListA00.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C50792Lr c50792Lr = (C50792Lr) next;
            List listA1H = AbstractC16250gj.A1H(c50792Lr.A0E, c50792Lr.A08);
            Object arrayList = linkedHashMapA10.get(listA1H);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMapA10.put(listA1H, arrayList);
            }
            ((List) arrayList).add(next);
        }
        ArrayList arrayListA002 = c2js.A00();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it2 = arrayListA002.iterator();
        while (it2.hasNext()) {
            C50802Ls c50802Ls = (C50802Ls) it2.next();
            int i = c50802Ls.A0C;
            if (i == 18 || i == 21 || i == 23) {
                z = true;
            } else {
                z = false;
                if (i == 27) {
                }
            }
            if (z || C65p.A01(i) || i == 20 || (this.A02 == EnumC28201Db.A0N && i == 26)) {
                String str = c50802Ls.A1V;
                List list = (List) linkedHashMapA10.get(AbstractC16250gj.A1H(str, Integer.valueOf(c50802Ls.A0B)));
                if (list == null) {
                    list = C17700kr.A00;
                }
                if (!z) {
                    if (C65p.A01(i)) {
                        ThreadSummary threadSummary2 = ((FUS) C273418w.A0D(this.A00)).A01.A09(c50802Ls, list, null).A00;
                        C24750yX.A0C(threadSummary2);
                        C2MQ c2mqA0n = ECF.A0n(threadSummary2);
                        c2mqA0n.A2W = false;
                        c2mqA0n.A1i = String.valueOf(c50802Ls.A1P);
                        Boolean bool = c50802Ls.A0P;
                        c2mqA0n.A2F = bool != null ? bool.booleanValue() : false;
                        c2mqA0n.A0N = 0L;
                        threadSummary = ECF.A0q(c2mqA0n);
                        GPd gPd = (GPd) AbstractC29061Hl.A06(this.A04, 99504);
                        String strA03 = C24750yX.A03(threadSummary.A0i);
                        Set set = gPd.A02;
                        if (set.contains(strA03)) {
                            GPd.A00(gPd, threadSummary, C0RG.A0N);
                            set.remove(strA03);
                        }
                        c30433EMw = new C30433EMw(threadSummary);
                        arrayListA0t.add(new C03R(c50802Ls, c30433EMw));
                    } else if (i == 20) {
                        String str2 = c50802Ls.A1W;
                        if (str2 != null) {
                            c30433EMw = new BVI(AbstractC93734aB.A09(str), str2);
                            arrayListA0t.add(new C03R(c50802Ls, c30433EMw));
                        }
                    } else if (this.A02 != EnumC28201Db.A0N || i != 26) {
                        throw C18O.A0V("Reached invalid thread type: ", i);
                    }
                }
                FUS fus = (FUS) this.A00.A00.get();
                ThreadSummary threadSummary3 = fus.A01.A09(c50802Ls, list, null).A00;
                C24750yX.A0C(threadSummary3);
                C2MQ c2mq = new C2MQ(threadSummary3);
                c2mq.A2W = true;
                c2mq.A1i = String.valueOf(c50802Ls.A1P);
                Number number = (Number) ((FTY) fus.A00.A00.get()).A00.get(Long.valueOf(threadSummary3.A0i.A0w()));
                c2mq.A04 = number != null ? number.longValue() : 0L;
                threadSummary = new ThreadSummary(c2mq);
                c30433EMw = new C30433EMw(threadSummary);
                arrayListA0t.add(new C03R(c50802Ls, c30433EMw));
            }
        }
        HOs hOs = this.A01;
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it3 = arrayListA0t.iterator();
        while (it3.hasNext()) {
            builder.add(((C03R) it3.next()).second);
        }
        hOs.CH9(C1C4.A01(builder));
    }
}
