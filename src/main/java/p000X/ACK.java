package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.plugins.camera.camerathreadviewlifecycle.CameraThreadViewLifecycleImplementation;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes5.dex */
public final class ACK implements InterfaceC44588Kz8 {

    /* renamed from: $t */
    public final int f772$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public ACK(Object obj, Object obj2, int i) {
        this.f772$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC44588Kz8
    public void C1A() {
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CFp(Bundle bundle, Message message, NavigationTrigger navigationTrigger) {
        if (this.f772$t != 0) {
            AbstractC93764aE.A13(message, bundle, navigationTrigger);
            MontageComposerFragment montageComposerFragment = (MontageComposerFragment) ((Fragment) this.A00);
            montageComposerFragment.A1T();
            montageComposerFragment.A10();
            ((CameraThreadViewLifecycleImplementation) this.A01).A00.CvJ(bundle, message, navigationTrigger);
            return;
        }
        AbstractC93764aE.A13(message, bundle, navigationTrigger);
        MontageComposerFragment montageComposerFragment2 = (MontageComposerFragment) this.A01;
        montageComposerFragment2.A1T();
        montageComposerFragment2.A0z();
        ((C136726b0) ((EBB) this.A00)).A00.A1l(bundle, message, navigationTrigger);
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CGI(List list) {
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CGJ(List list) {
        if (this.f772$t != 0) {
            C24750yX.A0G(list, 0);
            MontageComposerFragment montageComposerFragment = (MontageComposerFragment) ((Fragment) this.A00);
            montageComposerFragment.A1T();
            montageComposerFragment.A10();
            ((CameraThreadViewLifecycleImplementation) this.A01).A00.Cv8(list);
        }
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CR9(Bundle bundle, Message message, MediaResource mediaResource) {
        if (this.f772$t != 0) {
            C24750yX.A0G(message, 1);
            MontageComposerFragment montageComposerFragment = (MontageComposerFragment) ((Fragment) this.A00);
            montageComposerFragment.A1T();
            montageComposerFragment.A10();
            ((CameraThreadViewLifecycleImplementation) this.A01).A00.Csw(message, mediaResource);
            return;
        }
        C24750yX.A0G(message, 1);
        MontageComposerFragment montageComposerFragment2 = (MontageComposerFragment) this.A01;
        montageComposerFragment2.A1T();
        montageComposerFragment2.A0z();
        ((C136726b0) ((EBB) this.A00)).A00.A1s(message, mediaResource);
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CWl(Sticker sticker) {
    }
}
