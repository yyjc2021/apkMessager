package p000X;

import android.graphics.Color;
import com.facebook.messaging.common.bitmaps.BitmapExtKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class U2B extends C0RQ implements Function1 {
    public final /* synthetic */ int $height;
    public final /* synthetic */ int[] $includedColorsArray;
    public final /* synthetic */ C0CN $maxX;
    public final /* synthetic */ C0CN $maxY;
    public final /* synthetic */ C0CN $minX;
    public final /* synthetic */ C0CN $minY;
    public final /* synthetic */ int[] $outputPixels;
    public final /* synthetic */ int[] $segmentEverythingPixels;
    public final /* synthetic */ int $width;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U2B(C0CN c0cn, C0CN c0cn2, C0CN c0cn3, C0CN c0cn4, int[] iArr, int[] iArr2, int[] iArr3, int i, int i2) {
        super(1);
        this.$height = i;
        this.$width = i2;
        this.$segmentEverythingPixels = iArr;
        this.$includedColorsArray = iArr2;
        this.$outputPixels = iArr3;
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
            boolean zA0J = AbstractC061004r.A0J(this.$includedColorsArray, Color.green(this.$segmentEverythingPixels[i2]));
            int[] iArr = this.$outputPixels;
            if (zA0J) {
                iArr[i2] = BitmapExtKt.A00;
                C0CN c0cn = this.$minX;
                int i3 = c0cn.element;
                int i4 = iA01;
                if (iA01 > i3) {
                    i4 = i3;
                }
                c0cn.element = i4;
                C0CN c0cn2 = this.$maxX;
                int i5 = c0cn2.element;
                int i6 = iA01;
                if (iA01 < i5) {
                    i6 = i5;
                }
                c0cn2.element = i6;
                C0CN c0cn3 = this.$minY;
                int i7 = c0cn3.element;
                int i8 = i;
                if (i > i7) {
                    i8 = i7;
                }
                c0cn3.element = i8;
                C0CN c0cn4 = this.$maxY;
                int i9 = c0cn4.element;
                int i10 = i;
                if (i < i9) {
                    i10 = i9;
                }
                c0cn4.element = i10;
            } else {
                iArr[i2] = BitmapExtKt.A01;
            }
        }
        return C0Es.A00;
    }
}
