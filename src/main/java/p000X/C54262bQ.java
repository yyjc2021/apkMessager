package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.2bQ */
/* loaded from: classes2.dex */
public final class C54262bQ extends C0RQ implements Function0 {
    public final /* synthetic */ boolean $shouldApplyBlockFormatters;
    public final /* synthetic */ boolean $shouldApplyCodeFormatters;
    public final /* synthetic */ boolean $shouldApplyMarkdownURLFormatter;
    public final /* synthetic */ boolean $shouldApplyMonospaceFormatter;
    public final /* synthetic */ boolean $shouldApplyRawURLFormatter;
    public final /* synthetic */ C54212bL this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C54262bQ(C54212bL c54212bL, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        super(0);
        this.this$0 = c54212bL;
        this.$shouldApplyMonospaceFormatter = z;
        this.$shouldApplyCodeFormatters = z2;
        this.$shouldApplyBlockFormatters = z3;
        this.$shouldApplyMarkdownURLFormatter = z4;
        this.$shouldApplyRawURLFormatter = z5;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C54212bL c54212bL = this.this$0;
        boolean z = this.$shouldApplyMonospaceFormatter;
        boolean z2 = this.$shouldApplyCodeFormatters;
        boolean z3 = this.$shouldApplyBlockFormatters;
        return AbstractC061004r.A0C(new C54312bV[]{(C54312bV) c54212bL.A05.getValue(), (C54312bV) c54212bL.A0A.getValue(), (C54312bV) c54212bL.A0L.getValue(), (C54312bV) (z ? c54212bL.A0C.getValue() : null), (C54312bV) (z2 ? c54212bL.A0F.getValue() : null), (C54312bV) (z2 ? c54212bL.A07.getValue() : null), (C54312bV) (z3 ? c54212bL.A0E.getValue() : null), (C54312bV) (z3 ? c54212bL.A0D.getValue() : null), (C54312bV) (this.$shouldApplyMarkdownURLFormatter ? c54212bL.A0B.getValue() : null), (C54312bV) (this.$shouldApplyRawURLFormatter ? c54212bL.A0J.getValue() : null)});
    }
}
