package com.facebook.messaging.livelocation.bindings;

import p000X.C159167dC;
import p000X.C63012tB;
import p000X.EDL;

/* loaded from: classes7.dex */
public class MessengerLiveLocationBooter extends C63012tB {
    public MessengerLiveLocationBooter() {
        C159167dC c159167dC = new C159167dC();
        super(new EDL(new Object[]{"android.intent.action.MY_PACKAGE_REPLACED", c159167dC}, "android.intent.action.BOOT_COMPLETED", c159167dC));
    }
}
