package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.InsertAttachmentPreviewEvent;
import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class ACG implements EAD {
    public final /* synthetic */ C167777t8 A00;

    public ACG(C167777t8 c167777t8) {
        this.A00 = c167777t8;
    }

    @Override // p000X.EAD
    public void CEW(String str) {
    }

    @Override // p000X.EAD
    public void CEX() {
    }

    @Override // p000X.EAD
    public void CRA(Message message, MediaResource mediaResource) {
        ImmutableList immutableListA01 = C4IA.A01(message);
        C24750yX.A0C(immutableListA01);
        this.A00.A0B.ARf(new InsertAttachmentPreviewEvent(mediaResource, immutableListA01));
    }
}
