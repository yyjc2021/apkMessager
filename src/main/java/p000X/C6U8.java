package p000X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.ComposerKeyboardManager;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.base.Preconditions;
import java.util.List;

/* renamed from: X.6U8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6U8 implements InterfaceC141096ir {
    public final C273418w A00 = C273518x.A00(3);
    public final InterfaceC12750aj A01;
    public final FbUserSession A02;
    public final InterfaceC164467mE A03;

    public C6U8(FbUserSession fbUserSession, InterfaceC164467mE interfaceC164467mE, InterfaceC12750aj interfaceC12750aj) {
        this.A01 = interfaceC12750aj;
        this.A03 = interfaceC164467mE;
        this.A02 = fbUserSession;
    }

    public static C136646ar A00(C6U8 c6u8) {
        return (C136646ar) c6u8.A01.get();
    }

    @Override // p000X.InterfaceC141096ir
    public void A8n(String str) {
        C24750yX.A0G(str, 0);
        A00(this).A1x(str);
    }

    @Override // p000X.InterfaceC141096ir
    public void AFQ() {
        A00(this).A1b();
    }

    @Override // p000X.InterfaceC141096ir
    public void AGP() {
        A00(this).A1c();
    }

    @Override // p000X.InterfaceC141096ir
    public void AGV(ExtensionParams extensionParams) {
        C136646ar c136646arA00 = A00(this);
        c136646arA00.A1d();
        c136646arA00.A1a.D9l(extensionParams);
    }

    @Override // p000X.InterfaceC141096ir
    public C4H5 AfU() {
        C4H5 c4h5A1Z = ((C136646ar) this.A01.get()).A1Z();
        C24750yX.A0C(c4h5A1Z);
        return c4h5A1Z;
    }

    @Override // p000X.InterfaceC141096ir
    public Message AfZ() {
        C137276c1 c137276c1 = ((OneLineComposerView) A00(this).A0B).A0e;
        if (c137276c1 == null) {
            return null;
        }
        return c137276c1.A01;
    }

    @Override // p000X.InterfaceC141096ir
    public String BIa() {
        String str;
        MessageDraft messageDraftA1Y = A00(this).A1Y();
        return (messageDraftA1Y == null || (str = messageDraftA1Y.A03) == null) ? "" : str;
    }

    @Override // p000X.InterfaceC141096ir
    public void BQW(MessageSuggestedReply messageSuggestedReply) {
        C136646ar c136646arA00 = A00(this);
        A6P a6p = (A6P) c136646arA00.A1L.get();
        FbUserSession fbUserSession = c136646arA00.A00;
        Preconditions.checkNotNull(fbUserSession);
        c136646arA00.A1n(C5QV.A10, a6p.A0J(fbUserSession, AbstractC93754aD.A0W(c136646arA00), messageSuggestedReply.A01));
    }

    @Override // p000X.InterfaceC141096ir
    public void BSI() {
        ((View) A00(this).A0B).setVisibility(8);
    }

    @Override // p000X.InterfaceC141096ir
    public boolean BVI() {
        C136646ar c136646arA00 = A00(this);
        C84553wO c84553wO = c136646arA00.A02;
        Preconditions.checkNotNull(c84553wO);
        return c84553wO.A04 || c136646arA00.A0A.A02 != null;
    }

    @Override // p000X.InterfaceC141096ir
    public boolean BW0() {
        return ((C62082rd) this.A01.get()).A1V();
    }

    @Override // p000X.InterfaceC141096ir
    public void BjR(String str) {
        ComposerKeyboardManager.A02(A00(this).A0A, null, str, null);
    }

    @Override // p000X.InterfaceC141096ir
    public void BjS(ParcelableSecondaryData parcelableSecondaryData, String str) {
        ComposerKeyboardManager.A02(A00(this).A0A, parcelableSecondaryData, str, null);
    }

    @Override // p000X.InterfaceC141096ir
    public void BjX() {
        A00(this).A1h();
    }

    @Override // p000X.InterfaceC141096ir
    public void CfS() {
        A00(this).A1h();
    }

    @Override // p000X.InterfaceC141096ir
    public void Cg7(Message message) {
        A00(this).A1r(message);
    }

    @Override // p000X.InterfaceC141096ir
    public void Ciu(C2ON c2on, List list) {
        C24750yX.A0G(list, 0);
        A00(this).A1m(c2on, list);
    }

    @Override // p000X.InterfaceC141096ir
    public void Cr8() {
        A00(this).A1g();
    }

    @Override // p000X.InterfaceC141096ir
    public void Crw() {
        OneLineComposerView oneLineComposerView = (OneLineComposerView) ((C136646ar) this.A01.get()).A0B;
        int inputType = oneLineComposerView.A0o.getInputType();
        int i = oneLineComposerView.A03;
        if (inputType != i) {
            oneLineComposerView.A0o.setInputType(i);
        }
    }

    @Override // p000X.InterfaceC141096ir
    public void Csw(Message message, MediaResource mediaResource) {
        A00(this).A1s(message, mediaResource);
    }

    @Override // p000X.InterfaceC141096ir
    public void Cv6(C5QV c5qv, List list) {
        C24750yX.A0G(c5qv, 1);
        C136646ar.A0G(c5qv, A00(this), null, list);
    }

    @Override // p000X.InterfaceC141096ir
    public void Cv8(List list) {
        C136646ar.A0G(C5QV.A0f, A00(this), null, list);
    }

    @Override // p000X.InterfaceC141096ir
    public void CvC(C5QV c5qv, Message message) {
        C24750yX.A0G(c5qv, 1);
        A00(this).A1n(c5qv, message);
    }

    @Override // p000X.InterfaceC141096ir
    public void CvJ(Bundle bundle, Message message, NavigationTrigger navigationTrigger) {
        A00(this).A1l(bundle, message, navigationTrigger);
    }

    @Override // p000X.InterfaceC141096ir
    public void CvZ(Sticker sticker, C5VY c5vy) {
        C24750yX.A0G(c5vy, 1);
        A00(this).A1w(sticker, c5vy);
    }

    @Override // p000X.InterfaceC141096ir
    public void CxX() {
        OneLineComposerView oneLineComposerView = (OneLineComposerView) A00(this).A0B;
        if (3 != oneLineComposerView.A0o.getInputType()) {
            oneLineComposerView.A0o.setInputType(3);
        }
    }

    @Override // p000X.InterfaceC141096ir
    public void DCR(MontageComposerFragmentParams montageComposerFragmentParams, NavigationTrigger navigationTrigger) {
        AbstractC93754aD.A0c(this.A00).A0D(MontageComposerActivity.A1A(this.A03.getContext(), montageComposerFragmentParams, navigationTrigger), (Fragment) this.A01.get(), 7377);
    }
}
