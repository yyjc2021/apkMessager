package p000X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import java.util.List;

/* loaded from: classes7.dex */
public final class GmJ implements InterfaceC44588Kz8 {
    public final /* synthetic */ Fragment A00;
    public final /* synthetic */ DYa A01;
    public final /* synthetic */ C137236bs A02;

    public GmJ(Fragment fragment, DYa dYa, C137236bs c137236bs) {
        this.A00 = fragment;
        this.A02 = c137236bs;
        this.A01 = dYa;
    }

    private final void A00(Message message, MediaResource mediaResource, String str, List list) {
        Intent intentA03 = AbstractC76803hP.A03();
        if (message != null) {
            intentA03.putExtra("message", message);
        }
        if (list != null) {
            intentA03.putParcelableArrayListExtra("extra_media_items", AnonymousClass001.A0v(list));
        }
        intentA03.putExtra("montage_composition_end_trigger", str);
        if (mediaResource != null) {
            intentA03.putExtra("ShareType.montage_original_media_resource", mediaResource);
        }
        AbstractC167517se.A02(this.A02, C7VF.A00(intentA03, 7376, -1));
        MontageComposerFragment montageComposerFragment = (MontageComposerFragment) this.A00;
        montageComposerFragment.A07 = null;
        montageComposerFragment.A10();
    }

    @Override // p000X.InterfaceC44588Kz8
    public void C1A() {
        ((MontageComposerFragment) this.A00).A07 = null;
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CFp(Bundle bundle, Message message, NavigationTrigger navigationTrigger) {
        C24750yX.A0G(message, 0);
        A00(message, null, "montage_composition_end_trigger_send", null);
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CGI(List list) {
        C24750yX.A0G(list, 0);
        A00(null, null, "ShareType.montage_composition_end_trigger_route", list);
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CGJ(List list) {
        C24750yX.A0G(list, 0);
        A00(null, null, "montage_composition_end_trigger_send", list);
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CR9(Bundle bundle, Message message, MediaResource mediaResource) {
        C24750yX.A0G(message, 1);
        A00(message, mediaResource, "ShareType.montage_composition_end_trigger_route", null);
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CWl(Sticker sticker) {
    }
}
