package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;

/* renamed from: X.77p, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C77p implements InterfaceC30531Og {
    public final C273418w A00;
    public final ThreadKey A01;
    public final C4H5 A02;
    public final Context A03;

    public C77p(Context context, ThreadKey threadKey, C4H5 c4h5) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(c4h5, 3);
        this.A03 = context;
        this.A01 = threadKey;
        this.A02 = c4h5;
        this.A00 = C273518x.A00(68544);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
            throw C18P.A0c(str);
        }
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C0M4 c0m4 = this.A00.A00;
        C141896kN c141896kN = (C141896kN) c0m4.get();
        ThreadKey threadKey = this.A01;
        if (c141896kN.A04(fbUserSessionA06, threadKey)) {
            C4H5 c4h5 = this.A02;
            c4h5.ARf(ActivateText.A04);
            c4h5.ARf(FocusTextEvent.A03);
            ((C141896kN) c0m4.get()).A03(fbUserSessionA06, threadKey);
        }
    }
}
