package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.9XB, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9XB extends AbstractC188148tm {
    public ThreadKey A00;
    public InterfaceC22290AjA A01;

    @NeverInline
    public C9XB(ThreadKey threadKey, InterfaceC22290AjA interfaceC22290AjA) {
        C18P.A1I(interfaceC22290AjA, threadKey);
        this.A01 = interfaceC22290AjA;
        this.A00 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
