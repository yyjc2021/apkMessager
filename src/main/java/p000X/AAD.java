package p000X;

import com.facebook.messaging.msys.thread.camera.plugins.composerbutton.button.CameraComposerButton;
import com.facebook.systrace.Systrace;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes5.dex */
public final class AAD implements E75 {
    public Object A00;
    public final C4H2 A01 = C1Y9.A02;
    public final C1YE A02 = C1YE.A01;

    @NeverInline
    public AAD() {
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0062 A[Catch: all -> 0x008b, TRY_LEAVE, TryCatch #3 {all -> 0x008b, blocks: (B:58:0x000e, B:60:0x0012, B:81:0x0059, B:78:0x004d, B:95:0x0083, B:96:0x0086, B:82:0x005c, B:84:0x0062, B:86:0x006e, B:92:0x0078, B:85:0x006a, B:90:0x0076, B:61:0x001c, B:63:0x0024, B:71:0x003e, B:73:0x0043, B:72:0x0041, B:64:0x0029, B:66:0x002f, B:68:0x0033, B:69:0x0038, B:75:0x0047, B:76:0x004b), top: B:106:0x000e, inners: #0, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0087 A[DONT_GENERATE] */
    @Override // p000X.E75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C72O AfT() {
        long j;
        int i;
        boolean zA00;
        Boolean bool;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A02;
        c1ye.A05("messaging.msys.thread.composer.button.ComposerButtonInterfaceSpec", "getComposerButton");
        try {
            if (this.A00 == null) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A02("messaging.msys.thread.camera.composerbutton.button.CameraComposerButton");
                try {
                    try {
                        Boolean boolBZU = this.A01.BZU("com.facebook.messaging.msys.thread.camera.plugins.composerbutton.MsysThreadCameraComposerbuttonKillSwitch");
                        if (boolBZU != null) {
                            zA00 = boolBZU.booleanValue();
                        } else {
                            int i2 = C1Y5.A00;
                            zA00 = (C72J.A00 != i2 || (bool = C72J.A01) == null) ? C72J.A00(c1ye, atomicIntegerA15, i2) : bool.booleanValue();
                        }
                        this.A00 = zA00 ? C1Y5.A02 : C1Y5.A03;
                        C18P.A17(c1ye);
                        if (this.A00 != C1Y5.A03) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.msys.thread.camera.composerbutton.button.CameraComposerButton", "getComposerButton");
                        try {
                            try {
                                C72O c72oA00 = CameraComposerButton.A00();
                                C18P.A18(c1ye);
                                return c72oA00;
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                    }
                } catch (Exception e2) {
                    this.A00 = C1Y5.A03;
                    throw e2;
                }
            } else if (this.A00 != C1Y5.A03) {
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
