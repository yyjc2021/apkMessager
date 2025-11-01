package p000X;

import android.graphics.RuntimeShader;
import android.widget.ImageView;
import kotlin.jvm.functions.Function2;

/* renamed from: X.E3y, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29983E3y extends C0RQ implements Function2 {
    public final /* synthetic */ RuntimeShader $shader;
    public final /* synthetic */ C25003Bou this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29983E3y(RuntimeShader runtimeShader, C25003Bou c25003Bou) {
        super(2);
        this.$shader = runtimeShader;
        this.this$0 = c25003Bou;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        ImageView imageView = (ImageView) obj2;
        C24750yX.A0G(imageView, 1);
        imageView.setImageDrawable(AbstractC22352AkD.A06(-3355444));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setOutlineProvider(new C22796Aro(this.this$0, 2));
        imageView.setClipToOutline(true);
        RuntimeShader runtimeShader = this.$shader;
        C25003Bou c25003Bou = this.this$0;
        runtimeShader.setFloatUniform("iResolution", c25003Bou.A02, c25003Bou.A01);
        return new C2K7(new C22462Am2(imageView, 39));
    }
}
