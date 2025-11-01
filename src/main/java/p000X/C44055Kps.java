package p000X;

import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.interfaces.Summary;

/* renamed from: X.Kps */
/* loaded from: classes8.dex */
public final class C44055Kps extends C0RQ implements C08R {
    public final /* synthetic */ C2JG $trace;
    public final /* synthetic */ C2JG $tracker;
    public final /* synthetic */ C38493INm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44055Kps(C2JG c2jg, C2JG c2jg2, C38493INm c38493INm) {
        super(5);
        this.$tracker = c2jg;
        this.this$0 = c38493INm;
        this.$trace = c2jg2;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x008b A[PHI: r10
      0x008b: PHI (r10v1 boolean) = (r10v0 boolean), (r10v3 boolean) binds: [B:60:0x0080, B:62:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b1  */
    @Override // p000X.C08R
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zA1U = AnonymousClass001.A1U(obj);
        boolean zA1U2 = AnonymousClass001.A1U(obj2);
        long jA07 = AnonymousClass001.A07(obj3);
        AbstractC22352AkD.A1P(obj4);
        AbstractC22352AkD.A1P(obj5);
        C36943Hft c36943Hft = (C36943Hft) this.$tracker.A00();
        ENZ enz = this.this$0.A04;
        InterfaceC140006gt interfaceC140006gtA02 = (InterfaceC140006gt) this.$trace.A00();
        C145346qT c145346qT = (C145346qT) c36943Hft.A05.get();
        C0M4 c0m4 = c36943Hft.A03;
        c145346qT.A00((InterfaceC164907mx) c0m4.get());
        C36791HdL c36791HdL = enz.A03;
        if (interfaceC140006gtA02 != null && c36791HdL != null) {
            ((C145356qU) c0m4.get()).A00();
        }
        J36 j36A00 = C36943Hft.A00(c36791HdL);
        C0M4 c0m42 = c36943Hft.A04;
        C139996gs c139996gs = (C139996gs) c0m42.get();
        if (interfaceC140006gtA02 == null && c36791HdL != null) {
            interfaceC140006gtA02 = c139996gs.A02(c36791HdL.A05);
        }
        if (interfaceC140006gtA02 != null) {
            c0m42.get();
            interfaceC140006gtA02.DD5("UI_INITIAL_LOAD");
        }
        if (j36A00 != null && interfaceC140006gtA02 != null) {
            GraphQLResult graphQLResult = enz.A02;
            if (graphQLResult != null) {
                Summary summary = ((AbstractC1519679d) graphQLResult).A02;
                if (summary == null) {
                    C36945Hfv.A00(interfaceC140006gtA02, null, EnumC36982HgW.FROM_LOCAL_CACHE, j36A00, c36943Hft.A06, jA07, zA1U, zA1U2);
                } else if (c36791HdL == null || enz.A05 != null) {
                    c36943Hft.A06.A01(interfaceC140006gtA02, summary, j36A00, jA07, zA1U, zA1U2);
                } else {
                    boolean z = true;
                    if (3 != c36791HdL.A00) {
                        z = false;
                        if (c36791HdL.A01 != -1) {
                            c36943Hft.A00 = enz;
                            if (!z || c36943Hft.A01) {
                                C36943Hft.A02(interfaceC140006gtA02, j36A00, c36791HdL, c36943Hft, jA07, zA1U, zA1U2);
                            } else {
                                c36943Hft.A01 = !c36791HdL.A01();
                                C36943Hft.A01(interfaceC140006gtA02, j36A00, c36791HdL, (C139996gs) c0m42.get(), ((AbstractC1519679d) graphQLResult).A00, c36943Hft.A02);
                            }
                        }
                    }
                }
            } else {
                Throwable th = enz.A05;
                if (th != null) {
                    interfaceC140006gtA02.ATA(th.getMessage());
                }
            }
        }
        return C0Es.A00;
    }
}
