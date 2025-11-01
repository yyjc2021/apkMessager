package com.facebook.messaging.aibot.proactivenudging.eventhandler;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.proactivenudging.event.AiBotPauseProactiveNudgingEvent;
import com.facebook.messaging.aibot.proactivenudging.event.AiBotResumeProactiveNudgingEvent;
import com.facebook.messaging.aibot.proactivenudging.event.AiBotStopProactiveNudgingEvent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C113085Ry;
import p000X.C18P;
import p000X.C22938AuA;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29009Dkz;
import p000X.C4H5;
import p000X.C5Rw;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC30531Og;
import p000X.InterfaceC872644c;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AiBotProactiveNudgingHandler implements InterfaceC30531Og {
    public Context A00;
    public LifecycleOwner A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C5Rw A06;
    public ThreadKey A07;
    public C4H5 A08;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(AiBotProactiveNudgingHandler aiBotProactiveNudgingHandler, ThreadKey threadKey, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        if (C29009Dkz.A03(48, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(aiBotProactiveNudgingHandler, interfaceC09350Kg, 48);
            }
        }
        Object objA01 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA01);
                C113085Ry c113085RyA02 = aiBotProactiveNudgingHandler.A06.A02(threadKey);
                c29009DkzA01.A00 = 1;
                objA01 = c113085RyA02.A01(c29009DkzA01);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
            }
            return (ThreadSummary) objA01;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        String str2;
        String str3;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        switch (str.hashCode()) {
            case -1604835060:
                str2 = "com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent";
                if (str.equals(str2)) {
                    C4H5 c4h5 = this.A08;
                    AiBotStopProactiveNudgingEvent aiBotStopProactiveNudgingEvent = new AiBotStopProactiveNudgingEvent();
                    aiBotStopProactiveNudgingEvent.A00 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c4h5.ARf(aiBotStopProactiveNudgingEvent);
                    return;
                }
                throw C18P.A0c(str);
            case -315399807:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadBackgrounded")) {
                    this.A08.ARf(new AiBotPauseProactiveNudgingEvent());
                    return;
                }
                throw C18P.A0c(str);
            case 120505430:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadForegrounded")) {
                    this.A08.ARf(new AiBotResumeProactiveNudgingEvent());
                    return;
                }
                throw C18P.A0c(str);
            case 1151888967:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.scroll.OnThreadScrollStarted")) {
                    this.A08.ARf(new AiBotPauseProactiveNudgingEvent());
                    return;
                }
                throw C18P.A0c(str);
            case 1691120016:
                str3 = "com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadReopened";
                if (str.equals(str3)) {
                    FbUserSession fbUserSession = this.A02;
                    ThreadKey threadKey = this.A07;
                    AbstractC42681u7.A02(null, null, new C22938AuA(this, fbUserSession, threadKey, (InterfaceC09350Kg) null, 21), LifecycleOwnerKt.getLifecycleScope(this.A01), 3);
                    return;
                }
                throw C18P.A0c(str);
            case 1956440992:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                    C4H5 c4h52 = this.A08;
                    AiBotStopProactiveNudgingEvent aiBotStopProactiveNudgingEvent2 = new AiBotStopProactiveNudgingEvent();
                    aiBotStopProactiveNudgingEvent2.A00 = zA0Q;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c4h52.ARf(aiBotStopProactiveNudgingEvent2);
                    return;
                }
                throw C18P.A0c(str);
            case 2052895232:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.scroll.OnThreadScrollEnded")) {
                    this.A08.ARf(new AiBotResumeProactiveNudgingEvent());
                    return;
                }
                throw C18P.A0c(str);
            case 2077481310:
                str3 = "com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered";
                if (str.equals(str3)) {
                }
                throw C18P.A0c(str);
            case 2122248825:
                str2 = "com.facebook.xapp.messaging.aibot.threadview.events.OnBotMessageStartedStreaming";
                if (str.equals(str2)) {
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
    }
}
