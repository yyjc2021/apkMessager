package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.KeJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43371KeJ extends C0RQ implements Function0 {
    public final /* synthetic */ float $reelThumbnailWidth;
    public final /* synthetic */ long $sizeConstraints;
    public final /* synthetic */ C81583qW $this_RenderWithConstraints;
    public final /* synthetic */ C38437ILi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43371KeJ(C81583qW c81583qW, C38437ILi c38437ILi, float f, long j) {
        super(0);
        this.this$0 = c38437ILi;
        this.$this_RenderWithConstraints = c81583qW;
        this.$reelThumbnailWidth = f;
        this.$sizeConstraints = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        float size;
        C38437ILi c38437ILi = this.this$0;
        C81583qW c81583qW = this.$this_RenderWithConstraints;
        float f = this.$reelThumbnailWidth;
        int iA01 = C49502Gb.A01(this.$sizeConstraints);
        if (c38437ILi.A01.isEmpty()) {
            size = 0.0f;
        } else {
            size = (f * r1.size()) + ((r1.size() * 4.0f) - 1.0f) + 48.0f;
            float fA00 = AbstractC480329m.A01(c81583qW).A00(iA01);
            if (size > fA00) {
                size = fA00;
            }
        }
        return Float.valueOf(size);
    }
}
