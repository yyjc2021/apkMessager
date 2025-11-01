package p000X;

import com.facebook.common.build.BuildConstants;
import com.facebook.fixie.fixes.memory.limitnativestack.LimitNativeStackSize;

/* renamed from: X.1A7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1A7 extends AbstractC23570vN {
    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "LimitNativeStackSizeFixer";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        if (A05(C19Z.class) == null || BuildConstants.A03()) {
            return;
        }
        LimitNativeStackSize.limitNativeStackSize(655360);
    }
}
