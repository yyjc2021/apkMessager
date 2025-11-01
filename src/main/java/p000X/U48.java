package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U48 extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$changed1;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ long $color;
    public final /* synthetic */ int $maxLines;
    public final /* synthetic */ int $minLines;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ Function1 $onTextLayout;
    public final /* synthetic */ int $overflow;
    public final /* synthetic */ C58449TGk $shadow;
    public final /* synthetic */ boolean $softWrap;
    public final /* synthetic */ TNE $style;
    public final /* synthetic */ String $text;
    public final /* synthetic */ int $textAlign;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U48(UCC ucc, C58449TGk c58449TGk, TNE tne, String str, Function1 function1, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, boolean z) {
        super(2);
        this.$text = str;
        this.$modifier = ucc;
        this.$style = tne;
        this.$color = j;
        this.$textAlign = i;
        this.$overflow = i2;
        this.$minLines = i3;
        this.$maxLines = i4;
        this.$softWrap = z;
        this.$shadow = c58449TGk;
        this.$onTextLayout = function1;
        this.$$changed = i5;
        this.$$changed1 = i6;
        this.$$default = i7;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        String str = this.$text;
        UCC ucc = this.$modifier;
        TNE tne = this.$style;
        long j = this.$color;
        TVj.A02(interfaceC10960SgA0R, ucc, this.$shadow, tne, str, this.$onTextLayout, this.$textAlign, this.$overflow, this.$minLines, this.$maxLines, AbstractC58458THb.A00(this.$$changed), AbstractC58458THb.A01(this.$$changed1), this.$$default, j, this.$softWrap);
        return C0Es.A00;
    }
}
