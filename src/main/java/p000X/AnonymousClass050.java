package p000X;

import android.os.Looper;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.litho.ComponentTree;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.secure.strictmodedi.StrictModeDI;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.050 */
/* loaded from: classes.dex */
public final class AnonymousClass050 {
    public static int DEFAULT_BACKGROUND_THREAD_PRIORITY = 5;
    public static final int DEFAULT_CHANGE_SET_THREAD_PRIORITY = 0;
    public static final boolean USE_INCREMENTAL_MOUNT_HELPER = true;
    public static boolean bindOnSameComponentTree = true;
    public static boolean boostPerfLayoutStateFuture = false;
    public static int collectionLayoutHandlerPoolActiveSize = 2;
    public static int collectionLayoutHandlerPoolSize = 5;
    public static int collectionLayoutHandlerPriority = 5;
    public static boolean computeRangeOnSyncLayout = false;
    public static InterfaceC44258Ktf customLayoutHandlerProvider = null;
    public static boolean customPoolScopesEnabled = false;
    public static boolean disableReleaseComponentTreeInRecyclerBinder = false;
    public static boolean enableCollectionLayoutHandlerProvider = false;
    public static boolean enableComputeLayoutAsyncAfterInsertion = true;
    public static boolean enableDynamicPoolSize = false;
    public static boolean enableFixForDisappearTransitionInRecyclerBinder = false;
    public static boolean enableFixForStickyHeader = false;
    public static boolean enableFixForTextEllipsisOffset = true;
    public static boolean enableKeyboardNavigationForHScroll = false;
    public static boolean enableLoggingForInvalidAspectRatio = false;
    public static boolean enableNewHandleTouchForSpansMethod = false;
    public static boolean enablePreventPriorityResetWhenExternallyModified = false;
    public static boolean enableRaisePriorityToMain = false;
    public static boolean enableThreadTracingStacktrace = false;
    public static boolean forceEnableTransitionsForInstrumentationTests = false;
    public static int hostComponentPoolSize = 30;
    public static boolean initStickyHeaderInLayoutWhenComponentTreeIsNull = false;
    public static boolean isAnimationDisabled = false;
    public static boolean isEndToEndTestRun = false;
    public static boolean isEventHandlerRebindLoggingEnabled = false;
    public static boolean isYogaFlexBasisFixEnabled = true;
    public static boolean isZeroAlphaLoggingEnabled = false;
    public static int overlappingRenderingViewSizeLimit = Integer.MAX_VALUE;
    public static int partialAlphaWarningSizeThresold = Integer.MAX_VALUE;
    public static SZL perfBoosterFactory = null;
    public static boolean reduceMemorySpikeDataDiffSection = false;
    public static boolean reduceMemorySpikeGetUri = false;
    public static boolean reduceMemorySpikeUserSession = false;
    public static boolean runLooperPrepareForLayoutThreadFactory = true;
    public static boolean shouldCompareCommonPropsInIsEquivalentTo;
    public static boolean shouldCompareRootCommonPropsInSingleComponentSection;
    public static boolean shouldOverrideHasTransientState;
    public static boolean usePrimitiveText;
    public static boolean usePrimitiveTextInput;
    public static boolean useSafeSpanEndInTextInputSpec;
    public static boolean useTextWithSpansForMeasure;
    public boolean A00;
    public final C4MR A01;
    public final C77983jn A02;
    public final AbstractC77993jo A03;
    public final AbstractC63052tF A04;
    public final Integer A05;
    public final Integer A06;
    public final Integer A07;
    public final Integer A08;
    public final String A09;
    public final Function1 A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;
    public final boolean A0Y;
    public final boolean A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public static final AnonymousClass051 Companion = new AnonymousClass051();
    public static AnonymousClass050 defaultInstance = new AnonymousClass050(null, null, null, null, null, null, null, null, null, null, null, null, null, -1, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);

    static {
        isEndToEndTestRun = System.getProperty("IS_TESTING") != null;
        isAnimationDisabled = "true".equals(System.getProperty("litho.animation.disabled"));
        customLayoutHandlerProvider = new InterfaceC44258Ktf() { // from class: X.3RE
            @Override // p000X.InterfaceC44258Ktf
            public InterfaceC873444p BBV() {
                Looper looperA00 = ComponentTree.A00();
                C24750yX.A0G(looperA00, 1);
                return new HandlerC44511xU(looperA00);
            }
        };
    }

    public static final AnonymousClass050 A01(C4MR c4mr, C77983jn c77983jn, AbstractC77993jo abstractC77993jo, AbstractC63052tF abstractC63052tF, Integer num, Integer num2, Integer num3, Integer num4, String str, Function1 function1, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27) {
        C24750yX.A0G(abstractC63052tF, 6);
        C24750yX.A0G(c4mr, 8);
        C24750yX.A0G(num2, 20);
        C24750yX.A0G(num3, 27);
        C24750yX.A0G(num4, 31);
        return new AnonymousClass050(c4mr, c77983jn, abstractC77993jo, abstractC63052tF, num, num2, num3, num4, str, function1, z, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, z15, z16, z17, z18, z19, z20, z21, z22, z23, z24, z25, z26, z27);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnonymousClass050) {
                AnonymousClass050 anonymousClass050 = (AnonymousClass050) obj;
                if (this.A0S != anonymousClass050.A0S || this.A0W != anonymousClass050.A0W || this.A0b != anonymousClass050.A0b || !C24750yX.areEqual(this.A02, anonymousClass050.A02) || this.A0B != anonymousClass050.A0B || this.A0O != anonymousClass050.A0O || !C24750yX.areEqual(this.A04, anonymousClass050.A04) || this.A0a != anonymousClass050.A0a || !C24750yX.areEqual(this.A01, anonymousClass050.A01) || !C24750yX.areEqual(this.A03, anonymousClass050.A03) || !C24750yX.areEqual(this.A09, anonymousClass050.A09) || this.A06 != anonymousClass050.A06 || this.A00 != anonymousClass050.A00 || this.A0G != anonymousClass050.A0G || this.A0M != anonymousClass050.A0M || this.A0E != anonymousClass050.A0E || this.A0K != anonymousClass050.A0K || this.A0C != anonymousClass050.A0C || this.A0V != anonymousClass050.A0V || this.A07 != anonymousClass050.A07 || this.A0H != anonymousClass050.A0H || !C24750yX.areEqual(this.A0A, anonymousClass050.A0A) || this.A0Y != anonymousClass050.A0Y || this.A0R != anonymousClass050.A0R || this.A0I != anonymousClass050.A0I || this.A05 != anonymousClass050.A05 || this.A0P != anonymousClass050.A0P || this.A0X != anonymousClass050.A0X || this.A0N != anonymousClass050.A0N || this.A08 != anonymousClass050.A08 || this.A0D != anonymousClass050.A0D || this.A0Q != anonymousClass050.A0Q || this.A0U != anonymousClass050.A0U || this.A0J != anonymousClass050.A0J || this.A0F != anonymousClass050.A0F || this.A0Z != anonymousClass050.A0Z || this.A0L != anonymousClass050.A0L) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode;
        String str;
        int i = (((((this.A0S ? 1231 : 1237) * 31) + (this.A0W ? 1231 : 1237)) * 31) + (this.A0b ? 1231 : 1237)) * 31;
        C77983jn c77983jn = this.A02;
        int iHashCode2 = (((((((((((i + (c77983jn == null ? 0 : c77983jn.hashCode())) * 31) + (this.A0B ? 1231 : 1237)) * 31) + (this.A0O ? 1231 : 1237)) * 31) + this.A04.hashCode()) * 31) + (this.A0a ? 1231 : 1237)) * 31) + this.A01.hashCode()) * 31;
        AbstractC77993jo abstractC77993jo = this.A03;
        int iHashCode3 = (iHashCode2 + (abstractC77993jo == null ? 0 : abstractC77993jo.hashCode())) * 31;
        String str2 = this.A09;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.A06;
        if (num == null) {
            iHashCode = 0;
        } else {
            int iIntValue = num.intValue();
            iHashCode = (1 != iIntValue ? "LOG" : "CRASH").hashCode() + iIntValue;
        }
        int i2 = (((((((((((((((iHashCode4 + iHashCode) * 31 * 31) + (this.A00 ? 1231 : 1237)) * 31) + (this.A0G ? 1231 : 1237)) * 31) + (this.A0M ? 1231 : 1237)) * 31) + (this.A0E ? 1231 : 1237)) * 31) + (this.A0K ? 1231 : 1237)) * 31) + (this.A0C ? 1231 : 1237)) * 31) + (this.A0V ? 1231 : 1237)) * 31;
        int iIntValue2 = this.A07.intValue();
        int iHashCode5 = (((i2 + (1 != iIntValue2 ? "SPLIT_BINDERS" : "DEFAULT").hashCode() + iIntValue2) * 31) + (this.A0H ? 1231 : 1237)) * 31 * 31;
        Function1 function1 = this.A0A;
        int iHashCode6 = (((((((iHashCode5 + (function1 != null ? function1.hashCode() : 0)) * 31) + (this.A0Y ? 1231 : 1237)) * 31) + (this.A0R ? 1231 : 1237)) * 31) + (this.A0I ? 1231 : 1237)) * 31;
        int iIntValue3 = this.A05.intValue();
        switch (iIntValue3) {
            case 1:
                str = "LAYOUT_SPECS";
                break;
            case 2:
                str = "SPECS";
                break;
            default:
                str = "DEFAULT";
                break;
        }
        int iHashCode7 = (((((((iHashCode6 + str.hashCode() + iIntValue3) * 31) + (this.A0P ? 1231 : 1237)) * 31) + (this.A0X ? 1231 : 1237)) * 31) + (this.A0N ? 1231 : 1237)) * 31;
        int iIntValue4 = this.A08.intValue();
        return ((((((((((((((iHashCode7 + (1 != iIntValue4 ? "LOG" : "CRASH").hashCode() + iIntValue4) * 31) + (this.A0D ? 1231 : 1237)) * 31) + (this.A0Q ? 1231 : 1237)) * 31) + (this.A0U ? 1231 : 1237)) * 31) + (this.A0J ? 1231 : 1237)) * 31) + (this.A0F ? 1231 : 1237)) * 31) + (this.A0Z ? 1231 : 1237)) * 31) + (this.A0L ? 1231 : 1237);
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ComponentsConfiguration(shouldAddHostViewForRootComponent=");
        sbA0k.append(this.A0S);
        sbA0k.append(", useIncrementalMountGapWorker=");
        sbA0k.append(this.A0W);
        sbA0k.append(", shouldDisableBgFgOutputs=");
        sbA0k.append(this.A0b);
        sbA0k.append(", preAllocationHandler=");
        sbA0k.append(this.A02);
        sbA0k.append(", avoidRedundantPreAllocations=");
        sbA0k.append(this.A0B);
        sbA0k.append(", incrementalMountEnabled=");
        sbA0k.append(this.A0O);
        sbA0k.append(", componentHostPoolingPolicy=");
        sbA0k.append(this.A04);
        sbA0k.append(", visibilityProcessingEnabled=");
        sbA0k.append(this.A0a);
        sbA0k.append(", errorEventHandler=");
        sbA0k.append(this.A01);
        sbA0k.append(", componentsLogger=");
        sbA0k.append(this.A03);
        sbA0k.append(", logTag=");
        sbA0k.append(this.A09);
        sbA0k.append(", componentHostInvalidModificationPolicy=");
        Integer num = this.A06;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "LOG" : "CRASH" : StrictModeDI.empty);
        sbA0k.append(", debugEventListener=");
        sbA0k.append((Object) null);
        sbA0k.append(", enablePreAllocationSameThreadCheck=");
        sbA0k.append(this.A00);
        sbA0k.append(", enableDefaultLifecycleOwnerAsFragmentOrActivity=");
        sbA0k.append(this.A0G);
        sbA0k.append(", enableSetLifecycleOwnerTreePropApi=");
        sbA0k.append(this.A0M);
        sbA0k.append(", enableCheckVisibilityAggregated=");
        sbA0k.append(this.A0E);
        sbA0k.append(", enableInitStateForAOSPLithoVisibilityEventsController=");
        sbA0k.append(this.A0K);
        sbA0k.append(", cloneStateListAnimators=");
        sbA0k.append(this.A0C);
        sbA0k.append(", useDefaultItemAnimatorInLazyCollections=");
        sbA0k.append(this.A0V);
        sbA0k.append(", primitiveRecyclerBinderStrategy=");
        sbA0k.append(1 - this.A07.intValue() != 0 ? "SPLIT_BINDERS" : "DEFAULT");
        sbA0k.append(", enableFixForIM=");
        sbA0k.append(this.A0H);
        sbA0k.append(", visibilityBoundsTransformer=");
        sbA0k.append((Object) null);
        sbA0k.append(", sectionsRecyclerViewOnCreateHandler=");
        sbA0k.append(this.A0A);
        sbA0k.append(", useStableIdsInRecyclerBinder=");
        sbA0k.append(this.A0Y);
        sbA0k.append(", performExactSameSpecsCheck=");
        sbA0k.append(this.A0R);
        sbA0k.append(", enableHostWillNotDraw=");
        sbA0k.append(this.A0I);
        sbA0k.append(", componentEqualityMode=");
        switch (this.A05.intValue()) {
            case 1:
                str = "LAYOUT_SPECS";
                break;
            case 2:
                str = "SPECS";
                break;
            default:
                str = "DEFAULT";
                break;
        }
        sbA0k.append(str);
        sbA0k.append(", isHostViewAttributesCleanUpEnabled=");
        sbA0k.append(this.A0P);
        sbA0k.append(", useSeparateCommittedTreeState=");
        sbA0k.append(this.A0X);
        sbA0k.append(", enableStateReadTracking=");
        sbA0k.append(this.A0N);
        sbA0k.append(", stateReadViolationPolicy=");
        sbA0k.append(1 - this.A08.intValue() != 0 ? "LOG" : "CRASH");
        sbA0k.append(", detachStateIdFromValue=");
        sbA0k.append(this.A0D);
        sbA0k.append(", logRecursiveStateProviderScope=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", useContextualEffectHandler=");
        sbA0k.append(this.A0U);
        sbA0k.append(", enableIMHelperForViewPager2=");
        sbA0k.append(this.A0J);
        sbA0k.append(", enableChildClipping=");
        sbA0k.append(this.A0F);
        sbA0k.append(", useStateForCachedValues=");
        sbA0k.append(this.A0Z);
        sbA0k.append(", enableNewCollection=");
        sbA0k.append(this.A0L);
        return AnonymousClass001.A0g(sbA0k, ')');
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AnonymousClass050(C4MR c4mr, C77983jn c77983jn, AbstractC77993jo abstractC77993jo, AbstractC63052tF abstractC63052tF, Integer num, Integer num2, Integer num3, Integer num4, String str, Function1 function1, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27) {
        boolean z28;
        this.A0S = z;
        this.A0W = z2;
        this.A0b = z3;
        this.A02 = c77983jn;
        this.A0B = z4;
        this.A0O = z5;
        this.A04 = abstractC63052tF;
        this.A0a = z6;
        this.A01 = c4mr;
        this.A03 = abstractC77993jo;
        this.A09 = str;
        this.A06 = num;
        this.A00 = z7;
        this.A0G = z8;
        this.A0M = z9;
        this.A0E = z10;
        this.A0K = z11;
        this.A0C = z12;
        this.A0V = z13;
        this.A07 = num2;
        this.A0H = z14;
        this.A0A = function1;
        this.A0Y = z15;
        this.A0R = z16;
        this.A0I = z17;
        this.A05 = num3;
        this.A0P = z18;
        this.A0X = z19;
        this.A0N = z20;
        this.A08 = num4;
        this.A0D = z21;
        this.A0Q = z22;
        this.A0U = z23;
        this.A0J = z24;
        this.A0F = z25;
        this.A0Z = z26;
        this.A0L = z27;
        if (!z) {
            z28 = z3;
        }
        this.A0T = z28;
    }

    public static /* synthetic */ AnonymousClass050 A00(C4MR c4mr, AnonymousClass050 anonymousClass050, C77983jn c77983jn, AbstractC77993jo abstractC77993jo, AbstractC63052tF abstractC63052tF, Integer num, Integer num2, Integer num3, Integer num4, String str, Function1 function1, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26) {
        boolean z27 = z26;
        boolean z28 = z25;
        boolean z29 = z24;
        boolean z30 = z23;
        Integer num5 = num4;
        Integer num6 = num;
        boolean z31 = z21;
        String str2 = str;
        boolean z32 = z5;
        boolean z33 = z6;
        AbstractC63052tF abstractC63052tF2 = abstractC63052tF;
        AbstractC77993jo abstractC77993jo2 = abstractC77993jo;
        boolean z34 = z4;
        boolean z35 = z9;
        boolean z36 = z3;
        C77983jn c77983jn2 = c77983jn;
        boolean z37 = z19;
        boolean z38 = z2;
        boolean z39 = z17;
        boolean z40 = z;
        boolean z41 = z14;
        boolean z42 = z10;
        boolean z43 = z11;
        boolean z44 = z16;
        boolean z45 = z20;
        Integer num7 = num2;
        boolean z46 = z22;
        boolean z47 = z13;
        Function1 function12 = function1;
        boolean z48 = z12;
        boolean z49 = z15;
        boolean z50 = z7;
        Integer num8 = num3;
        boolean z51 = z18;
        boolean z52 = z8;
        if ((i & 1) != 0) {
            z40 = anonymousClass050.A0S;
        }
        boolean z53 = anonymousClass050.A0W;
        if ((i & 4) != 0) {
            z38 = anonymousClass050.A0b;
        }
        if ((i & 8) != 0) {
            c77983jn2 = anonymousClass050.A02;
        }
        if ((i & 16) != 0) {
            z36 = anonymousClass050.A0B;
        }
        if ((i & 32) != 0) {
            z34 = anonymousClass050.A0O;
        }
        if ((i & 64) != 0) {
            abstractC63052tF2 = anonymousClass050.A04;
        }
        if ((i & 128) != 0) {
            z32 = anonymousClass050.A0a;
        }
        if ((i & 256) != 0) {
            c4mr = anonymousClass050.A01;
        }
        if ((i & 512) != 0) {
            abstractC77993jo2 = anonymousClass050.A03;
        }
        if ((i & 1024) != 0) {
            str2 = anonymousClass050.A09;
        }
        if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            num6 = anonymousClass050.A06;
        }
        if ((i & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
            z33 = anonymousClass050.A00;
        }
        if ((i & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
            z50 = anonymousClass050.A0G;
        }
        if ((i & Constants.LOAD_RESULT_PGO) != 0) {
            z52 = anonymousClass050.A0M;
        }
        if ((i & 65536) != 0) {
            z35 = anonymousClass050.A0E;
        }
        if ((i & 131072) != 0) {
            z42 = anonymousClass050.A0K;
        }
        if ((i & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
            z43 = anonymousClass050.A0C;
        }
        if ((i & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0) {
            z48 = anonymousClass050.A0V;
        }
        if ((i & Constants.LOAD_RESULT_NEED_REOPTIMIZATION) != 0) {
            num7 = anonymousClass050.A07;
        }
        if ((i & 2097152) != 0) {
            z47 = anonymousClass050.A0H;
        }
        if ((i & DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE) != 0) {
            function12 = anonymousClass050.A0A;
        }
        if ((i & EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING) != 0) {
            z41 = anonymousClass050.A0Y;
        }
        if ((i & 33554432) != 0) {
            z49 = anonymousClass050.A0R;
        }
        if ((i & 67108864) != 0) {
            z44 = anonymousClass050.A0I;
        }
        if ((i & 134217728) != 0) {
            num8 = anonymousClass050.A05;
        }
        if ((i & 268435456) != 0) {
            z39 = anonymousClass050.A0P;
        }
        if ((i & Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION) != 0) {
            z51 = anonymousClass050.A0X;
        }
        if ((i & Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING) != 0) {
            z37 = anonymousClass050.A0N;
        }
        if ((i & Integer.MIN_VALUE) != 0) {
            num5 = anonymousClass050.A08;
        }
        if ((i2 & 1) != 0) {
            z45 = anonymousClass050.A0D;
        }
        if ((i2 & 2) != 0) {
            z31 = anonymousClass050.A0Q;
        }
        if ((i2 & 4) != 0) {
            z46 = anonymousClass050.A0U;
        }
        if ((i2 & 8) != 0) {
            z30 = anonymousClass050.A0J;
        }
        if ((i2 & 16) != 0) {
            z29 = anonymousClass050.A0F;
        }
        if ((i2 & 32) != 0) {
            z28 = anonymousClass050.A0Z;
        }
        if ((i2 & 64) != 0) {
            z27 = anonymousClass050.A0L;
        }
        return A01(c4mr, c77983jn2, abstractC77993jo2, abstractC63052tF2, num6, num7, num8, num5, str2, function12, z40, z53, z38, z36, z34, z32, z33, z50, z52, z35, z42, z43, z48, z47, z41, z49, z44, z39, z51, z37, z45, z31, z46, z30, z29, z28, z27);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AnonymousClass050(U6U u6u, C4MR c4mr, C77983jn c77983jn, AbstractC77993jo abstractC77993jo, AbstractC63052tF abstractC63052tF, InterfaceC60076U6n interfaceC60076U6n, Integer num, Integer num2, Integer num3, Integer num4, String str, Function1 function1, DefaultConstructorMarker defaultConstructorMarker, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27) {
        C1G9 c1g9 = C1G9.A00;
        C1GA c1ga = C1GA.A00;
        Integer num5 = C0RG.A01;
        Integer num6 = C0RG.A00;
        this(c1ga, null, null, c1g9, null, num5, num6, num6, null, null, false, false, false, false, true, true, false, false, false, false, false, false, false, false, true, true, false, false, false, false, false, false, false, false, true, false, false);
    }

    public AnonymousClass050() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, -1, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
    }
}
