package com.facebook.messaging.business.ads.plugins.whatsappnumbersharing.topsheetcontainer;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.model.ComposerTopSheetOpenParams;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import p000X.C136706ay;
import p000X.C18Q;
import p000X.C25034BpP;
import p000X.C29111DnK;
import p000X.EBB;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class WhatsAppNumberSharingTopSheetContainerImplementation {
    public Context A00;
    public FbUserSession A01;
    public LithoView A02;
    public C136706ay A03;
    public ComposerTopSheetOpenParams A04;
    public EBB A05;
    public ThreadViewColorScheme A06;
    public boolean A07;

    public static final void A00(Uri uri, FbUserSession fbUserSession, WhatsAppNumberSharingTopSheetContainerImplementation whatsAppNumberSharingTopSheetContainerImplementation, String str, String str2) {
        ThreadViewColorScheme threadViewColorScheme = whatsAppNumberSharingTopSheetContainerImplementation.A06;
        if (threadViewColorScheme == null || !whatsAppNumberSharingTopSheetContainerImplementation.A07 || uri == null) {
            return;
        }
        C29111DnK c29111DnK = new C29111DnK(uri, fbUserSession, whatsAppNumberSharingTopSheetContainerImplementation, str, str2);
        C18Q.A0W(fbUserSession, str, str2);
        C25034BpP c25034BpP = new C25034BpP();
        c25034BpP.A01 = fbUserSession;
        c25034BpP.A04 = str;
        c25034BpP.A03 = str2;
        c25034BpP.A00 = uri;
        c25034BpP.A02 = threadViewColorScheme;
        c25034BpP.A05 = c29111DnK;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LithoView lithoView = whatsAppNumberSharingTopSheetContainerImplementation.A02;
        if (lithoView != null) {
            lithoView.A10(c25034BpP);
        }
    }
}
