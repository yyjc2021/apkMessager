package p000X;

import android.content.Context;
import com.facebook.messenger.crashloop.CrashLoopDetectorConfigController;
import redex.C$StoreFenceHelper;

/* renamed from: X.7J6 */
/* loaded from: classes4.dex */
public abstract class C7J6 extends AbstractC878046y {
    public static final CrashLoopDetectorConfigController A00(C45U c45u) {
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        CrashLoopDetectorConfigController crashLoopDetectorConfigController = new CrashLoopDetectorConfigController();
        crashLoopDetectorConfigController.A01 = c1AeA0D;
        crashLoopDetectorConfigController.A00 = (Context) AbstractC93744aC.A0f(c1AeA0D, 66026);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return crashLoopDetectorConfigController;
    }
}
