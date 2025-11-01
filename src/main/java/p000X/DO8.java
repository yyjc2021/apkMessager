package p000X;

import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DO8 implements InterfaceC36397HQx {
    public final /* synthetic */ MediaViewFragment A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ CKB A02;
    public final /* synthetic */ Function1 A03;

    public DO8(MediaViewFragment mediaViewFragment, ThreadKey threadKey, CKB ckb, Function1 function1) {
        this.A02 = ckb;
        this.A03 = function1;
        this.A00 = mediaViewFragment;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC36397HQx
    public void C0b() {
        Function1 function1;
        CKB ckb = this.A02;
        if ((ckb == CKB.A03 || ckb == CKB.A02) && (function1 = this.A03) != null) {
            AbstractC22353AkE.A1V(function1, this.A00.A1R());
        }
    }

    @Override // p000X.InterfaceC36397HQx
    public void CEW(String str) {
        if (this.A02 == CKB.A05) {
            new AnonymousClass873(C18O.A0g(this.A01)).A00(0, 26, str);
        }
    }

    @Override // p000X.InterfaceC36397HQx
    public void CEX() {
        if (this.A02 == CKB.A05) {
            new AnonymousClass873(C18O.A0g(this.A01)).A00(1, 26, null);
        }
    }

    @Override // p000X.InterfaceC36397HQx
    public void CFH() {
    }

    @Override // p000X.InterfaceC36397HQx
    public void CRA(Message message, MediaResource mediaResource) {
    }

    @Override // p000X.InterfaceC36397HQx
    public void CTP(C5QV c5qv, MediaResource mediaResource) {
    }
}
