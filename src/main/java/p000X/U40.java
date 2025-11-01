package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U40 extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ InterfaceC60065U6a $accessory;
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ SHY $listCellStyle;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ Function0 $onClick;
    public final /* synthetic */ Function2 $subtitle;
    public final /* synthetic */ Function2 $tile;
    public final /* synthetic */ Function2 $title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U40(UCC ucc, SHY shy, InterfaceC60065U6a interfaceC60065U6a, Function0 function0, Function2 function2, Function2 function22, Function2 function23, int i, int i2, boolean z) {
        super(2);
        this.$modifier = ucc;
        this.$tile = function2;
        this.$title = function22;
        this.$subtitle = function23;
        this.$accessory = interfaceC60065U6a;
        this.$enabled = z;
        this.$listCellStyle = shy;
        this.$onClick = function0;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        UCC ucc = this.$modifier;
        Function2 function2 = this.$tile;
        Function2 function22 = this.$title;
        Function2 function23 = this.$subtitle;
        AbstractC58475THy.A00(interfaceC10960SgA0R, ucc, this.$listCellStyle, this.$accessory, this.$onClick, function2, function22, function23, AbstractC58458THb.A00(this.$$changed), this.$$default, this.$enabled);
        return C0Es.A00;
    }
}
