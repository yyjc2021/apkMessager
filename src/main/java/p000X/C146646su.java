package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6su */
/* loaded from: classes4.dex */
public final class C146646su {
    public final C273418w A00 = C273518x.A00(131091);

    public static final InterfaceC90164Io A00(C146646su c146646su) {
        return (InterfaceC90164Io) c146646su.A00.A00.get();
    }

    @NeverInline
    public boolean A01(ThreadKey threadKey) {
        if (threadKey.A15()) {
            return true;
        }
        return threadKey.A1S() && C18N.A1X(A00(this), 36324170509931869L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A02(ThreadKey threadKey, Capabilities capabilities) {
        boolean z;
        boolean z2;
        C24750yX.A0G(threadKey, 0);
        C24750yX.A0G(capabilities, 1);
        if (threadKey.A15()) {
            z = ((MobileConfigUnsafeContext) A00(this)).Ac4(36324170509866332L);
        }
        if (threadKey.A1S()) {
            z2 = C18N.A1X(A00(this), 36324170509931869L);
        }
        return capabilities.A00(282) && (z || z2);
    }
}
