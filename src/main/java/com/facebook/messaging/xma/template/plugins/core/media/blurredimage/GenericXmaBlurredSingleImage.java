package com.facebook.messaging.xma.template.plugins.core.media.blurredimage;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.google.common.collect.ImmutableList;
import p000X.AE0;
import p000X.AbstractC165607oQ;
import p000X.AnonymousClass001;
import p000X.C0C4;
import p000X.C119085j7;
import p000X.C138736ef;
import p000X.C181488gO;
import p000X.C186908qo;
import p000X.C18O;
import p000X.C18P;
import p000X.C41681s6;
import p000X.C8Z6;
import p000X.C9Q3;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC22305AjS;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class GenericXmaBlurredSingleImage {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public InterfaceC22305AjS A02;
    public C181488gO A03;
    public Float A04;

    public final C9Q3 A00(C41681s6 c41681s6) {
        C119085j7 c119085j7A0y;
        String strA15;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        if (interfaceC187048r6 != null) {
            FbUserSession fbUserSessionA0K = C18P.A0K();
            InterfaceC22305AjS interfaceC22305AjS = this.A02;
            C138736ef c138736efAyI = interfaceC22305AjS.AyI();
            if (c138736efAyI != null && (c119085j7A0y = c138736efAyI.A0y()) != null && (strA15 = AbstractC165607oQ.A15(c119085j7A0y)) != null) {
                C181488gO c181488gO = this.A03;
                Float f = this.A04;
                C18O.A1M(fbUserSessionA0K, 2, c181488gO);
                AE0 ae0 = new AE0();
                ae0.A01 = c41681s6;
                ae0.A00 = fbUserSessionA0K;
                ae0.A03 = interfaceC22305AjS;
                ae0.A04 = c181488gO;
                ae0.A02 = interfaceC187048r6;
                ae0.A05 = f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                try {
                    Uri uriA04 = C0C4.A04(strA15);
                    if (uriA04 != null) {
                        ImageAttachmentUris imageAttachmentUris = new ImageAttachmentUris(uriA04);
                        C8Z6 c8z6 = new C8Z6(c181488gO);
                        ImmutableList immutableListM411of = ImmutableList.m411of((Object) new ImageAttachmentData(null, imageAttachmentUris, null, null, null, null, null, null, null, null, null, null, 0, 0, 0L, false, false, false, false, false));
                        if (immutableListM411of == null) {
                            immutableListM411of = ImmutableList.m410of();
                        }
                        c8z6.A0R = immutableListM411of;
                        C186908qo c186908qoA05 = C9Q3.A05(c41681s6);
                        c186908qoA05.A2P(fbUserSessionA0K);
                        c186908qoA05.A2R(new C181488gO(c8z6));
                        c186908qoA05.A2Q(ae0);
                        return c186908qoA05.A2N();
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                throw AnonymousClass001.A0O();
            }
        }
        return null;
    }
}
