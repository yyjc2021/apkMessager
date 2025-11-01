package p000X;

import com.facebook.fixie.fixes.interpcache.InterpreterCacheClear$NativeImpl;

/* renamed from: X.4ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96054ee extends AbstractC23570vN {
    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "InterpreterCacheClear";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        C19Z c19z = (C19Z) AbstractC93734aB.A0T(this);
        if (c19z != null) {
            if (c19z.A02() || c19z.A00()) {
                InterpreterCacheClear$NativeImpl.nativeInstall(c19z.A02(), c19z.A00());
            }
        }
    }
}
