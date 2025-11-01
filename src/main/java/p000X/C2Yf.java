package p000X;

import java.util.List;
import java.util.Map;

/* renamed from: X.2Yf, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2Yf implements InterfaceC88934Cs {
    public final Map A00;
    public final C0K4 A01;

    public C2Yf(C2YW c2yw) {
        this.A01 = c2yw.A00;
        this.A00 = new C06A(c2yw.A02);
    }

    @Override // p000X.InterfaceC88934Cs
    public List AWe(C2YB c2yb, Object obj) {
        C0K4 c0k4 = (C0K4) this.A00.get(obj.getClass());
        if (c0k4 == null) {
            c0k4 = this.A01;
        }
        if (c0k4 != null) {
            return AbstractC12100Xa.A0j((Iterable) c0k4.getValue());
        }
        C24750yX.A0K(c0k4, "null cannot be cast to non-null type kotlin.Lazy<kotlin.collections.List<com.facebook.xapp.messaging.renderer.interfaces.RenderedModelDecorator<ConcreteModel of com.facebook.xapp.messaging.renderer.config.ModelClassDecoratorMap.get>?>>");
        throw C0RU.createAndThrow();
    }
}
