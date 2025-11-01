package p000X;

import com.facebook.messaging.common.bitmaps.BitmapExtKt;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class U2A extends C0RQ implements Function1 {
    public final /* synthetic */ int $height;
    public final /* synthetic */ C0CN $maxX;
    public final /* synthetic */ C0CN $maxY;
    public final /* synthetic */ C0CN $minX;
    public final /* synthetic */ C0CN $minY;
    public final /* synthetic */ Set $outputMaskSet;
    public final /* synthetic */ int[] $outputPixels;
    public final /* synthetic */ int $width;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U2A(Set set, C0CN c0cn, C0CN c0cn2, C0CN c0cn3, C0CN c0cn4, int[] iArr, int i, int i2) {
        super(1);
        this.$height = i;
        this.$width = i2;
        this.$outputMaskSet = set;
        this.$outputPixels = iArr;
        this.$minX = c0cn;
        this.$maxX = c0cn2;
        this.$minY = c0cn3;
        this.$maxY = c0cn4;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int iA01 = AnonymousClass001.A01(obj);
        for (int i = 0; i < this.$height; i++) {
            int i2 = (this.$width * i) + iA01;
            if (this.$outputMaskSet.contains(Long.valueOf(i2))) {
                this.$outputPixels[i2] = BitmapExtKt.A00;
                C0CN c0cn = this.$minX;
                c0cn.element = Math.min(c0cn.element, iA01);
                C0CN c0cn2 = this.$maxX;
                c0cn2.element = Math.max(c0cn2.element, iA01);
                C0CN c0cn3 = this.$minY;
                c0cn3.element = Math.min(c0cn3.element, i);
                C0CN c0cn4 = this.$maxY;
                c0cn4.element = Math.max(c0cn4.element, i);
            }
        }
        return C0Es.A00;
    }
}
