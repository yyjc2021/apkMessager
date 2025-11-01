package com.facebook.messaging.groups.plugins.groupphoto.threadsettingsmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.C0X0;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C51152Oc;
import p000X.FND;
import p000X.GCL;
import p000X.JX5;

/* loaded from: classes7.dex */
public final class ChangeGroupImageMenuItem {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public ThreadSummary A03;
    public Capabilities A04;

    public final GCL A00() {
        ThreadSummary threadSummary = this.A03;
        C272118f.A01(67978);
        return new GCL(FND.A2B, C51152Oc.A00(threadSummary) ? 2132032916 : 2132032917);
    }

    public final void A01() {
        JX5 jx5 = (JX5) C273318u.A05(this.A00, 114970);
        ThreadSummary threadSummary = this.A03;
        jx5.A01(this.A01, this.A02, threadSummary, this.A04).show();
    }
}
