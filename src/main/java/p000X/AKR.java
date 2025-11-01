package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.events.common.lifecycle.OnCreateView;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnDataFetchRenderStart;

/* loaded from: classes5.dex */
public final class AKR implements InterfaceC30531Og {
    public View A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final Context A04;
    public final FbUserSession A05;
    public final InterfaceC90084Ig A06;

    public AKR(Context context, FbUserSession fbUserSession, InterfaceC90084Ig interfaceC90084Ig) {
        C18Q.A0W(context, interfaceC90084Ig, fbUserSession);
        this.A04 = context;
        this.A06 = interfaceC90084Ig;
        this.A05 = fbUserSession;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0098  */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C0X0 c0x0BjJ;
        C0X0 c0x0BjJ2;
        C9HN c9hn;
        String str2;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        switch (str.hashCode()) {
            case -1991585123:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
                    this.A01 = false;
                    return;
                }
                throw C18P.A0c(str);
            case -798010397:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnDataFetchRenderStart")) {
                    OnDataFetchRenderStart onDataFetchRenderStart = (OnDataFetchRenderStart) interfaceC872644c;
                    C24750yX.A0G(onDataFetchRenderStart, 0);
                    if (!this.A02) {
                        return;
                    }
                    if (!this.A01) {
                        InterfaceC22249AiT interfaceC22249AiT = onDataFetchRenderStart.A00;
                        if (interfaceC22249AiT.Ae2().A00(223) && (c9hn = (C9HN) interfaceC22249AiT.B06().A00(C9HN.A02)) != null && (str2 = c9hn.A00) != null) {
                            String str3 = c9hn.A01;
                            C0X0 c0x0BjJ3 = this.A06.BjJ();
                            if (c0x0BjJ3 != null) {
                                Context context = this.A04;
                                MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
                                C21070A1c c21070A1c = C21070A1c.A02;
                                FbUserSession fbUserSession = this.A05;
                                View view = this.A00;
                                if (view != null) {
                                    c21070A1c.A00(context, view, c0x0BjJ3, fbUserSession, new C194959Hk(str2, str3, false, zA0Q), migColorScheme);
                                    this.A01 = zA0Q;
                                    this.A03 = zA0Q;
                                    return;
                                }
                            }
                        } else {
                            if (!this.A01) {
                                return;
                            }
                            InterfaceC22249AiT interfaceC22249AiT2 = onDataFetchRenderStart.A00;
                            if (interfaceC22249AiT2.Ae2().A00(223) || !interfaceC22249AiT2.Ae2().A00(254) || (c0x0BjJ2 = this.A06.BjJ()) == null) {
                                return;
                            }
                            Context context2 = this.A04;
                            MigColorScheme migColorScheme2 = (MigColorScheme) C273318u.A05(context2, 66203);
                            User userA0Y = C18P.A0Y();
                            C21070A1c c21070A1c2 = C21070A1c.A02;
                            FbUserSession fbUserSession2 = this.A05;
                            View view2 = this.A00;
                            if (view2 != null) {
                                String str4 = userA0Y.A0a.displayName;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                c21070A1c2.A00(context2, view2, c0x0BjJ2, fbUserSession2, new C194959Hk(str4, userA0Y.A06(), zA0Q, false), migColorScheme2);
                                return;
                            }
                        }
                    }
                }
                throw C18P.A0c(str);
            case 120335550:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
                    this.A02 = zA0Q;
                    return;
                }
                throw C18P.A0c(str);
            case 763992870:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreateView")) {
                    OnCreateView onCreateView = (OnCreateView) interfaceC872644c;
                    C24750yX.A0G(onCreateView, 0);
                    this.A00 = onCreateView.A00;
                    return;
                }
                throw C18P.A0c(str);
            case 875530260:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible")) {
                    this.A02 = false;
                    return;
                }
                throw C18P.A0c(str);
            case 1956440992:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                    if (this.A03 && (c0x0BjJ = this.A06.BjJ()) != null) {
                        Context context3 = this.A04;
                        MigColorScheme migColorScheme3 = (MigColorScheme) C273318u.A05(context3, 66203);
                        User userA0Y2 = C18P.A0Y();
                        C21070A1c c21070A1c3 = C21070A1c.A02;
                        FbUserSession fbUserSession3 = this.A05;
                        View view3 = this.A00;
                        if (view3 != null) {
                            String str5 = userA0Y2.A0a.displayName;
                            if (str5 == null) {
                                str5 = "";
                            }
                            c21070A1c3.A00(context3, view3, c0x0BjJ, fbUserSession3, new C194959Hk(str5, userA0Y2.A06(), false, false), migColorScheme3);
                        }
                    }
                    this.A01 = false;
                    this.A03 = false;
                    return;
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
        C24750yX.A0O("rootView");
        throw C0RU.createAndThrow();
    }
}
