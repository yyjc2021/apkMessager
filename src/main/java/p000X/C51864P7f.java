package p000X;

import java.lang.reflect.Method;
import redex.C$StoreFenceHelper;

/* renamed from: X.P7f */
/* loaded from: classes10.dex */
public final class C51864P7f extends AbstractC51866P7h {
    public static final long serialVersionUID = 1;
    public C51892PKv _property;

    @Override // p000X.C4XP
    public C4XP A00(Class cls) {
        if (cls == this._scope) {
            return this;
        }
        C51892PKv c51892PKv = this._property;
        C51864P7f c51864P7f = new C51864P7f();
        c51864P7f._scope = cls;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c51864P7f._property = c51892PKv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51864P7f;
    }

    @Override // p000X.C4XP
    public Object A01(Object obj) {
        try {
            C51892PKv c51892PKv = this._property;
            Method method = c51892PKv.A02;
            return method == null ? c51892PKv.A01.get(obj) : method.invoke(obj, null);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            throw AbstractC50863Ofy.A0h(AbstractC10760Rg.A0x("Problem accessing property '", this._property._name._value, "': ", e2.getMessage()), e2);
        }
    }
}
