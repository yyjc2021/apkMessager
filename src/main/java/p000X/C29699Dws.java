package p000X;

import android.graphics.RuntimeShader;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dws, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29699Dws extends C0RQ implements Function1 {
    public final /* synthetic */ C45441zC $currentTime;
    public final /* synthetic */ RuntimeShader $shader;
    public final /* synthetic */ C49352Fl $this_render;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29699Dws(RuntimeShader runtimeShader, C45441zC c45441zC, C49352Fl c49352Fl) {
        super(1);
        this.$this_render = c49352Fl;
        this.$currentTime = c45441zC;
        this.$shader = runtimeShader;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
        C0Es c0Es = C0Es.A00;
        c49412FrA0g.A02(new C29980E3v(this.$shader), new Object[]{c0Es});
        C49352Fl.A01(this.$currentTime, c49412FrA0g, new C29997E4m(this.$shader));
        return c0Es;
    }
}
