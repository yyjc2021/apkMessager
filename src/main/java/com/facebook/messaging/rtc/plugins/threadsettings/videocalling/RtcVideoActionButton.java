package com.facebook.messaging.rtc.plugins.threadsettings.videocalling;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import p000X.C209469xc;
import p000X.EnumC34141dR;
import p000X.HRZ;
import p000X.ViewOnClickListenerC34496GaU;

/* loaded from: classes9.dex */
public final class RtcVideoActionButton {
    public Context A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public ThreadSummary A03;
    public HRZ A04;
    public User A05;

    public final C209469xc A00() {
        return new C209469xc(null, new ViewOnClickListenerC34496GaU(this.A00, this.A01, this.A02, this.A03, this.A04, this.A05), EnumC34141dR.A0i, 2132034390, 2132034391, true, false, false);
    }
}
