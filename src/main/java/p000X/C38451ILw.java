package p000X;

import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIAskMetaAiViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.ILw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38451ILw extends C1H4 {
    public DeterministicThreadAIAskMetaAiViewModel A00;
    public Function0 A01;
    public Function1 A02;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        IMQ imq;
        C24750yX.A0G(c479229a, 0);
        int iA03 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A3J, null);
        DeterministicThreadAIAskMetaAiViewModel deterministicThreadAIAskMetaAiViewModel = this.A00;
        J16 j16 = ((J9U) AbstractC51082Nu.A00(c479229a, deterministicThreadAIAskMetaAiViewModel.A06)).A00;
        if (j16 instanceof C39577IrT) {
            C24750yX.A0K(j16, "null cannot be cast to non-null type com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAskMetaAiUIState.Processing");
            String str = ((C39577IrT) j16).A00;
            C24750yX.A0G(str, 1);
            IKJ ikj = new IKJ();
            ikj.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            imq = ikj;
        } else if (j16 instanceof C39579IrV) {
            C43649Kit c43649Kit = C43649Kit.A00;
            C24750yX.A0G(c43649Kit, 2);
            IL4 il4 = new IL4();
            il4.A00 = 100.0f;
            il4.A01 = c43649Kit;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            imq = il4;
        } else {
            if (!(j16 instanceof C39578IrU)) {
                throw C18N.A16();
            }
            C24750yX.A0K(j16, "null cannot be cast to non-null type com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAskMetaAiUIState.Success");
            C39578IrU c39578IrU = (C39578IrU) j16;
            AnonymousClass473 anonymousClass473 = deterministicThreadAIAskMetaAiViewModel.A01;
            String str2 = c39578IrU.A00;
            String str3 = c39578IrU.A01;
            Function1 function1 = this.A02;
            C24750yX.A0G(anonymousClass473, 1);
            AbstractC93764aE.A0k(2, str2, str3, function1);
            IMQ imq2 = new IMQ();
            imq2.A00 = anonymousClass473;
            imq2.A01 = str2;
            imq2.A02 = str3;
            imq2.A03 = function1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            imq = imq2;
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0Q(AbstractC165637oT.A0P(null, num, 0), num, iA03, 2), C0RG.A0Y, C43986Kod.A00(this, 36));
        C41681s6 c41681s6 = c479229a.A06;
        return C2H5.A0F(c41681s6, AbstractC22360AkL.A0O(imq, c41681s6), c29xA0Y);
    }
}
