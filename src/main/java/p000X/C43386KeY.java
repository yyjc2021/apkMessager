package p000X;

import android.graphics.Canvas;
import android.graphics.RadialGradient;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KeY */
/* loaded from: classes8.dex */
public final class C43386KeY extends C0RQ implements Function0 {
    public final /* synthetic */ Canvas $canvas;
    public final /* synthetic */ float $cx;
    public final /* synthetic */ float $cy;
    public final /* synthetic */ float $scaleX;
    public final /* synthetic */ float $scaleY;
    public final /* synthetic */ AbstractC37241HlX this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43386KeY(Canvas canvas, AbstractC37241HlX abstractC37241HlX, float f, float f2, float f3, float f4) {
        super(0);
        this.$canvas = canvas;
        this.$cx = f;
        this.$cy = f2;
        this.$scaleX = f3;
        this.$scaleY = f4;
        this.this$0 = abstractC37241HlX;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        this.$canvas.translate(this.$cx, this.$cy);
        this.$canvas.scale(this.$scaleX, this.$scaleY);
        Canvas canvas = this.$canvas;
        AbstractC37241HlX abstractC37241HlX = this.this$0;
        RadialGradient radialGradient = AbstractC37241HlX.A0R;
        canvas.drawCircle(0.0f, 0.0f, 100.0f, abstractC37241HlX.A08);
        return C0Es.A00;
    }
}
