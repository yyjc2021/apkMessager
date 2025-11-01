package p000X;

import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.TimeUnit;

/* renamed from: X.6jh */
/* loaded from: classes4.dex */
public final class C141516jh {
    public InterfaceC140006gt A00;
    public final C273418w A03 = C273518x.A00(66252);
    public final C273418w A01 = C273318u.A00(67131);
    public final C273418w A02 = C273318u.A00(68887);

    public final void A00(GraphQLResult graphQLResult, C82e c82e) {
        if (c82e.stepType == C82f.A02) {
            EnumC94414bQ enumC94414bQ = EnumC94414bQ.A06;
            EnumC94414bQ enumC94414bQ2 = ((AbstractC1519679d) graphQLResult).A01;
            InterfaceC140006gt interfaceC140006gt = this.A00;
            if (enumC94414bQ == enumC94414bQ2) {
                if (interfaceC140006gt != null) {
                    interfaceC140006gt.BlD(graphQLResult, c82e.name());
                }
            } else if (interfaceC140006gt != null) {
                interfaceC140006gt.AD2(graphQLResult, c82e.name());
            }
        }
    }

    public final void A01(C82e c82e) {
        if (c82e.stepType.ordinal() != 0) {
            InterfaceC140006gt interfaceC140006gt = this.A00;
            if (interfaceC140006gt != null) {
                interfaceC140006gt.A7e(c82e.name());
                return;
            }
            return;
        }
        InterfaceC140006gt interfaceC140006gt2 = this.A00;
        if (interfaceC140006gt2 != null) {
            String strName = c82e.name();
            this.A01.A00.get();
            interfaceC140006gt2.A7P(strName, TimeUnit.MINUTES, ((MobileConfigUnsafeContext) C1CO.A08()).AxU(C1DO.A0A, 36594070550546400L));
        }
    }
}
