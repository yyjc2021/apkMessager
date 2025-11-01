package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threads.ThreadSummary;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.958, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass958 implements Callable {

    /* renamed from: $t */
    public final int f646$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public AnonymousClass958(Object obj, Object obj2, int i) {
        this.f646$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        C100344mK c100344mK;
        switch (this.f646$t) {
            case 0:
                C178118Zb c178118Zb = (C178118Zb) this.A01;
                Set set = C178118Zb.A0A;
                return c178118Zb.A02.A01(c178118Zb.A05, ((ABJ) this.A00).getIdentifier());
            case 1:
                List list = (List) this.A01;
                ArrayList arrayListA0u = AnonymousClass001.A0u(list.size());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayListA0u.add(((Future) it.next()).get());
                }
                return arrayListA0u;
            case 2:
                try {
                    c100344mK = (C100344mK) this.A00;
                    C100384mO c100384mO = (C100384mO) c100344mK.A06.get();
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    AbstractC272018e.A09(c100384mO.A01, 66026);
                    C1OB c1obA02 = C1O9.A02(fbUserSession);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A04("should_fetch_soap_accounts", Boolean.valueOf(((C469524r) c100384mO.A00.get()).A03(fbUserSession)));
                    C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C100394mP.class, null, "SOAPAccountsQuery", null, "fbandroid", null, 1700015032, 0, 582218051L, 582218051L, false, true));
                    c84793wtA0F.A0C(3600L);
                    c84793wtA0F.A0B(3600L);
                    AbstractC93734aB.A1N(c84793wtA0F, 267451864570511L);
                    AbstractC1519679d abstractC1519679d = (AbstractC1519679d) AbstractC100424mS.A01(C100414mR.class, c1obA02.A06(c84793wtA0F));
                    C100394mP c100394mP = abstractC1519679d != null ? (C100394mP) abstractC1519679d.A03 : null;
                    synchronized (c100344mK) {
                        c100344mK.A02 = c100394mP;
                        c100344mK.A00 = C18P.A0D(c100344mK.A04);
                        c100344mK.A03 = null;
                    }
                } catch (C100414mR e) {
                    c100344mK = (C100344mK) this.A00;
                    synchronized (c100344mK) {
                        c100344mK.A03 = null;
                        C18N.A0I(c100344mK.A05).DBI("SOAPAccountsDataStore", AbstractC10760Rg.A1C("Fetch SOAP accounts. ", e));
                    }
                }
                return c100344mK.A02;
            case 3:
                C135156Vl c135156Vl = (C135156Vl) this.A01;
                return ((C201199ge) c135156Vl.A0F.get()).A00(c135156Vl.A0C, (ThreadSummary) this.A00);
            case 4:
                C135156Vl c135156Vl2 = (C135156Vl) this.A01;
                AtomicReference atomicReference = c135156Vl2.A0N;
                if (!C1GT.A00(atomicReference, EnumC135166Vm.A04, EnumC135166Vm.A02)) {
                    return null;
                }
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                ThreadSummary threadSummary = c135156Vl2.A03;
                EnumC113335Tj enumC113335TjA00 = ((C113325Ti) c135156Vl2.A0D.get()).A00(fbUserSession2, threadSummary, C0RG.A0C);
                c135156Vl2.A01 = enumC113335TjA00;
                if (enumC113335TjA00 != null && threadSummary != null && threadSummary.A0i != null) {
                    C82g.A03((C82g) AbstractC29061Hl.A06(fbUserSession2, 83185), new C82h(enumC113335TjA00, threadSummary, EnumC113315Th.A0H), true);
                }
                atomicReference.set(EnumC135166Vm.A03);
                return null;
            default:
                return Boolean.valueOf(((InterfaceC22206Ahh) this.A00).ChK(((C145116py) this.A01).A01));
        }
    }
}
