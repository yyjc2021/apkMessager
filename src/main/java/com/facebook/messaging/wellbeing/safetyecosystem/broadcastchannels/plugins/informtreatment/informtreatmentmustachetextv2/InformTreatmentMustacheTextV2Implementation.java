package com.facebook.messaging.wellbeing.safetyecosystem.broadcastchannels.plugins.informtreatment.informtreatmentmustachetextv2;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.mustache.MustacheActionMetadata;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.C0C4;
import p000X.C181488gO;
import p000X.C18Q;
import p000X.C1GB;
import p000X.C22472AmC;
import p000X.C24750yX;
import p000X.C26T;
import p000X.C26u;
import p000X.C41681s6;
import p000X.C9L2;
import p000X.InterfaceC187048r6;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class InformTreatmentMustacheTextV2Implementation {
    public Context A00;
    public FbUserSession A01;
    public InterfaceC187048r6 A02;
    public C181488gO A03;

    @NeverInline
    public InformTreatmentMustacheTextV2Implementation(Context context, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO) {
        C18Q.A0J(1, c181488gO, interfaceC187048r6, context, fbUserSession);
        this.A03 = c181488gO;
        this.A02 = interfaceC187048r6;
        this.A00 = context;
        this.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final C26T A00(C1GB c1gb, C41681s6 c41681s6) {
        String str;
        C24750yX.A0G(c1gb, 1);
        C26u c26uA0V = AbstractC165607oQ.A0V(c1gb, c41681s6);
        FbUserSession fbUserSession = this.A01;
        C181488gO c181488gO = this.A03;
        MustacheActionMetadata mustacheActionMetadata = c181488gO.A03.A0u;
        Uri uriA04 = (mustacheActionMetadata == null || (str = mustacheActionMetadata.A00) == null) ? null : C0C4.A04(str);
        InterfaceC187048r6 interfaceC187048r6 = this.A02;
        C22472AmC c22472AmC = new C22472AmC(27, uriA04, this, fbUserSession);
        C9L2 c9l2 = new C9L2();
        c9l2.A00 = fbUserSession;
        c9l2.A01 = interfaceC187048r6;
        c9l2.A02 = c181488gO;
        c9l2.A03 = c22472AmC;
        return AbstractC165617oR.A0G(c26uA0V, c9l2);
    }
}
