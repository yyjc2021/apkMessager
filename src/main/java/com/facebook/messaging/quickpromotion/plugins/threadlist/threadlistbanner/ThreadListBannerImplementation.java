package com.facebook.messaging.quickpromotion.plugins.threadlist.threadlistbanner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quickpromotion.plugins.threadlist.threadlistbanner.ThreadListBannerImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import p000X.AbstractC55512dx;
import p000X.AbstractC90674Kz;
import p000X.AnonymousClass469;
import p000X.C0M4;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C1I7;
import p000X.C1IT;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C41M;
import p000X.C464522p;
import p000X.C465022w;
import p000X.C465122x;
import p000X.C465222y;
import p000X.C465322z;
import p000X.C63782um;
import p000X.CallableC62262rw;
import p000X.InterfaceC88964Cw;
import p000X.InterfaceC90164Io;

/* loaded from: classes2.dex */
public final class ThreadListBannerImplementation {
    public C41M A00;
    public ListenableFuture A01;
    public final Context A02;
    public final FbUserSession A03;
    public final AbstractC90674Kz A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final InterfaceC88964Cw A0A;
    public final C465322z A0B;
    public final C465122x A0C;
    public final Runnable A0D;
    public volatile ListenableFuture A0E;

    public ThreadListBannerImplementation(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC88964Cw interfaceC88964Cw) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(interfaceC88964Cw, 3);
        C24750yX.A0G(abstractC90674Kz, 4);
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A0A = interfaceC88964Cw;
        this.A04 = abstractC90674Kz;
        this.A07 = C273518x.A00(66962);
        this.A06 = C273518x.A00(16433);
        this.A09 = C273518x.A00(16421);
        this.A08 = C273318u.A00(131662);
        this.A05 = C273518x.A00(68587);
        this.A0D = new Runnable() { // from class: X.22v
            public static final String __redex_internal_original_name = "ThreadListBannerImplementation$dismissBannerRunnable$1";

            public RunnableC464922v() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                ThreadListBannerImplementation threadListBannerImplementation = this.A00;
                C41M c41m = threadListBannerImplementation.A00;
                if (c41m != null && (str = c41m.A02._promotionId) != null) {
                    C273418w c273418w = threadListBannerImplementation.A08;
                    ((C3MM) C273418w.A0D(c273418w)).A03(str, C0RG.A00);
                    ((C3MM) C273418w.A0D(c273418w)).A02(str);
                }
                if (threadListBannerImplementation.A00 != null) {
                    threadListBannerImplementation.A00 = null;
                    threadListBannerImplementation.A0A.Br8("quick_promotion");
                }
            }
        };
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A0C = new C465122x(new C465022w(this, interfaceC90164IoA08));
        this.A0B = new C465322z(new C465222y(interfaceC90164IoA08));
    }

    public static final ListenableFuture A00(Context context, ThreadListBannerImplementation threadListBannerImplementation) {
        ListenableFuture listenableFutureSubmit;
        CallableC62262rw callableC62262rw = new CallableC62262rw(context, threadListBannerImplementation, 2);
        C0M4 c0m4 = threadListBannerImplementation.A05.A00;
        c0m4.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325446115547626L)) {
            C1I7 c1i7 = (C1I7) C273318u.A05(context, 67032);
            C1IT c1it = (C1IT) C272118f.A01(67028);
            c0m4.get();
            c0m4.get();
            String strA00 = C464522p.A00(AbstractC55512dx.A00((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36606921092440074L)));
            c1i7.A05 = callableC62262rw;
            c1i7.A03("ThreadListBannerQpSelect");
            c1i7.A02(strA00);
            listenableFutureSubmit = c1it.A03(c1i7.A01(), "ReplaceExisting");
        } else {
            listenableFutureSubmit = ((AnonymousClass469) threadListBannerImplementation.A06.A00.get()).submit(callableC62262rw);
        }
        C1E6.A0E(new C63782um(threadListBannerImplementation, 4), listenableFutureSubmit, (Executor) threadListBannerImplementation.A09.A00.get());
        return listenableFutureSubmit;
    }
}
