package com.facebook.messaging.communitymessaging.plugins.suggestedcommunitychats.suggestedcommunitychatsviewbinder;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC272018e;
import p000X.C0X0;
import p000X.C18Q;
import p000X.C22408Al8;
import p000X.C24346BeJ;
import p000X.C24750yX;
import p000X.C31737Erc;
import p000X.C673633q;
import p000X.EnumC35341fo;
import p000X.GKG;
import p000X.InterfaceC877646s;
import p000X.InterfaceC88804Cb;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class SuggestedCommunityChatsViewBinderImplementation {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public InterfaceC88804Cb A03;
    public EnumC35341fo A04;

    public final C24346BeJ A00(InterfaceC877646s interfaceC877646s, MigColorScheme migColorScheme) {
        C673633q c673633q = (C673633q) interfaceC877646s;
        AbstractC272018e.A05(147666);
        Context context = this.A00;
        FbUserSession fbUserSession = this.A02;
        C0X0 c0x0 = this.A01;
        InterfaceC88804Cb interfaceC88804Cb = this.A03;
        EnumC35341fo enumC35341fo = this.A04;
        C18Q.A0J(1, context, fbUserSession, c0x0, interfaceC88804Cb);
        GKG gkg = new GKG();
        gkg.A00 = context;
        gkg.A02 = fbUserSession;
        gkg.A01 = c0x0;
        gkg.A03 = interfaceC88804Cb;
        gkg.A04 = enumC35341fo;
        gkg.A05 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C31737Erc c31737Erc = c673633q.A02;
        C22408Al8 c22408Al8A08 = C22408Al8.A08(gkg, c673633q, 40);
        C24750yX.A0G(c31737Erc, 3);
        C24346BeJ c24346BeJ = new C24346BeJ();
        c24346BeJ.A00 = fbUserSession;
        c24346BeJ.A02 = migColorScheme;
        c24346BeJ.A01 = c31737Erc;
        c24346BeJ.A03 = c22408Al8A08;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24346BeJ;
    }
}
