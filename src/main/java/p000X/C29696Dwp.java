package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Dwp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29696Dwp extends C0RQ implements Function1 {
    public final /* synthetic */ float $translationY;
    public final /* synthetic */ int $visibleYPositionPx;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29696Dwp(int i, float f) {
        super(1);
        this.$visibleYPositionPx = i;
        this.$translationY = f;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return AbstractC22352AkD.A0f(AbstractC22352AkD.A04(this.$visibleYPositionPx + this.$translationY));
    }
}
