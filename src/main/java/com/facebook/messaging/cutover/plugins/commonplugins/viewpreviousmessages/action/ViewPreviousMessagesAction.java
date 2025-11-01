package com.facebook.messaging.cutover.plugins.commonplugins.viewpreviousmessages.action;

import p000X.C31780EtG;
import p000X.C6FS;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class ViewPreviousMessagesAction {
    public static final C31780EtG A00(String str) {
        C6FS c6fs = C6FS.A2A;
        C31780EtG c31780EtG = new C31780EtG();
        c31780EtG.A01 = str;
        c31780EtG.A00 = c6fs;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31780EtG;
    }
}
