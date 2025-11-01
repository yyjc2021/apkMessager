package com.facebook.wearable.common.comms.hera.shared.p135native;

import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.lang.Thread;
import java.util.ArrayList;
import p000X.AbstractC061004r;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22356AkH;
import p000X.AbstractC44812L6r;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public abstract class UtilsKt {
    public static final int[] flatMapArray(C03R[] c03rArr) {
        ArrayList arrayListA19 = AbstractC44812L6r.A19(c03rArr);
        for (C03R c03r : c03rArr) {
            int iA01 = AnonymousClass001.A01(c03r.first);
            int iA04 = AbstractC22356AkH.A04(c03r);
            AnonymousClass001.A1J(arrayListA19, iA01);
            AnonymousClass001.A1J(arrayListA19, iA04);
        }
        return AbstractC12100Xa.A18(arrayListA19);
    }

    public static final void handleUncaughtException(Throwable th) {
        C24750yX.A0G(th, 0);
        Thread threadCurrentThread = Thread.currentThread();
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != null) {
            defaultUncaughtExceptionHandler.uncaughtException(threadCurrentThread, th);
            return;
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        C24750yX.A0C(stackTrace);
        WarpLog.Companion.m481e("WARP.Native", AbstractC10760Rg.A13("Uncaught exception in thread ", threadCurrentThread.getName(), ":\n", th.getMessage(), "\n\n", AbstractC061004r.A05("\n", "", "", UtilsKt$handleUncaughtException$1$stackTraceString$1.INSTANCE, stackTrace)), new String[0]);
        throw th;
    }
}
