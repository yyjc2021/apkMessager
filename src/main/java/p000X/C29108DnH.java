package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.DnH */
/* loaded from: classes6.dex */
public final class C29108DnH extends C0RQ implements Function0 {
    public final /* synthetic */ float $height;
    public final /* synthetic */ String $source;
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ C24891Bn6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29108DnH(C479229a c479229a, C24891Bn6 c24891Bn6, String str, float f) {
        super(0);
        this.this$0 = c24891Bn6;
        this.$this_render = c479229a;
        this.$source = str;
        this.$height = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C24891Bn6 c24891Bn6 = this.this$0;
        C479229a c479229a = this.$this_render;
        String str = this.$source;
        float f = this.$height;
        if (c24891Bn6.A00.A03.ordinal() == 1) {
            return AbstractC165627oS.A0x().Alc(str, AbstractC165637oT.A05(c479229a, f));
        }
        return null;
    }
}
