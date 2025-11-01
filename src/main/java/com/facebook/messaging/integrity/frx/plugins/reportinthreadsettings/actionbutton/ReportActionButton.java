package com.facebook.messaging.integrity.frx.plugins.reportinthreadsettings.actionbutton;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC93764aE;
import p000X.C0X0;
import p000X.C209469xc;
import p000X.EnumC34141dR;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes7.dex */
public final class ReportActionButton {
    public final Context A00;
    public final C0X0 A01;
    public final FbUserSession A02;
    public final ThreadSummary A03;

    public ReportActionButton(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        AbstractC93764aE.A0k(1, context, c0x0, fbUserSession);
        this.A00 = context;
        this.A03 = threadSummary;
        this.A01 = c0x0;
        this.A02 = fbUserSession;
    }

    public final C209469xc A00() {
        return new C209469xc(null, ViewOnClickListenerC34510Gai.A00(this, 50), EnumC34141dR.A0n, 2132031648, 2132026237, true, false, false);
    }
}
