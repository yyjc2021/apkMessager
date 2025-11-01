package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.screenshotdetection.ThreadScreenshotDetector;

/* renamed from: X.77o, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C77o implements InterfaceC30531Og {
    public final C143966o3 A00;

    public C77o(C143966o3 c143966o3) {
        C24750yX.A0G(c143966o3, 1);
        this.A00 = c143966o3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        final AbstractC1727184t abstractC1727184t;
        FbUserSession fbUserSession;
        C24750yX.A0G(str, 1);
        switch (str.hashCode()) {
            case -2099842703:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
                    AbstractC1727184t abstractC1727184t2 = this.A00.A00;
                    if (abstractC1727184t2 == null || AbstractC1727184t.A02(abstractC1727184t2)) {
                        return;
                    }
                    InterfaceC162457il interfaceC162457il = abstractC1727184t2.A02;
                    if (interfaceC162457il != null) {
                        ((ThreadScreenshotDetector) abstractC1727184t2.A0C.A00.get()).A00.remove(interfaceC162457il);
                    }
                    abstractC1727184t2.A02 = null;
                    return;
                }
                throw C18P.A0c(str);
            case -2096525347:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnStart")) {
                    AbstractC1727184t abstractC1727184t3 = this.A00.A00;
                    if (abstractC1727184t3 != null) {
                        abstractC1727184t3.A03();
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case -812952152:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible")) {
                    abstractC1727184t = this.A00.A00;
                    if (abstractC1727184t != null) {
                        fbUserSession = abstractC1727184t.A09;
                        AbstractC1727184t.A00(fbUserSession, abstractC1727184t);
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case -609719278:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnResume")) {
                    abstractC1727184t = this.A00.A00;
                    if (abstractC1727184t == null || AbstractC1727184t.A02(abstractC1727184t)) {
                        return;
                    }
                    abstractC1727184t.A04 = ((L77) abstractC1727184t.A0B.A00.get()).A09(AbstractC105624xc.A00(abstractC1727184t.A08, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}));
                    C0M4 c0m4 = abstractC1727184t.A0C.A00;
                    ((L8T) c0m4.get()).init();
                    InterfaceC162457il interfaceC162457il2 = new InterfaceC162457il() { // from class: X.785
                        @Override // p000X.InterfaceC162457il
                        public final void CRk() {
                            abstractC1727184t.A06();
                        }
                    };
                    abstractC1727184t.A02 = interfaceC162457il2;
                    ((ThreadScreenshotDetector) c0m4.get()).A00.add(interfaceC162457il2);
                    ((L8T) c0m4.get()).A06();
                    ((L8T) c0m4.get()).A03();
                    fbUserSession = abstractC1727184t.A09;
                    if (!abstractC1727184t.A04 && abstractC1727184t.A07()) {
                        AbstractC1727184t.A01(fbUserSession, abstractC1727184t);
                        return;
                    }
                    AbstractC1727184t.A00(fbUserSession, abstractC1727184t);
                    return;
                }
                throw C18P.A0c(str);
            case 625107239:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnStop")) {
                    AbstractC1727184t abstractC1727184t4 = this.A00.A00;
                    if (abstractC1727184t4 != null) {
                        abstractC1727184t4.A04();
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case 1601884402:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnBeforePause")) {
                    AbstractC1727184t abstractC1727184t5 = this.A00.A00;
                    if (abstractC1727184t5 == null || !abstractC1727184t5.A07()) {
                        return;
                    }
                    AbstractC1727184t.A01(abstractC1727184t5.A09, abstractC1727184t5);
                    return;
                }
                throw C18P.A0c(str);
            case 1942735149:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                    abstractC1727184t = this.A00.A00;
                    if (abstractC1727184t == null || !AbstractC31971Xk.A00(abstractC1727184t.A08)) {
                        return;
                    }
                    fbUserSession = abstractC1727184t.A09;
                    if (!abstractC1727184t.A04) {
                        AbstractC1727184t.A01(fbUserSession, abstractC1727184t);
                        return;
                    }
                    AbstractC1727184t.A00(fbUserSession, abstractC1727184t);
                    return;
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
    }
}
