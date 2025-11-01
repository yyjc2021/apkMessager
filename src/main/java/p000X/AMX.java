package p000X;

import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewDisableProfileImgParamsMetadata;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AMX implements InterfaceC22071Af7 {
    @Override // p000X.InterfaceC22071Af7
    public /* bridge */ /* synthetic */ Object AJF(Object obj, List list, Function1 function1) {
        ThreadViewDisableProfileImgParamsMetadata threadViewDisableProfileImgParamsMetadata;
        C149256xQ c149256xQ = (C149256xQ) obj;
        C24750yX.A0G(c149256xQ, 0);
        C24750yX.A0H(list, 1, function1);
        AMW amw = new AMW();
        amw.A04 = new C7s0(c149256xQ, list, function1);
        amw.A05 = c149256xQ;
        amw.A03 = ((C34781ei) C271818c.A00(67762).get()).A1U(AbstractC93744aC.A0n(amw.A05.BIw())) || ((threadViewDisableProfileImgParamsMetadata = (ThreadViewDisableProfileImgParamsMetadata) amw.A05.BIu().A00(ThreadViewDisableProfileImgParamsMetadata.A01)) != null && threadViewDisableProfileImgParamsMetadata.A00);
        amw.A02 = C187108rC.A06(C0RG.A01, amw, 43);
        InterfaceC165467o1 interfaceC165467o1 = (InterfaceC165467o1) amw.A04.A09.getValue();
        InterfaceC165467o1 interfaceC165467o12 = (InterfaceC165467o1) amw.A02.getValue();
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) amw.A05.BIu().A00(ThreadViewAiBotParamsMetadata.A10);
        amw.A01 = (List) function1.invoke(AbstractC93734aB.A1E(new InterfaceC165467o1[]{interfaceC165467o1, interfaceC165467o12, (threadViewAiBotParamsMetadata == null || !threadViewAiBotParamsMetadata.A0K) ? amw.A04.BJo() : null, C1508970i.A02}));
        amw.A00 = AbstractC12100Xa.A0e(amw.A01, AbstractC93734aB.A1E(new InterfaceC165467o1[]{amw.A05.Ayb(), amw.A04.AcV()}));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return amw;
    }
}
