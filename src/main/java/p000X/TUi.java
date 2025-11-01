package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TUi {
    public static final /* synthetic */ TUi A01 = new TUi();
    public static final C142196ky A00 = new C142196ky(229115775, "FOA_AI_AGENTS_AI_VOICE_MESSAGE");

    @NeverInline
    public static final FOAMessagingAiVoiceLogger A00(AnonymousClass473 anonymousClass473) {
        C24750yX.A0G(anonymousClass473, 0);
        return ((ST1) AbstractC36439HSu.A0o(anonymousClass473, ST1.class, U25.A00)).A00(0);
    }

    public static final C56715SSy A01(AnonymousClass473 anonymousClass473) {
        C142196ky c142196ky = A00;
        C24750yX.A0G(c142196ky, 1);
        HashMap mapA0w = AnonymousClass001.A0w();
        EnumC142216l2 enumC142216l2 = EnumC142216l2.A02;
        Integer num = C0RG.A0C;
        C142236l4 c142236l4 = new C142236l4(null, PeX.A03, c142196ky, EnumC142226l3.A05, enumC142216l2, num, AbstractC50863Ofy.A15(), 0, true, false, false);
        Integer num2 = C0RG.A0N;
        A03(num2, mapA0w, 1);
        Integer num3 = C0RG.A00;
        A03(num3, mapA0w, 1);
        A03(num, mapA0w, 1);
        Integer num4 = C0RG.A0Y;
        A03(num4, mapA0w, 1);
        A02(C0RG.A01, mapA0w);
        A02(C0RG.A0u, mapA0w);
        A02(num, mapA0w);
        A02(num2, mapA0w);
        A02(num3, mapA0w);
        A02(C0RG.A0j, mapA0w);
        A02(num4, mapA0w);
        A03(C0RG.A15, mapA0w, 1);
        A03(C0RG.A1G, mapA0w, 1);
        A03(C0RG.A04, mapA0w, 1);
        A03(C0RG.A05, mapA0w, 1);
        C142286l9 c142286l9 = new C142286l9(AbstractC57727Su5.A00(C0RG.A06), 5);
        mapA0w.put(c142286l9.A01, c142286l9);
        A03(C0RG.A07, mapA0w, 5);
        C142286l9 c142286l92 = new C142286l9(AbstractC57727Su5.A00(C0RG.A0A), 10);
        mapA0w.put(c142286l92.A01, c142286l92);
        A03(C0RG.A0B, mapA0w, 10);
        A03(C0RG.A0D, mapA0w, 10);
        A03(C0RG.A0E, mapA0w, 10);
        A03(C0RG.A0F, mapA0w, 10);
        AbstractC56274RzQ abstractC56274RzQ = (AbstractC56274RzQ) AbstractC36439HSu.A0o(anonymousClass473, ST1.class, U25.A00);
        LightweightQuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        if (qPLInstance == null) {
            qPLInstance = new AnonymousClass053();
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
        C56715SSy c56715SSy = new C56715SSy(qPLInstance, abstractC56274RzQ, anonymousClass473, mapA0w, 88, false);
        c56715SSy.A01 = c142236l4;
        c56715SSy.A00 = abstractC56274RzQ;
        c56715SSy.A02 = anonymousClass473;
        c56715SSy.A08 = atomicBoolean;
        c56715SSy.A07 = atomicBoolean2;
        c56715SSy.A03 = num3;
        c56715SSy.A05 = AnonymousClass001.A0S();
        c56715SSy.A04 = num3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56715SSy;
    }

    public static void A02(Integer num, AbstractMap abstractMap) {
        C142286l9 c142286l9 = new C142286l9(AbstractC57728Su6.A00(num), 1);
        abstractMap.put(c142286l9.A01, c142286l9);
    }

    public static void A03(Integer num, AbstractMap abstractMap, int i) {
        C142286l9 c142286l9 = new C142286l9(AbstractC57727Su5.A00(num), i);
        abstractMap.put(c142286l9.A01, c142286l9);
    }
}
