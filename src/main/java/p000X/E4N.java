package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class E4N extends C0RQ implements Function2 {
    public final /* synthetic */ boolean $clipChildren;
    public final /* synthetic */ boolean $clipToPadding;
    public final /* synthetic */ int $fadingEdgeLength;
    public final /* synthetic */ boolean $horizontalFadingEdgeEnabled;
    public final /* synthetic */ boolean $isBottomFadingEnabled;
    public final /* synthetic */ boolean $isLeftFadingEnabled;
    public final /* synthetic */ boolean $isRightFadingEnabled;
    public final /* synthetic */ boolean $isTopFadingEnabled;
    public final /* synthetic */ C4FK $itemAnimator;
    public final /* synthetic */ boolean $nestedScrollingEnabled;
    public final /* synthetic */ int $overScrollMode;
    public final /* synthetic */ C23930BRh $padding;
    public final /* synthetic */ int $recyclerViewId;
    public final /* synthetic */ Integer $refreshProgressBarBackgroundColor;
    public final /* synthetic */ int $refreshProgressBarColor;
    public final /* synthetic */ int $scrollBarStyle;
    public final /* synthetic */ AbstractC36968HgI $snapHelper;
    public final /* synthetic */ C49352Fl $this_CollectionPrimitiveViewMountBehavior;
    public final /* synthetic */ boolean $verticalFadingEdgeEnabled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E4N(C4FK c4fk, AbstractC36968HgI abstractC36968HgI, C23930BRh c23930BRh, C49352Fl c49352Fl, Integer num, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        super(2);
        this.$this_CollectionPrimitiveViewMountBehavior = c49352Fl;
        this.$clipToPadding = z;
        this.$padding = c23930BRh;
        this.$clipChildren = z2;
        this.$nestedScrollingEnabled = z3;
        this.$scrollBarStyle = i;
        this.$horizontalFadingEdgeEnabled = z4;
        this.$verticalFadingEdgeEnabled = z5;
        this.$isLeftFadingEnabled = z6;
        this.$isRightFadingEnabled = z7;
        this.$isTopFadingEnabled = z8;
        this.$isBottomFadingEnabled = z9;
        this.$fadingEdgeLength = i2;
        this.$recyclerViewId = i3;
        this.$overScrollMode = i4;
        this.$refreshProgressBarBackgroundColor = num;
        this.$refreshProgressBarColor = i5;
        this.$itemAnimator = c4fk;
        this.$snapHelper = abstractC36968HgI;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C45251ym c45251ym = (C45251ym) obj2;
        boolean zA0V = C24750yX.A0V(obj, c45251ym);
        C49352Fl c49352Fl = this.$this_CollectionPrimitiveViewMountBehavior;
        boolean z = this.$clipToPadding;
        C23930BRh c23930BRh = this.$padding;
        int i = c23930BRh.A03;
        int i2 = c23930BRh.A04;
        int i3 = c23930BRh.A01;
        int i4 = c23930BRh.A00;
        boolean z2 = this.$clipChildren;
        boolean z3 = this.$nestedScrollingEnabled;
        int i5 = this.$scrollBarStyle;
        boolean z4 = this.$horizontalFadingEdgeEnabled;
        boolean z5 = this.$verticalFadingEdgeEnabled;
        boolean z6 = this.$isLeftFadingEnabled;
        boolean z7 = this.$isRightFadingEnabled;
        boolean z8 = this.$isTopFadingEnabled;
        boolean z9 = this.$isBottomFadingEnabled;
        int i6 = this.$fadingEdgeLength;
        int i7 = this.$recyclerViewId;
        int i8 = this.$overScrollMode;
        C2TZ.A01(null, this.$itemAnimator, c49352Fl, c45251ym, "", this.$refreshProgressBarBackgroundColor, i, i2, i3, i4, i5, i6, i7, i8, this.$refreshProgressBarColor, zA0V, z, z2, z3, z4, z5, z6, z7, z8, z9);
        return new C2K7(new L8D(19, this.$refreshProgressBarBackgroundColor, c45251ym, this.$snapHelper));
    }
}
