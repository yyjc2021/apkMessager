package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.ILx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38452ILx extends C1H4 {
    public DeterministicThreadAIViewModel A00;
    public Function0 A01;
    public Function1 A02;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        IRR irr;
        C24750yX.A0G(c479229a, 0);
        DeterministicThreadAIViewModel deterministicThreadAIViewModel = this.A00;
        C41755Jn0 c41755Jn0 = (C41755Jn0) AbstractC51082Nu.A00(c479229a, deterministicThreadAIViewModel.A06);
        J18 j18 = c41755Jn0.A00;
        if (j18 instanceof C39583IrZ) {
            C24750yX.A0G(deterministicThreadAIViewModel.A01, 0);
            C1BN.A0A();
            float fAxJ = (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxJ(72623679318656458L, 80L);
            C43744KkS c43744KkSA00 = C43744KkS.A00(this, 36);
            C24750yX.A0G(c43744KkSA00, 2);
            IL4 il4 = new IL4();
            il4.A00 = fAxJ;
            il4.A01 = c43744KkSA00;
            irr = il4;
        } else {
            if (!(j18 instanceof C39584Ira)) {
                throw C18N.A16();
            }
            long j = IRR.A05;
            AnonymousClass473 anonymousClass473 = deterministicThreadAIViewModel.A01;
            C24750yX.A0K(j18, "null cannot be cast to non-null type com.meta.metaai.promptsheet.creation.impl.viewmodel.ThreadTaskPromptUIState.Data");
            C41765JnA c41765JnA = ((C39584Ira) j18).A00;
            boolean z = c41755Jn0.A03;
            Function1 function1 = this.A02;
            C24750yX.A0J(anonymousClass473, c41765JnA);
            C24750yX.A0G(function1, 5);
            IRR irr2 = new IRR();
            irr2.A01 = deterministicThreadAIViewModel;
            irr2.A00 = anonymousClass473;
            irr2.A02 = c41765JnA;
            irr2.A04 = z;
            irr2.A03 = function1;
            irr = irr2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29Y c29y = C29X.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC93754aD.A0S(C0RG.A00, 100.0f, 0), C0RG.A0Y, C43986Kod.A00(this, 43));
        C41681s6 c41681s6 = c479229a.A06;
        return C2H5.A0F(c41681s6, AbstractC22360AkL.A0O(irr, c41681s6), c29xA0Y);
    }
}
