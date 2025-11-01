package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.LinkShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MediaShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MontageShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.TextShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: X.Gsr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35470Gsr implements HQG {
    public C0M4 A00;
    public InterfaceC36314HNp A01;
    public InterfaceC36317HNs A02;
    public InterfaceC36404HRe A03;
    public GT7 A04;
    public Set A05;

    @Override // p000X.HQG
    public void Cp6(C33936FyQ c33936FyQ) {
        ECH.A1I(this.A00);
        this.A05.remove(c33936FyQ);
    }

    @Override // p000X.HQG
    public void CvG(final C1CR c1cr, final ThreadKey threadKey, ThreadSummary threadSummary, final BroadcastFlowMnetItem broadcastFlowMnetItem, User user, final String str) {
        Executor executorA1F;
        final SettableFuture settableFutureA01;
        Runnable hfz;
        final GT7 gt7 = this.A04;
        final InterfaceC36404HRe interfaceC36404HRe = this.A03;
        final ListenableFuture listenableFutureAu4 = this.A02.Au4();
        final String str2 = interfaceC36404HRe.B0k().A0U;
        final C33932FyL c33932FyL = interfaceC36404HRe.B0k().A0F;
        final InterfaceC36310HNl interfaceC36310HNl = interfaceC36404HRe.B0k().A09;
        if (!(((C31351Sk) gt7.A0F.get()).A06() && ThreadKey.A0q(threadKey)) && (user == null || !(user.A08() || user.A09()))) {
            boolean zA1E = threadKey.A1E();
            final FbUserSession fbUserSession = gt7.A02;
            if (zA1E) {
                C112705Py c112705Py = (C112705Py) C1C7.A02(gt7.A00, fbUserSession, 82990);
                executorA1F = AbstractC93734aB.A1F(16437);
                C06D.A02(threadSummary);
                settableFutureA01 = c112705Py.A01(threadSummary);
                hfz = new Runnable() { // from class: X.HFc
                    public static final String __redex_internal_original_name = "BroadcastFlowMessageSender$$ExternalSyntheticLambda2";

                    @Override // java.lang.Runnable
                    public final void run() throws ExecutionException, InterruptedException {
                        GT7 gt72 = gt7;
                        ListenableFuture listenableFuture = settableFutureA01;
                        FbUserSession fbUserSession2 = fbUserSession;
                        InterfaceC36404HRe interfaceC36404HRe2 = interfaceC36404HRe;
                        ListenableFuture listenableFuture2 = listenableFutureAu4;
                        String str3 = str2;
                        C33932FyL c33932FyL2 = c33932FyL;
                        InterfaceC36310HNl interfaceC36310HNl2 = interfaceC36310HNl;
                        String str4 = str;
                        BroadcastFlowMnetItem broadcastFlowMnetItem2 = broadcastFlowMnetItem;
                        ThreadKey threadKey2 = threadKey;
                        C1CR c1cr2 = c1cr;
                        try {
                            Object obj = listenableFuture.get();
                            C06D.A02(obj);
                            GT7.A03(fbUserSession2, c1cr2, (ThreadKey) obj, GT7.A01(threadKey2, broadcastFlowMnetItem2), interfaceC36310HNl2, c33932FyL2, interfaceC36404HRe2, gt72, listenableFuture2, str3, str4);
                        } catch (InterruptedException | ExecutionException unused) {
                            throw AnonymousClass001.A0T("Resolve thread key failed");
                        }
                    }
                };
                settableFutureA01.addListener(hfz, executorA1F);
            } else {
                GT7.A03(fbUserSession, c1cr, threadKey, broadcastFlowMnetItem, interfaceC36310HNl, c33932FyL, interfaceC36404HRe, gt7, listenableFutureAu4, str2, str);
            }
        } else {
            FbUserSession fbUserSession2 = gt7.A02;
            if (user != null) {
                executorA1F = (Executor) C272118f.A01(16436);
                settableFutureA01 = ((C112695Px) gt7.A0J.get()).A04(fbUserSession2, user, false);
                hfz = new HFZ(c1cr, broadcastFlowMnetItem, interfaceC36310HNl, c33932FyL, interfaceC36404HRe, gt7, settableFutureA01, listenableFutureAu4, str2, str);
                settableFutureA01.addListener(hfz, executorA1F);
            } else {
                UserKey userKeyA0R = ThreadKey.A0R(threadKey);
                C06D.A02(userKeyA0R);
                ((C2BR) gt7.A0D.get()).A00(gt7.A00, fbUserSession2, userKeyA0R).A01(new C35082GkG(c1cr, threadKey, broadcastFlowMnetItem, interfaceC36310HNl, c33932FyL, interfaceC36404HRe, gt7, listenableFutureAu4, str2, str));
            }
        }
        ECF.A0M(this.A00).A06(new HD5(threadKey, this));
    }

    @Override // p000X.HQG
    public void CvI() {
        final GT7 gt7 = this.A04;
        final ListenableFuture listenableFutureAu4 = this.A02.Au4();
        final String str = this.A03.B0k().A0U;
        C18N.A14(gt7.A04).execute(new Runnable() { // from class: X.HEF
            public static final String __redex_internal_original_name = "BroadcastFlowMessageSender$$ExternalSyntheticLambda0";

            /* JADX WARN: Removed duplicated region for block: B:25:0x0095  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00a9  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00dc  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                ImmutableList immutableList;
                MediaResourceSendSource mediaResourceSendSource;
                String str2;
                GT7 gt72 = gt7;
                ListenableFuture listenableFuture = listenableFutureAu4;
                String str3 = str;
                BroadcastFlowIntentModel broadcastFlowIntentModelA00 = AbstractC33345Fo0.A00(listenableFuture, "sendMessageToMontage");
                if (broadcastFlowIntentModelA00 != null) {
                    String strTrim = str3.trim();
                    C868442g c868442g = (C868442g) gt72.A0B.get();
                    FbUserSession fbUserSession = gt72.A02;
                    ThreadKey threadKeyA00 = c868442g.A00(fbUserSession);
                    ImmutableList immutableListA02 = GT7.A02(fbUserSession, null, threadKeyA00, broadcastFlowIntentModelA00, gt72, strTrim);
                    if (immutableListA02 == null || immutableListA02.isEmpty()) {
                        return;
                    }
                    if (GT7.A07(broadcastFlowIntentModelA00)) {
                        GT7.A06(gt72, immutableListA02, broadcastFlowIntentModelA00.B1c().toString());
                    }
                    C32757Fay c32757Fay = (C32757Fay) gt72.A0A.get();
                    C18O.A1M(fbUserSession, 0, strTrim);
                    Iterator<E> it = immutableListA02.iterator();
                    while (it.hasNext()) {
                        Message messageA0h = AbstractC93734aB.A0h(it);
                        Message messageA0J = (strTrim.length() == 0 || !c32757Fay.A04.A02(broadcastFlowIntentModelA00)) ? messageA0h : ((A6P) c32757Fay.A00.get()).A0J(fbUserSession, threadKeyA00, strTrim);
                        C5QF c5qfA0k = ECF.A0k(messageA0J);
                        HashMap map = new HashMap(messageA0J.A1B);
                        HashMap map2 = new HashMap(messageA0J.A1C);
                        if (!(broadcastFlowIntentModelA00 instanceof LinkShareIntentModel)) {
                            str2 = C2A7.A0i(messageA0h) ? "link_internal" : "link_external";
                            if (broadcastFlowIntentModelA00 instanceof TextShareIntentModel) {
                                map.put("montage_type", "text_share");
                            }
                            if (broadcastFlowIntentModelA00 instanceof MediaShareIntentModel) {
                                map.put("montage_type", "media_share");
                            }
                            if (broadcastFlowIntentModelA00.B1c() != null) {
                                map.put("forward_navigation_trigger", broadcastFlowIntentModelA00.B1c().toString());
                                if (broadcastFlowIntentModelA00.B1c().A01 != null) {
                                    map.put("forward_entry_point", broadcastFlowIntentModelA00.B1c().A01.toString());
                                }
                            }
                            GF7.A01(map2);
                            String str4 = "MontageForward";
                            NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("MontageForward");
                            if (broadcastFlowIntentModelA00 instanceof MontageShareIntentModel) {
                                str4 = "MontageBroadcastFlow";
                                navigationTriggerA03 = NavigationTrigger.A03("MontageBroadcastFlow");
                            }
                            map.put("entry_point", str4);
                            immutableList = messageA0h.A18;
                            if (immutableList.isEmpty() && (mediaResourceSendSource = AbstractC93734aB.A0r(immutableList, 0).A0Z) != null) {
                                C5VY c5vy = mediaResourceSendSource.A00;
                                map.put("message_source", c5vy != null ? c5vy.toString() : "");
                            }
                            c5qfA0k.A0J(map);
                            c5qfA0k.A0K(map2);
                            HashMap mapA0w = AnonymousClass001.A0w();
                            mapA0w.put("sent_to_montage", "true");
                            AbstractC165627oS.A0N().A06(new HF1(fbUserSession, AbstractC93734aB.A0g(c5qfA0k), navigationTriggerA03, c32757Fay, mapA0w));
                        }
                        map.put("montage_type", str2);
                        if (broadcastFlowIntentModelA00 instanceof TextShareIntentModel) {
                        }
                        if (broadcastFlowIntentModelA00 instanceof MediaShareIntentModel) {
                        }
                        if (broadcastFlowIntentModelA00.B1c() != null) {
                        }
                        GF7.A01(map2);
                        String str42 = "MontageForward";
                        NavigationTrigger navigationTriggerA032 = NavigationTrigger.A03("MontageForward");
                        if (broadcastFlowIntentModelA00 instanceof MontageShareIntentModel) {
                        }
                        map.put("entry_point", str42);
                        immutableList = messageA0h.A18;
                        if (immutableList.isEmpty()) {
                        }
                        c5qfA0k.A0J(map);
                        c5qfA0k.A0K(map2);
                        HashMap mapA0w2 = AnonymousClass001.A0w();
                        mapA0w2.put("sent_to_montage", "true");
                        AbstractC165627oS.A0N().A06(new HF1(fbUserSession, AbstractC93734aB.A0g(c5qfA0k), navigationTriggerA032, c32757Fay, mapA0w2));
                    }
                }
            }
        });
        ECF.A0M(this.A00).A06(new Runnable() { // from class: X.HB5
            public static final String __redex_internal_original_name = "BroadcastFlowMessagingEnvironmentImpl$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = this.A00.A05.iterator();
                while (it.hasNext()) {
                    ((C33936FyQ) it.next()).A00.DIY(FKH.COMPLETE, "ADD_TO_STORY_ID");
                }
            }
        });
    }
}
