package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.89F */
/* loaded from: classes5.dex */
public final class C89F {
    public static final C89F A04;
    public static final C89F A05;
    public static final C89F A06;
    public static final C89F A07;
    public static final C89F A08;
    public static final C89F A09;
    public static final C89F A0A;
    public static final C89F A0B;
    public static final C89F A0C;
    public static final C89F A0D;
    public static final C89F A0E;
    public static final C89F A0F;
    public static final C89F A0G;
    public static final C89F A0H;
    public static final C89F A0I;
    public static final C89F A0J;
    public static final C89F A0K;
    public static final C89F A0L;
    public static final C89F A0M;
    public static final C89F A0N;
    public static final C89F A0O;
    public static final C89F A0P;
    public static final C89F A0Q;
    public static final C89F A0R;
    public static final C89F A0S;
    public static final Function2 A0T;
    public static final Function2 A0U;
    public static final Function2 A0V;
    public final Object A00;
    public final Function2 A01;
    public final InterfaceC09800Mt A02;
    public final String A03;

    static {
        C189028vT c189028vT = C189028vT.A00;
        A0V = c189028vT;
        C189018vS c189018vS = C189018vS.A00;
        A0U = c189018vS;
        C189038vU c189038vU = C189038vU.A00;
        A0T = c189038vU;
        Class cls = Boolean.TYPE;
        A05 = new C89F(false, "isBlockingVideo", c189028vT, new C08O(cls));
        A08 = new C89F(false, "isPlayingVideo", c189028vT, new C08O(cls));
        A09 = new C89F(false, "isRemovingVideoPlayer", c189028vT, new C08O(cls));
        A0D = new C89F(false, "willExtendVideo", c189028vT, new C08O(cls));
        A06 = new C89F(false, "isExtendingVideo", c189028vT, new C08O(cls));
        A07 = new C89F(false, "isPlayerControlBlocked", c189028vT, new C08O(cls));
        A0G = new C89F(false, "isPlayerDetached", c189028vT, new C08O(cls));
        A0I = new C89F(false, "needsContextCardSpacing", c189028vT, new C08O(cls));
        A0H = new C89F(false, "isPlayerReleased", c189028vT, new C08O(cls));
        A0J = new C89F(Float.valueOf(-1.0f), "overrideAspectRatio", c189018vS, new C08O(Float.TYPE));
        A0A = new C89F(new long[0], "scrubberDots", c189038vU, new C08O(long[].class));
        Class cls2 = Boolean.TYPE;
        A0B = new C89F(false, "shouldHideHostVideoOverlay", c189028vT, new C08O(cls2));
        A0L = new C89F(false, "shouldHideOrganicDescription", c189028vT, new C08O(cls2));
        A0N = new C89F(false, "shouldHideOrganicHScrollAugment", c189028vT, new C08O(cls2));
        A0K = new C89F(false, "shouldHideAllOrganicMetadata", c189028vT, new C08O(cls2));
        A0M = new C89F(false, "shouldHideOrganicEyebrow", c189028vT, new C08O(cls2));
        A0E = new C89F(Float.valueOf(0.0f), "dynamicBarBackgroundHeightDp", c189018vS, new C08O(Float.TYPE));
        Class cls3 = Boolean.TYPE;
        A0Q = new C89F(false, "shouldShowChevronForSentimentFriendlyBanner", c189028vT, new C08O(cls3));
        A0P = new C89F(false, "shouldShowBannerAboveMetadata", c189028vT, new C08O(cls3));
        A0C = new C89F(false, "shouldStopLoopingHostVideo", c189028vT, new C08O(cls3));
        A04 = new C89F(false, "hasPostRollAd", c189028vT, new C08O(cls3));
        A0R = new C89F(false, "shouldUseFullWidthBanner", c189028vT, new C08O(cls3));
        A0F = new C89F(false, "isInContentAdsBannerOrDeferredCardVisible", c189028vT, new C08O(cls3));
        A0O = new C89F(false, "shouldMoveControllerToFooter", c189028vT, new C08O(cls3));
        A0S = new C89F(false, "shouldUseIntersectFooter", c189028vT, new C08O(cls3));
    }

    public C89F(Object obj, String str, Function2 function2, InterfaceC09800Mt interfaceC09800Mt) {
        this.A03 = str;
        this.A02 = interfaceC09800Mt;
        this.A00 = obj;
        this.A01 = function2;
    }

    public String toString() {
        return this.A03;
    }
}
