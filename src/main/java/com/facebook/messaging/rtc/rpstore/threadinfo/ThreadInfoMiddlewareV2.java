package com.facebook.messaging.rtc.rpstore.threadinfo;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.rsys.call.gen.CallModel;
import p000X.AYO;
import p000X.AbstractC165637oT;
import p000X.AbstractC176898Pp;
import p000X.AbstractC176928Pu;
import p000X.AbstractC189488wF;
import p000X.AbstractC191478zr;
import p000X.AbstractC272018e;
import p000X.AbstractC42681u7;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C113085Ry;
import p000X.C185368ng;
import p000X.C18P;
import p000X.C1920393g;
import p000X.C203699lH;
import p000X.C22684Apk;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28995Dkl;
import p000X.C4D0;
import p000X.C4M8;
import p000X.C5L7;
import p000X.C78333kU;
import p000X.C79993na;
import p000X.C80113nm;
import p000X.C8Ps;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC880948m;

/* loaded from: classes5.dex */
public final class ThreadInfoMiddlewareV2 extends AbstractC189488wF {
    public InterfaceC880948m A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C0K4 A03;
    public final C203699lH A04;

    public ThreadInfoMiddlewareV2(C79993na c79993na, C80113nm c80113nm) {
        super(c79993na, c80113nm);
        this.A03 = AnonymousClass016.A00(C0RG.A0C, AYO.A00);
        this.A04 = (C203699lH) AbstractC272018e.A05(69397);
        this.A02 = AbstractC93754aD.A0Q(99300);
        this.A01 = (FbUserSession) c80113nm.A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(FbUserSession fbUserSession, ThreadInfoMiddlewareV2 threadInfoMiddlewareV2, AbstractC191478zr abstractC191478zr, C80113nm c80113nm, CallModel callModel, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        if (C22712AqD.A02(24, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(threadInfoMiddlewareV2, interfaceC09350Kg, 24);
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C24750yX.A0G(fbUserSession, 1);
            Context contextA0H = C18P.A0H();
            C24750yX.A0C(contextA0H);
            C273418w c273418wA01 = C273318u.A01(contextA0H, 68437);
            Context contextA0H2 = C18P.A0H();
            C24750yX.A0C(contextA0H2);
            C273418w c273418wA012 = C273318u.A01(contextA0H2, 83142);
            c22712AqD.A01 = threadInfoMiddlewareV2;
            c22712AqD.A02 = abstractC191478zr;
            c22712AqD.A03 = c80113nm;
            c22712AqD.A00 = 1;
            objA00 = AbstractC176928Pu.A00(fbUserSession, c273418wA01, c273418wA012, callModel, c22712AqD);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    C0AX.A01(objA00);
                }
                throw AnonymousClass001.A0N();
            }
            c80113nm = (C80113nm) c22712AqD.A03;
            abstractC191478zr = (AbstractC191478zr) c22712AqD.A02;
            threadInfoMiddlewareV2 = (ThreadInfoMiddlewareV2) c22712AqD.A01;
            C0AX.A01(objA00);
        }
        ThreadKey threadKey = (ThreadKey) objA00;
        if (threadKey == null) {
            C78333kU.A00.A05("ThreadInfoMiddlewareV2", "Thread key from CallContext is null, cannot fetch thread summary", null);
            return new C1920393g(abstractC191478zr.A00);
        }
        if ((abstractC191478zr instanceof C8Ps) && !C24750yX.areEqual(abstractC191478zr.A00, threadKey)) {
            c80113nm.A00.invoke(new C4M8(new C8Ps(threadKey)));
        }
        c22712AqD.A01 = null;
        c22712AqD.A02 = null;
        c22712AqD.A03 = null;
        c22712AqD.A00 = 2;
        objA00 = A01(threadKey, threadInfoMiddlewareV2, c22712AqD);
        return objA00 == c0ay ? c0ay : objA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(ThreadKey threadKey, ThreadInfoMiddlewareV2 threadInfoMiddlewareV2, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        ThreadSummary threadSummary;
        if (C28995Dkl.A00(3, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(threadInfoMiddlewareV2, interfaceC09350Kg, 3);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                C113085Ry c113085RyA0Z = AbstractC165637oT.A0Z(threadKey, C273418w.A0D(threadInfoMiddlewareV2.A02));
                c28995Dkl.A01 = threadKey;
                c28995Dkl.A00 = 1;
                objA00 = C5L7.A00(c113085RyA0Z.A00(), c28995Dkl);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                threadKey = (ThreadKey) c28995Dkl.A01;
                C0AX.A01(objA00);
            }
            threadSummary = (ThreadSummary) objA00;
        } catch (Exception e) {
            C78333kU.A00.A05("ThreadInfoMiddlewareV2", "Failed to fetch thread summary", e);
            threadSummary = null;
        }
        return threadSummary != null ? new C185368ng(threadSummary, AbstractC176898Pp.A00(threadSummary)) : new C1920393g(threadKey);
    }

    public static final void A02(FbUserSession fbUserSession, ThreadKey threadKey, ThreadInfoMiddlewareV2 threadInfoMiddlewareV2, C80113nm c80113nm, CallModel callModel) {
        C78333kU.A00.A04("ThreadInfoMiddlewareV2", "Fetching thread summary", null);
        InterfaceC880948m interfaceC880948m = threadInfoMiddlewareV2.A00;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        threadInfoMiddlewareV2.A00 = AbstractC42681u7.A02(null, null, new C22684Apk(threadKey, threadInfoMiddlewareV2, callModel, c80113nm, fbUserSession, (InterfaceC09350Kg) null, 27), (C4D0) threadInfoMiddlewareV2.A03.getValue(), 3);
    }
}
