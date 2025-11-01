package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messenger.platform_logger.MPLTracker;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;

/* renamed from: X.2RR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2RR implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;

    public C2RR(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A02 = C273518x.A00(67351);
        this.A01 = C273518x.A00(65725);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        AbstractC63092tJ abstractC63092tJ;
        String str2;
        int i;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        switch (str.hashCode()) {
            case -2099842703:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
                    abstractC63092tJ = (AbstractC63092tJ) this.A02.A00.get();
                    str2 = "fragment_pause";
                    break;
                }
                throw C18P.A0c(str);
            case -1261602635:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy")) {
                    abstractC63092tJ = (AbstractC63092tJ) C273418w.A0D(this.A02);
                    str2 = "fragment_destroy";
                    break;
                }
                throw C18P.A0c(str);
            case -812952152:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible")) {
                    C1GO c1go = (C1GO) this.A01.A00.get();
                    synchronized (c1go) {
                        i = c1go.A0V;
                    }
                    AbstractC63092tJ abstractC63092tJ2 = (AbstractC63092tJ) this.A02.A00.get();
                    if (i > 0) {
                        abstractC63092tJ2.A0O("leftSurface");
                        return;
                    }
                    if (abstractC63092tJ2.A0b()) {
                        Integer num = abstractC63092tJ2.A02;
                        if (num == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        int iIntValue = num.intValue();
                        Integer num2 = abstractC63092tJ2.A01;
                        if (num2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        MPLTracker.recordSurfaceLeftOnly(iIntValue, num2.intValue(), C273418w.A01(abstractC63092tJ2.A03), "app_backgrounded", 0);
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case 374703100:
                if (str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadListTailFetchLoading")) {
                    abstractC63092tJ = (AbstractC63092tJ) this.A02.A00.get();
                    str2 = "loading_spinner_visible";
                    break;
                }
                throw C18P.A0c(str);
            case 744943903:
                if (str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadListRendered")) {
                    final C1OI c1oi = (C1OI) this.A02.A00.get();
                    c1oi.A04.execute(new Runnable() { // from class: X.2RS
                        public static final String __redex_internal_original_name = "MPLTailFetchTracker$onThreadListRendered$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            c1oi.A0K("thread_list");
                        }
                    });
                    return;
                }
                throw C18P.A0c(str);
            case 1557027058:
                if (str.equals("com.facebook.xapp.messaging.events.common.data.RequestLoadMoreData")) {
                    C1OI c1oi2 = (C1OI) this.A02.A00.get();
                    if (c1oi2.A01) {
                        c1oi2.A01 = false;
                        c1oi2.A09(5520569);
                        c1oi2.A0E(new C34A(c1oi2, 1), ((C0Js) c1oi2.A03.A00.get()).now());
                        c1oi2.A0a(true, "did_load_more");
                        c1oi2.A0V(UserFlowLoggerImpl.SOURCE_ANNOTATION, c1oi2.A02 ? "user_scroll" : "auto_triggered");
                        c1oi2.A0X("inbox_subtabs_enabled", ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320257794654340L));
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
        abstractC63092tJ.A0I(str2);
    }
}
