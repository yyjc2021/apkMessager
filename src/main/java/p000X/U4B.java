package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes11.dex */
public final class U4B extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$changed1;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ long $containerColor;
    public final /* synthetic */ Function3 $content;
    public final /* synthetic */ Function2 $contentWindowInsets;
    public final /* synthetic */ Function2 $dragHandle;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ Function0 $onDismissRequest;
    public final /* synthetic */ C58441TFw $properties;
    public final /* synthetic */ long $scrimColor;
    public final /* synthetic */ InterfaceC60085U7f $shape;
    public final /* synthetic */ boolean $sheetGesturesEnabled;
    public final /* synthetic */ float $sheetMaxWidth;
    public final /* synthetic */ JYC $sheetState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U4B(UCC ucc, InterfaceC60085U7f interfaceC60085U7f, C58441TFw c58441TFw, JYC jyc, Function0 function0, Function2 function2, Function2 function22, Function3 function3, float f, int i, int i2, int i3, long j, long j2, boolean z) {
        super(2);
        this.$onDismissRequest = function0;
        this.$containerColor = j;
        this.$modifier = ucc;
        this.$sheetState = jyc;
        this.$sheetMaxWidth = f;
        this.$sheetGesturesEnabled = z;
        this.$shape = interfaceC60085U7f;
        this.$scrimColor = j2;
        this.$dragHandle = function2;
        this.$contentWindowInsets = function22;
        this.$properties = c58441TFw;
        this.$content = function3;
        this.$$changed = i;
        this.$$changed1 = i2;
        this.$$default = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        Function0 function0 = this.$onDismissRequest;
        long j = this.$containerColor;
        UCC ucc = this.$modifier;
        JYC jyc = this.$sheetState;
        float f = this.$sheetMaxWidth;
        boolean z = this.$sheetGesturesEnabled;
        InterfaceC60085U7f interfaceC60085U7f = this.$shape;
        long j2 = this.$scrimColor;
        TUA.A02(interfaceC10960SgA0R, ucc, interfaceC60085U7f, this.$properties, jyc, function0, this.$dragHandle, this.$contentWindowInsets, this.$content, f, AbstractC58458THb.A00(this.$$changed), AbstractC58458THb.A01(this.$$changed1), this.$$default, j, j2, z);
        return C0Es.A00;
    }
}
