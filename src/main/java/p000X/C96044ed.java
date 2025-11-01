package p000X;

import com.facebook.fixie.fixes.longsuspend.LongSuspend$NativeImpl;

/* renamed from: X.4ed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96044ed extends AbstractC23570vN {
    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "LongSuspend";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        if (AbstractC93734aB.A0T(this) != null) {
            AbstractC93764aE.A0g();
            if (C18N.A1X(C1CO.A08(), 36316787469201072L)) {
                LongSuspend$NativeImpl.nativeInstall();
            }
        }
    }
}
