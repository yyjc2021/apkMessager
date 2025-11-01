package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.coplay.CoplayImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* renamed from: X.8QA */
/* loaded from: classes5.dex */
public final class C8QA {
    public BOE A00;
    public C194739Gn A01;
    public C21312AGs A02;
    public Integer A03;
    public Integer A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final Context A09;
    public final FbUserSession A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final Set A0E;
    public final Set A0F;
    public final C0M4 A0G;
    public final C0M4 A0H;
    public final C0M4 A0I;
    public final C0M4 A0J;
    public final C0M4 A0K;
    public final C8QB A0L;

    public C8QA(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0A = fbUserSession;
        this.A0B = C273518x.A00(16424);
        this.A0D = C273518x.A00(16421);
        this.A0C = AbstractC29061Hl.A02(fbUserSession, 67894);
        this.A0E = new CopyOnWriteArraySet();
        this.A0L = new C8QB(this);
        this.A0F = new HashSet();
        this.A03 = C0RG.A0C;
        this.A04 = C0RG.A00;
        this.A09 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A0K = AbstractC29061Hl.A02(fbUserSession, 68166);
        this.A0H = AbstractC29061Hl.A02(fbUserSession, 65974);
        this.A0G = AbstractC29061Hl.A02(fbUserSession, 66071);
        this.A0J = AbstractC29061Hl.A02(fbUserSession, 148439);
        this.A0I = AbstractC29061Hl.A02(fbUserSession, 68169);
        this.A08 = false;
    }

    public static final void A00(C8QA c8qa, boolean z) {
        C21314AGu c21314AGu;
        List list;
        if (c8qa.A01 != null) {
            C21312AGs c21312AGs = c8qa.A02;
            if (c21312AGs != null && (c21314AGu = c21312AGs.matchState) != null && (list = c21314AGu.participants) != null && (!(list instanceof Collection) || !list.isEmpty())) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (C24750yX.areEqual(((C21311AGr) it.next()).userId.toString(), AbstractC93754aD.A0l(66270))) {
                        return;
                    }
                }
            }
            C273418w.A07(c8qa.A0B).A06(new AS5(c8qa, z));
        }
    }

    public void A01() {
        A02();
        C8IF c8if = (C8IF) this.A0K.get();
        ((C40561pr) c8if.A03.A00.get()).A02(c8if.A08);
        C8IH c8ih = (C8IH) c8if.A05.A00.get();
        InterfaceC21967AdQ interfaceC21967AdQ = c8if.A09;
        if (interfaceC21967AdQ != null) {
            c8ih.A04.remove(interfaceC21967AdQ);
        }
        C8II c8ii = (C8II) this.A0H.get();
        ((InterfaceC89804Gu) c8ii.A0G.A00.get()).Coy(c8ii.A05);
        C8IF c8if2 = (C8IF) c8ii.A0F.A00.get();
        InterfaceC21966AdP interfaceC21966AdP = c8ii.A04;
        C24750yX.A0G(interfaceC21966AdP, 0);
        c8if2.A0A.remove(interfaceC21966AdP);
        this.A06 = false;
        this.A0F.clear();
        A08(false);
    }

    public void A02() {
        this.A01 = null;
        this.A02 = null;
        this.A00 = null;
        this.A05 = false;
        this.A03 = C0RG.A0C;
        this.A08 = false;
    }

    public void A03() {
        C0M4 c0m4 = this.A0C.A00;
        c0m4.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544761613617L)) {
            this.A0J.get();
        } else {
            C0M4 c0m42 = this.A0K;
            C8IF c8if = (C8IF) c0m42.get();
            C8QB c8qb = this.A0L;
            C24750yX.A0G(c8qb, 0);
            c8if.A0A.add(c8qb);
            C8IF c8if2 = (C8IF) c0m42.get();
            ((C40561pr) c8if2.A03.A00.get()).A03(c8if2.A08, C18170lm.A00);
            C8IH c8ih = (C8IH) c8if2.A05.A00.get();
            InterfaceC21967AdQ interfaceC21967AdQ = c8if2.A09;
            if (interfaceC21967AdQ != null) {
                c8ih.A04.add(interfaceC21967AdQ);
            }
            C8II c8ii = (C8II) this.A0H.get();
            ((InterfaceC89804Gu) c8ii.A0G.A00.get()).A6Q(c8ii.A05);
            C8IF c8if3 = (C8IF) c8ii.A0F.A00.get();
            InterfaceC21966AdP interfaceC21966AdP = c8ii.A04;
            C24750yX.A0G(interfaceC21966AdP, 0);
            c8if3.A0A.add(interfaceC21966AdP);
        }
        if (((C8IE) c0m4.get()).A01()) {
            GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
            C84783ws c84783ws = new C84783ws(C8IL.class, null, "CoplayArmadilloDisclaimerOptOutStatusQuery", null, "fbandroid", null, -1815281078, 0, 2967970784L, 2967970784L, false, true);
            c84783ws.A00 = graphQlQueryParamSet;
            C1E6.A0E(new C8sM(this, 9), C1O9.A02(this.A0A).A06(C84793wt.A00(c84783ws)), (Executor) this.A0D.A00.get());
        }
    }

    public void A04(C194739Gn c194739Gn, boolean z) {
        C194739Gn c194739Gn2 = this.A01;
        String strA0m = c194739Gn2 != null ? c194739Gn2.A0m() : null;
        this.A01 = c194739Gn;
        ((CRV) this.A0I.get()).A00 = c194739Gn;
        C194739Gn c194739Gn3 = this.A01;
        if (C24750yX.areEqual(strA0m, c194739Gn3 != null ? c194739Gn3.A0m() : null)) {
            return;
        }
        A00(this, z);
    }

    public void A05(AbstractC201719hh abstractC201719hh) {
        Set set = this.A0E;
        if (set.isEmpty()) {
            A03();
        }
        if (abstractC201719hh != null) {
            set.add(abstractC201719hh);
        }
    }

    public void A06(AbstractC201719hh abstractC201719hh) {
        C07260Aa.A00(this.A0E).remove(abstractC201719hh);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(Integer num) {
        boolean z;
        if (this.A03 == C0RG.A00) {
            z = num == C0RG.A01;
        }
        this.A03 = num;
        this.A08 = num != C0RG.A01;
        Set<AbstractC201719hh> set = this.A0E;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((AbstractC201719hh) it.next()).A00();
        }
        if (z) {
            for (AbstractC201719hh abstractC201719hh : set) {
                if (abstractC201719hh instanceof C9RI) {
                    C9RI c9ri = (C9RI) abstractC201719hh;
                    if (3 - c9ri.f692$t == 0) {
                        CoplayImplementation coplayImplementation = (CoplayImplementation) c9ri.A00;
                        AbstractC93754aD.A0I(coplayImplementation.A07).post(new AQK(coplayImplementation));
                    }
                }
            }
        }
    }

    public void A08(boolean z) {
        if (!this.A08 && z) {
            ((C8J7) this.A0G.get()).A0A(C0RG.A01);
            this.A03 = C0RG.A0C;
        }
        this.A08 = z;
        Iterator it = this.A0E.iterator();
        while (it.hasNext()) {
            ((AbstractC201719hh) it.next()).A00();
        }
    }

    public boolean A09() {
        C194669Gg c194669GgA0w;
        BOE boeA0w;
        BOD bodA0w;
        if (this.A03 == C0RG.A00 || this.A05 || !this.A08) {
            return false;
        }
        C194739Gn c194739Gn = this.A01;
        return ((c194739Gn == null || (c194669GgA0w = c194739Gn.A0w()) == null || (boeA0w = c194669GgA0w.A0w()) == null || (bodA0w = boeA0w.A0w()) == null) ? null : bodA0w.A0h(EnumC25981CMb.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1743567613)) == EnumC25981CMb.LANDSCAPE;
    }

    public boolean A0A() {
        C21314AGu c21314AGu;
        List list;
        C21312AGs c21312AGs = this.A02;
        if (c21312AGs == null || (c21314AGu = c21312AGs.matchState) == null || (list = c21314AGu.participants) == null) {
            return this.A08;
        }
        Iterator it = list.iterator();
        return it.hasNext() && C24750yX.areEqual(((C21311AGr) it.next()).userId.toString(), AbstractC93754aD.A0l(66270)) && list.size() == 1;
    }
}
