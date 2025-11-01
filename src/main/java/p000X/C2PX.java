package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.SaveDraftParams;
import com.facebook.proxygen.LigerSamplePolicy;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.2PX */
/* loaded from: classes2.dex */
public final class C2PX {
    public final C273418w A00;
    public final C273418w A01;
    public final HashMap A02;
    public final FbUserSession A03;

    public C2PX(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A00 = C273318u.A00(65947);
        this.A01 = C273318u.A00(67374);
        this.A02 = new HashMap();
    }

    public final MessageDraft A00(ThreadKey threadKey, ThreadSummary threadSummary) {
        C24750yX.A0G(threadKey, 0);
        C0M4 c0m4 = this.A01.A00;
        if (((C2PY) c0m4.get()).A00.containsKey(C2PZ.A00(threadKey))) {
            MessageDraft messageDraft = (MessageDraft) ((C2PY) c0m4.get()).A00.get(C2PZ.A00(threadKey));
            if (messageDraft == C2PY.A02) {
                return null;
            }
            return messageDraft;
        }
        if (threadSummary == null) {
            return (MessageDraft) this.A02.get(threadKey);
        }
        MessageDraft messageDraft2 = threadSummary.A0d;
        this.A02.remove(threadKey);
        return messageDraft2;
    }

    public final void A01(final MessageDraft messageDraft, final ThreadKey threadKey, ThreadSummary threadSummary) {
        C24750yX.A0G(threadKey, 0);
        C2PY c2py = (C2PY) C273418w.A0D(this.A01);
        FbUserSession fbUserSession = this.A03;
        Map map = c2py.A00;
        ThreadKey threadKeyA00 = C2PZ.A00(threadKey);
        MessageDraft messageDraft2 = messageDraft;
        if (messageDraft == null) {
            messageDraft2 = C2PY.A02;
        }
        map.put(threadKeyA00, messageDraft2);
        SaveDraftParams saveDraftParams = new SaveDraftParams();
        saveDraftParams.A01 = threadKey;
        saveDraftParams.A00 = messageDraft;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("saveDraftParams", saveDraftParams);
        C1EZ c1ezA00 = C1ER.A00(C1EO.A01(bundleA0G, fbUserSession, CallerContext.A0B("SaveDraftManager"), (BlueServiceOperationFactory) C273418w.A0D(this.A00), "save_draft", 0, 1978736443), true);
        C24750yX.A0C(c1ezA00);
        C1E6.A0D(new AbstractC45222La6() { // from class: X.31I
            @Override // p000X.C45I
            public /* bridge */ /* synthetic */ void A02(Object obj) {
                C2PY c2py2 = (C2PY) C273418w.A0D(this.A00.A01);
                ThreadKey threadKey2 = threadKey;
                MessageDraft messageDraft3 = messageDraft;
                if (messageDraft3 == null) {
                    messageDraft3 = C2PY.A02;
                }
                c2py2.A01.schedule(new C74753bi(c2py2, messageDraft3, threadKey2), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            }

            @Override // p000X.AbstractC30612EWe
            public void A05(ServiceException serviceException) {
                C2PY c2py2 = (C2PY) C273418w.A0D(this.A00.A01);
                ThreadKey threadKey2 = threadKey;
                MessageDraft messageDraft3 = messageDraft;
                if (messageDraft3 == null) {
                    messageDraft3 = C2PY.A02;
                }
                c2py2.A01.schedule(new C74753bi(c2py2, messageDraft3, threadKey2), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            }
        }, c1ezA00);
        if (threadSummary == null) {
            this.A02.put(threadKey, messageDraft);
        }
    }
}
