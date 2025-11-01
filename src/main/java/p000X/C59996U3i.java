package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.U3i, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59996U3i extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ U6Y $content;
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ Function0 $onClick;
    public final /* synthetic */ EnumC56754SUo $type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C59996U3i(UCC ucc, U6Y u6y, EnumC56754SUo enumC56754SUo, Function0 function0, int i, int i2, boolean z) {
        super(2);
        this.$content = u6y;
        this.$modifier = ucc;
        this.$type = enumC56754SUo;
        this.$enabled = z;
        this.$onClick = function0;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        U6Y u6y = this.$content;
        TNj.A00(interfaceC10960SgA0R, this.$modifier, u6y, this.$type, this.$onClick, AbstractC58458THb.A00(this.$$changed), this.$$default, this.$enabled);
        return C0Es.A00;
    }
}
