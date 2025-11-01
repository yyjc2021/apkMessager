package p000X;

import com.facebook.messaging.attachments.ImageAttachmentData;

/* loaded from: classes5.dex */
public final class AE9 implements InterfaceC21999Adw {

    /* renamed from: $t */
    public final int f778$t;
    public final Object A00;
    public final Object A01;

    public AE9(Object obj, Object obj2, int i) {
        this.f778$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC21999Adw
    public void Buw(C181488gO c181488gO) {
        if (this.f778$t == 0) {
            ((InterfaceC21986Adj) this.A00).Bs9(((C6TD) this.A01).A04, c181488gO);
            return;
        }
        InterfaceC22117Afz interfaceC22117Afz = (InterfaceC22117Afz) this.A01;
        ImageAttachmentData imageAttachmentData = (ImageAttachmentData) this.A00;
        C24750yX.A0F(imageAttachmentData);
        interfaceC22117Afz.CJp(imageAttachmentData, c181488gO);
    }
}
