package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.quickpromotion.plugins.threadview.banner.ThreadViewServerQpBanner;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LCR implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewServerQpBanner$triggerHandler$1$1";
    public final /* synthetic */ InterstitialTrigger A00;
    public final /* synthetic */ ThreadViewServerQpBanner A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ Map A03;

    public LCR(InterstitialTrigger interstitialTrigger, ThreadViewServerQpBanner threadViewServerQpBanner, Integer num, Map map) {
        this.A01 = threadViewServerQpBanner;
        this.A03 = map;
        this.A00 = interstitialTrigger;
        this.A02 = num;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x005f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        NM5 nm5;
        ThreadKey threadKey;
        List<InterstitialTrigger> list;
        ThreadViewServerQpBanner threadViewServerQpBanner = this.A01;
        Map map = this.A03;
        InterstitialTrigger interstitialTrigger = this.A00;
        Integer num = this.A02;
        C273418w.A07(threadViewServerQpBanner.A06).A00();
        LC1 lc1 = threadViewServerQpBanner.A02;
        if (lc1 != null) {
            C171527zV c171527zV = (C171527zV) C273418w.A0D(threadViewServerQpBanner.A0A);
            FbUserSession fbUserSession = threadViewServerQpBanner.A05;
            Context context = threadViewServerQpBanner.A04;
            InterstitialTriggerContext interstitialTriggerContext = threadViewServerQpBanner.A00;
            ThreadKey threadKey2 = threadViewServerQpBanner.A0B;
            ThreadSummary threadSummary = threadViewServerQpBanner.A01;
            InterstitialTriggerContext interstitialTriggerContextA00 = c171527zV.A00(context, fbUserSession, interstitialTriggerContext, threadKey2, threadSummary, AbstractC171537zW.A00(context, fbUserSession, threadSummary, map));
            threadViewServerQpBanner.A00 = interstitialTriggerContextA00;
            InterstitialTrigger interstitialTrigger2 = new InterstitialTrigger(interstitialTrigger, interstitialTriggerContextA00);
            QuickPromotionDefinition quickPromotionDefinitionA00 = ((C136386aP) C273418w.A0D(threadViewServerQpBanner.A09)).A00(context, fbUserSession, interstitialTrigger2);
            C0M4 c0m4 = threadViewServerQpBanner.A07.A00;
            LCW lcw = (LCW) c0m4.get();
            if (C24750yX.areEqual(quickPromotionDefinitionA00, lcw.A02)) {
                z = C24750yX.areEqual(interstitialTrigger2.A01, lcw.A00);
            }
            LCW lcw2 = (LCW) c0m4.get();
            if (quickPromotionDefinitionA00 == null) {
                QuickPromotionDefinition quickPromotionDefinition = lcw2.A02;
                if (quickPromotionDefinition != null && (list = quickPromotionDefinition.triggers) != null && AbstractC12100Xa.A15(list, interstitialTrigger2)) {
                    lc1.A00();
                    lcw2.A02 = null;
                    lcw2.A00 = null;
                    lcw2.A01 = null;
                }
            } else {
                LCW.A00(fbUserSession, interstitialTrigger2, lcw2, lc1, quickPromotionDefinitionA00);
            }
            LCW lcw3 = (LCW) c0m4.get();
            if (lcw3.A02 == null || lcw3.A00 == null || num == C0RG.A00) {
                return;
            }
            if (num == C0RG.A01 && z) {
                return;
            }
            LCW lcw4 = (LCW) c0m4.get();
            ThreadSummary threadSummary2 = threadViewServerQpBanner.A01;
            HashMap mapA0w = null;
            String strValueOf = String.valueOf((threadSummary2 == null || (threadKey = threadSummary2.A0i) == null) ? null : Long.valueOf(threadKey.A0w()));
            if (strValueOf != null) {
                mapA0w = AnonymousClass001.A0w();
                mapA0w.put("thread_id", strValueOf);
                z2 = true;
            } else {
                z2 = false;
            }
            MVj mVj = lcw4.A01;
            if (mVj == null || (nm5 = mVj.A01) == null) {
                return;
            }
            HashMap map2 = null;
            if (z2) {
                map2 = mapA0w;
            }
            NM5.A02(nm5, null, map2);
        }
    }
}
