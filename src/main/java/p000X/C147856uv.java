package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.msys.thread.camera.plugins.composerconfig.configuration.CameraComposerConfiguration;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.systrace.Systrace;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6uv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147856uv {
    public final C147836ut A00;

    public C147856uv(C147836ut c147836ut) {
        this.A00 = c147836ut;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b5 A[Catch: all -> 0x01bd, TRY_LEAVE, TryCatch #6 {all -> 0x01bd, blocks: (B:3:0x0017, B:5:0x001c, B:38:0x00a1, B:40:0x00a9, B:35:0x0094, B:86:0x01b5, B:87:0x01b8, B:41:0x00af, B:43:0x00b5, B:69:0x017d, B:71:0x0185, B:83:0x01aa, B:6:0x0028, B:8:0x0030, B:24:0x006a, B:25:0x0083, B:23:0x0067, B:9:0x0035, B:11:0x003b, B:13:0x003f, B:14:0x0044, B:20:0x005e, B:17:0x004a, B:19:0x005b, B:29:0x0089, B:30:0x008c, B:32:0x008e, B:33:0x0092, B:44:0x00be, B:46:0x00ef, B:47:0x00f8, B:49:0x0111, B:54:0x011f, B:57:0x0129, B:60:0x0131, B:62:0x0151, B:64:0x0161, B:66:0x0169, B:68:0x0176, B:74:0x018f, B:79:0x01a6, B:75:0x0193, B:76:0x0197, B:78:0x019f, B:52:0x0119, B:81:0x01a8), top: B:97:0x0017, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b9 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C147996vA A00() {
        long j;
        int i;
        ImmutableList immutableListA08;
        boolean z;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        C147846uu c147846uu = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c147846uu.A09;
        c1ye.A05("messaging.msys.thread.composer.configuration.ComposerConfigurationInterfaceSpec", "getPlugin");
        try {
            if (c147846uu.A01 == null) {
                atomicInteger.getAndIncrement();
                c1ye.A02("messaging.msys.thread.camera.composerconfig.configuration.CameraComposerConfiguration");
                try {
                    try {
                        Boolean boolBZU = c147846uu.A05.BZU("com.facebook.messaging.msys.thread.camera.plugins.composerconfig.MsysThreadCameraComposerconfigKillSwitch");
                        if (boolBZU != null) {
                            zBooleanValue = boolBZU.booleanValue();
                        } else {
                            int i2 = C1Y5.A00;
                            int i3 = AbstractC147866uw.A00;
                            if (i3 != i2 || (bool = AbstractC147866uw.A01) == null) {
                                if (AbstractC147866uw.A01 == null || i3 != i2) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A03("messaging.msys.thread.camera.composerconfig.MsysThreadCameraComposerconfigKillSwitch");
                                    try {
                                        try {
                                            AbstractC147866uw.A01 = true;
                                            AbstractC147866uw.A00 = i2;
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } finally {
                                        c1ye.A01();
                                    }
                                }
                                zBooleanValue = AbstractC147866uw.A01.booleanValue();
                            } else {
                                zBooleanValue = bool.booleanValue();
                            }
                        }
                        if (zBooleanValue) {
                            c147846uu.A00 = new CameraComposerConfiguration(c147846uu.A02, c147846uu.A03, c147846uu.A04, c147846uu.A06, c147846uu.A07, c147846uu.A08, c147846uu.A0A);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c147846uu.A01 = obj;
                        long j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, -1763805368);
                        }
                        if (c147846uu.A01 != C1Y5.A03) {
                            return null;
                        }
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.msys.thread.camera.composerconfig.configuration.CameraComposerConfiguration", "getPlugin");
                        try {
                            try {
                                CameraComposerConfiguration cameraComposerConfiguration = c147846uu.A00;
                                C147886uz c147886uz = AbstractC147876uy.A00;
                                Context context = cameraComposerConfiguration.A00;
                                Fragment fragment = cameraComposerConfiguration.A01;
                                C125525vW c125525vW = (C125525vW) cameraComposerConfiguration.A03.A00.get();
                                ThreadKey threadKey = cameraComposerConfiguration.A05;
                                MontageComposerFragmentParams.Builder builderA00 = C125525vW.A00(threadKey, C6HZ.A02, c125525vW, cameraComposerConfiguration.A08);
                                C81463qK c81463qK = (C81463qK) c125525vW.A01.A00.get();
                                C6HV c6hv = C6HV.A0v;
                                C24750yX.A0G(c81463qK, 1);
                                boolean zA16 = threadKey.A16();
                                if (zA16) {
                                    immutableListA08 = ImmutableList.m411of((Object) EnumC131556Ha.A05);
                                    C24750yX.A0C(immutableListA08);
                                } else {
                                    immutableListA08 = AbstractC147896v0.A08(c81463qK, c6hv);
                                }
                                builderA00.A03(immutableListA08);
                                C147906v1 c147906v1 = new C147906v1(MediaPickerEnvironment.A0Q);
                                c147906v1.A00 = threadKey;
                                c125525vW.A00.A00.get();
                                if (!threadKey.A15()) {
                                    z = threadKey.A1S();
                                }
                                c147906v1.A0B = z;
                                c147906v1.A0L = true;
                                c147906v1.A0C = true;
                                c147906v1.A0O = !(zA16);
                                c147906v1.A0N = !(zA16);
                                builderA00.A02 = new MediaPickerEnvironment(c147906v1);
                                Bundle extras = MontageComposerActivity.A1A(context, builderA00.A00(), NavigationTrigger.A03("messenger_montage_quick_cam")).getExtras();
                                if (extras == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                InterfaceC164507mI interfaceC164507mIA00 = AbstractC147976v8.A00(context, extras, fragment, threadKey, (C147966v7) cameraComposerConfiguration.A04.A00.get());
                                if (interfaceC164507mIA00 != null) {
                                    String string = C5QV.A0L.toString();
                                    if (string != null) {
                                        int iA00 = cameraComposerConfiguration.A07.A00(threadKey, false);
                                        Integer numValueOf = Integer.valueOf(iA00);
                                        if (numValueOf != null) {
                                            C147996vA c147996vA = new C147996vA(cameraComposerConfiguration.A06, c147886uz, interfaceC164507mIA00, string, iA00);
                                            long j3 = c1ye.A00;
                                            if (Systrace.A0F(j3)) {
                                                C0CT.A00(j3, 820237276);
                                            }
                                            return c147996vA;
                                        }
                                        Preconditions.checkNotNull(numValueOf);
                                    } else {
                                        Preconditions.checkNotNull(string);
                                    }
                                } else {
                                    Preconditions.checkNotNull(interfaceC164507mIA00);
                                }
                                throw C0RU.createAndThrow();
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    } catch (Exception e3) {
                        c147846uu.A01 = C1Y5.A03;
                        throw e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                }
            } else if (c147846uu.A01 != C1Y5.A03) {
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
