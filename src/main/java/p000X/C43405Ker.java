package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ker, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43405Ker extends C0RQ implements Function0 {
    public final /* synthetic */ EnumC44251wz $crossAxisWrapMode;
    public final /* synthetic */ boolean $enableItemPrefetch;
    public final /* synthetic */ int $gapStrategy;
    public final /* synthetic */ boolean $isCircular;
    public final /* synthetic */ int $itemViewCacheSize;
    public final /* synthetic */ boolean $mainAxisWrapContent;
    public final /* synthetic */ int $orientation;
    public final /* synthetic */ float $rangeRatio;
    public final /* synthetic */ boolean $reverseLayout;
    public final /* synthetic */ AbstractC36968HgI $snapHelper;
    public final /* synthetic */ int $snapMode;
    public final /* synthetic */ int $spanCount;
    public final /* synthetic */ boolean $stackFromEnd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43405Ker(AbstractC36968HgI abstractC36968HgI, EnumC44251wz enumC44251wz, float f, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        super(0);
        this.$mainAxisWrapContent = z;
        this.$crossAxisWrapMode = enumC44251wz;
        this.$snapHelper = abstractC36968HgI;
        this.$snapMode = i;
        this.$rangeRatio = f;
        this.$enableItemPrefetch = z2;
        this.$itemViewCacheSize = i2;
        this.$orientation = i3;
        this.$reverseLayout = z3;
        this.$stackFromEnd = z4;
        this.$spanCount = i4;
        this.$gapStrategy = i5;
        this.$isCircular = z5;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z = this.$mainAxisWrapContent;
        EnumC44251wz enumC44251wz = this.$crossAxisWrapMode;
        AbstractC36968HgI abstractC36968HgI = this.$snapHelper;
        int i = this.$snapMode;
        float f = this.$rangeRatio;
        boolean z2 = this.$enableItemPrefetch;
        int i2 = this.$itemViewCacheSize;
        int i3 = this.$orientation;
        boolean z3 = this.$reverseLayout;
        boolean z4 = this.$stackFromEnd;
        int i4 = this.$spanCount;
        int i5 = this.$gapStrategy;
        boolean z5 = this.$isCircular;
        C24750yX.A0G(enumC44251wz, 2);
        IEx iEx = new IEx();
        iEx.A0A = z;
        iEx.A07 = enumC44251wz;
        iEx.A06 = abstractC36968HgI;
        iEx.A04 = i;
        iEx.A00 = f;
        iEx.A08 = z2;
        iEx.A02 = i2;
        iEx.A03 = i3;
        iEx.A0B = z3;
        iEx.A0C = z4;
        iEx.A05 = i4;
        iEx.A01 = i5;
        iEx.A09 = z5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iEx;
    }
}
