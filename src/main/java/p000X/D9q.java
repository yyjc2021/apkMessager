package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdk;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rsys.metaaivoicestate.api.gen.ChatHistory;
import com.facebook.rsys.metaaivoicestate.api.gen.ChatMessage;
import com.facebook.rsys.metaaivoicestate.api.gen.PsiToolData;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;

/* loaded from: classes6.dex */
public final class D9q {
    public int A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C166767qn A04;
    public C27578Cxw A05;
    public MetaAiRsysSdk A06;
    public PsiToolData A07;
    public String A08;
    public String A09;
    public WeakReference A0A;
    public C0K4 A0B;
    public C0K4 A0C;
    public boolean A0D;
    public boolean A0E;

    public static final QuickPerformanceLogger A00(D9q d9q) {
        return C273418w.A0C(d9q.A03);
    }

    public static final ChatHistory A01(String str) {
        return new ChatHistory(AbstractC16250gj.A1D(new ChatMessage(1, str), new ChatMessage(2, FbInjector.A00().getString(2132026694))));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0024 A[PHI: r8
      0x0024: PHI (r8v3 java.lang.String) = (r8v0 java.lang.String), (r8v4 java.lang.String) binds: [B:34:0x0022, B:32:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0028 A[PHI: r8
      0x0028: PHI (r8v2 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String) binds: [B:34:0x0022, B:36:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(D9q d9q, String str) {
        String str2;
        String str3;
        C273418w.A0C(d9q.A03).markerEnd(544418043, d9q.A00, (short) 3);
        PsiToolData psiToolData = d9q.A07;
        String str4 = psiToolData != null ? psiToolData.turnId : null;
        if (str4 == null) {
            str4 = "";
        }
        if (psiToolData == null || (str2 = psiToolData.requestId) == null) {
            str2 = "";
            if (psiToolData != null) {
                str3 = psiToolData.originalPrompt;
                if (str3 == null) {
                    str3 = "";
                }
            }
        }
        PsiToolData psiToolData2 = new PsiToolData(str4, str2, str3, AnonymousClass001.A0t(), A01(str), "");
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = d9q.A06.A0A;
        if (metaAiRsysSdkRealTimeSession != null) {
            AbstractC42681u7.A02(null, null, new C22416AlG(psiToolData2, metaAiRsysSdkRealTimeSession, null, 15), metaAiRsysSdkRealTimeSession.A0K, 3);
        }
    }

    public static final void A03(D9q d9q, boolean z) {
        ExecutorService executorService;
        Runnable runnableC59611Ttq;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = d9q.A06.A0A;
        if (metaAiRsysSdkRealTimeSession != null) {
            TFD tfd = metaAiRsysSdkRealTimeSession.A00;
            if (z) {
                if (tfd != null) {
                    executorService = tfd.A05;
                    runnableC59611Ttq = new RunnableC59609Tto(tfd);
                    executorService.execute(runnableC59611Ttq);
                }
            } else if (tfd != null) {
                executorService = tfd.A05;
                runnableC59611Ttq = new RunnableC59611Ttq(tfd);
                executorService.execute(runnableC59611Ttq);
            }
        }
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = d9q.A06.A0A;
        if (metaAiRsysSdkRealTimeSession2 != null) {
            metaAiRsysSdkRealTimeSession2.A04(z);
        }
    }

    public final void A04() {
        C273418w.A0C(this.A03).markerPoint(544418043, this.A00, "relevant_messages_sent");
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = this.A06.A0A;
        if (metaAiRsysSdkRealTimeSession != null) {
            metaAiRsysSdkRealTimeSession.A02(9);
        }
        A03(this, true);
        PsiToolData psiToolData = this.A07;
        if (psiToolData != null) {
            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = this.A06.A0A;
            if (metaAiRsysSdkRealTimeSession2 != null) {
                C22416AlG.A0D(new PsiToolData(psiToolData.turnId, psiToolData.requestId, psiToolData.originalPrompt, psiToolData.conversations, A01(this.A09), ""), metaAiRsysSdkRealTimeSession2, metaAiRsysSdkRealTimeSession2.A0K, 15);
            }
            this.A0D = true;
        }
    }
}
