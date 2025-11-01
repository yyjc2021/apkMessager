package com.facebook.messaging.editmessage.plugins.editmessage.composertopsheet;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC165607oQ;
import p000X.C0RU;
import p000X.C18P;
import p000X.C22395Akv;
import p000X.C24750yX;
import p000X.C41681s6;
import p000X.C49332Fj;
import p000X.C9O7;
import p000X.EBB;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class OrcaEditMessageComposerTopSheetContainerImplementation {
    public Context A00;
    public FbUserSession A01;
    public LithoView A02;
    public EBB A03;
    public MigColorScheme A04;

    public static final void A00(FbUserSession fbUserSession, OrcaEditMessageComposerTopSheetContainerImplementation orcaEditMessageComposerTopSheetContainerImplementation) {
        Context context = orcaEditMessageComposerTopSheetContainerImplementation.A00;
        if (context != null) {
            new C41681s6(context);
            LithoView lithoView = orcaEditMessageComposerTopSheetContainerImplementation.A02;
            if (lithoView == null) {
                C24750yX.A0O("view");
                throw C0RU.createAndThrow();
            }
            MigColorScheme migColorScheme = orcaEditMessageComposerTopSheetContainerImplementation.A04;
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C22395Akv(orcaEditMessageComposerTopSheetContainerImplementation, 39));
            orcaEditMessageComposerTopSheetContainerImplementation.A04.B7P();
            C18P.A1I(fbUserSession, migColorScheme);
            C9O7 c9o7 = new C9O7();
            c9o7.A00 = fbUserSession;
            c9o7.A03 = migColorScheme;
            c9o7.A01 = c49332FjA0b;
            c9o7.A02 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c9o7);
        }
    }
}
