package p000X;

import com.facebook.messaging.attachments.AudioAttachmentData;

/* renamed from: X.AIr, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21361AIr implements InterfaceC30098E8k {
    public final /* synthetic */ C1923995e A00;

    public C21361AIr(C1923995e c1923995e) {
        this.A00 = c1923995e;
    }

    @Override // p000X.InterfaceC30098E8k
    public void CwR(InterfaceC22241AiL interfaceC22241AiL) {
        C1923995e c1923995e = this.A00;
        c1923995e.A01 = interfaceC22241AiL;
        if (interfaceC22241AiL != null) {
            AudioAttachmentData audioAttachmentData = c1923995e.A00;
            interfaceC22241AiL.D6o(audioAttachmentData != null ? audioAttachmentData.A03 : null);
        }
    }
}
