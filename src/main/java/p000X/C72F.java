package p000X;

import com.facebook.messaging.msys.thread.camera.plugins.composerbutton.button.CameraComposerButton;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.72F, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C72F {
    public final E75 A00;

    public C72F(String str) {
        E75 aad;
        if (str.equals("Montage")) {
            aad = new AAD();
        } else {
            if (!str.equals("AdvancedCrypto")) {
                throw C18P.A0h(str);
            }
            aad = new E75() { // from class: X.72H
                public Object A00;
                public final C4H2 A01 = C1Y9.A02;
                public final C1YE A02 = C1YE.A01;

                /* JADX WARN: Removed duplicated region for block: B:31:0x0072 A[Catch: all -> 0x00a7, TRY_LEAVE, TryCatch #3 {all -> 0x00a7, blocks: (B:3:0x0011, B:5:0x0015, B:26:0x005e, B:28:0x0066, B:23:0x0052, B:44:0x009f, B:45:0x00a2, B:29:0x006c, B:31:0x0072, B:33:0x007f, B:35:0x0087, B:41:0x0094, B:6:0x0021, B:8:0x0029, B:16:0x0043, B:18:0x0048, B:17:0x0046, B:9:0x002e, B:11:0x0034, B:13:0x0038, B:14:0x003d, B:20:0x004c, B:21:0x0050, B:32:0x007b, B:39:0x0092), top: B:54:0x0011, inners: #0, #1 }] */
                /* JADX WARN: Removed duplicated region for block: B:46:0x00a3 A[DONT_GENERATE] */
                @Override // p000X.E75
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public C72O AfT() {
                    long j;
                    int i;
                    boolean zA00;
                    Boolean bool;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = this.A02;
                    c1ye.A05("messaging.msys.thread.composer.button.ComposerButtonInterfaceSpec", "getComposerButton");
                    try {
                        if (this.A00 == null) {
                            atomicInteger.getAndIncrement();
                            c1ye.A02("messaging.msys.thread.camera.composerbutton.button.CameraComposerButton");
                            try {
                                try {
                                    Boolean boolBZU = this.A01.BZU("com.facebook.messaging.msys.thread.camera.plugins.composerbutton.MsysThreadCameraComposerbuttonKillSwitch");
                                    if (boolBZU != null) {
                                        zA00 = boolBZU.booleanValue();
                                    } else {
                                        int i2 = C1Y5.A00;
                                        zA00 = (C72J.A00 != i2 || (bool = C72J.A01) == null) ? C72J.A00(c1ye, atomicInteger, i2) : bool.booleanValue();
                                    }
                                    this.A00 = zA00 ? C1Y5.A02 : C1Y5.A03;
                                    long j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, -1763805368);
                                    }
                                    if (this.A00 != C1Y5.A03) {
                                        return null;
                                    }
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.msys.thread.camera.composerbutton.button.CameraComposerButton", "getComposerButton");
                                    try {
                                        try {
                                            C72O c72oA00 = CameraComposerButton.A00();
                                            long j3 = c1ye.A00;
                                            if (Systrace.A0F(j3)) {
                                                C0CT.A00(j3, 820237276);
                                            }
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
                                } catch (Exception e2) {
                                    this.A00 = C1Y5.A03;
                                    throw e2;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                            }
                        } else if (this.A00 != C1Y5.A03) {
                        }
                        C0CT.A00(j, i);
                        throw th;
                    } finally {
                        c1ye.A00();
                    }
                }
            };
        }
        this.A00 = aad;
    }
}
