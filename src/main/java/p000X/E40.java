package p000X;

import android.graphics.RuntimeShader;
import android.widget.ImageView;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class E40 extends C0RQ implements Function2 {
    public final /* synthetic */ RuntimeShader $shader;
    public final /* synthetic */ C49352Fl $this_render;
    public final /* synthetic */ C25154BrL this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E40(RuntimeShader runtimeShader, C49352Fl c49352Fl, C25154BrL c25154BrL) {
        super(2);
        this.$shader = runtimeShader;
        this.$this_render = c49352Fl;
        this.this$0 = c25154BrL;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        ImageView imageView = (ImageView) obj2;
        C24750yX.A0G(imageView, 1);
        imageView.setImageDrawable(AbstractC22352AkD.A06(-3355444));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setOutlineProvider(new C37260Hm1(this.$this_render, this.this$0, 0));
        imageView.setClipToOutline(true);
        imageView.setAlpha(0.1f);
        this.$shader.setFloatUniform("iResolution", AbstractC22360AkL.A05(this.$this_render, this.this$0.A01), AbstractC22360AkL.A05(this.$this_render, this.this$0.A01));
        return new C2K7(C29693Dwm.A02(imageView, 1));
    }
}
