package p000X;

import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.threadviewbanner.ProactiveWarningThreadViewBanner;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.DhP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28826DhP implements Runnable {
    public static final String __redex_internal_original_name = "ProactiveWarningThreadViewBanner$BusEventSubscriber$onDataLoaded$1";
    public final /* synthetic */ DIC A00;
    public final /* synthetic */ C23005AvJ A01;
    public final /* synthetic */ ProactiveWarningThreadViewBanner A02;

    public RunnableC28826DhP(DIC dic, C23005AvJ c23005AvJ, ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner) {
        this.A02 = proactiveWarningThreadViewBanner;
        this.A00 = dic;
        this.A01 = c23005AvJ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        QuickPromotionDefinition.ImageParameters imageParameters;
        ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner = this.A02;
        DIC dic = this.A00;
        C23005AvJ c23005AvJ = this.A01;
        ThreadSummary threadSummary = c23005AvJ.A00;
        LC1 lc1 = c23005AvJ.A01;
        if (C24750yX.areEqual(dic.A01, threadSummary.A0i)) {
            ProactiveWarningInfo proactiveWarningInfo = dic.A00;
            if (proactiveWarningInfo.A00 == 0) {
                C22472AmC c22472AmCA09 = C22472AmC.A09(lc1, proactiveWarningThreadViewBanner, threadSummary, 28);
                C2N6.A07(lc1, "updateHandler");
                String str2 = proactiveWarningInfo.A08;
                String str3 = proactiveWarningInfo.A07;
                QuickPromotionDefinition quickPromotionDefinition = proactiveWarningInfo.A01;
                if (quickPromotionDefinition == null || (imageParameters = quickPromotionDefinition.imageParams) == null || (str = imageParameters.uri) == null) {
                    str = "ls://circleicon?icon=shield&iconColor=staticwhite&circleColor=gray";
                }
                String str4 = proactiveWarningInfo.A06;
                C27294Cs9 c27294Cs9 = str4 == null ? null : new C27294Cs9(new ViewOnClickListenerC27922DEv(12, c22472AmCA09, proactiveWarningInfo, proactiveWarningThreadViewBanner, threadSummary), MFO.SECONDARY, str4);
                String str5 = proactiveWarningInfo.A04;
                C6Y8 c6y8 = new C6Y8(new DR6(proactiveWarningInfo, threadSummary, proactiveWarningThreadViewBanner, c22472AmCA09), lc1, c27294Cs9, str5 == null ? null : new C27294Cs9(new ViewOnClickListenerC27922DEv(13, c22472AmCA09, proactiveWarningInfo, proactiveWarningThreadViewBanner, threadSummary), MFO.SECONDARY, str5), null, null, str3, str, str2);
                ((D9C) C273418w.A0D(proactiveWarningThreadViewBanner.A09)).A05(proactiveWarningThreadViewBanner.A06, threadSummary, EnumC113315Th.A0H, proactiveWarningInfo.A02);
                lc1.A01(c6y8);
                C141526ji c141526ji = proactiveWarningThreadViewBanner.A02;
                if (c141526ji != null) {
                    c141526ji.A02();
                }
                proactiveWarningThreadViewBanner.A0J = true;
            }
        }
    }
}
