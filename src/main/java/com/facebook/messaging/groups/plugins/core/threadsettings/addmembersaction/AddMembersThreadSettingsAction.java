package com.facebook.messaging.groups.plugins.core.threadsettings.addmembersaction;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC10740Re;
import p000X.C18N;
import p000X.C1CO;
import p000X.C209469xc;
import p000X.EnumC34141dR;
import p000X.HRZ;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes7.dex */
public final class AddMembersThreadSettingsAction {
    public Context A00;
    public AbstractC10740Re A01;
    public FbUserSession A02;
    public ThreadKey A03;
    public ThreadSummary A04;
    public HRZ A05;

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C209469xc A00() {
        boolean z;
        ThreadSummary threadSummary;
        GroupThreadData groupThreadDataAqk;
        JoinableInfo joinableInfo;
        if (!this.A03.A1L() || (threadSummary = this.A04) == null || (groupThreadDataAqk = threadSummary.Aqk()) == null || (joinableInfo = groupThreadDataAqk.A06) == null) {
            z = false;
        } else {
            z = true;
            if (!joinableInfo.A06 || !C18N.A1X(C1CO.A05(this.A02), 72343754823968945L)) {
            }
        }
        ViewOnClickListenerC34510Gai viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(this, 47);
        EnumC34141dR enumC34141dR = EnumC34141dR.A1f;
        int i = 2132034380;
        int i2 = 2132034379;
        if (z) {
            i = 2132034393;
            i2 = 2132034392;
        }
        return new C209469xc(null, viewOnClickListenerC34510GaiA00, enumC34141dR, i2, i, true, false, false);
    }
}
