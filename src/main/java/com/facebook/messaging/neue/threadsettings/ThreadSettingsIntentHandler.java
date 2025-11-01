package com.facebook.messaging.neue.threadsettings;

import android.content.Context;
import com.facebook.common.callercontext.CallerContextable;
import p000X.AbstractC272018e;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C27801Bb;
import p000X.C45U;
import p000X.InterfaceC76673fl;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public final class ThreadSettingsIntentHandler implements CallerContextable {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;

    public static final ThreadSettingsIntentHandler A00(C45U c45u) {
        ThreadSettingsIntentHandler threadSettingsIntentHandler = new ThreadSettingsIntentHandler();
        threadSettingsIntentHandler.A02 = new C271918d((InterfaceC76673fl) null, 147489);
        threadSettingsIntentHandler.A03 = C271818c.A00(99934);
        Context context = (Context) AbstractC272018e.A09(null, 66026);
        threadSettingsIntentHandler.A00 = context;
        threadSettingsIntentHandler.A01 = new C27801Bb(context, 65901);
        threadSettingsIntentHandler.A04 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsIntentHandler;
    }
}
