package com.facebook.messaging.communitymessaging.plugins.multireact.messagewrapperdecoration;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC90674Kz;
import p000X.C0X0;
import p000X.C181488gO;
import p000X.C24750yX;
import p000X.InterfaceC165037nE;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC21989Adm;

/* loaded from: classes5.dex */
public final class MessageMultiReactPillWrapper {
    public final C0X0 A00;
    public final FbUserSession A01;
    public final AbstractC90674Kz A02;
    public final InterfaceC187048r6 A03;
    public final InterfaceC165037nE A04;
    public final InterfaceC21989Adm A05;
    public final C181488gO A06;
    public final Capabilities A07;
    public final Context A08;

    public MessageMultiReactPillWrapper(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC187048r6 interfaceC187048r6, InterfaceC165037nE interfaceC165037nE, InterfaceC21989Adm interfaceC21989Adm, C181488gO c181488gO, Capabilities capabilities) {
        C24750yX.A0G(interfaceC187048r6, 4);
        C24750yX.A0G(interfaceC21989Adm, 5);
        C24750yX.A0G(interfaceC165037nE, 6);
        C24750yX.A0G(abstractC90674Kz, 7);
        C24750yX.A0G(c0x0, 8);
        this.A08 = context;
        this.A07 = capabilities;
        this.A06 = c181488gO;
        this.A03 = interfaceC187048r6;
        this.A05 = interfaceC21989Adm;
        this.A04 = interfaceC165037nE;
        this.A02 = abstractC90674Kz;
        this.A00 = c0x0;
        this.A01 = fbUserSession;
    }
}
