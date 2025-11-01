package p000X;

import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewDisableProfileImgParamsMetadata;

/* renamed from: X.7oh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C165777oh extends C149256xQ {
    public final C0K4 A00;
    public final boolean A01;
    public final C0K4 A02;
    public final C0K4 A03;

    public C165777oh(C144716pH c144716pH, InterfaceC164847mr interfaceC164847mr, InterfaceC164637mW interfaceC164637mW, InterfaceC22349AkA interfaceC22349AkA, EA0 ea0, boolean z) {
        boolean z2;
        super(c144716pH, interfaceC164847mr, interfaceC164637mW, interfaceC22349AkA, ea0, null);
        C34781ei c34781ei = (C34781ei) C273418w.A0D(super.A00);
        InterfaceC22349AkA interfaceC22349AkA2 = this.A0W;
        if (c34781ei.A1U(AbstractC93744aC.A0n(interfaceC22349AkA2.BIw()))) {
            z2 = true;
        } else {
            ThreadViewDisableProfileImgParamsMetadata threadViewDisableProfileImgParamsMetadata = (ThreadViewDisableProfileImgParamsMetadata) interfaceC22349AkA2.BIu().A00(ThreadViewDisableProfileImgParamsMetadata.A01);
            z2 = threadViewDisableProfileImgParamsMetadata != null ? threadViewDisableProfileImgParamsMetadata.A00 : false;
        }
        this.A01 = z2;
        Integer num = C0RG.A01;
        this.A00 = AnonymousClass016.A00(num, new C22431AlV(14, interfaceC164847mr, this, z));
        this.A02 = AnonymousClass016.A00(num, new C22398Aky(41, interfaceC164637mW, this));
        this.A03 = AnonymousClass016.A00(num, AY3.A00);
    }

    @Override // p000X.C149256xQ
    public C0K4 A00() {
        return this.A00;
    }

    @Override // p000X.C149256xQ
    public C0K4 A01() {
        return this.A02;
    }

    @Override // p000X.C149256xQ, p000X.InterfaceC164847mr
    public C0K4 Ax9() {
        return this.A03;
    }
}
