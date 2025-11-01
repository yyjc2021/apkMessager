package com.facebook.messaging.friending.plugins.friendrequestinboxviewbinders.headerviewbinder;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC877946x;
import p000X.C0X0;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26T;
import p000X.C26u;
import p000X.C27565Cxi;
import p000X.C33I;
import p000X.C33z;
import p000X.C41681s6;
import p000X.InterfaceC875145m;
import p000X.InterfaceC877646s;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class FriendRequestHeaderViewBinderImplementation {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public InterfaceC875145m A03;
    public C41681s6 A04;
    public C27565Cxi A05;
    public Function0 A06;
    public Function0 A07;

    public final C26T A00(InterfaceC877646s interfaceC877646s, MigColorScheme migColorScheme) {
        C26u c26uA00 = C26D.A00(this.A04);
        ((AbstractC877946x) interfaceC877646s).AxD();
        boolean z = ((C33z) interfaceC877646s).A00;
        FbUserSession fbUserSession = this.A02;
        Function0 function0 = this.A06;
        Function0 function02 = this.A07;
        C18O.A1L(fbUserSession, 1, function0);
        C24750yX.A0G(function02, 4);
        C33I c33i = new C33I();
        c33i.A00 = fbUserSession;
        c33i.A01 = migColorScheme;
        c33i.A02 = function0;
        c33i.A03 = function02;
        c33i.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26uA00.A2P(c33i);
        return c26uA00.A00;
    }
}
