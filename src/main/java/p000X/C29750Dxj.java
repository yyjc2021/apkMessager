package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dxj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29750Dxj extends C0RQ implements Function1 {
    public final /* synthetic */ C37521HsG $adapter;
    public final /* synthetic */ boolean $clipChildren;
    public final /* synthetic */ boolean $clipToPadding;
    public final /* synthetic */ boolean $excludeFromIncrementalMount;
    public final /* synthetic */ boolean $horizontalFadingEdgeEnabled;
    public final /* synthetic */ boolean $isBottomFadingEnabled;
    public final /* synthetic */ boolean $isLeftFadingEnabled;
    public final /* synthetic */ boolean $isRightFadingEnabled;
    public final /* synthetic */ boolean $isTopFadingEnabled;
    public final /* synthetic */ C4FK $itemAnimator;
    public final /* synthetic */ List $itemDecorations;
    public final /* synthetic */ InterfaceC88834Ce $itemTouchListener;
    public final /* synthetic */ IEx $layoutConfig;
    public final /* synthetic */ AnonymousClass476 $layoutInfo;
    public final /* synthetic */ int $measureVersion;
    public final /* synthetic */ boolean $nestedScrollingEnabled;
    public final /* synthetic */ Function0 $onRefresh;
    public final /* synthetic */ List $onScrollListeners;
    public final /* synthetic */ int $overScrollMode;
    public final /* synthetic */ C23930BRh $padding;
    public final /* synthetic */ C27557CxW $preparationManager;
    public final /* synthetic */ boolean $pullToRefreshEnabled;
    public final /* synthetic */ C873844v $recyclerEventsController;
    public final /* synthetic */ int $recyclerViewId;
    public final /* synthetic */ int $refreshProgressBarColor;
    public final /* synthetic */ D53 $scroller;
    public final /* synthetic */ AbstractC36968HgI $snapHelper;
    public final /* synthetic */ C37560Hst $stickyHeaderController;
    public final /* synthetic */ C49352Fl $this_CollectionPrimitiveViewMountBehavior;
    public final /* synthetic */ InterfaceC118555i8 $touchInterceptor;
    public final /* synthetic */ boolean $verticalFadingEdgeEnabled;
    public final /* synthetic */ int $scrollBarStyle = 0;
    public final /* synthetic */ int $fadingEdgeLength = 0;
    public final /* synthetic */ Integer $refreshProgressBarBackgroundColor = null;
    public final /* synthetic */ E62 $onBeforeLayoutListener = null;
    public final /* synthetic */ E61 $onAfterLayoutListener = null;
    public final /* synthetic */ E63 $sectionsViewLogger = null;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29750Dxj(C4FK c4fk, InterfaceC88834Ce interfaceC88834Ce, AbstractC36968HgI abstractC36968HgI, C23930BRh c23930BRh, C49352Fl c49352Fl, AnonymousClass476 anonymousClass476, InterfaceC118555i8 interfaceC118555i8, C873844v c873844v, IEx iEx, C27557CxW c27557CxW, C37521HsG c37521HsG, D53 d53, C37560Hst c37560Hst, List list, List list2, Function0 function0, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        super(1);
        this.$this_CollectionPrimitiveViewMountBehavior = c49352Fl;
        this.$excludeFromIncrementalMount = z;
        this.$itemDecorations = list;
        this.$adapter = c37521HsG;
        this.$measureVersion = i;
        this.$clipToPadding = z2;
        this.$padding = c23930BRh;
        this.$clipChildren = z3;
        this.$horizontalFadingEdgeEnabled = z4;
        this.$verticalFadingEdgeEnabled = z5;
        this.$refreshProgressBarColor = i2;
        this.$itemAnimator = c4fk;
        this.$nestedScrollingEnabled = z6;
        this.$isLeftFadingEnabled = z7;
        this.$isRightFadingEnabled = z8;
        this.$isTopFadingEnabled = z9;
        this.$isBottomFadingEnabled = z10;
        this.$recyclerViewId = i3;
        this.$overScrollMode = i4;
        this.$snapHelper = abstractC36968HgI;
        this.$layoutInfo = anonymousClass476;
        this.$layoutConfig = iEx;
        this.$preparationManager = c27557CxW;
        this.$scroller = d53;
        this.$stickyHeaderController = c37560Hst;
        this.$pullToRefreshEnabled = z11;
        this.$onRefresh = function0;
        this.$onScrollListeners = list2;
        this.$touchInterceptor = interfaceC118555i8;
        this.$itemTouchListener = interfaceC88834Ce;
        this.$recyclerEventsController = c873844v;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C49412Fr c49412Fr = (C49412Fr) obj;
        C24750yX.A0G(c49412Fr, 0);
        c49412Fr.A01 = true;
        this.$this_CollectionPrimitiveViewMountBehavior.A00 = this.$excludeFromIncrementalMount;
        List list = this.$itemDecorations;
        C37521HsG c37521HsG = this.$adapter;
        try {
            AbstractC22353AkE.A1R(c49412Fr, "recycler-decorations");
            C22476AmG.A02(c49412Fr, list, c37521HsG, new Object[]{list, c37521HsG}, 14);
            c49412Fr.A00 = null;
            int i = this.$measureVersion;
            boolean z = this.$clipToPadding;
            C23930BRh c23930BRh = this.$padding;
            boolean z2 = this.$clipChildren;
            int i2 = this.$scrollBarStyle;
            boolean z3 = this.$horizontalFadingEdgeEnabled;
            boolean z4 = this.$verticalFadingEdgeEnabled;
            int i3 = this.$fadingEdgeLength;
            Integer num = this.$refreshProgressBarBackgroundColor;
            int i4 = this.$refreshProgressBarColor;
            C4FK c4fk = this.$itemAnimator;
            C49352Fl c49352Fl = this.$this_CollectionPrimitiveViewMountBehavior;
            boolean z5 = this.$nestedScrollingEnabled;
            boolean z6 = this.$isLeftFadingEnabled;
            boolean z7 = this.$isRightFadingEnabled;
            boolean z8 = this.$isTopFadingEnabled;
            boolean z9 = this.$isBottomFadingEnabled;
            int i5 = this.$recyclerViewId;
            int i6 = this.$overScrollMode;
            AbstractC36968HgI abstractC36968HgI = this.$snapHelper;
            try {
                AbstractC22353AkE.A1R(c49412Fr, "recycler-equivalent-mount");
                c49412Fr.A02(new E4N(c4fk, abstractC36968HgI, c23930BRh, c49352Fl, num, i2, i3, i5, i6, i4, z, z2, z5, z3, z4, z6, z7, z8, z9), new Object[]{Integer.valueOf(i), Boolean.valueOf(z), c23930BRh, Boolean.valueOf(z2), Integer.valueOf(i2), Boolean.valueOf(z3), Boolean.valueOf(z4), Integer.valueOf(i3), num, Integer.valueOf(i4), c4fk != null ? c4fk.getClass() : null});
                c49412Fr.A00 = null;
                AnonymousClass476 anonymousClass476 = this.$layoutInfo;
                IEx iEx = this.$layoutConfig;
                AbstractC22353AkE.A1R(c49412Fr, "layout-manager");
                C22476AmG.A02(c49412Fr, anonymousClass476, iEx, new Object[]{anonymousClass476, Boolean.valueOf(iEx.A08), Integer.valueOf(iEx.A02)}, 15);
                c49412Fr.A00 = null;
                C37521HsG c37521HsG2 = this.$adapter;
                AbstractC22353AkE.A1R(c49412Fr, "recycler-adapter");
                AbstractC22355AkG.A1U(c49412Fr, c37521HsG2, new Object[]{c37521HsG2}, 48);
                c49412Fr.A00 = null;
                C27557CxW c27557CxW = this.$preparationManager;
                IEx iEx2 = this.$layoutConfig;
                C37521HsG c37521HsG3 = this.$adapter;
                AbstractC22353AkE.A1R(c49412Fr, "preparation-manager");
                C22476AmG.A02(c49412Fr, c27557CxW, iEx2, new Object[]{c27557CxW, Float.valueOf(iEx2.A00), c37521HsG3}, 16);
                c49412Fr.A00 = null;
                D53 d53 = this.$scroller;
                AnonymousClass476 anonymousClass4762 = this.$layoutInfo;
                C37521HsG c37521HsG4 = this.$adapter;
                AbstractC22353AkE.A1R(c49412Fr, "recycler-scroller");
                c49412Fr.A02(new C22608AoS(4, anonymousClass4762, d53, c37521HsG4), new Object[]{d53, anonymousClass4762});
                c49412Fr.A00 = null;
                C37560Hst c37560Hst = this.$stickyHeaderController;
                AbstractC22353AkE.A1R(c49412Fr, "sticky-header-controller");
                AbstractC22355AkG.A1U(c49412Fr, c37560Hst, new Object[]{c37560Hst}, 49);
                c49412Fr.A00 = null;
                AbstractC22353AkE.A1R(c49412Fr, "recycler-before-layout");
                c49412Fr.A02(C22602AoL.A01(null, 0), new Object[]{null});
                c49412Fr.A00 = null;
                AbstractC22353AkE.A1R(c49412Fr, "recycler-after-layout");
                c49412Fr.A02(C22602AoL.A01(null, 1), new Object[]{null});
                c49412Fr.A00 = null;
                boolean z10 = this.$pullToRefreshEnabled;
                Function0 function0 = this.$onRefresh;
                List list2 = this.$onScrollListeners;
                InterfaceC118555i8 interfaceC118555i8 = this.$touchInterceptor;
                InterfaceC88834Ce interfaceC88834Ce = this.$itemTouchListener;
                AbstractC36968HgI abstractC36968HgI2 = this.$snapHelper;
                C873844v c873844v = this.$recyclerEventsController;
                try {
                    AbstractC22353AkE.A1R(c49412Fr, "recycler-equivalent-bind");
                    c49412Fr.A02(new C60013U3z(0, list2, function0, c873844v, interfaceC88834Ce, abstractC36968HgI2, interfaceC118555i8, null, z10), new Object[]{new Object()});
                    c49412Fr.A00 = null;
                    return C0Es.A00;
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }
}
