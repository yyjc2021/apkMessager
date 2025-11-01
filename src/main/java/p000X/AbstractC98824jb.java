package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4jb */
/* loaded from: classes4.dex */
public abstract class AbstractC98824jb {
    /* JADX WARN: Multi-variable type inference failed */
    @NeverInline
    public static C1B0 A00(InterfaceC88754Bt interfaceC88754Bt) {
        if (interfaceC88754Bt instanceof C1B0) {
            return (C1B0) interfaceC88754Bt;
        }
        if (interfaceC88754Bt instanceof C27631Aj) {
            return ((C27631Aj) interfaceC88754Bt).A00;
        }
        return null;
    }

    public static C1B0 A01(MobileConfigUnsafeContext mobileConfigUnsafeContext) {
        if (mobileConfigUnsafeContext instanceof InterfaceC88754Bt) {
            return A00((InterfaceC88754Bt) mobileConfigUnsafeContext);
        }
        return null;
    }
}
