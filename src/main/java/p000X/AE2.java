package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.attachment.VideoData;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AE2 implements InterfaceC22170Agy {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ ImageAttachmentData A02;
    public final /* synthetic */ InterfaceC187048r6 A03;
    public final /* synthetic */ VideoData A04;
    public final /* synthetic */ C8Z1 A05;
    public final /* synthetic */ C8W9 A06;
    public final /* synthetic */ C181488gO A07;

    public AE2(FbUserSession fbUserSession, C41681s6 c41681s6, ImageAttachmentData imageAttachmentData, InterfaceC187048r6 interfaceC187048r6, VideoData videoData, C8Z1 c8z1, C8W9 c8w9, C181488gO c181488gO) {
        this.A02 = imageAttachmentData;
        this.A00 = fbUserSession;
        this.A01 = c41681s6;
        this.A07 = c181488gO;
        this.A03 = interfaceC187048r6;
        this.A06 = c8w9;
        this.A04 = videoData;
        this.A05 = c8z1;
    }

    @Override // p000X.InterfaceC22170Agy
    public C1GB ACX() {
        return null;
    }

    @Override // p000X.InterfaceC22170Agy
    public C1GB ACi() {
        return null;
    }

    @Override // p000X.InterfaceC22170Agy
    public C1GB ACn(C8W2 c8w2, C8W1 c8w1, C8W3[] c8w3Arr, boolean[] zArr, boolean z, boolean z2) {
        C24750yX.A0G(c8w1, 0);
        ImageAttachmentData imageAttachmentData = this.A02;
        if (imageAttachmentData != null) {
            FbUserSession fbUserSession = this.A00;
            C41681s6 c41681s6 = this.A01;
            C181488gO c181488gO = this.A07;
            InterfaceC187048r6 interfaceC187048r6 = this.A03;
            C8W9 c8w9 = this.A06;
            if (c8w9 != null) {
                return C183728kj.A07(fbUserSession, c41681s6, imageAttachmentData, interfaceC187048r6, c8w1, c8w9, c181488gO);
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        VideoData videoData = this.A04;
        if (videoData == null) {
            FbUserSession fbUserSession2 = this.A00;
            C41681s6 c41681s62 = this.A01;
            C181488gO c181488gO2 = this.A07;
            C8Z1 c8z1 = this.A05;
            if (c8z1 != null) {
                return C183728kj.A08(fbUserSession2, c41681s62, this.A03, c8z1, c8w1, c181488gO2);
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        FbUserSession fbUserSession3 = this.A00;
        C181488gO c181488gO3 = this.A07;
        InterfaceC187048r6 interfaceC187048r62 = this.A03;
        boolean z3 = c181488gO3.A03.A2I;
        C29Y c29y = C29X.A02;
        C29X c29xA0I = AbstractC165637oT.A0I(C61682qx.A00(null, C0RG.A15, 0, Double.doubleToRawLongBits(97.0d)), 154.0d, 0);
        C41681s6 c41681s63 = this.A01;
        C29X c29xA0T = AbstractC165637oT.A0T(c29xA0I, C0RG.A1G, new AWA(c41681s63, (C183728kj) c41681s63.A02));
        C196319Na c196319Na = new C196319Na();
        c196319Na.A01 = fbUserSession3;
        c196319Na.A05 = c181488gO3;
        c196319Na.A04 = videoData;
        c196319Na.A03 = interfaceC187048r62;
        c196319Na.A00 = 0.6f;
        c196319Na.A06 = z3;
        c196319Na.A02 = c29xA0T;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c196319Na;
    }
}
