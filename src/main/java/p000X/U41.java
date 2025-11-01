package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U41 extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ int $maxLines;
    public final /* synthetic */ int $minLines;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ Function1 $onTextLayout;
    public final /* synthetic */ int $overflow;
    public final /* synthetic */ boolean $softWrap;
    public final /* synthetic */ TNE $style;
    public final /* synthetic */ String $text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U41(UCC ucc, TNE tne, String str, Function1 function1, int i, int i2, int i3, int i4, int i5, boolean z) {
        super(2);
        this.$text = str;
        this.$modifier = ucc;
        this.$style = tne;
        this.$overflow = i;
        this.$minLines = i2;
        this.$maxLines = i3;
        this.$softWrap = z;
        this.$onTextLayout = function1;
        this.$$changed = i4;
        this.$$default = i5;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        String str = this.$text;
        AbstractC57486SoJ.A00(interfaceC10960SgA0R, this.$modifier, this.$style, str, this.$onTextLayout, this.$overflow, this.$minLines, this.$maxLines, AbstractC58458THb.A00(this.$$changed), this.$$default, this.$softWrap);
        return C0Es.A00;
    }
}
