package p000X;

import com.facebook.common.jit.JitUtilsNative;
import redex.C$StoreFenceHelper;

/* renamed from: X.7If */
/* loaded from: classes4.dex */
public abstract class AbstractC154187If extends AbstractC878046y {
    public static final C96784g4 A00() {
        C96774g3 c96774g3 = (C96774g3) C272118f.A01(67183);
        C24750yX.A0G(c96774g3, 1);
        C96784g4 c96784g4 = new C96784g4();
        c96784g4.A00 = c96774g3;
        c96784g4.A01 = new Runnable() { // from class: X.4g5
            public static final String __redex_internal_original_name = "DefaultJitManager$jitPriorityWeightRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                boolean z = AbstractC17250jz.A02;
                if (JitUtilsNative.PLATFORM_SUPPORTED) {
                    JitUtilsNative.nativeMarkAsPriorityThread();
                }
            }
        };
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c96784g4;
    }
}
