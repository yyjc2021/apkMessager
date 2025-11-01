package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cds, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26458Cds {
    public static final C1Oe A00(Context context, Bundle bundle, LifecycleOwner lifecycleOwner, ViewModelStoreOwner viewModelStoreOwner, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, ThreadKey threadKey, InterfaceC21955AdE interfaceC21955AdE, InterfaceC89624Gb interfaceC89624Gb, C26953CmH c26953CmH, C34251de c34251de, AbstractC1727184t abstractC1727184t, EnumC28021Bz enumC28021Bz, C4H5 c4h5, HeterogeneousMap heterogeneousMap, C143536nK c143536nK, MailboxThreadSourceKey mailboxThreadSourceKey, C143636nW c143636nW, InterfaceC90084Ig interfaceC90084Ig) {
        C4EK c142616lk;
        C18O.A1N(mailboxThreadSourceKey, 2, heterogeneousMap);
        C24750yX.A0G(c143536nK, 17);
        C142966mL c142966mL = new C142966mL();
        C142976mM c142976mM = new C142976mM();
        c142976mM.A00 = context;
        c142976mM.A03 = threadKey;
        c142976mM.A0A = mailboxThreadSourceKey;
        c142976mM.A02 = fbUserSession;
        c142976mM.A06 = enumC28021Bz;
        c142976mM.A09 = heterogeneousMap;
        c142976mM.A04 = interfaceC21955AdE;
        c142976mM.A08 = c142966mL;
        c142976mM.A01 = bundle;
        c142976mM.A07 = c4h5;
        c142976mM.A0B = interfaceC90084Ig;
        c142976mM.A05 = c26953CmH;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (threadKey.A15()) {
            c142616lk = new C142626ll(context, lifecycleOwner, viewModelStoreOwner, fbUserSession, interfaceC875145m, c142976mM, threadKey, interfaceC89624Gb, c34251de, abstractC1727184t, enumC28021Bz, c143536nK, c143636nW);
        } else if (threadKey.A1T() || threadKey.A17() || threadKey.A1V()) {
            c142616lk = new C142616lk(context, lifecycleOwner, viewModelStoreOwner, fbUserSession, interfaceC875145m, c142976mM, threadKey, interfaceC89624Gb, c143536nK, c143636nW);
        } else if (threadKey.A16()) {
            C28410DZv c28410DZv = new C28410DZv();
            c28410DZv.A00 = context;
            c28410DZv.A06 = c142976mM;
            c28410DZv.A0H = threadKey;
            c28410DZv.A03 = fbUserSession;
            c28410DZv.A0M = enumC28021Bz;
            c28410DZv.A01 = lifecycleOwner;
            c28410DZv.A04 = interfaceC875145m;
            c28410DZv.A0I = interfaceC89624Gb;
            c28410DZv.A0S = c143636nW;
            c28410DZv.A0J = abstractC1727184t;
            c28410DZv.A02 = viewModelStoreOwner;
            c28410DZv.A0Q = heterogeneousMap;
            c28410DZv.A0R = c143536nK;
            C22399Akz c22399Akz = new C22399Akz(c28410DZv, 41);
            C1OX c1ox = new C1OX(c142976mM);
            c22399Akz.invoke(c1ox);
            C4HH c4hh = c1ox.A00;
            ArrayList arrayList = c1ox.A02;
            ArrayList arrayList2 = c1ox.A01;
            C24750yX.A0K(c4hh, "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.controller.config.ThreadViewGlobalConfig");
            c28410DZv.A05 = (C142976mM) c4hh;
            Object obj = arrayList.get(0);
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.controller.config.ThreadViewUiThreadQueueConfig");
            c28410DZv.A09 = (C143926nz) obj;
            Object obj2 = arrayList.get(1);
            C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.controller.config.ThreadViewLoggingQueueConfig");
            c28410DZv.A07 = (C144056oC) obj2;
            Object obj3 = arrayList.get(2);
            C24750yX.A0K(obj3, "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.controller.config.ThreadViewNonUiThreadQueueConfig");
            c28410DZv.A08 = (C144206oR) obj3;
            Object obj4 = arrayList.get(3);
            C24750yX.A0K(obj4, "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.controller.config.provider.ThreadViewCriticalPathAwareIdleBackgroundQueueConfig");
            c28410DZv.A0A = (C144166oN) obj4;
            Object obj5 = arrayList2.get(0);
            C24750yX.A0K(obj5, "null cannot be cast to non-null type com.facebook.messaging.aibot.handlers.AiSystemBarColorConfig");
            c28410DZv.A0F = (C3UC) obj5;
            Object obj6 = arrayList2.get(1);
            C24750yX.A0K(obj6, "null cannot be cast to non-null type com.facebook.messaging.aibot.handlers.AiSystemBarColorConfig");
            c28410DZv.A0E = (C3UC) obj6;
            Object obj7 = arrayList2.get(4);
            C24750yX.A0K(obj7, "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.handler.seenstate.BroadcastSeenStateConfig");
            c28410DZv.A0C = (C143946o1) obj7;
            Object obj8 = arrayList2.get(6);
            C24750yX.A0K(obj8, "null cannot be cast to non-null type com.facebook.messaging.threadlist.observer.msys.ListObserverConfig");
            c28410DZv.A0L = (C143996o6) obj8;
            Object obj9 = arrayList2.get(23);
            C24750yX.A0K(obj9, "null cannot be cast to non-null type com.facebook.messaging.msys.thread.screenshot.screenshotdetection.threadviewlifecycle.ScreenshotDetectionHandlerConfig");
            c28410DZv.A0K = (C143966o3) obj9;
            Object obj10 = arrayList2.get(25);
            C24750yX.A0K(obj10, "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.handler.quickpromotion.StaxAICharactersThreadViewQPTriggerHandlerConfig");
            c28410DZv.A0B = (C28401DZm) obj10;
            Object obj11 = arrayList2.get(27);
            C24750yX.A0K(obj11, "null cannot be cast to non-null type com.facebook.xapp.messaging.bloks.BloksXmaRefreshEventHandlerConfig");
            c28410DZv.A0O = (C87Q) obj11;
            Object obj12 = arrayList2.get(32);
            C24750yX.A0K(obj12, "null cannot be cast to non-null type com.facebook.messaging.threadview.viewport.eventhandler.ThreadMessageViewPortEventHandlerConfig");
            c28410DZv.A0N = (C135086Ve) obj12;
            Object obj13 = arrayList2.get(33);
            C24750yX.A0K(obj13, "null cannot be cast to non-null type com.facebook.messaging.aibot.contextualawareness.orchestrator.eventhandler.InboxSummaryMetaAiMessagesUpdatedEventHandlerConfig");
            c28410DZv.A0D = (C28397DZi) obj13;
            Object obj14 = arrayList2.get(34);
            C24750yX.A0K(obj14, "null cannot be cast to non-null type com.facebook.xapp.messaging.contextualmessage.eventhandler.ContextualMessageDetectionEventHandlerConfig");
            c28410DZv.A0P = (C144196oQ) obj14;
            Object obj15 = arrayList2.get(35);
            C24750yX.A0K(obj15, "null cannot be cast to non-null type com.facebook.messaging.aibot.psi.eventhandler.PSIQueryPlanEventHandlerConfig");
            c28410DZv.A0G = (C28398DZj) obj15;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c142616lk = c28410DZv;
        } else {
            if (!threadKey.A1D()) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Unsupported thread type for ThreadViewEventsControllerCreator: ");
                throw new UnsupportedOperationException(AnonymousClass001.A0b(threadKey.A06, sbA0k));
            }
            C28409DZu c28409DZu = new C28409DZu();
            c28409DZu.A03 = fbUserSession;
            c28409DZu.A00 = context;
            c28409DZu.A06 = c142976mM;
            c28409DZu.A0B = threadKey;
            c28409DZu.A01 = lifecycleOwner;
            c28409DZu.A04 = interfaceC875145m;
            c28409DZu.A0C = interfaceC89624Gb;
            c28409DZu.A0F = c143636nW;
            c28409DZu.A02 = viewModelStoreOwner;
            c28409DZu.A0E = c143536nK;
            C22395Akv c22395Akv = new C22395Akv(c28409DZu, 2);
            C1OX c1ox2 = new C1OX(c142976mM);
            c22395Akv.invoke(c1ox2);
            C4HH c4hh2 = c1ox2.A00;
            ArrayList arrayList3 = c1ox2.A02;
            ArrayList arrayList4 = c1ox2.A01;
            C24750yX.A0K(c4hh2, "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.controller.config.ThreadViewGlobalConfig");
            c28409DZu.A05 = (C142976mM) c4hh2;
            Object obj16 = arrayList3.get(0);
            C24750yX.A0K(obj16, "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.controller.config.ThreadViewUiThreadQueueConfig");
            c28409DZu.A08 = (C143926nz) obj16;
            Object obj17 = arrayList3.get(1);
            C24750yX.A0K(obj17, "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.controller.config.ThreadViewNonUiThreadQueueConfig");
            c28409DZu.A07 = (C144206oR) obj17;
            Object obj18 = arrayList4.get(3);
            C24750yX.A0K(obj18, "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.handler.seenstate.BroadcastSeenStateConfig");
            c28409DZu.A0A = (C143946o1) obj18;
            Object obj19 = arrayList4.get(4);
            C24750yX.A0K(obj19, "null cannot be cast to non-null type com.facebook.messaging.threadlist.observer.msys.ListObserverConfig");
            c28409DZu.A0D = (C143996o6) obj19;
            Object obj20 = arrayList4.get(8);
            C24750yX.A0K(obj20, "null cannot be cast to non-null type com.facebook.messaging.advancedcrypto.thread.events.handler.messagelist.ResetMsysMessageListConfig");
            c28409DZu.A09 = (C144246oV) obj20;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c142616lk = c28409DZu;
        }
        C1Oe c1Oe = new C1Oe((C4F9) c142616lk);
        c142966mL.A00 = c1Oe;
        return c1Oe;
    }
}
