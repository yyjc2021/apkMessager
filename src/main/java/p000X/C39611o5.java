package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.1o5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39611o5 implements InterfaceC873044k {
    public final C273418w A01 = C273518x.A00(163937);
    public final C273418w A00 = C273518x.A00(68127);
    public final C273418w A03 = C273518x.A00(67831);
    public final C273418w A02 = C273518x.A00(68618);
    public final C0K4 A04 = AnonymousClass016.A01(new C2r6(this, 36));

    public static final boolean A00(FbUserSession fbUserSession, C39611o5 c39611o5) {
        C0M4 c0m4 = c39611o5.A01.A00;
        if (!((C35701gQ) c0m4.get()).A02(fbUserSession)) {
            return false;
        }
        c0m4.get();
        if (!C18N.A1X(C1CO.A0A(fbUserSession), 36320257795768460L)) {
            if (!C18N.A1V(C1DO.A0A, C273418w.A08(c39611o5.A02), 36318990783232819L)) {
                return false;
            }
        }
        return ((C16390h0) ((C40141p4) C273418w.A0D(c39611o5.A00)).A01.getValue()).A4W;
    }

    public static final boolean A01(FbUserSession fbUserSession, C39611o5 c39611o5) {
        return ((Boolean) ((C40121p0) c39611o5.A03.A00.get()).A01.getValue()).booleanValue() && AbstractC57242hM.A00(fbUserSession) != 33;
    }

    @Override // p000X.InterfaceC873044k
    public long B39(List list) {
        if (list.isEmpty()) {
            throw AnonymousClass001.A0L("Should not have reached this point if threads are empty");
        }
        return ((ThreadSummary) AbstractC12100Xa.A0W(list)).A0N;
    }

    @Override // p000X.InterfaceC873044k
    public Set BIy(List list) {
        C02M.A05("CmmThreadListDeterminator.getThreadKeys", 82658450);
        try {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(C18N.A0M(it).A0i);
            }
            C02M.A00(1318948407);
            return linkedHashSet;
        } catch (Throwable th) {
            C02M.A00(-561134585);
            throw th;
        }
    }

    @Override // p000X.InterfaceC873044k
    public /* bridge */ /* synthetic */ ImmutableList BJN(Object obj) {
        C35581gE c35581gE = (C35581gE) obj;
        C24750yX.A0G(c35581gE, 0);
        C02M.A05("CmmThreadListDeterminator.getThreadsList", 1779973676);
        try {
            ImmutableList immutableListA00 = c35581gE.A00();
            C02M.A00(1665926036);
            return immutableListA00;
        } catch (Throwable th) {
            C02M.A00(180036117);
            throw th;
        }
    }

    @Override // p000X.InterfaceC873044k
    public boolean D7y(EnumC28201Db enumC28201Db) {
        C24750yX.A0G(enumC28201Db, 0);
        return !((Set) this.A04.getValue()).contains(enumC28201Db);
    }

    @Override // p000X.InterfaceC873044k
    public /* bridge */ /* synthetic */ boolean D8M(Object obj) {
        C35581gE c35581gE = (C35581gE) obj;
        C24750yX.A0G(c35581gE, 0);
        return (c35581gE.equals(C35581gE.A05) || c35581gE.A01.isEmpty()) ? false : true;
    }
}
