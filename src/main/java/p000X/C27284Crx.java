package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Crx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27284Crx {
    public final ThreadKey A00;
    public final C143536nK A01;
    public final InterfaceC90084Ig A02;
    public final Function1 A03;

    @NeverInline
    public C27284Crx(ThreadKey threadKey, C143536nK c143536nK, InterfaceC90084Ig interfaceC90084Ig, Function1 function1) {
        C18P.A1I(interfaceC90084Ig, threadKey);
        this.A02 = interfaceC90084Ig;
        this.A00 = threadKey;
        this.A01 = c143536nK;
        this.A03 = function1;
    }
}
