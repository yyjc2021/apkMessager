package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.aibot.imagine.editwithai.nux.EditWithAiMediaEditorNux;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.JXh */
/* loaded from: classes8.dex */
public final class C40904JXh {
    public final /* synthetic */ C42349K4c A00;

    public C40904JXh(C42349K4c c42349K4c) {
        this.A00 = c42349K4c;
    }

    public void A00() {
        C42349K4c c42349K4c = this.A00;
        CallerContext callerContext = C42349K4c.A1j;
        c42349K4c.A1U.A07();
        C273418w.A0C(((C41572Jjo) c42349K4c.A0a.get()).A00).markerPoint(481237970, "controller_media_loaded");
        MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
        ThreadKey threadKey = montageComposerFragment.A0B.A05;
        if (threadKey != null) {
            if (C6HW.A04(montageComposerFragment.A0A)) {
                C131586Hi c131586Hi = (C131586Hi) c42349K4c.A0G.get();
                String str = c42349K4c.A1b;
                c131586Hi.A03(threadKey.A06, C0RG.A0N, JEY.A00(montageComposerFragment.A0A), str);
            }
            if (c42349K4c.A1L.A0Q.A0S == C0RG.A01 && AbstractC36435HSq.A0v(c42349K4c.A0Z).A09(c42349K4c.A06, threadKey, montageComposerFragment.A0A) && montageComposerFragment.isAdded()) {
                CHG chg = MigBottomSheetDialogFragment.A00;
                C0X0 childFragmentManager = montageComposerFragment.getChildFragmentManager();
                C40654JMw c40654JMw = new C40654JMw(c42349K4c);
                C24750yX.A0G(childFragmentManager, 0);
                C271818c c271818cA00 = C271818c.A00(67779);
                if (childFragmentManager.A1S()) {
                    return;
                }
                C45401z8 c45401z8 = (C45401z8) c271818cA00.get();
                if (C45401z8.A03(c45401z8).Ac7(C45401z8.A05(c45401z8).A00("ai_bot_edit_with_ai_media_editor_nux_seen"), false)) {
                    return;
                }
                EditWithAiMediaEditorNux editWithAiMediaEditorNux = new EditWithAiMediaEditorNux();
                editWithAiMediaEditorNux.A00 = c40654JMw;
                editWithAiMediaEditorNux.A0x(childFragmentManager, "EditWithAiMediaEditorNux");
                C45401z8 c45401z82 = (C45401z8) c271818cA00.get();
                C18N.A1I(C45401z8.A03(c45401z82).edit(), C45401z8.A05(c45401z82).A00("ai_bot_edit_with_ai_media_editor_nux_seen"), true);
                C2J8 c2j8 = (C2J8) c42349K4c.A08.get();
                ThreadKey threadKey2 = montageComposerFragment.A0B.A05;
                C2J8.A0J(C2J9.A00(threadKey2), c2j8, AbstractC165647oU.A0W(threadKey2), "imagine_v2_edit_qp");
            }
        }
    }

    public void A01(ListenableFuture listenableFuture) {
        A01(listenableFuture);
        throw null;
    }
}
