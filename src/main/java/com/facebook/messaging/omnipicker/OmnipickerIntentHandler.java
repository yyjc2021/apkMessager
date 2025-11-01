package com.facebook.messaging.omnipicker;

import android.content.Context;
import p000X.AbstractC272018e;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C27801Bb;
import p000X.C45U;
import p000X.InterfaceC76673fl;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public final class OmnipickerIntentHandler {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;

    public static final OmnipickerIntentHandler A00(C45U c45u) {
        OmnipickerIntentHandler omnipickerIntentHandler = new OmnipickerIntentHandler();
        omnipickerIntentHandler.A01 = C271818c.A00(65727);
        Context context = (Context) AbstractC272018e.A06(66026);
        omnipickerIntentHandler.A00 = context;
        omnipickerIntentHandler.A02 = new C27801Bb(context, 65901);
        omnipickerIntentHandler.A03 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return omnipickerIntentHandler;
    }
}
