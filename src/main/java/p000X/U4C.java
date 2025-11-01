package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes11.dex */
public final class U4C extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$changed1;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ Function0 $animateToDismiss;
    public final /* synthetic */ long $containerColor;
    public final /* synthetic */ Function3 $content;
    public final /* synthetic */ Function2 $contentWindowInsets;
    public final /* synthetic */ Function2 $dragHandle;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ C4D0 $scope;
    public final /* synthetic */ Function1 $settleToDismiss;
    public final /* synthetic */ InterfaceC60085U7f $shape;
    public final /* synthetic */ boolean $sheetGesturesEnabled;
    public final /* synthetic */ float $sheetMaxWidth;
    public final /* synthetic */ JYC $sheetState;
    public final /* synthetic */ InterfaceC60052U5m $this_ModalBottomSheetContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U4C(InterfaceC60052U5m interfaceC60052U5m, UCC ucc, InterfaceC60085U7f interfaceC60085U7f, JYC jyc, Function0 function0, Function1 function1, Function2 function2, Function2 function22, Function3 function3, C4D0 c4d0, float f, int i, int i2, int i3, long j, boolean z) {
        super(2);
        this.$this_ModalBottomSheetContent = interfaceC60052U5m;
        this.$scope = c4d0;
        this.$containerColor = j;
        this.$dragHandle = function2;
        this.$animateToDismiss = function0;
        this.$settleToDismiss = function1;
        this.$modifier = ucc;
        this.$sheetState = jyc;
        this.$sheetMaxWidth = f;
        this.$sheetGesturesEnabled = z;
        this.$shape = interfaceC60085U7f;
        this.$contentWindowInsets = function22;
        this.$content = function3;
        this.$$changed = i;
        this.$$changed1 = i2;
        this.$$default = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        InterfaceC60052U5m interfaceC60052U5m = this.$this_ModalBottomSheetContent;
        C4D0 c4d0 = this.$scope;
        long j = this.$containerColor;
        Function2 function2 = this.$dragHandle;
        Function0 function0 = this.$animateToDismiss;
        Function1 function1 = this.$settleToDismiss;
        TUA.A01(interfaceC60052U5m, interfaceC10960SgA0R, this.$modifier, this.$shape, this.$sheetState, function0, function1, function2, this.$contentWindowInsets, this.$content, c4d0, this.$sheetMaxWidth, AbstractC58458THb.A00(this.$$changed), AbstractC58458THb.A01(this.$$changed1), this.$$default, j, this.$sheetGesturesEnabled);
        return C0Es.A00;
    }
}
