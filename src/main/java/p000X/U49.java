package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U49 extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$changed1;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ C59557TsM $annotatedString;
    public final /* synthetic */ long $color;
    public final /* synthetic */ Map $inlineContent;
    public final /* synthetic */ int $maxLines;
    public final /* synthetic */ int $minLines;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ Function1 $onTextLayout;
    public final /* synthetic */ int $overflow;
    public final /* synthetic */ C58449TGk $shadow;
    public final /* synthetic */ boolean $softWrap;
    public final /* synthetic */ TNE $style;
    public final /* synthetic */ int $textAlign;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U49(UCC ucc, C58449TGk c58449TGk, C59557TsM c59557TsM, TNE tne, Map map, Function1 function1, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, boolean z) {
        super(2);
        this.$annotatedString = c59557TsM;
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
        this.$inlineContent = map;
        this.$$changed = i5;
        this.$$changed1 = i6;
        this.$$default = i7;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        C59557TsM c59557TsM = this.$annotatedString;
        UCC ucc = this.$modifier;
        TNE tne = this.$style;
        long j = this.$color;
        int i = this.$textAlign;
        int i2 = this.$overflow;
        int i3 = this.$minLines;
        int i4 = this.$maxLines;
        boolean z = this.$softWrap;
        TVj.A01(interfaceC10960SgA0R, ucc, this.$shadow, c59557TsM, tne, this.$inlineContent, this.$onTextLayout, i, i2, i3, i4, AbstractC58458THb.A00(this.$$changed), AbstractC58458THb.A01(this.$$changed1), this.$$default, j, z);
        return C0Es.A00;
    }
}
