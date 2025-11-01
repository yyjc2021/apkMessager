package p000X;

import android.graphics.RuntimeShader;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dx3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29710Dx3 extends C0RQ implements Function1 {
    public final /* synthetic */ C45441zC $currentTime;
    public final /* synthetic */ RuntimeShader $shader;
    public final /* synthetic */ C49352Fl $this_render;
    public final /* synthetic */ C25154BrL this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29710Dx3(RuntimeShader runtimeShader, C45441zC c45441zC, C49352Fl c49352Fl, C25154BrL c25154BrL) {
        super(1);
        this.$this_render = c49352Fl;
        this.$currentTime = c45441zC;
        this.$shader = runtimeShader;
        this.this$0 = c25154BrL;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
        C0Es c0Es = C0Es.A00;
        c49412FrA0g.A02(new E40(this.$shader, this.$this_render, this.this$0), new Object[]{c0Es});
        C49352Fl.A01(this.$currentTime, c49412FrA0g, new C29998E4n(this.$shader));
        return c0Es;
    }
}
