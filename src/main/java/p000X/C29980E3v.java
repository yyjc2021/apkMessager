package p000X;

import android.graphics.RuntimeShader;
import android.view.View;
import kotlin.jvm.functions.Function2;

/* renamed from: X.E3v, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29980E3v extends C0RQ implements Function2 {
    public final /* synthetic */ RuntimeShader $shader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29980E3v(RuntimeShader runtimeShader) {
        super(2);
        this.$shader = runtimeShader;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        View view = (View) obj2;
        C24750yX.A0G(view, 1);
        AbstractC165617oR.A11(view, -3355444);
        view.addOnLayoutChangeListener(new DFM(this.$shader));
        return new C2K7(new C22424AlO(view, 3));
    }
}
