package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.presence.DefaultPresenceManager;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1BN */
/* loaded from: classes2.dex */
public abstract class C1BN {
    @NeverInline
    public static FbUserSession A00() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return A06(interfaceC90234Iy);
    }

    @NeverInline
    public static FbUserSession A01() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        return A06(interfaceC90234Iy);
    }

    @NeverInline
    public static FbUserSession A02() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return A06(interfaceC90234Iy);
    }

    @NeverInline
    public static FbUserSession A03() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        return A06(interfaceC90234Iy);
    }

    @NeverInline
    public static FbUserSession A04(Context context) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return A06(interfaceC90234Iy);
    }

    @NeverInline
    public static FbUserSession A05(Context context) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return A06(interfaceC90234Iy);
    }

    public static final FbUserSession A06(InterfaceC90234Iy interfaceC90234Iy) {
        C24750yX.A0G(interfaceC90234Iy, 0);
        C19p c19p = (C19p) C272118f.A01(66011);
        ViewerContext viewerContextBO7 = interfaceC90234Iy.BO7();
        if ((viewerContextBO7 != null && viewerContextBO7.mUserId != null) || (((viewerContextBO7 = interfaceC90234Iy.B3g()) != null && viewerContextBO7.mUserId != null) || (viewerContextBO7 = ViewerContext.A01) != null)) {
            return c19p.A06(viewerContextBO7);
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    public static FbUserSession A07(DefaultPresenceManager defaultPresenceManager) {
        FbUserSession fbUserSession = C19p.A07;
        return A06(DefaultPresenceManager.A00(defaultPresenceManager));
    }

    public static FbUserSession A08(Object obj) {
        FbUserSession fbUserSession = C19p.A07;
        return A06((InterfaceC90234Iy) obj);
    }

    @NeverInline
    public static void A09() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        A06(interfaceC90234Iy);
    }

    @NeverInline
    public static void A0A() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A06(interfaceC90234Iy);
    }

    @NeverInline
    public static void A0B() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        A06(interfaceC90234Iy);
    }

    @NeverInline
    public static void A0C() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A06(interfaceC90234Iy);
    }

    @NeverInline
    public static void A0D(Context context) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A06(interfaceC90234Iy);
    }

    @NeverInline
    public static void A0E(Context context) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A06(interfaceC90234Iy);
    }

    @NeverInline
    public static void A0F(Context context, InterfaceC76673fl interfaceC76673fl) {
        A06((InterfaceC90234Iy) AbstractC272018e.A08(context, interfaceC76673fl, 65552));
    }

    @NeverInline
    public static void A0G(Object obj) {
        FbUserSession fbUserSession = C19p.A07;
        A06((InterfaceC90234Iy) obj);
    }
}
