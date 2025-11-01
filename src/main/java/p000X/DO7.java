package p000X;

import com.facebook.messaging.media.viewer.gridview.MediaGridViewFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes6.dex */
public final class DO7 implements InterfaceC36397HQx {

    /* renamed from: $t */
    public final int f1262$t;
    public final Object A00;

    public DO7(Object obj, int i) {
        this.f1262$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36397HQx
    public void C0b() {
    }

    @Override // p000X.InterfaceC36397HQx
    public void CEW(String str) {
        EAD ead;
        if (this.f1262$t != 0 || (ead = ((MediaGridViewFragment) this.A00).A04) == null) {
            return;
        }
        ead.CEW(str);
    }

    @Override // p000X.InterfaceC36397HQx
    public void CEX() {
    }

    @Override // p000X.InterfaceC36397HQx
    public void CFH() {
        InterfaceC30126E9m interfaceC30126E9m;
        if (this.f1262$t == 0 || (interfaceC30126E9m = ((B68) this.A00).A09) == null) {
            return;
        }
        interfaceC30126E9m.CZX(111);
    }

    @Override // p000X.InterfaceC36397HQx
    public void CRA(Message message, MediaResource mediaResource) {
        MediaGridViewFragment mediaGridViewFragment;
        EAD ead;
        if (this.f1262$t != 0 || (ead = (mediaGridViewFragment = (MediaGridViewFragment) this.A00).A04) == null) {
            return;
        }
        ead.CRA(message, mediaResource);
        mediaGridViewFragment.A10();
    }

    @Override // p000X.InterfaceC36397HQx
    public void CTP(C5QV c5qv, MediaResource mediaResource) {
    }
}
