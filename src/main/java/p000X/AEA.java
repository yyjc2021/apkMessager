package p000X;

import com.facebook.messaging.attachments.ImageAttachmentData;

/* loaded from: classes5.dex */
public final class AEA implements InterfaceC21999Adw {

    /* renamed from: $t */
    public final int f779$t;
    public final Object A00;
    public final Object A01;

    public AEA(Object obj, Object obj2, int i) {
        this.f779$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC21999Adw
    public final void Buw(C181488gO c181488gO) {
        if (this.f779$t == 0) {
            ((InterfaceC22117Afz) this.A01).CJp((ImageAttachmentData) this.A00, c181488gO);
            return;
        }
        C273418w.A0G((C273418w) this.A00);
        C9LQ c9lq = (C9LQ) this.A01;
        c9lq.A03.CIl(c9lq.A01);
    }
}
