package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.plugins.savedreplies.keyboard.BusinessInboxSavedRepliesComposerKeyboardImplementation;
import com.facebook.messaging.nativepagereply.savedreplies.creation.p056ui.SwipeableSavedRepliesTrayCreationView;
import com.facebook.messaging.nativepagereply.savedreplies.keyboard.p057ui.SwipeableSavedRepliesTrayKeyboardView;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IYK extends C7TS {
    public final /* synthetic */ BusinessInboxSavedRepliesComposerKeyboardImplementation A00;

    public IYK(BusinessInboxSavedRepliesComposerKeyboardImplementation businessInboxSavedRepliesComposerKeyboardImplementation) {
        this.A00 = businessInboxSavedRepliesComposerKeyboardImplementation;
    }

    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ InterfaceC164997nA A00() {
        FbUserSession fbUserSession = this.A00.A01;
        C38764IYb c38764IYb = new C38764IYb();
        c38764IYb.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38764IYb;
    }

    @Override // p000X.C7TS
    public String A01() {
        if (((C2AO) C273418w.A0D(this.A00.A02)).A06()) {
            return AbstractC76793hO.A00(52);
        }
        return null;
    }

    @Override // p000X.C7TS
    public String A02() {
        return "saved_replies_popup";
    }

    @Override // p000X.C7TS
    public String A03() {
        return ((C2AO) C273418w.A0D(this.A00.A02)).A06() ? C18M.A00(1059) : "saved_reply_v2";
    }

    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ void A04(InterfaceC164997nA interfaceC164997nA) {
        C40213J5b c40213J5b;
        AbstractC42536KBi abstractC42536KBi = (AbstractC42536KBi) interfaceC164997nA;
        if (abstractC42536KBi != null) {
            BusinessInboxSavedRepliesComposerKeyboardImplementation businessInboxSavedRepliesComposerKeyboardImplementation = this.A00;
            C0X0 c0x0 = businessInboxSavedRepliesComposerKeyboardImplementation.A00;
            View view = abstractC42536KBi.A00;
            C06D.A02(view);
            C39189IiE c39189IiE = ((SwipeableSavedRepliesTrayKeyboardView) view).A02;
            if (c39189IiE != null && (c40213J5b = c39189IiE.A07) != null) {
                c40213J5b.A01 = c0x0;
                SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView = c40213J5b.A03;
                if (swipeableSavedRepliesTrayCreationView != null) {
                    swipeableSavedRepliesTrayCreationView.A02 = c0x0;
                }
            }
            EBB ebb = businessInboxSavedRepliesComposerKeyboardImplementation.A03;
            View view2 = abstractC42536KBi.A00;
            C06D.A02(view2);
            C39189IiE c39189IiE2 = ((SwipeableSavedRepliesTrayKeyboardView) view2).A02;
            if (c39189IiE2 != null) {
                c39189IiE2.A06 = ebb;
            }
            C42534KBg c42534KBg = new C42534KBg(businessInboxSavedRepliesComposerKeyboardImplementation, 1);
            View view3 = abstractC42536KBi.A00;
            C06D.A02(view3);
            SwipeableSavedRepliesTrayKeyboardView swipeableSavedRepliesTrayKeyboardView = (SwipeableSavedRepliesTrayKeyboardView) view3;
            swipeableSavedRepliesTrayKeyboardView.A0a(swipeableSavedRepliesTrayKeyboardView.A00, null, c42534KBg);
            swipeableSavedRepliesTrayKeyboardView.A0a(swipeableSavedRepliesTrayKeyboardView.A01, null, c42534KBg);
        }
    }
}
