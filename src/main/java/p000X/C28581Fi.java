package p000X;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.perftest.base.PerfTestConfigBase;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.litho.FbComponentsSystrace;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;

/* renamed from: X.1Fi */
/* loaded from: classes2.dex */
public final class C28581Fi {
    public static boolean A06;
    public static final C1Fk A07 = new C1Fk();
    public boolean A00;
    public final C273418w A05 = C273518x.A00(65663);
    public final C273418w A01 = C273518x.A00(67194);
    public final C273418w A04 = C273318u.A00(16923);
    public final C273418w A03 = C273518x.A00(16422);
    public final C273418w A02 = C273518x.A00(131142);

    /* JADX WARN: Removed duplicated region for block: B:156:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0500  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00() {
        boolean z;
        boolean z2;
        AbstractC63052tF abstractC63052tF;
        Integer num;
        Integer num2;
        C1HB c1hb;
        C4MP c4mp;
        if (this.A00) {
            return;
        }
        this.A00 = true;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C4A5 c4a5A03 = C1CO.A03();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
        int i = 0;
        if (!mobileConfigUnsafeContext.Ac4(72340241540780640L)) {
            z = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36312376549119109L);
        }
        AbstractC28661Fr.A04 = z;
        AbstractC28661Fr.A02 = mobileConfigUnsafeContext.Ac4(72340241543664243L);
        AbstractC28661Fr.A03 = mobileConfigUnsafeContext.Ac4(72340241541960295L);
        AbstractC28661Fr.A00 = mobileConfigUnsafeContext.Ac4(72340241542550123L);
        AnonymousClass050.isEndToEndTestRun = EndToEnd.isRunningEndToEndTest();
        AnonymousClass050.enableThreadTracingStacktrace = mobileConfigUnsafeContext.Ac4(72340241542156905L);
        AbstractC28731Ga.A01 = false;
        MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        AnonymousClass050.hostComponentPoolSize = (int) mobileConfigUnsafeContext2.AxI(36594306774927491L);
        AnonymousClass050.isYogaFlexBasisFixEnabled = mobileConfigUnsafeContext2.Ac4(2342155158115914248L);
        AnonymousClass050.shouldCompareCommonPropsInIsEquivalentTo = false;
        AnonymousClass050.shouldCompareRootCommonPropsInSingleComponentSection = mobileConfigUnsafeContext2.Ac4(36312148898288123L);
        AnonymousClass050.enableComputeLayoutAsyncAfterInsertion = mobileConfigUnsafeContext2.Ac4(2342155158115521029L);
        AnonymousClass050.DEFAULT_BACKGROUND_THREAD_PRIORITY = (int) mobileConfigUnsafeContext2.AxI(36593623878600331L);
        AnonymousClass050.enableLoggingForInvalidAspectRatio = mobileConfigUnsafeContext.Ac4(72340241540846177L);
        AnonymousClass050.enableFixForStickyHeader = mobileConfigUnsafeContext.Ac4(72340241540911714L);
        AnonymousClass050.customPoolScopesEnabled = mobileConfigUnsafeContext.Ac4(72340241543729780L);
        AnonymousClass050.usePrimitiveText = mobileConfigUnsafeContext.Ac4(72340241543926390L);
        AnonymousClass050.useTextWithSpansForMeasure = mobileConfigUnsafeContext.Ac4(72340241546220167L);
        AnonymousClass050.usePrimitiveTextInput = mobileConfigUnsafeContext.Ac4(72340241545302656L);
        AnonymousClass050.enableNewHandleTouchForSpansMethod = mobileConfigUnsafeContext.Ac4(72340241545499266L);
        AnonymousClass050.enableFixForTextEllipsisOffset = mobileConfigUnsafeContext.Ac4(2378183250759324291L);
        AnonymousClass050.enableCollectionLayoutHandlerProvider = mobileConfigUnsafeContext.Ac4(72340241546613389L);
        AnonymousClass050.collectionLayoutHandlerPoolSize = (int) mobileConfigUnsafeContext.AxI(72621716523385669L);
        AnonymousClass050.collectionLayoutHandlerPoolActiveSize = (int) mobileConfigUnsafeContext.AxI(72621716523451206L);
        AnonymousClass050.collectionLayoutHandlerPriority = (int) mobileConfigUnsafeContext.AxI(72621716523516743L);
        AnonymousClass050.enableDynamicPoolSize = mobileConfigUnsafeContext.Ac4(72340241546875534L);
        long jAxI = mobileConfigUnsafeContext2.AxI(36595148587076238L);
        if (jAxI > 0 && jAxI < 2147483647L) {
            AnonymousClass050.overlappingRenderingViewSizeLimit = (int) jAxI;
        }
        long jAxI2 = mobileConfigUnsafeContext2.AxI(36595148587141775L);
        if (jAxI2 > 0 && jAxI2 < 2147483647L) {
            AnonymousClass050.partialAlphaWarningSizeThresold = (int) jAxI2;
        }
        C28751Gc.A0D = mobileConfigUnsafeContext.Ac4(72340241544712829L);
        AnonymousClass050.runLooperPrepareForLayoutThreadFactory = mobileConfigUnsafeContext2.Ac4(2342155158112965119L);
        AnonymousClass050.initStickyHeaderInLayoutWhenComponentTreeIsNull = !((Boolean) this.A02.A00.get()).booleanValue();
        if (mobileConfigUnsafeContext2.Ac4(36312148901761540L)) {
            AnonymousClass050.bindOnSameComponentTree = false;
        }
        if (!mobileConfigUnsafeContext.Ac4(72341542916922410L)) {
            z2 = mobileConfigUnsafeContext2.Ac4(36325549196008044L);
        }
        AnonymousClass050.enableRaisePriorityToMain = z2;
        AnonymousClass050.enablePreventPriorityResetWhenExternallyModified = mobileConfigUnsafeContext.Ac4(72341542917446702L);
        AnonymousClass050.shouldOverrideHasTransientState = mobileConfigUnsafeContext2.Ac4(36321980076542432L);
        AnonymousClass050.enableFixForDisappearTransitionInRecyclerBinder = mobileConfigUnsafeContext2.Ac4(36317792485323668L);
        AnonymousClass050.disableReleaseComponentTreeInRecyclerBinder = mobileConfigUnsafeContext2.Ac4(36317792485520278L);
        if (mobileConfigUnsafeContext2.Ac4(36325549196466797L)) {
            C4MP c4mp2 = (C4MP) this.A04.A00.get();
            int iAxI = (int) mobileConfigUnsafeContext2.AxI(36607024173031470L);
            int iAxI2 = (int) mobileConfigUnsafeContext2.AxI(36607024173097007L);
            AbstractC272018e.A0F(c4mp2);
            try {
                final C82083rQ c82083rQ = new C82083rQ(iAxI, iAxI2);
                AbstractC272018e.A0D();
                AnonymousClass050.customLayoutHandlerProvider = new InterfaceC44258Ktf() { // from class: X.3rR
                    @Override // p000X.InterfaceC44258Ktf
                    public InterfaceC873444p BBV() {
                        C82083rQ c82083rQ2 = c82083rQ;
                        int andIncrement = c82083rQ2.A03.getAndIncrement();
                        int i2 = c82083rQ2.A00;
                        return (InterfaceC873444p) c82083rQ2.A02.get(((andIncrement % i2) + i2) % i2);
                    }
                };
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        AnonymousClass050.reduceMemorySpikeUserSession = true;
        AnonymousClass050.reduceMemorySpikeDataDiffSection = true;
        AnonymousClass050.isEventHandlerRebindLoggingEnabled = mobileConfigUnsafeContext2.Ac4(36312148902154759L);
        AnonymousClass050.useSafeSpanEndInTextInputSpec = mobileConfigUnsafeContext2.Ac4(36322083156478518L);
        AnonymousClass050.reduceMemorySpikeGetUri = true;
        AnonymousClass050.isZeroAlphaLoggingEnabled = mobileConfigUnsafeContext2.Ac4(36320206255964238L);
        if (mobileConfigUnsafeContext.Ac4(72339691784899071L) || mobileConfigUnsafeContext.Ac4(72341542916987947L)) {
            Looper looperA00 = ComponentTree.A00();
            C24750yX.A0C(looperA00);
            new HandlerC44511xU(looperA00).postAtFrontOfQueue(new RunnableC77653jB());
        }
        A06 = true;
        MobileConfigUnsafeContext mobileConfigUnsafeContext3 = (MobileConfigUnsafeContext) C1CO.A03();
        ComponentsSystrace.A00 = new FbComponentsSystrace(mobileConfigUnsafeContext3.Ac4(72339373958038754L), mobileConfigUnsafeContext3.Ac4(72339373958104291L));
        C4FQ c4fq = (C4FQ) C272118f.A01(65886);
        C24750yX.A0G(c4fq, 0);
        C28901Gt.A00 = c4fq;
        mobileConfigUnsafeContext2.Ac4(2342155158116700684L);
        AnonymousClass050 anonymousClass050 = AnonymousClass050.defaultInstance;
        boolean zAc4 = mobileConfigUnsafeContext2.Ac4(36312831797499709L);
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(72340241541698148L);
        if (mobileConfigUnsafeContext.Ac4(72340241541304931L)) {
            abstractC63052tF = C49382Fo.A00;
        } else {
            String strBGD = mobileConfigUnsafeContext.BGD(72903191494852835L);
            int iHashCode = strBGD.hashCode();
            if (iHashCode != -233009803) {
                if (iHashCode != 1544803905 || !strBGD.equals("default")) {
                }
            } else if (strBGD.equals("acquire_only")) {
                abstractC63052tF = new AbstractC63052tF() { // from class: X.35O
                    public boolean equals(Object obj) {
                        return this == obj || (obj instanceof C35O);
                    }

                    public int hashCode() {
                        return -405678706;
                    }

                    public String toString() {
                        return "AcquireOnly";
                    }
                };
            }
            abstractC63052tF = C1G9.A00;
        }
        C77983jn c77983jn = mobileConfigUnsafeContext.Ac4(72340241541894758L) ? C77983jn.A00 : null;
        AbstractC77993jo abstractC77993jo = mobileConfigUnsafeContext2.Ac4(36320206255177801L) ? (AbstractC77993jo) this.A01.A00.get() : null;
        String str = mobileConfigUnsafeContext2.Ac4(36320206255177801L) ? StrictModeDI.empty : null;
        Integer[] numArrA00 = C0RG.A00(2);
        int length = numArrA00.length;
        while (true) {
            if (i >= length) {
                num = null;
                break;
            }
            num = numArrA00[i];
            String str2 = 1 - num.intValue() != 0 ? "log" : "crash";
            String strBGD2 = mobileConfigUnsafeContext2.BGD(36880742439322648L);
            C24750yX.A0C(strBGD2);
            if (str2.equals(AbstractC18130li.A0A(strBGD2).toString())) {
                break;
            } else {
                i++;
            }
        }
        String strBGD3 = mobileConfigUnsafeContext2.BGD(36880742440240153L);
        int iHashCode2 = strBGD3.hashCode();
        if (iHashCode2 != -2065836349) {
            num2 = (iHashCode2 == 109641752 && strBGD3.equals("specs")) ? C0RG.A0C : C0RG.A00;
        } else if (strBGD3.equals("layout_specs")) {
            num2 = C0RG.A01;
        }
        boolean zAc43 = mobileConfigUnsafeContext.Ac4(72340241546547852L);
        boolean zAc44 = mobileConfigUnsafeContext.Ac4(72340241543533169L);
        String strBGD4 = mobileConfigUnsafeContext2.BGD(36880965777163301L);
        Integer num3 = (strBGD4.hashCode() == 978167780 && strBGD4.equals("split_binders")) ? C0RG.A00 : C0RG.A01;
        boolean zAc45 = mobileConfigUnsafeContext.Ac4(72340241544843902L);
        boolean zAc46 = mobileConfigUnsafeContext.Ac4(72340241544909439L);
        boolean zAc47 = mobileConfigUnsafeContext2.Ac4(36317792486372252L);
        boolean zAc48 = mobileConfigUnsafeContext.Ac4(72340241540780640L);
        boolean zAc49 = mobileConfigUnsafeContext.Ac4(72340241542746732L);
        boolean zAc410 = mobileConfigUnsafeContext.Ac4(72340241543271023L);
        boolean zAc411 = mobileConfigUnsafeContext.Ac4(2378182177018020049L);
        boolean zAc412 = mobileConfigUnsafeContext.Ac4(72340241545761412L);
        boolean zAc413 = mobileConfigUnsafeContext.Ac4(72340241546416778L);
        boolean zAc414 = mobileConfigUnsafeContext.Ac4(72340241546023558L);
        String strBGD5 = mobileConfigUnsafeContext.BGD(72903191499505892L);
        AnonymousClass050.defaultInstance = AnonymousClass050.A00(null, anonymousClass050, c77983jn, abstractC77993jo, abstractC63052tF, num, num3, num2, (strBGD5.hashCode() == 94921639 && strBGD5.equals("crash")) ? C0RG.A01 : C0RG.A00, str, new C61792r9(c4a5A03, 6), 54800818, 8, zAc4, zAc42, false, false, false, false, zAc44, zAc43, zAc45, zAc46, false, zAc47, zAc48, false, false, zAc49, zAc410, zAc413, zAc414, mobileConfigUnsafeContext.Ac4(72340241546285704L), mobileConfigUnsafeContext.Ac4(72340241546351241L), mobileConfigUnsafeContext.Ac4(72340241546482315L), false, zAc411, zAc412, mobileConfigUnsafeContext.Ac4(72340241545892485L));
        A07.A00();
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) C272118f.A01(131128);
        if (lightweightQuickPerformanceLogger != null) {
            if (mobileConfigUnsafeContext.Ac4(2378183250755457637L)) {
                C1H9.A03(new AnonymousClass493(lightweightQuickPerformanceLogger) { // from class: X.1H8
                    public final LightweightQuickPerformanceLogger A00;

                    public C1H8(LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2) {
                        super("Litho.DebugInfo");
                        this.A00 = lightweightQuickPerformanceLogger2;
                    }

                    @Override // p000X.AnonymousClass493
                    public void A01(AbstractC82143rW abstractC82143rW) {
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = this.A00;
                        Object obj = XplatRemoteAsset.UNKNOWN;
                        Map map = abstractC82143rW.A04;
                        Object obj2 = map.get("name");
                        if (obj2 != null) {
                            obj = obj2;
                        }
                        EventBuilder eventBuilderMarkEventBuilder = lightweightQuickPerformanceLogger2.markEventBuilder(222838042, (String) obj);
                        for (Map.Entry entry : map.entrySet()) {
                            eventBuilderMarkEventBuilder.annotate((String) entry.getKey(), String.valueOf(entry.getValue()));
                        }
                        eventBuilderMarkEventBuilder.annotate("thread", abstractC82143rW.A02);
                        eventBuilderMarkEventBuilder.report();
                    }
                });
            }
            String strBGD6 = mobileConfigUnsafeContext2.BGD(36883156209304997L);
            C24750yX.A0C(strBGD6);
            int iHashCode3 = strBGD6.hashCode();
            if (iHashCode3 != 64897) {
                c1hb = (iHashCode3 == 76338 && strBGD6.equals("MIN")) ? C1HB.A03 : C1HB.A04;
                c4mp = (C4MP) AbstractC272018e.A05(16922);
                if (c4mp != null) {
                    AbstractC272018e.A0F(c4mp);
                    C272118f.A01(16474);
                    Random random = (Random) AbstractC272018e.A05(131137);
                    boolean zBooleanValue = ((Boolean) C272118f.A01(131145)).booleanValue();
                    AbstractC272018e.A0D();
                    C24750yX.A0G(fbUserSessionA06, 0);
                    if (!AbstractC28351Dx.A01 ? zBooleanValue || ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320206255177801L) || random.nextInt(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) == 0 : PerfTestConfigBase.A01) {
                        if (c1hb != C1HB.A04) {
                            C1H9.A03(new C81963r9(lightweightQuickPerformanceLogger2, c1hb));
                        }
                    }
                }
            } else {
                if (strBGD6.equals("ALL")) {
                    c1hb = C1HB.A02;
                }
                c4mp = (C4MP) AbstractC272018e.A05(16922);
                if (c4mp != null) {
                }
            }
        }
        if (mobileConfigUnsafeContext2.Ac4(36325819777309473L)) {
            AbstractC28731Ga.A00 = true;
        }
        ((Executor) this.A03.A00.get()).execute(new Runnable() { // from class: X.1HC
            public static final String __redex_internal_original_name = "FbLithoStartupConfiguration$ensureSetup$4";
            public final /* synthetic */ InterfaceC90164Io A01;

            public C1HC(InterfaceC90164Io interfaceC90164IoA082) {
                interfaceC90164Io = interfaceC90164IoA082;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (((FbSharedPreferences) this.A00.A05.A00.get()).Ac7(AbstractC28031Ca.A0G, false) || ((MobileConfigUnsafeContext) interfaceC90164Io).Ac4(36320206255243338L)) {
                    C1H9.A03(new AnonymousClass493() { // from class: X.35Q
                        {
                            String[] strArr = {"*"};
                        }

                        @Override // p000X.AnonymousClass493
                        public void A01(AbstractC82143rW abstractC82143rW) {
                            int iOrdinal = abstractC82143rW.A00.ordinal();
                            if (iOrdinal == 0 || iOrdinal == 1) {
                                abstractC82143rW.toString();
                            } else if (iOrdinal != 2) {
                                Log.e("rc-debug-events", abstractC82143rW.toString());
                            } else {
                                Log.w("rc-debug-events", abstractC82143rW.toString());
                            }
                        }
                    });
                }
                ((MobileConfigUnsafeContext) interfaceC90164Io).Ac4(36320206255833165L);
            }
        });
    }
}
