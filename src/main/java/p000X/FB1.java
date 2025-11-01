package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* loaded from: classes7.dex */
public final class FB1 extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws NumberFormatException {
        InterstitialTriggerContext interstitialTriggerContext;
        ListenableFuture listenableFutureA00;
        C24750yX.A0G(contextualFilter, 1);
        try {
            float f = Float.parseFloat(contextualFilter._value);
            if (interstitialTrigger != null && (interstitialTriggerContext = interstitialTrigger.A01) != null) {
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA04 = C273418w.A04(this.A01);
                InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
                C273418w c273418wA01 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSessionA04, 16665);
                C273418w c273418wA012 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSessionA04, 16671);
                String strA00 = interstitialTriggerContext.A00("thread_type");
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if ("ONE_TO_ONE".equals(strA00)) {
                    arrayListA0t.add(interstitialTriggerContext.A00("target_user_id"));
                } else if ("GROUP".equals(strA00)) {
                    try {
                        ThreadSummary threadSummaryA0p = ECF.A0p(ECH.A0M(interstitialTriggerContext.A00("thread_id")), C273418w.A0D(c273418wA012));
                        if (threadSummaryA0p != null) {
                            C4GG c4ggA0e = C18N.A0e(threadSummaryA0p.A1B);
                            while (c4ggA0e.hasNext()) {
                                String str = C2NN.A00(ECH.A0O(c4ggA0e)).f3830id;
                                C24750yX.A0C(str);
                                arrayListA0t.add(str);
                            }
                        }
                    } catch (NullPointerException | NumberFormatException unused) {
                        C36001gz c36001gz = (C36001gz) C273418w.A0D(c273418wA01);
                        listenableFutureA00 = EDO.A00((AnonymousClass469) c36001gz.A00.get(), c36001gz, ImmutableList.copyOf((Collection) arrayListA0t), 2);
                        C24750yX.A0C(listenableFutureA00);
                    }
                }
                C36001gz c36001gz2 = (C36001gz) C273418w.A0D(c273418wA01);
                listenableFutureA00 = EDO.A00((AnonymousClass469) c36001gz2.A00.get(), c36001gz2, ImmutableList.copyOf((Collection) arrayListA0t), 2);
                C24750yX.A0C(listenableFutureA00);
                Map map = (Map) listenableFutureA00.get();
                C24750yX.A0F(map);
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    if (((Number) C18P.A0g(itA12)).floatValue() >= f) {
                        return true;
                    }
                }
            }
        } catch (InterruptedException | NumberFormatException | ExecutionException unused2) {
        }
        return false;
    }
}
