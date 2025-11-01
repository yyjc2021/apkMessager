package com.facebook.messaging.groups.plugins.core.threadsettingsmenuitem.changegroupname;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AnonymousClass001;
import p000X.C0A8;
import p000X.C0X0;
import p000X.C24750yX;
import p000X.C2P5;
import p000X.ECJ;
import p000X.FND;
import p000X.GCL;
import p000X.GEi;

/* loaded from: classes7.dex */
public abstract class ChangeGroupNameMenuItem {
    public static final GCL A00() {
        return new GCL(FND.A2g, 2132028995);
    }

    public static final void A01(C0X0 c0x0, ThreadKey threadKey, ThreadSummary threadSummary) {
        C24750yX.A0J(c0x0, threadKey);
        if (C0A8.A01(c0x0)) {
            if (threadSummary == null) {
                throw AnonymousClass001.A0O();
            }
            CallerContext callerContextA0C = CallerContext.A0C("ChangeGroupNameMenuItem", "messenger_thread_settings_set_group_name");
            if (C2P5.A0F(threadSummary) || threadSummary.A2W) {
                GEi.A00(c0x0, callerContextA0C, threadKey, threadSummary.A1s);
            }
        }
    }

    public static final boolean A02(ThreadSummary threadSummary, Capabilities capabilities) {
        C24750yX.A0G(capabilities, 2);
        return (threadSummary == null || !capabilities.A00(60) || capabilities.A00(81) || ECJ.A1U(threadSummary)) ? false : true;
    }
}
