package com.facebook.payments.p2p.messenger.plugins.threadsettingsactionbutton.payentrypoint;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC272018e;
import p000X.AbstractC44812L6r;
import p000X.C0M4;
import p000X.C182898j8;
import p000X.C18N;
import p000X.C1C7;
import p000X.C1YA;
import p000X.C209469xc;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C2N6;
import p000X.C3KK;
import p000X.EnumC34141dR;
import p000X.GE9;
import p000X.InterfaceC30126E9m;
import p000X.InterfaceC88924Cq;
import p000X.ViewOnClickListenerC48817NbU;

/* loaded from: classes9.dex */
public final class ThreadSettingsPaymentsActionButton {
    public static final EnumC34141dR A01 = C3KK.A00("USD");
    public final C0M4 A00 = C271818c.A00(49324);

    public static boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, User user, Capabilities capabilities) {
        if (!((C1YA) C272118f.A01(67656)).A00() && (user == null || !user.A05)) {
            C0M4 c0m4 = ((C182898j8) AbstractC272018e.A05(68409)).A00.A00;
            if (C18N.A1X((InterfaceC88924Cq) c0m4.get(), 36312651411494270L) && threadSummary != null && capabilities.A00(0) && C18N.A1X((InterfaceC88924Cq) c0m4.get(), 36312651411428733L)) {
                return !((GE9) C1C7.A04(fbUserSession, 81932)).A05(threadKey);
            }
        }
        return false;
    }

    public C209469xc A01(FbUserSession fbUserSession, InterfaceC30126E9m interfaceC30126E9m) {
        int i = C18N.A1X(AbstractC44812L6r.A0e(((C182898j8) AbstractC272018e.A05(68409)).A00), 36312651414312332L) ? 2132034386 : 2132034387;
        ViewOnClickListenerC48817NbU viewOnClickListenerC48817NbU = new ViewOnClickListenerC48817NbU(16, fbUserSession, this, interfaceC30126E9m);
        EnumC34141dR enumC34141dR = A01;
        C2N6.A07(enumC34141dR, "migButtonIconName");
        return new C209469xc(null, viewOnClickListenerC48817NbU, enumC34141dR, i, i, true, false, false);
    }
}
