package p000X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kor, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43996Kor extends C0RQ implements Function2 {
    public final /* synthetic */ float $reelThumbnailHeight;
    public final /* synthetic */ float $reelThumbnailWidth;
    public final /* synthetic */ Drawable $zeroRatingThumbnailPlaceholder;
    public final /* synthetic */ C38437ILi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43996Kor(Drawable drawable, C38437ILi c38437ILi, float f, float f2) {
        super(2);
        this.$zeroRatingThumbnailPlaceholder = drawable;
        this.this$0 = c38437ILi;
        this.$reelThumbnailHeight = f;
        this.$reelThumbnailWidth = f2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C28550Dce c28550Dce = (C28550Dce) obj2;
        C24750yX.A0G(c28550Dce, 1);
        String str = c28550Dce.A02;
        String str2 = c28550Dce.A03;
        String str3 = c28550Dce.A00;
        String str4 = c28550Dce.A01;
        if (str == null || str2 == null || str3 == null || str4 == null) {
            return null;
        }
        float[] fArr = IQO.A0M;
        Drawable drawable = this.$zeroRatingThumbnailPlaceholder;
        C38437ILi c38437ILi = this.this$0;
        Function1 function1 = c38437ILi.A02;
        int size = c38437ILi.A01.size();
        int iIndexOf = this.this$0.A01.indexOf(c28550Dce);
        float f = this.$reelThumbnailHeight;
        float f2 = this.$reelThumbnailWidth;
        C24750yX.A0G(function1, 6);
        IQO iqo = new IQO();
        iqo.A07 = str;
        iqo.A08 = str2;
        iqo.A04 = drawable;
        iqo.A05 = str3;
        iqo.A06 = str4;
        iqo.A09 = function1;
        iqo.A02 = size;
        iqo.A03 = iIndexOf;
        iqo.A00 = f;
        iqo.A01 = f2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iqo;
    }
}
