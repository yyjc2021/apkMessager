package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes11.dex */
public final class U47 extends C0RQ implements Function2 {
    public final /* synthetic */ Function0 $animateToDismiss;
    public final /* synthetic */ long $containerColor;
    public final /* synthetic */ Function3 $content;
    public final /* synthetic */ Function2 $contentWindowInsets;
    public final /* synthetic */ Function2 $dragHandle;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ C4D0 $scope;
    public final /* synthetic */ long $scrimColor;
    public final /* synthetic */ Function1 $settleToDismiss;
    public final /* synthetic */ InterfaceC60085U7f $shape;
    public final /* synthetic */ boolean $sheetGesturesEnabled;
    public final /* synthetic */ float $sheetMaxWidth;
    public final /* synthetic */ JYC $sheetState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U47(UCC ucc, InterfaceC60085U7f interfaceC60085U7f, JYC jyc, Function0 function0, Function1 function1, Function2 function2, Function2 function22, Function3 function3, C4D0 c4d0, float f, long j, long j2, boolean z) {
        super(2);
        this.$scrimColor = j;
        this.$animateToDismiss = function0;
        this.$sheetState = jyc;
        this.$scope = c4d0;
        this.$containerColor = j2;
        this.$dragHandle = function2;
        this.$settleToDismiss = function1;
        this.$modifier = ucc;
        this.$sheetMaxWidth = f;
        this.$sheetGesturesEnabled = z;
        this.$shape = interfaceC60085U7f;
        this.$contentWindowInsets = function22;
        this.$content = function3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
        if (AbstractC22355AkG.A02(obj2) == 2 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            UCC uccA02 = TNd.A02(TUN.A01, AbstractC57772Suu.A00, new C43239KbQ());
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (objA0G == C10950Sf.A00) {
                objA0G = U3M.A00;
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            UCC uccA00 = AbstractC58484TIv.A00(uccA02, (Function1) objA0G, false);
            long j = this.$scrimColor;
            Function0 function0 = this.$animateToDismiss;
            JYC jyc = this.$sheetState;
            C4D0 c4d0 = this.$scope;
            long j2 = this.$containerColor;
            Function2 function2 = this.$dragHandle;
            Function1 function1 = this.$settleToDismiss;
            UCC ucc = this.$modifier;
            float f = this.$sheetMaxWidth;
            boolean z = this.$sheetGesturesEnabled;
            InterfaceC60085U7f interfaceC60085U7f = this.$shape;
            Function2 function22 = this.$contentWindowInsets;
            Function3 function3 = this.$content;
            InterfaceC60140UAg interfaceC60140UAgA01 = AbstractC58569TUj.A01(C58514TKj.A0C, false);
            int iA0J = AbstractC56225RyY.A0J(c11000Sk);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, uccA00);
            Function0 function02 = C58513TKi.A00;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function02);
            TNb.A01(interfaceC10960Sg, interfaceC60140UAgA01, ue0A09);
            Function2 function23 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function23, iA0J);
            }
            TNb.A00(interfaceC10960Sg, uccA01);
            TZA tza = TZA.A00;
            TUA.A04(interfaceC10960Sg, function0, 0, j, AbstractC93744aC.A1X(jyc.A03.A08.getValue(), EnumC39778Iul.A03));
            TUA.A01(tza, interfaceC10960Sg, ucc, interfaceC60085U7f, jyc, function0, function1, function2, function22, function3, c4d0, f, 6, 0, 0, j2, z);
            C11000Sk.A0p(c11000Sk, true);
        }
        return C0Es.A00;
    }
}
