package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.5fF */
/* loaded from: classes4.dex */
public final class C117255fF {
    public final InterfaceC50553OYf A00;
    public final InterfaceC50553OYf A01;

    public C117255fF() {
        C31701Wa c31701Wa = new C31701Wa();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c31701Wa.A05(2073600000L, timeUnit);
        this.A00 = c31701Wa.A02();
        C31701Wa c31701Wa2 = new C31701Wa();
        c31701Wa2.A05(2073600000L, timeUnit);
        this.A01 = c31701Wa2.A02();
    }

    public MediaResource A00(MediaResource mediaResource) {
        MediaResource mediaResourceA0p;
        String str;
        InterfaceC50553OYf interfaceC50553OYf = this.A00;
        synchronized (interfaceC50553OYf) {
            GLD gldA00 = GLD.A00(mediaResource);
            C7QA c7qa = (C7QA) interfaceC50553OYf.AsH(gldA00);
            if (c7qa == null) {
                mediaResourceA0p = null;
            } else {
                mediaResourceA0p = c7qa.A00;
                if (mediaResourceA0p != null && ((str = mediaResourceA0p.A10) == null || !str.equals(mediaResource.A10))) {
                    C5VS c5vsA01 = C5VS.A01(mediaResourceA0p);
                    c5vsA01.A0S = mediaResourceA0p.A0S;
                    c5vsA01.A0z = mediaResource.A10;
                    c5vsA01.A0K = mediaResource.A0K;
                    mediaResourceA0p = AbstractC93734aB.A0p(c5vsA01);
                    C7QA c7qa2 = new C7QA();
                    c7qa2.A00 = mediaResourceA0p;
                    c7qa2.A01 = true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC50553OYf.Cju(gldA00, c7qa2);
                }
            }
        }
        return mediaResourceA0p;
    }

    public void A01(MediaResource mediaResource, MediaResource mediaResource2) {
        InterfaceC50553OYf interfaceC50553OYf = this.A00;
        synchronized (interfaceC50553OYf) {
            boolean zA1S = AnonymousClass001.A1S(mediaResource2);
            GLD gldA00 = GLD.A00(mediaResource);
            C7QA c7qa = new C7QA();
            c7qa.A00 = mediaResource2;
            c7qa.A01 = zA1S;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC50553OYf.Cju(gldA00, c7qa);
        }
    }

    public void A02(MediaResource mediaResource, boolean z) {
        if (z) {
            InterfaceC50553OYf interfaceC50553OYf = this.A01;
            synchronized (interfaceC50553OYf) {
                interfaceC50553OYf.BUV(GLD.A00(mediaResource));
            }
        } else {
            InterfaceC50553OYf interfaceC50553OYf2 = this.A00;
            synchronized (interfaceC50553OYf2) {
                interfaceC50553OYf2.BUV(GLD.A00(mediaResource));
            }
        }
    }
}
