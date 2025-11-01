package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U4A extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$changed1;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ SZ0 $border = null;
    public final /* synthetic */ long $color;
    public final /* synthetic */ TDS[] $compositionLocalProviderValues;
    public final /* synthetic */ Function2 $content;
    public final /* synthetic */ float $elevation;
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ InterfaceC60043U5d $indication;
    public final /* synthetic */ InterfaceC60160UBq $interactionSource;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ Function0 $onClick;
    public final /* synthetic */ Function0 $onLongClick;
    public final /* synthetic */ InterfaceC60085U7f $shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U4A(InterfaceC60043U5d interfaceC60043U5d, InterfaceC60160UBq interfaceC60160UBq, UCC ucc, InterfaceC60085U7f interfaceC60085U7f, Function0 function0, Function0 function02, Function2 function2, TDS[] tdsArr, float f, int i, int i2, int i3, long j, boolean z) {
        super(2);
        this.$modifier = ucc;
        this.$onClick = function0;
        this.$onLongClick = function02;
        this.$shape = interfaceC60085U7f;
        this.$color = j;
        this.$interactionSource = interfaceC60160UBq;
        this.$indication = interfaceC60043U5d;
        this.$enabled = z;
        this.$compositionLocalProviderValues = tdsArr;
        this.$elevation = f;
        this.$content = function2;
        this.$$changed = i;
        this.$$changed1 = i2;
        this.$$default = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        UCC ucc = this.$modifier;
        Function0 function0 = this.$onClick;
        Function0 function02 = this.$onLongClick;
        InterfaceC60085U7f interfaceC60085U7f = this.$shape;
        long j = this.$color;
        InterfaceC60160UBq interfaceC60160UBq = this.$interactionSource;
        InterfaceC60043U5d interfaceC60043U5d = this.$indication;
        boolean z = this.$enabled;
        AbstractC57724Su2.A00(interfaceC60043U5d, interfaceC60160UBq, interfaceC10960SgA0R, ucc, interfaceC60085U7f, function0, function02, this.$content, this.$compositionLocalProviderValues, this.$elevation, AbstractC58458THb.A00(this.$$changed), AbstractC58458THb.A01(this.$$changed1), this.$$default, j, z);
        return C0Es.A00;
    }
}
