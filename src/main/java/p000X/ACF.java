package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.InsertAttachmentPreviewEvent;
import com.facebook.xapp.messaging.composer.gallery.event.SendRemoteMediaEvent;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class ACF implements InterfaceC36397HQx {

    /* renamed from: $t */
    public final int f770$t;
    public final Object A00;

    @NeverInline
    public ACF(Object obj, int i) {
        this.f770$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36397HQx
    public void C0b() {
    }

    @Override // p000X.InterfaceC36397HQx
    public void CEW(String str) {
    }

    @Override // p000X.InterfaceC36397HQx
    public void CEX() {
    }

    @Override // p000X.InterfaceC36397HQx
    public void CFH() {
        if (this.f770$t != 0) {
            ((C6UA) this.A00).A0C.Bja();
        }
    }

    @Override // p000X.InterfaceC36397HQx
    public void CRA(Message message, MediaResource mediaResource) {
        if (this.f770$t != 0) {
            ((C6UA) this.A00).A0A.Csw(message, mediaResource);
            return;
        }
        ImmutableList immutableListA01 = C4IA.A01(message);
        C24750yX.A0C(immutableListA01);
        ((C167777t8) this.A00).A0B.ARf(new InsertAttachmentPreviewEvent(mediaResource, immutableListA01));
    }

    @Override // p000X.InterfaceC36397HQx
    public void CTP(C5QV c5qv, MediaResource mediaResource) {
        if (this.f770$t == 0) {
            ((C167777t8) this.A00).A0B.ARf(new SendRemoteMediaEvent(mediaResource));
        } else {
            C24750yX.A0G(c5qv, 1);
            ((C6UA) this.A00).A0A.Cv6(c5qv, C24750yX.A07(mediaResource));
        }
    }
}
