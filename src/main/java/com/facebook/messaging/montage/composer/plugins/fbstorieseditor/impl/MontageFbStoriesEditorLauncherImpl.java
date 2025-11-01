package com.facebook.messaging.montage.composer.plugins.fbstorieseditor.impl;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.AbstractC272018e;
import p000X.C1CO;
import p000X.C1DO;
import p000X.InterfaceC90164Io;
import p000X.K9B;
import p000X.MZQ;

/* loaded from: classes8.dex */
public final class MontageFbStoriesEditorLauncherImpl {
    public FbUserSession A00;

    public static final void A00(Context context, FbUserSession fbUserSession, Runnable runnable, Runnable runnable2, String str) {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        MZQ mzq = (MZQ) AbstractC272018e.A07(context, 98833);
        C1DO c1do = C1DO.A0A;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        mzq.A00(fbUserSession, new K9B(runnable, runnable2, str), mobileConfigUnsafeContext.AxU(c1do, 36596256689294455L), mobileConfigUnsafeContext.AcD(c1do, 36314781712524079L));
    }
}
