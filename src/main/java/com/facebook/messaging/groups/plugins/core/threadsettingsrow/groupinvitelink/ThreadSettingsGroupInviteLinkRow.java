package com.facebook.messaging.groups.plugins.core.threadsettingsrow.groupinvitelink;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC93764aE;
import p000X.C2TH;
import p000X.C35533Gtw;
import p000X.ECI;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;
import p000X.InterfaceC30127E9n;
import p000X.ViewOnClickListenerC34508Gag;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes7.dex */
public final class ThreadSettingsGroupInviteLinkRow {
    public final Context A00;
    public final ThreadSummary A01;
    public final InterfaceC30127E9n A02;
    public final FbUserSession A03;

    public ThreadSettingsGroupInviteLinkRow(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, InterfaceC30127E9n interfaceC30127E9n) {
        AbstractC93764aE.A0k(1, context, interfaceC30127E9n, fbUserSession);
        this.A00 = context;
        this.A01 = threadSummary;
        this.A02 = interfaceC30127E9n;
        this.A03 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C35533Gtw A00() {
        GS9 gs9A00;
        int i;
        String string;
        GroupThreadData groupThreadDataAqk;
        JoinableInfo joinableInfo;
        View.OnClickListener viewOnClickListenerC34508Gag;
        GroupThreadData groupThreadDataAqk2;
        JoinableInfo joinableInfo2;
        Uri uri;
        String string2;
        ThreadSummary threadSummary = this.A01;
        if (!ThreadKey.A0a(ECI.A0O(threadSummary))) {
            FbUserSession fbUserSession = this.A03;
            gs9A00 = GS9.A00();
            Context context = this.A00;
            GS9.A01(context, gs9A00, 2132034373);
            gs9A00.A02 = FND.A1D;
            gs9A00.A00 = 85958469L;
            if (C2TH.A04(threadSummary)) {
                string = null;
            } else if (threadSummary == null || (groupThreadDataAqk = threadSummary.Aqk()) == null || (joinableInfo = groupThreadDataAqk.A06) == null) {
                i = 2132023330;
                string = context.getString(i);
            } else {
                boolean z = joinableInfo.A06;
                i = 2132023331;
                if (!z) {
                }
                string = context.getString(i);
            }
            gs9A00.A0D = string;
            gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A4j, null, null);
            viewOnClickListenerC34508Gag = new ViewOnClickListenerC34508Gag(fbUserSession, this, 25);
        } else {
            if (threadSummary == null || (groupThreadDataAqk2 = threadSummary.Aqk()) == null || (joinableInfo2 = groupThreadDataAqk2.A06) == null || (uri = joinableInfo2.A00) == null || (string2 = uri.toString()) == null || string2.length() == 0) {
                return null;
            }
            gs9A00 = GS9.A00();
            GS9.A01(this.A00, gs9A00, 2132034373);
            gs9A00.A02 = FND.A1D;
            gs9A00.A00 = 85958469L;
            gs9A00.A0D = null;
            GS9.A02(EnumC34141dR.A22, null, gs9A00);
            gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A4j, null, null);
            viewOnClickListenerC34508Gag = ViewOnClickListenerC34510Gai.A00(this, 48);
        }
        return C35533Gtw.A00(viewOnClickListenerC34508Gag, gs9A00);
    }
}
