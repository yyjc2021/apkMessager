package p000X;

import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.view.View;
import kotlin.jvm.functions.Function3;

/* renamed from: X.E4m, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29997E4m extends C0RQ implements Function3 {
    public final /* synthetic */ RuntimeShader $shader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29997E4m(RuntimeShader runtimeShader) {
        super(3);
        this.$shader = runtimeShader;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        C27429Cuw c27429Cuw = (C27429Cuw) obj;
        View view = (View) obj2;
        long jA07 = AnonymousClass001.A07(obj3);
        C24750yX.A0I(c27429Cuw, view);
        this.$shader.setFloatUniform("iTime", (jA07 % 100000) / 1000.0f);
        view.setRenderEffect(RenderEffect.createRuntimeShaderEffect(this.$shader, "background"));
        return c27429Cuw.A00(C29145Dns.A00);
    }
}
