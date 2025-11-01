package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import java.util.Map;

/* renamed from: X.1C0 */
/* loaded from: classes2.dex */
public final class C1C0 {
    public final C1Ae A00;

    public C1C0(C1Ae c1Ae) {
        this.A00 = c1Ae;
    }

    public C1C1 A00() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, this.A00.A00.A00, 65552);
        ThreadLocal threadLocal = ViewerContext.A02;
        Object obj = threadLocal.get();
        threadLocal.set(false);
        ViewerContext viewerContextBO8 = interfaceC90234Iy.BO8();
        threadLocal.set(obj);
        return new C1C1(viewerContextBO8);
    }

    public void A01(C4FG c4fg) {
        C24750yX.A0G(c4fg, 0);
        if (!(((C1C1) c4fg).A00.get("ViewerContext") instanceof ViewerContext)) {
            throw AnonymousClass001.A0P("Executors expect state as ViewerContext, but getting a non-ViewerContext state.");
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C18O.A0d(this.A00.A00.A00, 65552);
        ViewerContext.A02.set(false);
        interfaceC90234Iy.Chh();
    }

    public void A02(C4FG c4fg) {
        C24750yX.A0G(c4fg, 0);
        Map map = ((C1C1) c4fg).A00;
        if (!(map.get("ViewerContext") instanceof ViewerContext)) {
            throw AnonymousClass001.A0P("Executors expect state as ViewerContext, but getting a non-ViewerContext state");
        }
        Object obj = map.get("ViewerContext");
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.auth.viewercontext.ViewerContext");
        ((InterfaceC90234Iy) C18O.A0d(this.A00.A00.A00, 65552)).Cjs((ViewerContext) obj);
        ViewerContext.A02.set(AnonymousClass001.A0K());
    }
}
