package p000X;

import android.graphics.RuntimeShader;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dww */
/* loaded from: classes6.dex */
public final class C29703Dww extends C0RQ implements Function1 {
    public final /* synthetic */ RuntimeShader $shader;
    public final /* synthetic */ C49352Fl $this_render;
    public final /* synthetic */ C25003Bou this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29703Dww(RuntimeShader runtimeShader, C49352Fl c49352Fl, C25003Bou c25003Bou) {
        super(1);
        this.$this_render = c49352Fl;
        this.this$0 = c25003Bou;
        this.$shader = runtimeShader;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
        C0Es c0Es = C0Es.A00;
        c49412FrA0g.A02(new C29983E3y(this.$shader, this.this$0), new Object[]{c0Es});
        C49352Fl.A01(this.this$0.A03, c49412FrA0g, E50.A00);
        C49352Fl.A01(this.this$0.A04, c49412FrA0g, new C30000E4p(this.$shader));
        return c0Es;
    }
}
