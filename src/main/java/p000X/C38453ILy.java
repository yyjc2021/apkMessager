package p000X;

import com.meta.metaai.promptsheet.creation.impl.viewmodel.PromptSheetAIViewModel;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.ILy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38453ILy extends C1H4 {
    public PromptSheetAIViewModel A00;
    public Function0 A01;
    public Function1 A02;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        IP2 ip2;
        C24750yX.A0G(c479229a, 0);
        PromptSheetAIViewModel promptSheetAIViewModel = this.A00;
        J17 j17 = (J17) AbstractC51082Nu.A00(c479229a, promptSheetAIViewModel.A07);
        if (j17 instanceof C39582IrY) {
            IOI ioi = new IOI();
            ioi.A00 = 50.0f;
            ip2 = ioi;
        } else if (j17 instanceof C39580IrW) {
            Function0 function0 = this.A01;
            C24750yX.A0G(function0, 2);
            IL4 il4 = new IL4();
            il4.A00 = 100.0f;
            il4.A01 = function0;
            ip2 = il4;
        } else {
            if (!(j17 instanceof C39581IrX)) {
                throw C18N.A16();
            }
            List list = ((C39581IrX) j17).A00;
            Function1 function1 = this.A02;
            boolean z = promptSheetAIViewModel.A08;
            long j = IP2.A03;
            C18P.A1J(list, function1);
            IP2 ip22 = new IP2();
            ip22.A00 = list;
            ip22.A02 = z;
            ip22.A01 = function1;
            ip2 = ip22;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C41681s6 c41681s6 = c479229a.A06;
        return C2H5.A03(c41681s6, AbstractC22360AkL.A0O(ip2, c41681s6));
    }
}
