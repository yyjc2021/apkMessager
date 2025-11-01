package p000X;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KeQ */
/* loaded from: classes8.dex */
public final class C43378KeQ extends C0RQ implements Function0 {
    public final /* synthetic */ float $baselineEccentricity;
    public final /* synthetic */ Canvas $canvas;
    public final /* synthetic */ float $centerX;
    public final /* synthetic */ float $centerY;
    public final /* synthetic */ AbstractC37238Hl8 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43378KeQ(Canvas canvas, AbstractC37238Hl8 abstractC37238Hl8, float f, float f2, float f3) {
        super(0);
        this.$canvas = canvas;
        this.$centerX = f;
        this.$centerY = f2;
        this.this$0 = abstractC37238Hl8;
        this.$baselineEccentricity = f3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        this.$canvas.translate(this.$centerX, this.$centerY);
        Canvas canvas = this.$canvas;
        AbstractC37238Hl8 abstractC37238Hl8 = this.this$0;
        int[] iArr = AbstractC37238Hl8.A0d;
        float f = abstractC37238Hl8.A00;
        canvas.scale(f, f, 0.0f, 0.0f);
        this.$canvas.clipOutPath(this.this$0.A0L);
        this.this$0.A0H.setScale(2.3f, 2.3f, 0.0f, 0.0f);
        this.this$0.A0H.preTranslate(-50.0f, -50.0f);
        AbstractC37238Hl8 abstractC37238Hl82 = this.this$0;
        LinearGradient linearGradient = abstractC37238Hl82.A0G;
        if (linearGradient != null) {
            linearGradient.setLocalMatrix(abstractC37238Hl82.A0H);
        }
        AbstractC37238Hl8 abstractC37238Hl83 = this.this$0;
        abstractC37238Hl83.A0J.setShader(abstractC37238Hl83.A0G);
        Canvas canvas2 = this.$canvas;
        C43374KeM c43374KeM = new C43374KeM(canvas2, this.this$0, this.$baselineEccentricity, 1);
        AbstractC36437HSs.A1C(canvas2);
        c43374KeM.invoke();
        canvas2.restore();
        Canvas canvas3 = this.$canvas;
        C43374KeM c43374KeM2 = new C43374KeM(canvas3, this.this$0, this.$baselineEccentricity, 2);
        AbstractC36437HSs.A1C(canvas3);
        c43374KeM2.invoke();
        canvas3.restore();
        Canvas canvas4 = this.$canvas;
        C43374KeM c43374KeM3 = new C43374KeM(canvas4, this.this$0, this.$baselineEccentricity, 3);
        AbstractC36437HSs.A1C(canvas4);
        c43374KeM3.invoke();
        canvas4.restore();
        Canvas canvas5 = this.$canvas;
        C43751KkZ c43751KkZA00 = C43751KkZ.A00(canvas5, this.this$0, 23);
        AbstractC36437HSs.A1C(canvas5);
        c43751KkZA00.invoke();
        canvas5.restore();
        Canvas canvas6 = this.$canvas;
        C43751KkZ c43751KkZA002 = C43751KkZ.A00(canvas6, this.this$0, 24);
        AbstractC36437HSs.A1C(canvas6);
        c43751KkZA002.invoke();
        canvas6.restore();
        return C0Es.A00;
    }
}
