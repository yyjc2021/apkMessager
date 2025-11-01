package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.AZf */
/* loaded from: classes5.dex */
public final class C21744AZf extends C0RQ implements Function1 {
    public final /* synthetic */ int $height;
    public final /* synthetic */ boolean $needsCentering;
    public final /* synthetic */ boolean $shouldCropToFit;
    public final /* synthetic */ int $width;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21744AZf(int i, int i2, boolean z, boolean z2) {
        super(1);
        this.$width = i;
        this.$height = i2;
        this.$needsCentering = z;
        this.$shouldCropToFit = z2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        AbstractC165617oR.A0b(obj).Cdr(this.$width, this.$height, this.$needsCentering, this.$shouldCropToFit);
        return C0Es.A00;
    }
}
