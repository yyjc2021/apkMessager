package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.9t2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C207499t2 {
    public ThreadKey A00;
    public InterfaceC90084Ig A01;
    public String A02;

    @NeverInline
    public C207499t2(ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig, String str) {
        C18Q.A0W(interfaceC90084Ig, threadKey, str);
        this.A01 = interfaceC90084Ig;
        this.A00 = threadKey;
        this.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
