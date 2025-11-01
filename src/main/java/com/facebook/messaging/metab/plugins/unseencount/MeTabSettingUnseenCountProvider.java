package com.facebook.messaging.metab.plugins.unseencount;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;
import p000X.AbstractC069208n;
import p000X.C08O;
import p000X.C124255t9;
import p000X.C24750yX;
import p000X.InterfaceC162487io;

/* loaded from: classes4.dex */
public final class MeTabSettingUnseenCountProvider {
    public final Context A00;
    public final FbUserSession A01;
    public final C124255t9 A02;
    public final InterfaceC162487io A03;
    public final Context A04;
    public final FbUserSession A05;
    public final InterfaceC162487io A06;

    public MeTabSettingUnseenCountProvider(Context context, FbUserSession fbUserSession, InterfaceC162487io interfaceC162487io) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(interfaceC162487io, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A00 = context;
        this.A03 = interfaceC162487io;
        this.A01 = fbUserSession;
        Class<?> cls = getClass();
        Map map = C08O.A03;
        C24750yX.A0G(cls, 1);
        AbstractC069208n.A01(cls);
        this.A02 = C124255t9.A00(context, fbUserSession, interfaceC162487io);
        this.A04 = context;
        this.A06 = interfaceC162487io;
        this.A05 = fbUserSession;
    }
}
