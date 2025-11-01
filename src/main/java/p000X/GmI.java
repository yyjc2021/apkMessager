package p000X;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Window;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import java.util.HashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GmI implements InterfaceC44588Kz8 {
    public final /* synthetic */ MediaViewFragment A00;

    public GmI(MediaViewFragment mediaViewFragment) {
        this.A00 = mediaViewFragment;
    }

    @Override // p000X.InterfaceC44588Kz8
    public void C1A() {
        Window window;
        MediaViewFragment mediaViewFragment = this.A00;
        MediaViewFragment.A0D(mediaViewFragment);
        MontageComposerFragment montageComposerFragment = mediaViewFragment.A0Z;
        if (montageComposerFragment == null || !montageComposerFragment.isAdded()) {
            return;
        }
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(mediaViewFragment);
        c0a7A0L.A0L(montageComposerFragment);
        c0a7A0L.A07();
        mediaViewFragment.A0Z = null;
        Dialog dialog = mediaViewFragment.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(16);
        }
        MediaViewFragment.A0H(mediaViewFragment);
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CFp(Bundle bundle, Message message, NavigationTrigger navigationTrigger) throws NumberFormatException {
        String str;
        C24750yX.A0G(message, 0);
        C18P.A1I(bundle, navigationTrigger);
        boolean z = bundle.getBoolean(AbstractC165597oP.A00(97), false);
        MediaViewFragment mediaViewFragment = this.A00;
        C5QQ c5qq = mediaViewFragment.A0f;
        if (c5qq == null) {
            str = "sendMessageManager";
        } else {
            NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03(AbstractC93724aA.A00(264));
            C5QV c5qv = C5QV.A0h;
            Boolean boolValueOf = Boolean.valueOf(z);
            FT8 ft8 = new FT8();
            ft8.A00 = boolValueOf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c5qq.A0N(c5qv, null, message, ft8, navigationTriggerA03, "MontageComposerModule", null, false);
            HashMap mapA03 = GR0.A03(bundle);
            mapA03.put("sent_to_montage", "false");
            ThreadKey threadKey = mediaViewFragment.A0X;
            if (threadKey == null) {
                str = "threadKey";
            } else {
                mapA03.put("recipient_ids", C18O.A0g(threadKey));
                C1079354x c1079354x = mediaViewFragment.A0a;
                if (c1079354x != null) {
                    c1079354x.A03(message, navigationTrigger, mapA03);
                    MontageComposerFragment montageComposerFragment = mediaViewFragment.A0Z;
                    if (montageComposerFragment != null) {
                        montageComposerFragment.A1T();
                    }
                    MontageComposerFragment montageComposerFragment2 = mediaViewFragment.A0Z;
                    if (montageComposerFragment2 != null) {
                        montageComposerFragment2.A0z();
                    }
                    InterfaceC36397HQx interfaceC36397HQx = mediaViewFragment.A0O;
                    if (interfaceC36397HQx != null) {
                        interfaceC36397HQx.CFH();
                    }
                    MediaViewFragment.A0C(mediaViewFragment);
                    return;
                }
                str = "montageLogger";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CGI(List list) {
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CGJ(List list) {
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CR9(Bundle bundle, Message message, MediaResource mediaResource) {
        C24750yX.A0G(message, 1);
        MediaViewFragment mediaViewFragment = this.A00;
        InterfaceC36397HQx interfaceC36397HQx = mediaViewFragment.A0O;
        if (interfaceC36397HQx != null) {
            interfaceC36397HQx.CRA(message, mediaResource);
        }
        MediaViewFragment.A0C(mediaViewFragment);
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CWl(Sticker sticker) {
    }
}
