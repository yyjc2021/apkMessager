package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.MessageReactionsOverlayFragment;
import com.facebook.messaging.reactions.customreactions.views.CustomReactionEditorDialogFragment;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.CwI */
/* loaded from: classes6.dex */
public final class C27503CwI {
    public final /* synthetic */ MessageReactionsOverlayFragment A00;
    public final /* synthetic */ CRU A01;

    public C27503CwI(MessageReactionsOverlayFragment messageReactionsOverlayFragment, CRU cru) {
        this.A00 = messageReactionsOverlayFragment;
        this.A01 = cru;
    }

    public void A00(ReactionsSet reactionsSet) {
        MessageReactionsOverlayFragment messageReactionsOverlayFragment = this.A00;
        MessageReactionsOverlayFragment.A0A(messageReactionsOverlayFragment, AbstractC165597oP.A00(700), "enter_overreact_tray");
        CRU cru = this.A01;
        C0X0 childFragmentManager = messageReactionsOverlayFragment.getChildFragmentManager();
        InterfaceC187048r6 interfaceC187048r6 = messageReactionsOverlayFragment.A02;
        AnonymousClass066.A00(interfaceC187048r6);
        Message message = messageReactionsOverlayFragment.A05;
        AnonymousClass066.A00(message);
        ThreadSummary threadSummary = messageReactionsOverlayFragment.A06;
        Capabilities capabilities = MessageReactionsOverlayFragment.A0e;
        C27299CsE c27299CsE = cru.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c27299CsE.A02;
        c1ye.A05(AbstractC93724aA.A00(1356), "onButtonPress");
        try {
            if (C27299CsE.A00(c27299CsE)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.reactions.customreactions.trayactionbutton.OverreactTrayActionButton", "onButtonPress");
                try {
                    try {
                        Integer num = c27299CsE.A03;
                        AbstractC93764aE.A13(childFragmentManager, interfaceC187048r6, message);
                        C18O.A1O(reactionsSet, 4, capabilities);
                        if (childFragmentManager.A0a("custom_reactions_editor") == null) {
                            CustomReactionEditorDialogFragment customReactionEditorDialogFragmentA00 = AbstractC26486CeL.A00(message, threadSummary, CJ3.A03, reactionsSet, AbstractC93734aB.A0m(interfaceC187048r6), capabilities, num);
                            customReactionEditorDialogFragmentA00.A0x(childFragmentManager, "custom_reactions_editor");
                            customReactionEditorDialogFragmentA00.A01 = messageReactionsOverlayFragment;
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
