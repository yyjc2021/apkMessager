package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.KeZ */
/* loaded from: classes8.dex */
public final class C43387KeZ extends C0RQ implements Function0 {
    public final /* synthetic */ boolean $shouldApplyBlockFormatters;
    public final /* synthetic */ boolean $shouldApplyCodeFormatters;
    public final /* synthetic */ boolean $shouldApplyMarkdownURLFormatter;
    public final /* synthetic */ boolean $shouldApplyMonospaceFormatter;
    public final /* synthetic */ boolean $shouldApplyRawURLFormatter;
    public final /* synthetic */ C41957JsS this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43387KeZ(C41957JsS c41957JsS, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        super(0);
        this.this$0 = c41957JsS;
        this.$shouldApplyMonospaceFormatter = z;
        this.$shouldApplyCodeFormatters = z2;
        this.$shouldApplyBlockFormatters = z3;
        this.$shouldApplyMarkdownURLFormatter = z4;
        this.$shouldApplyRawURLFormatter = z5;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C41957JsS c41957JsS = this.this$0;
        boolean z = this.$shouldApplyMonospaceFormatter;
        boolean z2 = this.$shouldApplyCodeFormatters;
        boolean z3 = this.$shouldApplyBlockFormatters;
        return AbstractC93734aB.A1E(new KLF[]{(KLF) c41957JsS.A05.getValue(), (KLF) c41957JsS.A0A.getValue(), (KLF) c41957JsS.A0K.getValue(), (KLF) (z ? c41957JsS.A0C.getValue() : null), (KLF) (z2 ? c41957JsS.A0F.getValue() : null), (KLF) (z2 ? c41957JsS.A07.getValue() : null), (KLF) (z3 ? c41957JsS.A0E.getValue() : null), (KLF) (z3 ? c41957JsS.A0D.getValue() : null), (KLF) (this.$shouldApplyMarkdownURLFormatter ? c41957JsS.A0B.getValue() : null), (KLF) (this.$shouldApplyRawURLFormatter ? c41957JsS.A0J.getValue() : null)});
    }
}
