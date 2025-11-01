package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.aibot.citations.contextmenu.AiSearchCitationContextMenuArgs;
import com.facebook.messaging.msys.thread.aibot.citations.contextmenu.AiSearchCitationContextMenuFragment;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;
import redex.C$StoreFenceHelper;

/* renamed from: X.78J, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C78J implements InterfaceC22034AeW {
    public final InterfaceC90084Ig A00;

    public C78J(InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(interfaceC90084Ig, 1);
        this.A00 = interfaceC90084Ig;
    }

    @Override // p000X.InterfaceC22034AeW
    public void But(ThreadKey threadKey, AISearchSource aISearchSource, String str, String str2, float f, float f2) {
        C24750yX.A0G(threadKey, 2);
        C0X0 c0x0BjJ = this.A00.BjJ();
        if (c0x0BjJ != null) {
            AiSearchCitationContextMenuFragment aiSearchCitationContextMenuFragment = new AiSearchCitationContextMenuFragment();
            AiSearchCitationContextMenuArgs aiSearchCitationContextMenuArgs = new AiSearchCitationContextMenuArgs();
            aiSearchCitationContextMenuArgs.A01 = aISearchSource;
            aiSearchCitationContextMenuArgs.A00 = threadKey;
            aiSearchCitationContextMenuArgs.A02 = str;
            aiSearchCitationContextMenuArgs.A03 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            aiSearchCitationContextMenuFragment.setArguments(AbstractC071909t.A00(AbstractC93754aD.A1b("AiSearchCitationContextMenuFragment.arg_citations_context_menu", aiSearchCitationContextMenuArgs)));
            aiSearchCitationContextMenuFragment.A1V(c0x0BjJ, Integer.valueOf(C09670Ly.A01(f)), "AiBotCitationsContextMenuFragment_tag", C09670Ly.A01(f2));
        }
    }
}
