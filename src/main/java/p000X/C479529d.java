package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.jvm.functions.Function1;

/* renamed from: X.29d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C479529d extends AnonymousClass454 {
    public final SettableFuture A00;

    public C479529d() {
        SettableFuture settableFuture = new SettableFuture();
        super(settableFuture);
        this.A00 = settableFuture;
    }

    public final Function1 A00(Function1 function1, boolean z, boolean z2) {
        return (z || ((MobileConfigUnsafeContext) ((InterfaceC90164Io) C273518x.A00(131091).A00.get())).Ac4(36322087450724919L)) ? new C65472xo(this, this, function1, z2) : new C61882rI(10, this, function1);
    }
}
